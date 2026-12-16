'use client';

import Image from 'next/image';
import { MapPin, ExternalLink, MessageCircle, Plus, Check, Car } from 'lucide-react';
import type { TourismDestination } from '../../data/destinations';
import { SITE_CONFIG } from '../../config/site';
import { buildGoogleMapsLink } from '../../utils/mapHelpers';
import { buildWhatsAppUrl, generateTourismTripMessage } from '../../utils/whatsapp';

interface DestinationPanelProps {
  destination: TourismDestination | null;
  tripOrder: number | null;
  onToggleTrip: (dest: TourismDestination) => void;
}

export default function DestinationPanel({
  destination,
  tripOrder,
  onToggleTrip,
}: DestinationPanelProps) {
  if (!destination) {
    return (
      <div className="flex h-full flex-col items-center justify-center rounded-xl border border-slate-200 bg-white p-6 text-center">
        <MapPin className="h-8 w-8 text-slate-300" aria-hidden="true" />
        <p className="mt-3 font-display text-sm font-bold text-[#0A2540]">
          Pilih Destinasi di Peta
        </p>
        <p className="mt-1 text-xs leading-relaxed text-slate-500">
          Klik marker wisata pada peta atau pilih destinasi dari daftar untuk melihat detail
          lokasi, rute, dan pemesanan kendaraan.
        </p>
      </div>
    );
  }

  const googleMapsUrl = buildGoogleMapsLink(destination.lat, destination.lng, destination.name);
  const bookingUrl = buildWhatsAppUrl(
    generateTourismTripMessage({
      vehicle: destination.recommendedVehicle,
      destinations: [destination.name],
    })
  );

  return (
    <aside
      aria-label="Detail Destinasi Wisata"
      className="flex h-full flex-col overflow-hidden rounded-xl border border-slate-200 bg-white"
    >
      <div className="relative aspect-[16/10] w-full shrink-0 overflow-hidden bg-slate-100">
        <Image
          src={destination.image}
          alt={destination.imageAlt}
          fill
          priority
          sizes="(max-width: 1024px) 100vw, 320px"
          className="object-cover"
          referrerPolicy="no-referrer"
        />
      </div>

      <div className="flex flex-1 flex-col overflow-y-auto p-5 space-y-3.5">
        <div>
          <p className="text-xs font-medium text-slate-500">
            {destination.categoryLabel} · {destination.region}
          </p>
          <h3 className="mt-1 font-display text-xl font-bold text-[#0A2540]">
            {destination.name}
          </h3>
          <p className="mt-1 flex items-center gap-1.5 text-xs font-medium text-slate-600">
            <MapPin className="h-3.5 w-3.5 shrink-0 text-[#0A2540]" aria-hidden="true" />
            <span>
              {destination.district}, {destination.region}
            </span>
          </p>
        </div>

        <p className="text-sm leading-relaxed text-slate-600">{destination.shortDescription}</p>

        <div className="rounded-lg border border-slate-200 bg-[#F4F8FB] p-3 space-y-1.5">
          <div className="flex items-center gap-2 text-xs font-semibold text-[#0A2540]">
            <Car className="h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
            <span>Rekomendasi Armada: {destination.recommendedVehicle}</span>
          </div>
          <p className="text-[11px] leading-snug text-slate-600">
            {SITE_CONFIG.priceNoticeTitle}. {SITE_CONFIG.priceNoticeDescription}
          </p>
        </div>

        <div className="mt-auto space-y-2.5 pt-2">
          <button
            type="button"
            onClick={() => onToggleTrip(destination)}
            className={`flex min-h-[42px] w-full items-center justify-center gap-2 rounded-lg px-4 py-2 text-xs font-semibold transition-colors ${
              tripOrder !== null
                ? 'bg-[#0A2540] text-white hover:bg-[#13385E]'
                : 'border border-slate-300 bg-slate-50 text-[#0A2540] hover:bg-slate-100'
            }`}
          >
            {tripOrder !== null ? (
              <>
                <Check className="h-4 w-4 text-[#F5B700]" aria-hidden="true" />
                <span>Terpilih di Rute Perjalanan (#{tripOrder})</span>
              </>
            ) : (
              <>
                <Plus className="h-4 w-4" aria-hidden="true" />
                <span>Tambahkan ke Rencana Perjalanan</span>
              </>
            )}
          </button>

          <a
            href={googleMapsUrl}
            target="_blank"
            rel="noopener noreferrer"
            className="flex min-h-[42px] w-full items-center justify-center gap-2 rounded-lg border border-slate-300 bg-white px-4 py-2 text-xs font-semibold text-[#0A2540] transition-colors hover:bg-slate-50"
          >
            <ExternalLink className="h-4 w-4" aria-hidden="true" />
            <span>Lihat Google Maps</span>
          </a>

          <a
            href={bookingUrl}
            target="_blank"
            rel="noopener noreferrer"
            className="flex min-h-[44px] w-full items-center justify-center gap-2 rounded-lg bg-[#F5B700] px-4 py-2.5 text-xs font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800]"
          >
            <MessageCircle className="h-4 w-4" aria-hidden="true" />
            <span>Booking Kendaraan</span>
          </a>
        </div>
      </div>
    </aside>
  );
}
