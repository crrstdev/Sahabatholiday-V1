import type { Metadata } from 'next';
import { Phone, Mail, MapPin, Clock, MessageCircle, ExternalLink } from 'lucide-react';
import ContactFormClient from '../../components/ContactFormClient';
import { SITE_CONFIG } from '../../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../../utils/whatsapp';
import { buildBreadcrumbJsonLd, buildPageMetadata } from '../../utils/seo';

export const metadata: Metadata = buildPageMetadata({
  title: 'Kontak & Pool Mobil Malang Raya',
  description:
    'Hubungi tim reservasi Sahabat Holiday di Jl. Soekarno-Hatta Malang atau WhatsApp 0823 4371 7712 untuk info ketersediaan armada dan jadwal travel.',
  path: '/kontak',
  keywords: [
    'Kontak Sahabat Holiday Malang',
    'Pool rental mobil Soekarno Hatta Malang',
    'WhatsApp rental mobil Malang 0823 4371 7712',
  ],
});

export default function KontakPage() {
  const breadcrumbJsonLd = buildBreadcrumbJsonLd([
    { name: 'Home', path: '/' },
    { name: 'Kontak', path: '/kontak' },
  ]);
  const waUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({ vehicleName: 'Informasi & Reservasi Kantor' })
  );

  return (
    <>
      <script
        type="application/ld+json"
        dangerouslySetInnerHTML={{ __html: JSON.stringify(breadcrumbJsonLd) }}
      />
      <section className="bg-[#0A2540] py-14 text-white sm:py-16">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="max-w-3xl space-y-3">
            <p className="text-xs font-semibold tracking-wide text-[#F5B700]">
              Kontak & Lokasi Kantor
            </p>
            <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-4xl text-balance">
              Hubungi Tim Reservasi {SITE_CONFIG.companyName}
            </h1>
            <p className="text-sm leading-relaxed text-slate-300 sm:text-base">
              Konsultasikan jadwal penjemputan, pilihan armada, dan rute perjalanan Anda secara
              langsung melalui WhatsApp atau kunjungi kantor kami di Kota Malang.
            </p>
          </div>
        </div>
      </section>

      <section className="bg-[#F4F8FB] py-12 sm:py-16">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 gap-8 lg:grid-cols-12">
            {/* Left: Contact Information & Google Maps */}
            <div className="space-y-6 lg:col-span-5">
              <div className="rounded-xl border border-slate-200 bg-white p-6 space-y-5">
                <h2 className="font-display text-lg font-bold text-[#0A2540]">
                  Informasi Kontak Resmi
                </h2>

                <div className="space-y-4 text-sm">
                  <div className="flex items-start gap-3">
                    <Phone className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                    <div>
                      <p className="text-xs font-semibold text-slate-500">Nomor WhatsApp</p>
                      <a
                        href={waUrl}
                        target="_blank"
                        rel="noopener noreferrer"
                        className="font-semibold text-[#0A2540] hover:underline tabular-nums"
                      >
                        {SITE_CONFIG.whatsappDisplay}
                      </a>
                    </div>
                  </div>

                  <div className="flex items-start gap-3">
                    <Mail className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                    <div>
                      <p className="text-xs font-semibold text-slate-500">Email</p>
                      <a
                        href={`mailto:${SITE_CONFIG.email}`}
                        className="font-medium text-[#0A2540] hover:underline break-all"
                      >
                        {SITE_CONFIG.email}
                      </a>
                    </div>
                  </div>

                  <div className="flex items-start gap-3">
                    <MapPin className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                    <div>
                      <p className="text-xs font-semibold text-slate-500">Alamat Kantor</p>
                      <p className="text-slate-700">{SITE_CONFIG.address}</p>
                    </div>
                  </div>

                  <div className="flex items-start gap-3">
                    <Clock className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                    <div>
                      <p className="text-xs font-semibold text-slate-500">Jam Operasional</p>
                      <p className="font-medium text-slate-800">{SITE_CONFIG.operatingHours}</p>
                      <p className="mt-0.5 text-xs text-slate-600">
                        {SITE_CONFIG.operatingHoursDetail}
                      </p>
                    </div>
                  </div>
                </div>

                <div className="pt-2">
                  <a
                    href={waUrl}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="inline-flex min-h-[44px] w-full items-center justify-center gap-2 rounded-lg bg-[#F5B700] px-4 py-2.5 text-xs font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800]"
                  >
                    <MessageCircle className="h-4 w-4" aria-hidden="true" />
                    <span>Chat Langsung via WhatsApp</span>
                  </a>
                </div>
              </div>

              {/* Google Maps Card */}
              <div className="overflow-hidden rounded-xl border border-slate-200 bg-white">
                <div className="flex items-center justify-between border-b border-slate-200 px-5 py-3.5">
                  <h2 className="font-display text-sm font-bold text-[#0A2540]">
                    Lokasi Pool & Kantor Malang
                  </h2>
                  <a
                    href={SITE_CONFIG.googleMapsUrl}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="inline-flex items-center gap-1 text-xs font-semibold text-[#0A2540] hover:underline"
                  >
                    <span>Buka Maps</span>
                    <ExternalLink className="h-3.5 w-3.5" aria-hidden="true" />
                  </a>
                </div>
                <div className="aspect-[16/10] w-full bg-slate-100">
                  <iframe
                    title="Lokasi Kantor Sahabat Holiday di Google Maps"
                    src={SITE_CONFIG.googleMapsEmbedUrl}
                    className="h-full w-full border-0"
                    loading="lazy"
                    referrerPolicy="no-referrer-when-downgrade"
                  />
                </div>
              </div>
            </div>

            {/* Right: Contact Form */}
            <div className="lg:col-span-7">
              <ContactFormClient />
            </div>
          </div>
        </div>
      </section>
    </>
  );
}
