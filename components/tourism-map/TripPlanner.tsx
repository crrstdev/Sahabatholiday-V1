'use client';

import { useState } from 'react';
import {
  Route,
  ArrowUp,
  ArrowDown,
  Trash2,
  MessageCircle,
  Sparkles,
  AlertCircle,
  Loader2,
} from 'lucide-react';
import type { TourismDestination } from '../../data/destinations';
import { VEHICLES } from '../../data/vehicles';
import { SITE_CONFIG } from '../../config/site';
import { formatDurationReadable, type RouteResult } from '../../utils/routeHelpers';
import { buildWhatsAppUrl, generateTourismTripMessage } from '../../utils/whatsapp';

interface TripPlannerProps {
  tripDestinations: TourismDestination[];
  routeResult: RouteResult;
  onRemove: (id: string) => void;
  onMove: (index: number, direction: -1 | 1) => void;
  onClear: () => void;
  onLoadPreset: () => void;
  onFocusDestination: (dest: TourismDestination) => void;
}

export default function TripPlanner({
  tripDestinations,
  routeResult,
  onRemove,
  onMove,
  onClear,
  onLoadPreset,
  onFocusDestination,
}: TripPlannerProps) {
  const [vehicle, setVehicle] = useState('Toyota Hiace');
  const [travelDate, setTravelDate] = useState('');
  const [passengers, setPassengers] = useState('');
  const [pickupLocation, setPickupLocation] = useState('');

  const whatsappUrl = buildWhatsAppUrl(
    generateTourismTripMessage({
      vehicle,
      travelDate,
      passengers,
      pickupLocation,
      destinations: tripDestinations.map((d) => d.name),
    })
  );

  return (
    <div className="flex flex-col space-y-4">
      <div className="flex items-center justify-between gap-2">
        <div className="flex items-center gap-2">
          <Route className="h-4 w-4 text-[#0A2540]" aria-hidden="true" />
          <h3 className="font-display text-sm font-bold text-[#0A2540]">
            Rencana Perjalanan ({tripDestinations.length})
          </h3>
        </div>
        <div className="flex items-center gap-2">
          {tripDestinations.length === 0 ? (
            <button
              type="button"
              onClick={onLoadPreset}
              className="inline-flex items-center gap-1 text-xs font-semibold text-[#0A2540] hover:underline"
            >
              <Sparkles className="h-3.5 w-3.5 text-[#F5B700]" aria-hidden="true" />
              <span>Contoh Rute</span>
            </button>
          ) : (
            <button
              type="button"
              onClick={onClear}
              className="text-xs font-medium text-slate-500 hover:text-red-600"
            >
              Reset Rute
            </button>
          )}
        </div>
      </div>

      {/* Selected Ordered Stops */}
      {tripDestinations.length === 0 ? (
        <div className="rounded-lg border border-dashed border-slate-300 bg-slate-50 p-4 text-center space-y-2.5">
          <p className="text-xs leading-relaxed text-slate-600">
            Pilih beberapa destinasi dari peta atau daftar wisata untuk menyusun rute perjalanan
            Malang Raya Anda.
          </p>
          <button
            type="button"
            onClick={onLoadPreset}
            className="inline-flex min-h-[36px] items-center justify-center rounded-lg bg-[#0A2540] px-3.5 py-1.5 text-xs font-semibold text-white hover:bg-[#13385E]"
          >
            Muat Rute Populer Batu & Malang
          </button>
        </div>
      ) : (
        <ol className="space-y-2" aria-label="Daftar urutan destinasi perjalanan">
          {tripDestinations.map((dest, index) => (
            <li
              key={dest.id}
              className="flex items-center justify-between gap-1.5 rounded-lg border border-slate-200 bg-white px-2.5 py-2"
            >
              <button
                type="button"
                onClick={() => onFocusDestination(dest)}
                className="flex min-w-0 flex-1 items-center gap-2 text-left"
              >
                <span className="flex h-5 w-5 shrink-0 items-center justify-center rounded-full bg-[#0A2540] text-[10px] font-bold text-[#F5B700] tabular-nums">
                  {index + 1}
                </span>
                <div className="min-w-0">
                  <p className="line-clamp-2 text-xs font-semibold leading-snug text-[#0A2540]">
                    {dest.name}
                  </p>
                  <p className="text-[11px] text-slate-500">{dest.region}</p>
                </div>
              </button>

              <div className="flex items-center gap-0.5 shrink-0">
                <button
                  type="button"
                  disabled={index === 0}
                  onClick={() => onMove(index, -1)}
                  aria-label={`Naikkan urutan ${dest.name}`}
                  className="flex h-6 w-6 items-center justify-center rounded text-slate-500 hover:bg-slate-100 disabled:opacity-30"
                >
                  <ArrowUp className="h-3.5 w-3.5" aria-hidden="true" />
                </button>
                <button
                  type="button"
                  disabled={index === tripDestinations.length - 1}
                  onClick={() => onMove(index, 1)}
                  aria-label={`Turunkan urutan ${dest.name}`}
                  className="flex h-6 w-6 items-center justify-center rounded text-slate-500 hover:bg-slate-100 disabled:opacity-30"
                >
                  <ArrowDown className="h-3.5 w-3.5" aria-hidden="true" />
                </button>
                <button
                  type="button"
                  onClick={() => onRemove(dest.id)}
                  aria-label={`Hapus ${dest.name} dari rute`}
                  className="flex h-6 w-6 items-center justify-center rounded text-slate-400 hover:bg-red-50 hover:text-red-600"
                >
                  <Trash2 className="h-3.5 w-3.5" aria-hidden="true" />
                </button>
              </div>
            </li>
          ))}
        </ol>
      )}

      {/* Real OSRM Routing Summary (Only shown when real routing API provides distance/duration) */}
      {tripDestinations.length >= 2 && (
        <div className="rounded-lg border border-slate-200 bg-[#F4F8FB] p-3 text-xs">
          {routeResult.status === 'loading' && (
            <div className="flex items-center gap-2 text-slate-600">
              <Loader2 className="h-3.5 w-3.5 animate-spin text-[#0A2540]" aria-hidden="true" />
              <span>Menghitung rute jalan via OSRM...</span>
            </div>
          )}

          {routeResult.status === 'success' &&
            routeResult.distanceKm !== null &&
            routeResult.durationMinutes !== null && (
              <div className="flex items-center justify-between gap-2">
                <div>
                  <p className="text-[11px] font-medium text-slate-500">Estimasi Rute Jalan (OSRM)</p>
                  <p className="font-bold text-[#0A2540] tabular-nums">
                    {routeResult.distanceKm} km · {formatDurationReadable(routeResult.durationMinutes)}
                  </p>
                </div>
              </div>
            )}

          {routeResult.status === 'unavailable' && (
            <div className="flex items-start gap-2 text-amber-800">
              <AlertCircle className="mt-0.5 h-3.5 w-3.5 shrink-0" aria-hidden="true" />
              <p className="text-[11px] leading-snug">{routeResult.errorMessage}</p>
            </div>
          )}
        </div>
      )}

      {/* Compact Trip Options for WhatsApp Message */}
      <div className="space-y-2.5 border-t border-slate-200 pt-3">
        <div>
          <label htmlFor="trip-vehicle" className="block text-[11px] font-semibold text-slate-700">
            Pilihan Kendaraan
          </label>
          <select
            id="trip-vehicle"
            value={vehicle}
            onChange={(e) => setVehicle(e.target.value)}
            className="mt-1 block w-full rounded-lg border border-slate-300 bg-white px-2.5 py-2 text-xs text-slate-900 focus:border-[#0A2540] focus:outline-none"
          >
            {VEHICLES.map((v) => (
              <option key={v.id} value={v.name}>
                {v.name} ({v.capacity})
              </option>
            ))}
          </select>
        </div>

        <div className="grid grid-cols-2 gap-2">
          <div>
            <label htmlFor="trip-date" className="block text-[11px] font-semibold text-slate-700">
              Tanggal
            </label>
            <input
              id="trip-date"
              type="date"
              value={travelDate}
              onChange={(e) => setTravelDate(e.target.value)}
              className="mt-1 block w-full rounded-lg border border-slate-300 bg-white px-2 py-1.5 text-xs text-slate-900 tabular-nums focus:border-[#0A2540] focus:outline-none"
            />
          </div>
          <div>
            <label htmlFor="trip-passengers" className="block text-[11px] font-semibold text-slate-700">
              Penumpang
            </label>
            <input
              id="trip-passengers"
              type="number"
              min={1}
              max={30}
              placeholder="Mis. 8"
              value={passengers}
              onChange={(e) => setPassengers(e.target.value)}
              className="mt-1 block w-full rounded-lg border border-slate-300 bg-white px-2.5 py-1.5 text-xs text-slate-900 tabular-nums focus:border-[#0A2540] focus:outline-none"
            />
          </div>
        </div>

        <div>
          <label htmlFor="trip-pickup" className="block text-[11px] font-semibold text-slate-700">
            Lokasi Penjemputan
          </label>
          <input
            id="trip-pickup"
            type="text"
            placeholder="Stasiun Malang / Hotel / Bandara"
            value={pickupLocation}
            onChange={(e) => setPickupLocation(e.target.value)}
            className="mt-1 block w-full rounded-lg border border-slate-300 bg-white px-2.5 py-1.5 text-xs text-slate-900 focus:border-[#0A2540] focus:outline-none"
          />
        </div>

        <p className="text-[11px] text-slate-500">
          {SITE_CONFIG.companyName} · {SITE_CONFIG.priceNoticeTitle}
        </p>

        <a
          href={whatsappUrl}
          target="_blank"
          rel="noopener noreferrer"
          className="flex min-h-[44px] w-full items-center justify-center gap-2 rounded-lg bg-[#F5B700] px-4 py-2.5 text-xs font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800]"
        >
          <MessageCircle className="h-4 w-4 shrink-0" aria-hidden="true" />
          <span>Pesan Kendaraan untuk Perjalanan Ini</span>
        </a>
      </div>
    </div>
  );
}
