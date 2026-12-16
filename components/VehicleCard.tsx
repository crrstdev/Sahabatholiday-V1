import Image from 'next/image';
import Link from 'next/link';
import { Users, Fuel, Settings2, MessageCircle, ArrowRight, Check } from 'lucide-react';
import type { Vehicle } from '../data/vehicles';
import { SITE_CONFIG } from '../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../utils/whatsapp';

interface VehicleCardProps {
  vehicle: Vehicle;
  variant?: 'light' | 'dark-band';
}

export default function VehicleCard({ vehicle, variant = 'light' }: VehicleCardProps) {
  const bookingUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({
      vehicleName: vehicle.name,
    })
  );

  const isDarkBand = variant === 'dark-band';

  return (
    <article
      className={`group flex flex-col overflow-hidden rounded-xl transition-transform duration-200 hover:-translate-y-1 ${
        isDarkBand
          ? 'bg-white text-slate-900 shadow-sm'
          : 'bg-white text-slate-900 border border-slate-200'
      }`}
    >
      {/* Photo 4:3 */}
      <Link
        href={`/armada/${vehicle.slug}`}
        className="relative aspect-[4/3] w-full overflow-hidden bg-slate-100 block"
      >
        <Image
          src={vehicle.mainImage}
          alt={vehicle.mainImageAlt}
          fill
          sizes="(max-width: 640px) 100vw, (max-width: 1024px) 50vw, 25vw"
          className="object-cover transition-transform duration-300 group-hover:scale-[1.03]"
          referrerPolicy="no-referrer"
        />
      </Link>

      {/* Content */}
      <div className="flex flex-1 flex-col p-5">
        {/* Zero-pill unboxed metadata with typographic separator */}
        <div className="flex items-center gap-1.5 text-[11px] font-medium text-slate-500 whitespace-nowrap overflow-hidden">
          <span className="truncate">{vehicle.category}</span>
          <span aria-hidden="true">·</span>
          <span className="tabular-nums shrink-0">{vehicle.capacity}</span>
        </div>

        <h3 className="mt-1.5 font-display text-lg font-bold tracking-tight text-[#0A2540]">
          <Link href={`/armada/${vehicle.slug}`} className="hover:underline">
            {vehicle.name}
          </Link>
        </h3>

        <p className="mt-2 text-sm leading-relaxed text-slate-600 line-clamp-3">
          {vehicle.shortDescription}
        </p>

        {/* Key Specs & Top Facilities */}
        <div className="mt-4 flex-1 space-y-2 border-t border-slate-100 pt-3 text-xs text-slate-600">
          <div className="flex items-center gap-2">
            <Users className="h-3.5 w-3.5 shrink-0 text-[#0A2540]" aria-hidden="true" />
            <span className="tabular-nums">Kapasitas: {vehicle.capacity}</span>
          </div>
          <div className="flex items-center gap-2">
            <Settings2 className="h-3.5 w-3.5 shrink-0 text-[#0A2540]" aria-hidden="true" />
            <span>Transmisi: {vehicle.transmission}</span>
          </div>
          <div className="flex items-center gap-2">
            <Fuel className="h-3.5 w-3.5 shrink-0 text-[#0A2540]" aria-hidden="true" />
            <span>{vehicle.facilities[0]}</span>
          </div>
          <div className="flex items-center gap-2">
            <Check className="h-3.5 w-3.5 shrink-0 text-[#0A2540]" aria-hidden="true" />
            <span>{vehicle.facilities[1]}</span>
          </div>
        </div>

        {/* Strict No-Price Policy Notice */}
        <div className="mt-4 rounded-lg bg-slate-50 p-3 border border-slate-200/80">
          <p className="text-xs font-semibold text-[#0A2540]">
            {SITE_CONFIG.priceNoticeTitle}
          </p>
          <p className="mt-0.5 text-[11px] leading-snug text-slate-600">
            {SITE_CONFIG.priceNoticeDescription}
          </p>
        </div>

        {/* Actions */}
        <div className="mt-4 grid grid-cols-2 gap-2.5 pt-1">
          <Link
            href={`/armada/${vehicle.slug}`}
            className="inline-flex min-h-[40px] items-center justify-center gap-1.5 rounded-lg border border-slate-300 px-3 py-2 text-xs font-semibold text-[#0A2540] transition-colors hover:bg-slate-50 whitespace-nowrap"
          >
            <span>Detail</span>
            <ArrowRight className="h-3.5 w-3.5" aria-hidden="true" />
          </Link>
          <a
            href={bookingUrl}
            target="_blank"
            rel="noopener noreferrer"
            className="inline-flex min-h-[40px] items-center justify-center gap-1.5 rounded-lg bg-[#F5B700] px-3 py-2 text-xs font-semibold text-[#0A2540] transition-colors hover:bg-[#e0a800] whitespace-nowrap"
          >
            <MessageCircle className="h-3.5 w-3.5" aria-hidden="true" />
            <span>Booking</span>
          </a>
        </div>
      </div>
    </article>
  );
}
