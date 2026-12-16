import type { Metadata } from 'next';
import { MessageCircle } from 'lucide-react';
import FleetCatalogClient from '../../components/FleetCatalogClient';
import { SITE_CONFIG } from '../../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../../utils/whatsapp';
import { buildBreadcrumbJsonLd, buildPageMetadata } from '../../utils/seo';

export const metadata: Metadata = buildPageMetadata({
  title: 'Armada Rental Mobil Malang Raya',
  description:
    'Pilihan armada rental mobil Malang Raya: Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long bersama Sahabat Holiday. WhatsApp 0823 4371 7712.',
  path: '/armada',
  keywords: [
    'Armada Sahabat Holiday',
    'Rental Hiace Malang',
    'Rental Avanza Malang',
    'Rental Brio Malang',
    'Rental Elf Long Malang',
  ],
});

export default function ArmadaPage() {
  const breadcrumbJsonLd = buildBreadcrumbJsonLd([
    { name: 'Home', path: '/' },
    { name: 'Armada', path: '/armada' },
  ]);
  const consultUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({ vehicleName: 'Konsultasi Pilihan Armada' })
  );

  return (
    <>
      <script
        type="application/ld+json"
        dangerouslySetInnerHTML={{ __html: JSON.stringify(breadcrumbJsonLd) }}
      />
      {/* Page Header */}
      <section className="bg-[#0A2540] py-14 text-white sm:py-16">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="max-w-3xl space-y-3">
            <p className="text-xs font-semibold tracking-wide text-[#F5B700]">
              Katalog Armada · {SITE_CONFIG.city}
            </p>
            <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-4xl text-balance">
              Pilihan Armada Rental Mobil & Travel Malang
            </h1>
            <p className="text-sm leading-relaxed text-slate-300 sm:text-base">
              Pilih unit sesuai jumlah penumpang dan rencana rute Anda—mulai dari city car Honda
              Brio, MPV keluarga Toyota Avanza, minibus eksekutif Toyota Hiace, hingga microbus
              rombongan Isuzu Elf Long.
            </p>
          </div>

          <div className="mt-6 flex flex-col items-start justify-between gap-4 rounded-xl border border-white/15 bg-white/5 p-5 sm:flex-row sm:items-center">
            <div>
              <p className="text-sm font-bold text-[#F5B700]">{SITE_CONFIG.priceNoticeTitle}</p>
              <p className="mt-0.5 text-xs text-slate-300">{SITE_CONFIG.priceNoticeDescription}</p>
            </div>
            <a
              href={consultUrl}
              target="_blank"
              rel="noopener noreferrer"
              className="inline-flex min-h-[44px] items-center gap-2 rounded-lg bg-[#F5B700] px-5 py-2.5 text-xs font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800] whitespace-nowrap shrink-0"
            >
              <MessageCircle className="h-4 w-4" aria-hidden="true" />
              <span>Tanya Ketersediaan & Harga</span>
            </a>
          </div>
        </div>
      </section>

      {/* Catalog Section */}
      <section className="bg-white py-12 sm:py-16">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <FleetCatalogClient />
        </div>
      </section>
    </>
  );
}
