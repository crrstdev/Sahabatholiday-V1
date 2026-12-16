'use client';

import { MapPin, ExternalLink, MessageCircle, Plus, Check } from 'lucide-react';
import type { TourismDestination } from '../../data/destinations';
import { buildGoogleMapsLink } from '../../utils/mapHelpers';
import { buildWhatsAppUrl, generateTourismTripMessage } from '../../utils/whatsapp';

interface MapPopupProps {
  destination: TourismDestination;
  tripOrder: number | null;
  onToggleTrip: () => void;
}

export default function MapPopup({ destination, tripOrder, onToggleTrip }: MapPopupProps) {
  const googleMapsUrl = buildGoogleMapsLink(destination.lat, destination.lng, destination.name);
  const bookingUrl = buildWhatsAppUrl(
    generateTourismTripMessage({
      vehicle: destination.recommendedVehicle,
      destinations: [destination.name],
    })
  );

  return (
    <div className="bg-white text-slate-900 font-sans">
      <div className="relative h-28 w-full overflow-hidden bg-slate-100">
        {/* Native img inside Leaflet popup portal for reliable instant rendering */}
        {/* eslint-disable-next-line @next/next/no-img-element */}
        <img
          src={destination.image}
          alt={destination.imageAlt}
          className="h-full w-full object-cover"
          referrerPolicy="no-referrer"
        />
      </div>

      <div className="p-3.5 space-y-2">
        <p className="text-[11px] font-medium text-slate-500">
          {destination.categoryLabel} · {destination.region}
        </p>

        <h3 className="font-display text-sm font-bold leading-snug text-[#0A2540]">
          {destination.name}
        </h3>

        <p className="flex items-center gap-1 text-[11px] text-slate-600">
          <MapPin className="h-3 w-3 shrink-0 text-[#0A2540]" aria-hidden="true" />
          <span>{destination.district}</span>
        </p>

        <p className="text-xs leading-relaxed text-slate-600 line-clamp-2">
          {destination.shortDescription}
        </p>

        <div className="space-y-1.5 pt-1">
          <button
            type="button"
            onClick={onToggleTrip}
            className={`flex min-h-[34px] w-full items-center justify-center gap-1.5 rounded-lg px-2.5 py-1.5 text-[11px] font-semibold transition-colors ${
              tripOrder !== null
                ? 'bg-[#0A2540] text-white hover:bg-[#13385E]'
                : 'border border-slate-300 bg-slate-50 text-[#0A2540] hover:bg-slate-100'
            }`}
          >
            {tripOrder !== null ? (
              <>
                <Check className="h-3.5 w-3.5 text-[#F5B700]" aria-hidden="true" />
                <span>Dalam Rute (#{tripOrder})</span>
              </>
            ) : (
              <>
                <Plus className="h-3.5 w-3.5" aria-hidden="true" />
                <span>Tambah ke Rute</span>
              </>
            )}
          </button>

          <div className="grid grid-cols-2 gap-1.5">
            <a
              href={googleMapsUrl}
              target="_blank"
              rel="noopener noreferrer"
              className="inline-flex min-h-[34px] items-center justify-center gap-1 rounded-lg border border-slate-300 px-2 py-1.5 text-[11px] font-semibold text-[#0A2540] hover:bg-slate-50 whitespace-nowrap"
            >
              <ExternalLink className="h-3 w-3" aria-hidden="true" />
              <span>Google Maps</span>
            </a>
            <a
              href={bookingUrl}
              target="_blank"
              rel="noopener noreferrer"
              className="inline-flex min-h-[34px] items-center justify-center gap-1 rounded-lg bg-[#F5B700] px-2 py-1.5 text-[11px] font-bold text-[#0A2540] hover:bg-[#e0a800] whitespace-nowrap"
            >
              <MessageCircle className="h-3 w-3" aria-hidden="true" />
              <span>Booking</span>
            </a>
          </div>
        </div>
      </div>
    </div>
  );
}
