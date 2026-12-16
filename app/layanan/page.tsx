import type { Metadata } from 'next';
import Link from 'next/link';
import {
  Clock,
  CalendarDays,
  Building2,
  UserCheck,
  KeyRound,
  Plane,
  Mountain,
  Users,
  MessageCircle,
  Check,
} from 'lucide-react';
import { SERVICES } from '../../data/services';
import { SITE_CONFIG } from '../../config/site';
import { buildWhatsAppUrl, generateServiceInquiryMessage } from '../../utils/whatsapp';
import { buildBreadcrumbJsonLd, buildPageMetadata } from '../../utils/seo';

export const metadata: Metadata = buildPageMetadata({
  title: 'Layanan Rental Mobil & Travel Malang',
  description:
    'Layanan sewa mobil harian, sopir, lepas kunci, antar jemput bandara, dan travel Bromo Batu Malang Raya bersama Sahabat Holiday. Hubungi 0823 4371 7712.',
  path: '/layanan',
  keywords: [
    'Layanan rental mobil Malang',
    'Sewa mobil lepas kunci Malang',
    'Rental mobil dengan sopir Malang',
    'Antar jemput Bandara Juanda Malang',
    'Paket travel Bromo Batu',
  ],
});

const ICON_MAP = {
  Clock,
  CalendarDays,
  Building2,
  UserCheck,
  KeyRound,
  Plane,
  Mountain,
  Users,
};

export default function LayananPage() {
  const breadcrumbJsonLd = buildBreadcrumbJsonLd([
    { name: 'Home', path: '/' },
    { name: 'Layanan', path: '/layanan' },
  ]);

  return (
    <>
      <script
        type="application/ld+json"
        dangerouslySetInnerHTML={{ __html: JSON.stringify(breadcrumbJsonLd) }}
      />
      {/* Header */}
      <section className="bg-[#0A2540] py-14 text-white sm:py-16">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="max-w-3xl space-y-3">
            <p className="text-xs font-semibold tracking-wide text-[#F5B700]">
              Layanan Transportasi · {SITE_CONFIG.city}
            </p>
            <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-4xl text-balance">
              Layanan Rental Mobil & Travel untuk Setiap Kebutuhan
            </h1>
            <p className="text-sm leading-relaxed text-slate-300 sm:text-base">
              Mulai dari kebutuhan perjalanan harian, kontrak kendaraan perusahaan, antar jemput
              bandara, hingga paket perjalanan wisata rombongan di Malang Raya dan Jawa Timur.
            </p>
          </div>
        </div>
      </section>

      {/* Services Grid */}
      <section className="bg-white py-12 sm:py-16">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="mb-8 rounded-xl border border-slate-200 bg-[#F4F8FB] p-5">
            <p className="text-sm font-bold text-[#0A2540]">{SITE_CONFIG.priceNoticeTitle}</p>
            <p className="mt-1 text-xs leading-relaxed text-slate-600 sm:text-sm">
              {SITE_CONFIG.priceNoticeDescription}
            </p>
          </div>

          <div className="grid grid-cols-1 gap-6 md:grid-cols-2">
            {SERVICES.map((service) => {
              const IconComponent = ICON_MAP[service.iconName];
              const inquiryUrl = buildWhatsAppUrl(generateServiceInquiryMessage(service.title));

              return (
                <article
                  key={service.id}
                  id={service.id}
                  className="flex flex-col justify-between rounded-xl border border-slate-200 bg-white p-6 transition-colors hover:border-[#0A2540]/40"
                >
                  <div>
                    <div className="flex items-start justify-between gap-4">
                      <div className="flex h-11 w-11 items-center justify-center rounded-lg bg-[#0A2540] text-[#F5B700]">
                        <IconComponent className="h-5 w-5" aria-hidden="true" />
                      </div>
                      <span className="font-mono text-xs font-bold text-slate-400 tabular-nums">
                        {service.number}
                      </span>
                    </div>

                    <h2 className="mt-4 font-display text-xl font-bold text-[#0A2540]">
                      {service.title}
                    </h2>
                    <p className="mt-2 text-sm leading-relaxed text-slate-600">{service.summary}</p>

                    <ul className="mt-4 space-y-2 border-t border-slate-100 pt-4">
                      {service.highlights.map((item) => (
                        <li key={item} className="flex items-start gap-2 text-xs text-slate-700">
                          <Check
                            className="mt-0.5 h-3.5 w-3.5 shrink-0 text-[#0A2540]"
                            aria-hidden="true"
                          />
                          <span>{item}</span>
                        </li>
                      ))}
                    </ul>

                    <p className="mt-4 text-xs font-medium text-slate-500">
                      Rekomendasi unit: {service.recommendedVehicles.join(' · ')}
                    </p>
                  </div>

                  <div className="mt-6 flex flex-col gap-3 border-t border-slate-200 pt-4 sm:flex-row sm:items-center sm:justify-between">
                    <span className="text-xs font-bold text-[#0A2540]">
                      {SITE_CONFIG.priceNoticeTitle}
                    </span>
                    <a
                      href={inquiryUrl}
                      target="_blank"
                      rel="noopener noreferrer"
                      className="inline-flex min-h-[42px] items-center justify-center gap-2 rounded-lg bg-[#F5B700] px-4 py-2 text-xs font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800] whitespace-nowrap shrink-0"
                    >
                      <MessageCircle className="h-3.5 w-3.5" aria-hidden="true" />
                      <span>Hubungi Kami</span>
                    </a>
                  </div>
                </article>
              );
            })}
          </div>

          <div className="mt-12 flex flex-col items-start justify-between gap-4 rounded-xl bg-[#0A2540] p-6 text-white sm:flex-row sm:items-center sm:p-8">
            <div>
              <h2 className="font-display text-xl font-bold text-white">
                Ingin Melihat Spesifikasi Masing-Masing Armada?
              </h2>
              <p className="mt-1 text-sm text-slate-300">
                Bandingkan kapasitas Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long.
              </p>
            </div>
            <Link
              href="/armada"
              className="inline-flex min-h-[44px] items-center justify-center rounded-lg bg-white px-5 py-2.5 text-xs font-bold text-[#0A2540] transition-colors hover:bg-slate-100 whitespace-nowrap shrink-0"
            >
              Lihat Katalog Armada
            </Link>
          </div>
        </div>
      </section>
    </>
  );
}
