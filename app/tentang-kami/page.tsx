import type { Metadata } from 'next';
import Image from 'next/image';
import Link from 'next/link';
import { ShieldCheck, Award, HeartHandshake, Compass, MessageCircle } from 'lucide-react';
import cabinInteriorImg from '../../src/assets/images/travel_cabin_interior_1797400969925.jpg';
import { ADVANTAGES } from '../../data/services';
import { SITE_CONFIG } from '../../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../../utils/whatsapp';
import { buildBreadcrumbJsonLd, buildPageMetadata } from '../../utils/seo';

export const metadata: Metadata = buildPageMetadata({
  title: 'Tentang Rental Mobil Sahabat Holiday',
  description:
    'Kenali profil, visi, misi, dan komitmen layanan Sahabat Holiday sebagai mitra rental mobil dan travel terpercaya di Malang Raya dan Jawa Timur.',
  path: '/tentang-kami',
  keywords: [
    'Profil Sahabat Holiday',
    'Rental mobil terpercaya Malang',
    'Jasa travel Malang Raya',
  ],
});

export default function TentangKamiPage() {
  const breadcrumbJsonLd = buildBreadcrumbJsonLd([
    { name: 'Home', path: '/' },
    { name: 'Tentang Kami', path: '/tentang-kami' },
  ]);
  const waUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({ vehicleName: 'Informasi Perusahaan & Kerja Sama' })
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
              Tentang Perusahaan
            </p>
            <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-4xl text-balance">
              Mitra Perjalanan Resmi & Terpercaya di Malang Raya
            </h1>
            <p className="text-sm leading-relaxed text-slate-300 sm:text-base">
              {SITE_CONFIG.companyName} hadir melayani kebutuhan transportasi darat bagi wisatawan,
              keluarga, instansi pemerintah, maupun korporat di Kota Malang, Kota Batu, dan seluruh
              Jawa Timur.
            </p>
          </div>
        </div>
      </section>

      {/* Profile & Image Split */}
      <section className="bg-white py-14 sm:py-16">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 items-stretch gap-10 lg:grid-cols-12">
            <div className="flex flex-col justify-center space-y-5 lg:col-span-6">
              <h2 className="font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl">
                Profil Perusahaan
              </h2>
              <p className="text-sm leading-relaxed text-slate-600 sm:text-base">
                Berbasis di kawasan Soekarno-Hatta Kota Malang, {SITE_CONFIG.companyName} fokus
                menyediakan layanan sewa kendaraan yang aman, bersih, dan tepat waktu. Kami mengelola
                armada terpadu mulai dari Honda Brio untuk mobilitas perkotaan, Toyota Avanza untuk
                keluarga, hingga Toyota Hiace dan Isuzu Elf Long untuk perjalanan rombongan wisata
                maupun acara dinas.
              </p>
              <p className="text-sm leading-relaxed text-slate-600 sm:text-base">
                Seluruh proses konsultasi jadwal, penyesuaian rute, hingga konfirmasi armada kami
                rancang agar mudah diakses langsung melalui WhatsApp tanpa sistem registrasi yang
                menyulitkan pelanggan.
              </p>
            </div>

            <div className="relative min-h-[280px] overflow-hidden rounded-xl border border-slate-200 bg-slate-100 lg:col-span-6">
              <Image
                src={cabinInteriorImg}
                alt="Interior kabin bersih dan nyaman armada Sahabat Holiday Malang Raya"
                fill
                sizes="(max-width: 1024px) 100vw, 50vw"
                className="object-cover"
                referrerPolicy="no-referrer"
              />
            </div>
          </div>

          {/* Visi & Misi */}
          <div className="mt-14 grid grid-cols-1 gap-6 md:grid-cols-2">
            <div className="rounded-xl border border-slate-200 bg-[#F4F8FB] p-6 sm:p-8">
              <div className="flex h-10 w-10 items-center justify-center rounded-lg bg-[#0A2540] text-[#F5B700]">
                <Compass className="h-5 w-5" aria-hidden="true" />
              </div>
              <h2 className="mt-4 font-display text-xl font-bold text-[#0A2540]">Visi Kami</h2>
              <p className="mt-2.5 text-sm leading-relaxed text-slate-600">
                Menjadi penyedia layanan rental mobil dan travel pilihan utama di Malang dan Jawa
                Timur yang dikenal akan standar keselamatan armada, ketepatan jadwal, dan keramahan
                pelayanan.
              </p>
            </div>

            <div className="rounded-xl border border-slate-200 bg-[#F4F8FB] p-6 sm:p-8">
              <div className="flex h-10 w-10 items-center justify-center rounded-lg bg-[#0A2540] text-[#F5B700]">
                <Award className="h-5 w-5" aria-hidden="true" />
              </div>
              <h2 className="mt-4 font-display text-xl font-bold text-[#0A2540]">Misi Kami</h2>
              <ul className="mt-2.5 space-y-2 text-sm leading-relaxed text-slate-600">
                <li>1. Menjaga kondisi teknis dan kebersihan interior setiap unit secara berkala.</li>
                <li>2. Menghadirkan pengemudi yang sopan, berpengalaman, dan menguasai rute wisata.</li>
                <li>3. Memberikan kemudahan komunikasi dan pemesanan langsung via WhatsApp.</li>
              </ul>
            </div>
          </div>

          {/* Keunggulan & Komitmen Pelayanan */}
          <div className="mt-14 border-t border-slate-200 pt-12">
            <div className="grid grid-cols-1 gap-10 lg:grid-cols-12">
              <div className="lg:col-span-5">
                <div className="flex h-10 w-10 items-center justify-center rounded-lg bg-[#F5B700]/20 text-[#0A2540]">
                  <HeartHandshake className="h-5 w-5" aria-hidden="true" />
                </div>
                <h2 className="mt-4 font-display text-2xl font-bold text-[#0A2540]">
                  Komitmen Pelayanan Kami
                </h2>
                <p className="mt-2.5 text-sm leading-relaxed text-slate-600">
                  Kami memahami bahwa ketenangan selama perjalanan dimulai dari kendaraan yang andal
                  dan koordinasi yang jujur sejak awal. Setiap penawaran disesuaikan secara terbuka
                  berdasarkan tujuan perjalanan, durasi pemakaian, dan kebutuhan pelanggan.
                </p>
                <div className="mt-6 flex flex-wrap gap-3">
                  <a
                    href={waUrl}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="inline-flex min-h-[44px] items-center gap-2 rounded-lg bg-[#F5B700] px-5 py-2.5 text-xs font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800]"
                  >
                    <MessageCircle className="h-4 w-4" aria-hidden="true" />
                    <span>Hubungi Tim Kami</span>
                  </a>
                  <Link
                    href="/armada"
                    className="inline-flex min-h-[44px] items-center rounded-lg border border-slate-300 px-5 py-2.5 text-xs font-semibold text-[#0A2540] transition-colors hover:bg-slate-50"
                  >
                    Lihat Armada
                  </Link>
                </div>
              </div>

              <div className="grid grid-cols-1 gap-4 sm:grid-cols-2 lg:col-span-7">
                {ADVANTAGES.map((item) => (
                  <div
                    key={item.number}
                    className="rounded-xl border border-slate-200 bg-white p-5"
                  >
                    <div className="flex items-center justify-between">
                      <span className="font-mono text-xs font-bold text-[#0A2540]/60 tabular-nums">
                        {item.number}
                      </span>
                      <ShieldCheck className="h-4 w-4 text-[#0A2540]" aria-hidden="true" />
                    </div>
                    <h3 className="mt-2 font-display text-base font-bold text-[#0A2540]">
                      {item.title}
                    </h3>
                    <p className="mt-1.5 text-xs leading-relaxed text-slate-600">
                      {item.description}
                    </p>
                  </div>
                ))}
              </div>
            </div>
          </div>
        </div>
      </section>
    </>
  );
}
