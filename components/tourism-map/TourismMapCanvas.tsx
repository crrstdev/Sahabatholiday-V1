'use client';

import { useEffect, useRef, useState } from 'react';
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';
import {
  MapContainer,
  TileLayer,
  GeoJSON,
  Polyline,
  Marker,
  Popup,
  useMap,
  useMapEvents,
} from 'react-leaflet';
import { AlertTriangle, Loader2 } from 'lucide-react';
import type { TourismDestination } from '../../data/destinations';
import { KECAMATAN_LABELS, MALANG_RAYA_BOUNDARIES } from '../../data/malangGeoJson';
import {
  clusterDestinations,
  MALANG_RAYA_CENTER,
  MALANG_RAYA_DEFAULT_ZOOM,
} from '../../utils/mapHelpers';
import type { RouteResult } from '../../utils/routeHelpers';
import MapMarkers from './MapMarkers';
import MapControls from './MapControls';

export interface MapFocusCommand {
  lat: number;
  lng: number;
  zoom: number;
  nonce: number;
}

interface TourismMapCanvasProps {
  destinations: TourismDestination[];
  activeDestination: TourismDestination | null;
  tripDestinationIds: string[];
  routeResult: RouteResult;
  focusCommand: MapFocusCommand | null;
  onSelectDestination: (dest: TourismDestination) => void;
  onToggleTripDestination: (dest: TourismDestination) => void;
  onResetView: () => void;
}

function MapInstanceBridge({
  focusCommand,
  onZoomChange,
  onMapReady,
}: {
  focusCommand: MapFocusCommand | null;
  onZoomChange: (z: number) => void;
  onMapReady: (map: L.Map) => void;
}) {
  const map = useMap();

  useEffect(() => {
    onMapReady(map);
  }, [map, onMapReady]);

  useMapEvents({
    zoomend: () => {
      onZoomChange(map.getZoom());
    },
  });

  useEffect(() => {
    if (!focusCommand) return;
    map.flyTo([focusCommand.lat, focusCommand.lng], focusCommand.zoom, {
      duration: 0.65,
    });
  }, [focusCommand, map]);

  return null;
}

export default function TourismMapCanvas({
  destinations,
  activeDestination,
  tripDestinationIds,
  routeResult,
  focusCommand,
  onSelectDestination,
  onToggleTripDestination,
  onResetView,
}: TourismMapCanvasProps) {
  const containerRef = useRef<HTMLDivElement | null>(null);
  const mapRef = useRef<L.Map | null>(null);

  const [zoom, setZoom] = useState(MALANG_RAYA_DEFAULT_ZOOM);
  const [showBoundaries, setShowBoundaries] = useState(true);
  const [tileErrorCount, setTileErrorCount] = useState(0);
  const [tilesLoading, setTilesLoading] = useState(true);
  const [isFullscreen, setIsFullscreen] = useState(false);
  const [userLocation, setUserLocation] = useState<[number, number] | null>(null);
  const [locatingUser, setLocatingUser] = useState(false);
  const [geoNotice, setGeoNotice] = useState<string | null>(null);

  useEffect(() => {
    const handleFsChange = () => {
      setIsFullscreen(Boolean(document.fullscreenElement));
      setTimeout(() => {
        mapRef.current?.invalidateSize();
      }, 150);
    };
    document.addEventListener('fullscreenchange', handleFsChange);
    return () => document.removeEventListener('fullscreenchange', handleFsChange);
  }, []);

  const handleZoomIn = () => {
    mapRef.current?.zoomIn();
  };

  const handleZoomOut = () => {
    mapRef.current?.zoomOut();
  };

  const handleLocateUser = () => {
    if (!navigator.geolocation) {
      setGeoNotice('Peramban tidak mendukung geolokasi.');
      return;
    }
    setLocatingUser(true);
    setGeoNotice(null);

    navigator.geolocation.getCurrentPosition(
      (pos) => {
        const coords: [number, number] = [pos.coords.latitude, pos.coords.longitude];
        setUserLocation(coords);
        setLocatingUser(false);
        mapRef.current?.flyTo(coords, 13, { duration: 0.7 });
      },
      () => {
        setLocatingUser(false);
        setGeoNotice('Izin lokasi tidak tersedia. Menampilkan wilayah Malang Raya.');
      },
      { timeout: 6000 }
    );
  };

  const handleToggleFullscreen = async () => {
    const el = containerRef.current;
    if (!el) return;

    try {
      if (!document.fullscreenElement) {
        await el.requestFullscreen();
      } else {
        await document.exitFullscreen();
      }
    } catch {
      // Fallback CSS fullscreen for sandboxed iframes where requestFullscreen is blocked
      setIsFullscreen((prev) => !prev);
      setTimeout(() => {
        mapRef.current?.invalidateSize();
      }, 150);
    }
  };

  const handleZoomToCluster = (lat: number, lng: number) => {
    mapRef.current?.flyTo([lat, lng], Math.max(zoom + 2, 12), { duration: 0.5 });
  };

  const clusters = clusterDestinations(destinations, zoom, tripDestinationIds);

  const userLocationIcon = L.divIcon({
    className: '',
    iconSize: [18, 18],
    iconAnchor: [9, 9],
    html: '<div style="width:18px;height:18px;border-radius:9999px;background:#2563eb;border:3px solid #ffffff;box-shadow:0 0 0 4px rgba(37,99,235,0.3);"></div>',
  });

  return (
    <div
      ref={containerRef}
      data-testid="tourism-map-container"
      className={
        isFullscreen && !document.fullscreenElement
          ? 'fixed inset-0 z-[1000] bg-slate-100'
          : 'relative isolate h-full w-full min-h-[430px] lg:min-h-[620px] overflow-hidden rounded-xl border border-slate-200 bg-slate-100'
      }
    >
      {/* Loading indicator */}
      {tilesLoading && (
        <div
          aria-live="polite"
          className="pointer-events-none absolute top-3 left-3 z-[400] inline-flex items-center gap-2 rounded-lg bg-white/95 px-3 py-1.5 text-xs font-medium text-[#0A2540] shadow-sm border border-slate-200"
        >
          <Loader2 className="h-3.5 w-3.5 animate-spin text-[#0A2540]" aria-hidden="true" />
          <span>Memuat peta Malang Raya...</span>
        </div>
      )}

      {/* Tile fallback banner */}
      {tileErrorCount >= 4 && (
        <div
          role="status"
          className="absolute top-3 left-3 right-16 z-[400] flex items-center gap-2 rounded-lg border border-amber-300 bg-amber-50 px-3 py-2 text-xs text-amber-950 shadow-sm"
        >
          <AlertTriangle className="h-4 w-4 shrink-0 text-amber-700" aria-hidden="true" />
          <span>
            Sebagian tile OpenStreetMap gagal dimuat. Koordinat destinasi dan fitur rute tetap
            aktif.
          </span>
        </div>
      )}

      {/* Geolocation notice */}
      {geoNotice && (
        <div
          role="status"
          className="absolute bottom-10 left-3 z-[400] rounded-lg border border-slate-200 bg-white/95 px-3 py-2 text-xs font-medium text-slate-700 shadow-sm"
        >
          {geoNotice}
        </div>
      )}

      <MapContainer
        center={MALANG_RAYA_CENTER}
        zoom={MALANG_RAYA_DEFAULT_ZOOM}
        minZoom={9}
        maxZoom={17}
        zoomControl={false}
        scrollWheelZoom={true}
        className="h-full w-full min-h-[430px] lg:min-h-[620px] z-0"
      >
        <MapInstanceBridge
          focusCommand={focusCommand}
          onZoomChange={setZoom}
          onMapReady={(m) => {
            mapRef.current = m;
          }}
        />

        <TileLayer
          attribution='&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
          url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
          eventHandlers={{
            load: () => setTilesLoading(false),
            tileerror: () => {
              setTilesLoading(false);
              setTileErrorCount((c) => c + 1);
            },
          }}
        />

        {/* Administrative Boundaries GeoJSON + District Names */}
        {showBoundaries && (
          <>
            <GeoJSON
              data={MALANG_RAYA_BOUNDARIES}
              style={(feature) => ({
                color: feature?.properties?.color ?? '#0A2540',
                weight: 2,
                opacity: 0.55,
                dashArray: '5 4',
                fillColor: feature?.properties?.fillColor ?? '#0A2540',
                fillOpacity: 0.05,
              })}
            />
            {zoom >= 10 &&
              KECAMATAN_LABELS.filter(
                (district) =>
                  zoom >= 11 ||
                  ['klojen', 'batu', 'singosari', 'tumpang', 'kepanjen', 'bantur'].includes(
                    district.id
                  )
              ).map((district) => (
                <Marker
                  key={district.id}
                  position={[district.lat, district.lng]}
                  interactive={false}
                  icon={L.divIcon({
                    className: '',
                    html: `<span class="tm-district-label">${district.name}</span>`,
                  })}
                />
              ))}
          </>
        )}

        {/* Real Road Polyline from OSRM Directions API (Never a straight-line approximation) */}
        {routeResult.status === 'success' && routeResult.coordinates.length >= 2 && (
          <Polyline
            positions={routeResult.coordinates}
            pathOptions={{
              color: '#0A2540',
              weight: 5,
              opacity: 0.9,
            }}
          />
        )}

        {/* User Geolocation Marker */}
        {userLocation && (
          <Marker position={userLocation} icon={userLocationIcon}>
            <Popup>
              <div className="p-2.5 text-xs font-semibold text-[#0A2540]">
                Lokasi Anda Saat Ini
              </div>
            </Popup>
          </Marker>
        )}

        {/* Animated Destination & Cluster Markers */}
        <MapMarkers
          clusters={clusters}
          activeDestinationId={activeDestination?.id ?? null}
          tripDestinationIds={tripDestinationIds}
          onSelectDestination={onSelectDestination}
          onToggleTripDestination={onToggleTripDestination}
          onZoomToCluster={handleZoomToCluster}
        />
      </MapContainer>

      <MapControls
        onZoomIn={handleZoomIn}
        onZoomOut={handleZoomOut}
        onLocateUser={handleLocateUser}
        onResetView={() => {
          setGeoNotice(null);
          onResetView();
        }}
        onToggleFullscreen={handleToggleFullscreen}
        isFullscreen={isFullscreen}
        showBoundaries={showBoundaries}
        onToggleBoundaries={() => setShowBoundaries((prev) => !prev)}
        locatingUser={locatingUser}
      />
    </div>
  );
}
