'use client';

import { useState } from 'react';
import Image from 'next/image';
import Link from 'next/link';
import {
  Users,
  Settings2,
  Fuel,
  Briefcase,
  Check,
  MessageCircle,
  Phone,
  ArrowLeft,
  MapPin,
  ShieldCheck,
} from 'lucide-react';
import type { Vehicle } from '../data/vehicles';
import { SITE_CONFIG } from '../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../utils/whatsapp';
import BookingForm from './BookingForm';

interface VehicleDetailClientProps {
  vehicle: Vehicle;
}

export default function VehicleDetailClient({ vehicle }: VehicleDetailClientProps) {
  const [activePhotoIndex, setActivePhotoIndex] = useState(0);
  const activePhoto = vehicle.gallery[activePhotoIndex] ?? vehicle.gallery[0];

  const bookingUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({
      vehicleName: vehicle.name,
    })
  );

  const contactUrl = buildWhatsAppUrl(
    `Halo admin ${SITE_CONFIG.companyName}, saya ingin bertanya lebih lanjut mengenai ketersediaan unit ${vehicle.name}. Terima kasih.`
  );

  return (
    <div className="bg-white py-10 sm:py-14">
      <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
        {/* Breadcrumb / Back link */}
        <div className="mb-6 flex flex-wrap items-center justify-between gap-3">
          <Link
            href="/armada"
            className="inline-flex items-center gap-2 text-sm font-medium text-slate-600 transition-colors hover:text-[#0A2540]"
          >
            <ArrowLeft className="h-4 w-4" aria-hidden="true" />
            <span>Kembali ke Daftar Armada</span>
          </Link>
          <p className="text-xs font-medium text-slate-500">
            Armada · {vehicle.category} · {vehicle.name}
          </p>
        </div>

        {/* Main 2-Column Layout: Gallery + Specs */}
        <div className="grid grid-cols-1 gap-10 lg:grid-cols-12">
          {/* Left Column: Photo Gallery */}
          <div className="space-y-4 lg:col-span-7">
            <div className="relative aspect-[16/10] w-full overflow-hidden rounded-xl border border-slate-200 bg-slate-100">
              <Image
                src={activePhoto.src}
                alt={activePhoto.alt}
                fill
                priority
                sizes="(max-width: 1024px) 100vw, 58vw"
                className="object-cover"
                referrerPolicy="no-referrer"
              />
            </div>

            <p className="text-xs font-medium text-slate-600">{activePhoto.caption}</p>

            {/* Gallery Thumbnails */}
            <div className="grid grid-cols-3 gap-3" role="group" aria-label="Galeri foto kendaraan">
              {vehicle.gallery.map((item, idx) => {
                const isSelected = idx === activePhotoIndex;
                return (
                  <button
                    key={item.id}
                    type="button"
                    onClick={() => setActivePhotoIndex(idx)}
                    aria-label={`Lihat foto ${idx + 1}: ${item.caption}`}
                    aria-pressed={isSelected}
                    className={`relative aspect-[4/3] overflow-hidden rounded-lg border-2 transition-all focus-visible:outline-2 focus-visible:outline-[#F5B700] ${
                      isSelected
                        ? 'border-[#0A2540] ring-2 ring-[#F5B700]/60'
                        : 'border-slate-200 opacity-80 hover:opacity-100'
                    }`}
                  >
                    <Image
                      src={item.src}
                      alt={item.alt}
                      fill
                      sizes="200px"
                      className="object-cover"
                      referrerPolicy="no-referrer"
                    />
                  </button>
                );
              })}
            </div>

            {/* Description & Ideal Routes */}
            <div className="mt-8 space-y-6 border-t border-slate-200 pt-6">
              <div>
                <h2 className="font-display text-xl font-bold text-[#0A2540]">
                  Deskripsi Kendaraan
                </h2>
                <p className="mt-2.5 text-sm leading-relaxed text-slate-600 sm:text-base">
                  {vehicle.fullDescription}
                </p>
              </div>

              <div>
                <h2 className="font-display text-xl font-bold text-[#0A2540]">
                  Rute Populer & Penggunaan Ideal
                </h2>
                <div className="mt-3 grid grid-cols-1 gap-2.5 sm:grid-cols-2">
                  {vehicle.idealRoutes.map((route) => (
                    <div
                      key={route}
                      className="flex items-center gap-2.5 rounded-lg border border-slate-200 bg-slate-50 px-3.5 py-2.5 text-xs font-semibold text-[#0A2540]"
                    >
                      <MapPin className="h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
                      <span>{route}</span>
                    </div>
                  ))}
                </div>
              </div>
            </div>
          </div>

          {/* Right Column: Specifications, Facilities, Terms, No-Price CTA */}
          <div className="space-y-6 lg:col-span-5">
            <div className="rounded-xl border border-slate-200 bg-white p-6">
              <p className="text-xs font-semibold text-slate-500">
                {vehicle.category} · {SITE_CONFIG.city}
              </p>
              <h1 className="mt-1 font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl">
                {vehicle.name}
              </h1>
              <p className="mt-2 text-sm leading-relaxed text-slate-600">
                {vehicle.shortDescription}
              </p>

              {/* Key Specifications */}
              <div className="mt-6 grid grid-cols-2 gap-3 border-y border-slate-200 py-4 text-xs">
                <div className="flex items-start gap-2.5">
                  <Users className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                  <div>
                    <p className="text-slate-500">Kapasitas</p>
                    <p className="font-semibold text-[#0A2540] tabular-nums">{vehicle.capacity}</p>
                  </div>
                </div>
                <div className="flex items-start gap-2.5">
                  <Settings2 className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                  <div>
                    <p className="text-slate-500">Transmisi</p>
                    <p className="font-semibold text-[#0A2540]">{vehicle.transmission}</p>
                  </div>
                </div>
                <div className="flex items-start gap-2.5">
                  <Fuel className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                  <div>
                    <p className="text-slate-500">Bahan Bakar</p>
                    <p className="font-semibold text-[#0A2540]">{vehicle.fuel}</p>
                  </div>
                </div>
                <div className="flex items-start gap-2.5">
                  <Briefcase className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                  <div>
                    <p className="text-slate-500">Bagasi</p>
                    <p className="font-semibold text-[#0A2540]">{vehicle.luggage}</p>
                  </div>
                </div>
              </div>

              {/* Strict No-Price Box */}
              <div className="mt-5 rounded-xl bg-[#0A2540] p-4 text-white">
                <p className="text-sm font-bold text-[#F5B700]">
                  {SITE_CONFIG.priceNoticeTitle}
                </p>
                <p className="mt-1 text-xs leading-relaxed text-slate-200">
                  {SITE_CONFIG.priceNoticeDescription}
                </p>
              </div>

              {/* Primary & Secondary WhatsApp CTAs */}
              <div className="mt-5 flex flex-col gap-3 sm:flex-row">
                <a
                  href={bookingUrl}
                  target="_blank"
                  rel="noopener noreferrer"
                  className="inline-flex min-h-[48px] flex-1 items-center justify-center gap-2 rounded-lg bg-[#F5B700] px-4 py-3 text-sm font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800] whitespace-nowrap"
                >
                  <MessageCircle className="h-4 w-4" aria-hidden="true" />
                  <span>Booking WhatsApp</span>
                </a>
                <a
                  href={contactUrl}
                  target="_blank"
                  rel="noopener noreferrer"
                  className="inline-flex min-h-[48px] flex-1 items-center justify-center gap-2 rounded-lg border border-slate-300 bg-white px-4 py-3 text-sm font-semibold text-[#0A2540] transition-colors hover:bg-slate-50 whitespace-nowrap"
                >
                  <Phone className="h-4 w-4" aria-hidden="true" />
                  <span>Hubungi Kami</span>
                </a>
              </div>
            </div>

            {/* Facilities */}
            <div className="rounded-xl border border-slate-200 bg-[#F4F8FB] p-6">
              <h2 className="font-display text-base font-bold text-[#0A2540]">
                Fasilitas Kendaraan
              </h2>
              <ul className="mt-3.5 space-y-2.5">
                {vehicle.facilities.map((facility) => (
                  <li key={facility} className="flex items-start gap-2.5 text-sm text-slate-700">
                    <Check className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                    <span>{facility}</span>
                  </li>
                ))}
              </ul>
            </div>

            {/* Ketentuan Rental */}
            <div className="rounded-xl border border-slate-200 bg-white p-6">
              <div className="flex items-center gap-2">
                <ShieldCheck className="h-5 w-5 text-[#0A2540]" aria-hidden="true" />
                <h2 className="font-display text-base font-bold text-[#0A2540]">
                  Ketentuan Rental
                </h2>
              </div>
              <ul className="mt-3.5 space-y-2.5 text-xs leading-relaxed text-slate-600 sm:text-sm">
                {vehicle.terms.map((term) => (
                  <li key={term} className="flex items-start gap-2">
                    <span aria-hidden="true" className="mt-1.5 h-1.5 w-1.5 shrink-0 rounded-full bg-[#F5B700]" />
                    <span>{term}</span>
                  </li>
                ))}
              </ul>
            </div>
          </div>
        </div>

        {/* Pre-selected Booking Form for this Vehicle */}
        <div className="mt-14 border-t border-slate-200 pt-12">
          <div className="mx-auto max-w-4xl">
            <BookingForm defaultVehicle={vehicle.name} />
          </div>
        </div>
      </div>
    </div>
  );
}
