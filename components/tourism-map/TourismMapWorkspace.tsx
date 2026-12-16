'use client';

import { useEffect, useMemo, useState } from 'react';
import dynamic from 'next/dynamic';
import { MapPin, Route, List, Info, ChevronUp, ChevronDown, Loader2 } from 'lucide-react';
import {
  DESTINATIONS,
  DEFAULT_TRIP_IDS,
  type TourismDestination,
} from '../../data/destinations';
import type {
  DestinationCategoryId,
  DestinationRegion,
} from '../../data/destinationCategories';
import {
  filterDestinations,
  MALANG_RAYA_CENTER,
  MALANG_RAYA_DEFAULT_ZOOM,
} from '../../utils/mapHelpers';
import { fetchRoadRoute, type RouteResult } from '../../utils/routeHelpers';
import type { MapFocusCommand } from './TourismMapCanvas';
import MapFilters from './MapFilters';
import MapSearch from './MapSearch';
import DestinationPanel from './DestinationPanel';
import TripPlanner from './TripPlanner';

const TourismMapCanvas = dynamic(() => import('./TourismMapCanvas'), {
  ssr: false,
  loading: () => (
    <div className="flex h-full min-h-[440px] lg:min-h-[580px] w-full flex-col items-center justify-center rounded-xl border border-slate-200 bg-[#F4F8FB] p-6 text-center">
      <Loader2 className="h-7 w-7 animate-spin text-[#0A2540]" aria-hidden="true" />
      <p className="mt-3 font-display text-sm font-bold text-[#0A2540]">
        Memuat Peta Interaktif Malang Raya...
      </p>
      <p className="mt-1 text-xs text-slate-500">
        Menyiapkan peta geografis OpenStreetMap & koordinat destinasi wisata
      </p>
    </div>
  ),
});

export default function TourismMapWorkspace() {
  const [selectedCategory, setSelectedCategory] = useState<DestinationCategoryId>('semua');
  const [selectedRegion, setSelectedRegion] = useState<DestinationRegion>('Semua Wilayah');
  const [searchQuery, setSearchQuery] = useState('');

  const [activeDestination, setActiveDestination] = useState<TourismDestination | null>(
    DESTINATIONS[0]
  );
  const [tripDestinationIds, setTripDestinationIds] = useState<string[]>(DEFAULT_TRIP_IDS);
  const [leftTab, setLeftTab] = useState<'list' | 'trip'>('list');
  const [mobileSheetOpen, setMobileSheetOpen] = useState(false);
  const [mobileSheetTab, setMobileSheetTab] = useState<'list' | 'trip' | 'detail'>('list');

  const [focusCommand, setFocusCommand] = useState<MapFocusCommand | null>(null);

  const [routeState, setRouteState] = useState<{ tripKey: string; result: RouteResult } | null>(
    null
  );

  const filteredDestinations = useMemo(
    () =>
      filterDestinations(DESTINATIONS, {
        category: selectedCategory,
        region: selectedRegion,
        searchQuery,
      }),
    [selectedCategory, selectedRegion, searchQuery]
  );

  const tripDestinations = useMemo(
    () =>
      tripDestinationIds
        .map((id) => DESTINATIONS.find((d) => d.id === id))
        .filter((d): d is TourismDestination => Boolean(d)),
    [tripDestinationIds]
  );

  const tripKey = useMemo(
    () => tripDestinations.map((d) => d.id).join('>'),
    [tripDestinations]
  );

  const routeResult: RouteResult = useMemo(() => {
    if (tripDestinations.length < 2) {
      return {
        status: 'idle',
        coordinates: [],
        distanceKm: null,
        durationMinutes: null,
      };
    }
    if (routeState && routeState.tripKey === tripKey) {
      return routeState.result;
    }
    return {
      status: 'loading',
      coordinates: [],
      distanceKm: null,
      durationMinutes: null,
    };
  }, [tripDestinations.length, routeState, tripKey]);

  // Fetch real road geometry from OSRM whenever trip stops >= 2
  useEffect(() => {
    if (tripDestinations.length < 2) {
      return;
    }

    const controller = new AbortController();

    fetchRoadRoute(tripDestinations, controller.signal)
      .then((res) => {
        setRouteState({ tripKey, result: res });
      })
      .catch((err) => {
        if (err instanceof Error && err.name === 'AbortError') return;
        setRouteState({
          tripKey,
          result: {
            status: 'unavailable',
            coordinates: [],
            distanceKm: null,
            durationMinutes: null,
            errorMessage: 'Layanan rute jalan tidak tersedia saat ini.',
          },
        });
      });

    return () => controller.abort();
  }, [tripDestinations, tripKey]);

  const focusOnDestination = (dest: TourismDestination, zoomLevel = 13) => {
    setActiveDestination(dest);
    setFocusCommand({
      lat: dest.lat,
      lng: dest.lng,
      zoom: zoomLevel,
      nonce: Date.now(),
    });
  };

  const handleToggleTripDestination = (dest: TourismDestination) => {
    setTripDestinationIds((prev) => {
      if (prev.includes(dest.id)) {
        return prev.filter((id) => id !== dest.id);
      }
      return [...prev, dest.id];
    });
  };

  const handleMoveTripDestination = (index: number, direction: -1 | 1) => {
    setTripDestinationIds((prev) => {
      const target = index + direction;
      if (target < 0 || target >= prev.length) return prev;
      const copy = [...prev];
      const [item] = copy.splice(index, 1);
      copy.splice(target, 0, item);
      return copy;
    });
  };

  const handleResetView = () => {
    setFocusCommand({
      lat: MALANG_RAYA_CENTER[0],
      lng: MALANG_RAYA_CENTER[1],
      zoom: MALANG_RAYA_DEFAULT_ZOOM,
      nonce: Date.now(),
    });
  };

  const activeTripOrder = activeDestination
    ? tripDestinationIds.indexOf(activeDestination.id) >= 0
      ? tripDestinationIds.indexOf(activeDestination.id) + 1
      : null
    : null;

  return (
    <div className="space-y-5">
      {/* Top Search + Region + Category Filters Bar */}
      <div className="rounded-xl border border-slate-200 bg-[#F4F8FB] p-4 sm:p-5 space-y-4">
        <MapSearch
          searchQuery={searchQuery}
          onSearchChange={setSearchQuery}
          selectedRegion={selectedRegion}
          onRegionChange={setSelectedRegion}
          results={filteredDestinations}
          onPickResult={(dest) => {
            focusOnDestination(dest, 13);
            setMobileSheetTab('detail');
          }}
        />

        <MapFilters
          selectedCategory={selectedCategory}
          onSelectCategory={(cat) => setSelectedCategory(cat)}
        />
      </div>

      {/* Desktop 3-Column Map Workspace & Mobile Full-Width Map */}
      <div className="grid grid-cols-1 gap-5 lg:grid-cols-[310px_minmax(0,1fr)_300px] lg:items-stretch">
        {/* Desktop Left Sidebar: Destination List & Trip Planner Tabs */}
        <div className="hidden lg:flex lg:h-[620px] lg:flex-col rounded-xl border border-slate-200 bg-white overflow-hidden">
          <div role="tablist" aria-label="Panel peta kiri" className="grid grid-cols-2 border-b border-slate-200">
            <button
              type="button"
              role="tab"
              aria-selected={leftTab === 'list'}
              onClick={() => setLeftTab('list')}
              className={`flex min-h-[44px] items-center justify-center gap-1.5 px-3 text-xs font-bold transition-colors ${
                leftTab === 'list'
                  ? 'bg-[#0A2540] text-white'
                  : 'bg-slate-50 text-slate-600 hover:text-[#0A2540]'
              }`}
            >
              <List className="h-3.5 w-3.5" aria-hidden="true" />
              <span>Destinasi ({filteredDestinations.length})</span>
            </button>
            <button
              type="button"
              role="tab"
              aria-selected={leftTab === 'trip'}
              onClick={() => setLeftTab('trip')}
              className={`flex min-h-[44px] items-center justify-center gap-1.5 px-3 text-xs font-bold transition-colors ${
                leftTab === 'trip'
                  ? 'bg-[#0A2540] text-white'
                  : 'bg-slate-50 text-slate-600 hover:text-[#0A2540]'
              }`}
            >
              <Route className="h-3.5 w-3.5 text-[#F5B700]" aria-hidden="true" />
              <span>Rute ({tripDestinations.length})</span>
            </button>
          </div>

          <div className="flex-1 overflow-y-auto p-3.5">
            {leftTab === 'list' ? (
              filteredDestinations.length === 0 ? (
                <div className="py-10 text-center text-xs text-slate-500">
                  Tidak ada destinasi wisata pada filter yang dipilih.
                </div>
              ) : (
                <ul className="space-y-2" aria-label="Daftar destinasi wisata">
                  {filteredDestinations.map((dest) => {
                    const isSelected = activeDestination?.id === dest.id;
                    const tripIndex = tripDestinationIds.indexOf(dest.id);
                    return (
                      <li key={dest.id}>
                        <button
                          type="button"
                          onClick={() => focusOnDestination(dest, 13)}
                          className={`w-full rounded-lg border p-3 text-left transition-colors ${
                            isSelected
                              ? 'border-[#0A2540] bg-[#F4F8FB]'
                              : 'border-slate-200 bg-white hover:border-slate-300 hover:bg-slate-50'
                          }`}
                        >
                          <div className="flex items-start justify-between gap-2">
                            <p className="text-xs font-bold text-[#0A2540]">{dest.name}</p>
                            {tripIndex >= 0 && (
                              <span className="flex h-5 w-5 shrink-0 items-center justify-center rounded-full bg-[#0A2540] text-[10px] font-bold text-[#F5B700] tabular-nums">
                                {tripIndex + 1}
                              </span>
                            )}
                          </div>
                          <p className="mt-1 text-[11px] text-slate-500">
                            {dest.categoryLabel} · {dest.region}
                          </p>
                        </button>
                      </li>
                    );
                  })}
                </ul>
              )
            ) : (
              <TripPlanner
                tripDestinations={tripDestinations}
                routeResult={routeResult}
                onRemove={(id) =>
                  setTripDestinationIds((prev) => prev.filter((item) => item !== id))
                }
                onMove={handleMoveTripDestination}
                onClear={() => setTripDestinationIds([])}
                onLoadPreset={() => setTripDestinationIds(DEFAULT_TRIP_IDS)}
                onFocusDestination={(dest) => focusOnDestination(dest, 13)}
              />
            )}
          </div>
        </div>

        {/* Center: Large Interactive Leaflet Map */}
        <div className="min-w-0">
          <TourismMapCanvas
            destinations={filteredDestinations}
            activeDestination={activeDestination}
            tripDestinationIds={tripDestinationIds}
            routeResult={routeResult}
            focusCommand={focusCommand}
            onSelectDestination={(dest) => {
              setActiveDestination(dest);
              setMobileSheetTab('detail');
            }}
            onToggleTripDestination={handleToggleTripDestination}
            onResetView={handleResetView}
          />
        </div>

        {/* Desktop Right Sidebar: Selected Destination Detail */}
        <div className="hidden lg:block lg:h-[620px]">
          <DestinationPanel
            destination={activeDestination}
            tripOrder={activeTripOrder}
            onToggleTrip={handleToggleTripDestination}
          />
        </div>
      </div>

      {/* Mobile Bottom Sheet / Tabbed Drawer (< lg) */}
      <div className="lg:hidden rounded-xl border border-slate-200 bg-white shadow-sm overflow-hidden">
        <button
          type="button"
          onClick={() => setMobileSheetOpen((prev) => !prev)}
          aria-expanded={mobileSheetOpen}
          className="flex min-h-[48px] w-full items-center justify-between bg-[#0A2540] px-4 py-3 text-left text-white"
        >
          <div className="flex items-center gap-2">
            <MapPin className="h-4 w-4 text-[#F5B700]" aria-hidden="true" />
            <span className="text-xs font-bold">
              {activeDestination ? activeDestination.name : 'Jelajah & Rute Wisata'} ·{' '}
              {tripDestinations.length} Tujuan Terpilih
            </span>
          </div>
          {mobileSheetOpen ? (
            <ChevronDown className="h-4 w-4 text-[#F5B700]" aria-hidden="true" />
          ) : (
            <ChevronUp className="h-4 w-4 text-[#F5B700]" aria-hidden="true" />
          )}
        </button>

        {/* Mobile Quick Tabs */}
        <div className="grid grid-cols-3 border-b border-slate-200 bg-slate-50">
          <button
            type="button"
            onClick={() => {
              setMobileSheetTab('list');
              setMobileSheetOpen(true);
            }}
            className={`flex min-h-[42px] items-center justify-center gap-1.5 text-xs font-semibold ${
              mobileSheetTab === 'list' && mobileSheetOpen
                ? 'bg-white text-[#0A2540] border-b-2 border-[#0A2540]'
                : 'text-slate-600'
            }`}
          >
            <List className="h-3.5 w-3.5" aria-hidden="true" />
            <span>Destinasi</span>
          </button>
          <button
            type="button"
            onClick={() => {
              setMobileSheetTab('detail');
              setMobileSheetOpen(true);
            }}
            className={`flex min-h-[42px] items-center justify-center gap-1.5 text-xs font-semibold ${
              mobileSheetTab === 'detail' && mobileSheetOpen
                ? 'bg-white text-[#0A2540] border-b-2 border-[#0A2540]'
                : 'text-slate-600'
            }`}
          >
            <Info className="h-3.5 w-3.5" aria-hidden="true" />
            <span>Detail</span>
          </button>
          <button
            type="button"
            onClick={() => {
              setMobileSheetTab('trip');
              setMobileSheetOpen(true);
            }}
            className={`flex min-h-[42px] items-center justify-center gap-1.5 text-xs font-semibold ${
              mobileSheetTab === 'trip' && mobileSheetOpen
                ? 'bg-white text-[#0A2540] border-b-2 border-[#0A2540]'
                : 'text-slate-600'
            }`}
          >
            <Route className="h-3.5 w-3.5" aria-hidden="true" />
            <span>Rute ({tripDestinations.length})</span>
          </button>
        </div>

        {mobileSheetOpen && (
          <div className="max-h-[460px] overflow-y-auto p-4 pb-16">
            {mobileSheetTab === 'list' && (
              <ul className="space-y-2">
                {filteredDestinations.map((dest) => {
                  const tripIndex = tripDestinationIds.indexOf(dest.id);
                  return (
                    <li key={dest.id}>
                      <button
                        type="button"
                        onClick={() => {
                          focusOnDestination(dest, 13);
                          setMobileSheetTab('detail');
                        }}
                        className="flex w-full items-center justify-between rounded-lg border border-slate-200 p-3 text-left hover:bg-slate-50"
                      >
                        <div>
                          <p className="text-xs font-bold text-[#0A2540]">{dest.name}</p>
                          <p className="text-[11px] text-slate-500">
                            {dest.categoryLabel} · {dest.region}
                          </p>
                        </div>
                        {tripIndex >= 0 && (
                          <span className="flex h-6 w-6 items-center justify-center rounded-full bg-[#0A2540] text-[11px] font-bold text-[#F5B700]">
                            {tripIndex + 1}
                          </span>
                        )}
                      </button>
                    </li>
                  );
                })}
              </ul>
            )}

            {mobileSheetTab === 'detail' && (
              <DestinationPanel
                destination={activeDestination}
                tripOrder={activeTripOrder}
                onToggleTrip={handleToggleTripDestination}
              />
            )}

            {mobileSheetTab === 'trip' && (
              <TripPlanner
                tripDestinations={tripDestinations}
                routeResult={routeResult}
                onRemove={(id) =>
                  setTripDestinationIds((prev) => prev.filter((item) => item !== id))
                }
                onMove={handleMoveTripDestination}
                onClear={() => setTripDestinationIds([])}
                onLoadPreset={() => setTripDestinationIds(DEFAULT_TRIP_IDS)}
                onFocusDestination={(dest) => focusOnDestination(dest, 13)}
              />
            )}
          </div>
        )}
      </div>
    </div>
  );
}
