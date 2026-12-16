'use client';

import { useState } from 'react';
import Link from 'next/link';
import Image from 'next/image';
import { Clock, PhoneCall, MapPin, Navigation, Users, MessageCircle, ArrowRight, Check } from 'lucide-react';
import { VEHICLES } from '../data/vehicles';
import { SITE_CONFIG } from '../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../utils/whatsapp';


export default function RouteFleetExplorer() {
  const [selectedSlug, setSelectedSlug] = useState<string>(VEHICLES[0].slug);
  const activeVehicle = VEHICLES.find((v) => v.slug === selectedSlug) ?? VEHICLES[0];

  const inquiryUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({
      vehicleName: activeVehicle.name,
    })
  );

  return (
    <section aria-labelledby="route-explorer-heading" className="bg-white py-12 sm:py-16">
      <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
        {/* Top Info Strip inspired by reference layout */}
        <div className="grid grid-cols-1 gap-6 border-b border-slate-200 pb-8 md:grid-cols-2">
          <div className="flex items-start gap-3.5">
            <div className="flex h-10 w-10 shrink-0 items-center justify-center rounded-lg bg-[#0A2540]/5 text-[#0A2540]">
              <Clock className="h-5 w-5" aria-hidden="true" />
            </div>
            <div>
              <h2 className="text-sm font-bold text-[#0A2540]">Jam Operasional Layanan</h2>
              <p className="mt-1 text-sm font-medium text-slate-800">{SITE_CONFIG.operatingHours}</p>
              <p className="mt-0.5 text-xs leading-relaxed text-slate-600">
                {SITE_CONFIG.operatingHoursDetail}
              </p>
            </div>
          </div>

          <div className="flex items-start gap-3.5">
            <div className="flex h-10 w-10 shrink-0 items-center justify-center rounded-lg bg-[#F5B700]/20 text-[#0A2540]">
              <PhoneCall className="h-5 w-5" aria-hidden="true" />
            </div>
            <div>
              <h2 className="text-sm font-bold text-[#0A2540]">Informasi & Reservasi Cepat</h2>
              <p className="mt-1 text-sm font-semibold text-[#0A2540] tabular-nums">
                WhatsApp: {SITE_CONFIG.whatsappDisplay}
              </p>
              <p className="mt-0.5 text-xs leading-relaxed text-slate-600">
                {SITE_CONFIG.priceNoticeTitle} · {SITE_CONFIG.priceNoticeDescription}
              </p>
            </div>
          </div>
        </div>

        {/* Main 2-Column Interactive Route & Fleet Explorer */}
        <div className="mt-10 grid grid-cols-1 items-stretch gap-8 lg:grid-cols-12">
          {/* Left Column: Fleet Selector Tabs + Active Vehicle Details */}
          <div className="flex flex-col justify-between space-y-6 lg:col-span-6">
            <div>
              <p className="text-xs font-semibold tracking-wide text-[#0A2540]">
                Panduan Rute & Pemilihan Unit
              </p>
              <h2
                id="route-explorer-heading"
                className="mt-1.5 font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl text-balance"
              >
                Pilih Armada Sesuai Rute Perjalanan Anda
              </h2>
              <p className="mt-2 text-sm leading-relaxed text-slate-600">
                Pilih kategori kendaraan di bawah untuk melihat kapasitas penumpang, rute populer di
                Malang & Jawa Timur, serta informasi ketersediaan langsung melalui WhatsApp.
              </p>

              {/* 4 Interactive Vehicle Selector Tabs */}
              <div
                role="tablist"
                aria-label="Pilih kategori armada"
                className="mt-5 grid grid-cols-2 gap-2 sm:grid-cols-4"
              >
                {VEHICLES.map((vehicle) => {
                  const isSelected = vehicle.slug === activeVehicle.slug;
                  return (
                    <button
                      key={vehicle.slug}
                      type="button"
                      role="tab"
                      aria-selected={isSelected}
                      onClick={() => setSelectedSlug(vehicle.slug)}
                      className={`min-h-[44px] rounded-lg px-3 py-2 text-xs font-semibold transition-all duration-150 whitespace-nowrap focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#F5B700] ${
                        isSelected
                          ? 'bg-[#0A2540] text-white shadow-sm'
                          : 'bg-slate-100 text-slate-700 hover:bg-slate-200 hover:text-[#0A2540]'
                      }`}
                    >
                      {vehicle.name}
                    </button>
                  );
                })}
              </div>
            </div>

            {/* Active Vehicle Summary Card */}
            <div className="rounded-xl border border-slate-200 bg-slate-50/70 p-5">
              <div className="flex flex-col gap-4 sm:flex-row sm:items-center">
                <div className="relative aspect-[4/3] w-full shrink-0 overflow-hidden rounded-lg bg-slate-200 sm:w-40">
                  <Image
                    src={activeVehicle.mainImage}
                    alt={activeVehicle.mainImageAlt}
                    fill
                    sizes="(max-width: 640px) 100vw, 160px"
                    className="object-cover"
                    referrerPolicy="no-referrer"
                  />
                </div>
                <div className="flex-1 space-y-1.5">
                  <p className="text-xs font-medium text-slate-500">
                    {activeVehicle.category} · {activeVehicle.capacity}
                  </p>
                  <h3 className="font-display text-xl font-bold text-[#0A2540]">
                    {activeVehicle.name}
                  </h3>
                  <p className="text-xs leading-relaxed text-slate-600">
                    {activeVehicle.shortDescription}
                  </p>
                </div>
              </div>

              <div className="mt-4 grid grid-cols-1 gap-2 border-t border-slate-200 pt-4 sm:grid-cols-2">
                {activeVehicle.facilities.slice(0, 4).map((facility) => (
                  <div key={facility} className="flex items-center gap-2 text-xs text-slate-700">
                    <Check className="h-3.5 w-3.5 shrink-0 text-[#0A2540]" aria-hidden="true" />
                    <span>{facility}</span>
                  </div>
                ))}
              </div>

              <div className="mt-4 flex flex-col gap-3 border-t border-slate-200 pt-4 sm:flex-row sm:items-center sm:justify-between">
                <div className="min-w-0">
                  <p className="text-xs font-bold text-[#0A2540]">
                    {SITE_CONFIG.priceNoticeTitle}
                  </p>
                  <p className="text-[11px] text-slate-600">
                    Menyesuaikan rute & durasi pemakaian
                  </p>
                </div>
                <div className="flex items-center gap-2 shrink-0">
                  <Link
                    href={`/armada/${activeVehicle.slug}`}
                    className="inline-flex min-h-[40px] items-center justify-center gap-1.5 rounded-lg border border-slate-300 bg-white px-3.5 py-2 text-xs font-semibold text-[#0A2540] transition-colors hover:bg-slate-100 whitespace-nowrap"
                  >
                    <span>Detail</span>
                    <ArrowRight className="h-3.5 w-3.5" aria-hidden="true" />
                  </Link>
                  <a
                    href={inquiryUrl}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="inline-flex min-h-[40px] items-center justify-center gap-1.5 rounded-lg bg-[#F5B700] px-4 py-2 text-xs font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800] whitespace-nowrap"
                  >
                    <MessageCircle className="h-3.5 w-3.5" aria-hidden="true" />
                    <span>Booking WhatsApp</span>
                  </a>
                </div>
              </div>
            </div>
          </div>

          {/* Right Column: Route Highlights & Link to Interactive Map */}
          <div className="flex flex-col justify-between rounded-xl border border-slate-200 bg-[#F4F8FB] p-6 lg:col-span-6">
            <div className="flex items-center justify-between gap-4 border-b border-slate-200/80 pb-4">
              <div>
                <p className="text-xs font-semibold text-[#0A2540]">Cakupan Wilayah & Rute</p>
                <h3 className="font-display text-lg font-bold text-[#0A2540]">
                  Rute Populer · {activeVehicle.name}
                </h3>
              </div>
              <div className="flex items-center gap-1.5 text-xs font-semibold text-[#0A2540]">
                <Users className="h-4 w-4 text-[#F5B700]" aria-hidden="true" />
                <span className="tabular-nums">{activeVehicle.capacity}</span>
              </div>
            </div>

            <div className="my-5 space-y-3">
              <div className="rounded-xl border border-slate-200 bg-white p-4">
                <div className="flex items-start gap-3">
                  <div className="flex h-9 w-9 shrink-0 items-center justify-center rounded-lg bg-[#0A2540] text-[#F5B700]">
                    <Navigation className="h-4 w-4" aria-hidden="true" />
                  </div>
                  <div>
                    <p className="text-xs font-bold text-[#0A2540]">
                      Titik Keberangkatan Fleksibel di Malang Raya
                    </p>
                    <p className="mt-1 text-xs leading-relaxed text-slate-600">
                      Penjemputan langsung dari Bandara Abdulrachman Saleh, Bandara Juanda
                      Surabaya, Stasiun Malang, hotel, maupun alamat rumah Anda.
                    </p>
                  </div>
                </div>
              </div>

              <div className="grid grid-cols-1 gap-2.5 sm:grid-cols-2">
                {activeVehicle.idealRoutes.map((route, idx) => (
                  <div
                    key={route}
                    className="flex items-center gap-2.5 rounded-lg bg-white px-3.5 py-3 text-xs font-semibold text-[#0A2540] border border-slate-200/80"
                  >
                    <span className="font-mono text-[11px] font-bold text-[#0A2540]/60 tabular-nums">
                      0{idx + 1}
                    </span>
                    <span>{route}</span>
                  </div>
                ))}
              </div>
            </div>

            <div className="flex flex-col gap-3 border-t border-slate-200/80 pt-4 sm:flex-row sm:items-center sm:justify-between">
              <p className="text-xs text-slate-600">
                Susun rute wisata Kota Malang, Batu & Kabupaten Malang pada peta interaktif di bawah.
              </p>
              <a
                href="#peta-wisata"
                className="inline-flex min-h-[40px] shrink-0 items-center justify-center gap-1.5 rounded-lg bg-[#0A2540] px-4 py-2 text-xs font-semibold text-white transition-colors hover:bg-[#13385E] whitespace-nowrap"
              >
                <MapPin className="h-3.5 w-3.5 text-[#F5B700]" aria-hidden="true" />
                <span>Buka Peta Wisata</span>
              </a>
            </div>
          </div>
        </div>
      </div>
    </section>
  );
}
