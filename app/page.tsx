import Image from 'next/image';
import Link from 'next/link';
import { MessageCircle, ArrowRight, CheckCircle2, MapPin } from 'lucide-react';
import Hero from '../components/Hero';
import RouteFleetExplorer from '../components/RouteFleetExplorer';
import FleetShowcaseBand from '../components/FleetShowcaseBand';
import BookingForm from '../components/BookingForm';
import FaqAccordion from '../components/FaqAccordion';
import TourismMapWorkspace from '../components/tourism-map/TourismMapWorkspace';
import { ADVANTAGES, SERVICES } from '../data/services';
import { FAQS, TESTIMONIALS, TRAVEL_GALLERY } from '../data/testimonials';
import { SITE_CONFIG } from '../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../utils/whatsapp';
import { buildFaqPageJsonLd } from '../utils/seo';

const COVERAGE_AREAS = [
  {
    region: 'Kota Malang',
    summary:
      'Penjemputan cepat di Lowokwaru, Klojen, Blimbing, Sukun, Kedungkandang, Stasiun Malang Kota Baru, hingga Kayutangan Heritage.',
  },
  {
    region: 'Kota Wisata Batu',
    summary:
      'Layanan wisata harian ke Kecamatan Batu, Junrejo, Bumiaji, Jatim Park 1–3, Museum Angkut, Paralayang Gunung Banyak, dan Selecta.',
  },
  {
    region: 'Kabupaten Malang & Bromo',
    summary:
      'Rute fleksibel menuju Singosari, Lawang, Kepanjen, Tumpang, jalur wisata Gunung Bromo Sunrise, serta Pantai Balekambang dan Tiga Warna.',
  },
  {
    region: 'Bandara & Lintas Jawa Timur',
    summary:
      'Antar jemput Bandara Abdulrachman Saleh, Bandara Juanda Surabaya, Stasiun Gubeng, serta perjalanan dinas ke Surabaya, Banyuwangi, dan Bali.',
  },
];

export default function HomePage() {
  const faqJsonLd = buildFaqPageJsonLd(FAQS);
  const ctaWaUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({
      vehicleName: 'Konsultasi Rental Mobil & Travel Malang',
    })
  );

  return (
    <>
      <script
        type="application/ld+json"
        dangerouslySetInnerHTML={{ __html: JSON.stringify(faqJsonLd) }}
      />
      <Hero />

      <RouteFleetExplorer />

      {/* Interactive Malang Raya Tourism Map Section */}
      <section
        id="peta-wisata"
        aria-labelledby="tourism-map-heading"
        className="border-t border-slate-200 bg-white py-14 sm:py-16"
      >
        <div className="mx-auto max-w-7xl px-4 sm:px-6 lg:px-8">
          <div className="mb-7 flex flex-col justify-between gap-4 sm:flex-row sm:items-end">
            <div className="max-w-2xl">
              <p className="text-xs font-semibold tracking-wide text-[#0A2540]">
                {SITE_CONFIG.companyName} · Peta Geografis Interaktif Malang Raya
              </p>
              <h2
                id="tourism-map-heading"
                className="mt-1.5 font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl text-balance"
              >
                Peta Wisata Interaktif Malang Raya
              </h2>
              <p className="mt-2 text-sm leading-relaxed text-slate-600">
                Eksplorasi destinasi wisata populer di Kota Malang, Kota Batu, dan Kabupaten Malang
                bersama {SITE_CONFIG.companyName}, susun urutan perjalanan Anda dengan rute jalan
                nyata, dan pesan kendaraan langsung via WhatsApp.
              </p>
            </div>
            <Link
              href="/peta-wisata"
              className="inline-flex min-h-[40px] items-center gap-2 text-sm font-semibold text-[#0A2540] hover:underline whitespace-nowrap shrink-0"
            >
              <span>Buka Halaman Peta Penuh</span>
              <ArrowRight className="h-4 w-4" aria-hidden="true" />
            </Link>
          </div>

          <TourismMapWorkspace />
        </div>
      </section>

      <FleetShowcaseBand />

      {/* Keunggulan Layanan & Ringkasan Layanan Rental */}
      <section aria-labelledby="advantages-heading" className="bg-white py-16 sm:py-20">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 gap-12 lg:grid-cols-12">
            {/* Left: Editorial Numbered Advantages */}
            <div className="lg:col-span-5">
              <p className="text-xs font-semibold tracking-wide text-[#0A2540]">
                Mengapa Memilih Kami
              </p>
              <h2
                id="advantages-heading"
                className="mt-1.5 font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl text-balance"
              >
                Standar Pelayanan untuk Setiap Perjalanan Anda
              </h2>
              <p className="mt-3 text-sm leading-relaxed text-slate-600">
                Kami menjaga keandalan unit, ketepatan waktu penjemputan, dan kemudahan komunikasi
                langsung melalui WhatsApp agar agenda wisata maupun kerja Anda berjalan lancar.
              </p>

              <div className="mt-8 divide-y divide-slate-200 border-t border-b border-slate-200">
                {ADVANTAGES.map((adv) => (
                  <div key={adv.number} className="py-4">
                    <h3 className="font-display text-base font-bold text-[#0A2540]">
                      {adv.number}. {adv.title}
                    </h3>
                    <p className="mt-1 text-sm leading-relaxed text-slate-600">
                      {adv.description}
                    </p>
                  </div>
                ))}
              </div>
            </div>

            {/* Right: Asymmetric Service Highlight Grid */}
            <div className="lg:col-span-7">
              <div className="flex flex-col justify-between gap-3 sm:flex-row sm:items-end">
                <div>
                  <p className="text-xs font-semibold tracking-wide text-[#0A2540]">
                    Cakupan Layanan
                  </p>
                  <h2 className="mt-1 font-display text-2xl font-bold tracking-tight text-[#0A2540]">
                    Layanan Rental & Travel Lengkap
                  </h2>
                </div>
                <Link
                  href="/layanan"
                  className="inline-flex items-center gap-1.5 text-sm font-semibold text-[#0A2540] hover:underline whitespace-nowrap"
                >
                  <span>Semua 8 Layanan</span>
                  <ArrowRight className="h-4 w-4" aria-hidden="true" />
                </Link>
              </div>

              <div className="mt-6 grid grid-cols-1 gap-4 sm:grid-cols-2">
                {SERVICES.slice(0, 6).map((service, index) => (
                  <div
                    key={service.id}
                    className={`flex flex-col justify-between rounded-xl border border-slate-200 p-5 transition-colors hover:border-[#0A2540]/35 ${
                      index === 0 ? 'bg-[#F4F8FB]' : 'bg-white'
                    }`}
                  >
                    <div>
                      <p className="font-mono text-xs font-bold text-[#0A2540]/60 tabular-nums">
                        {service.number}
                      </p>
                      <h3 className="mt-1.5 font-display text-base font-bold text-[#0A2540]">
                        {service.title}
                      </h3>
                      <p className="mt-2 text-xs leading-relaxed text-slate-600">
                        {service.summary}
                      </p>
                    </div>
                    <div className="mt-4 flex items-center justify-between border-t border-slate-200/70 pt-3 text-xs">
                      <span className="font-medium text-slate-500">
                        {service.recommendedVehicles.slice(0, 2).join(' · ')}
                      </span>
                      <Link
                        href={`/layanan#${service.id}`}
                        className="font-semibold text-[#0A2540] hover:underline whitespace-nowrap"
                      >
                        Detail
                      </Link>
                    </div>
                  </div>
                ))}
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* Booking Form Section */}
      <section id="booking" aria-labelledby="booking-section-heading" className="bg-[#F4F8FB] py-16 sm:py-20">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="grid grid-cols-1 gap-10 lg:grid-cols-12 lg:items-start">
            <div className="space-y-5 lg:col-span-4">
              <p className="text-xs font-semibold tracking-wide text-[#0A2540]">
                Pemesanan Praktis
              </p>
              <h2
                id="booking-section-heading"
                className="font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl text-balance"
              >
                Pesan Armada Pilihan Anda Langsung via WhatsApp
              </h2>
              <p className="text-sm leading-relaxed text-slate-600">
                Tidak perlu membuat akun atau menunggu proses verifikasi rumit. Isi jadwal dan rute
                Anda, lalu lanjutkan konfirmasi ketersediaan secara langsung dengan admin kami.
              </p>

              <div className="space-y-3 border-t border-slate-200 pt-5 text-sm text-slate-700">
                <div className="flex items-start gap-2.5">
                  <CheckCircle2 className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                  <span>Konfirmasi ketersediaan unit secara langsung</span>
                </div>
                <div className="flex items-start gap-2.5">
                  <CheckCircle2 className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                  <span>Pilihan durasi harian, mingguan, hingga bulanan</span>
                </div>
                <div className="flex items-start gap-2.5">
                  <CheckCircle2 className="mt-0.5 h-4 w-4 shrink-0 text-[#0A2540]" aria-hidden="true" />
                  <span>{SITE_CONFIG.priceNoticeTitle}</span>
                </div>
              </div>
            </div>

            <div className="lg:col-span-8">
              <BookingForm />
            </div>
          </div>
        </div>
      </section>

      {/* Galeri Perjalanan */}
      <section aria-labelledby="gallery-heading" className="bg-white py-16 sm:py-20">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="max-w-2xl">
            <p className="text-xs font-semibold tracking-wide text-[#0A2540]">
              Dokumentasi Armada & Rute
            </p>
            <h2
              id="gallery-heading"
              className="mt-1.5 font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl text-balance"
            >
              Galeri Perjalanan & Kondisi Armada
            </h2>
            <p className="mt-2 text-sm leading-relaxed text-slate-600">
              Gambaran kebersihan eksterior, kenyamanan kabin interior, dan cakupan rute wisata kami
              di Malang Raya, Batu, hingga Gunung Bromo.
            </p>
          </div>

          <div className="mt-8 grid grid-cols-1 gap-5 sm:grid-cols-2 lg:grid-cols-3">
            {TRAVEL_GALLERY.map((photo) => (
              <figure
                key={photo.id}
                className="group overflow-hidden rounded-xl border border-slate-200 bg-white"
              >
                <div className="relative aspect-[4/3] w-full overflow-hidden bg-slate-100">
                  <Image
                    src={photo.src}
                    alt={photo.alt}
                    fill
                    sizes="(max-width: 640px) 100vw, (max-width: 1024px) 50vw, 33vw"
                    className="object-cover transition-transform duration-300 group-hover:scale-[1.03]"
                    referrerPolicy="no-referrer"
                  />
                </div>
                <figcaption className="p-4">
                  <p className="text-xs font-medium text-slate-500">{photo.location}</p>
                  <p className="mt-0.5 font-display text-sm font-bold text-[#0A2540]">
                    {photo.title}
                  </p>
                </figcaption>
              </figure>
            ))}
          </div>
        </div>
      </section>

      {/* Testimoni Pelanggan */}
      <section aria-labelledby="testimonials-heading" className="bg-[#0A2540] py-16 text-white sm:py-20">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="max-w-2xl">
            <p className="text-xs font-semibold tracking-wide text-[#F5B700]">
              Pengalaman Pelanggan
            </p>
            <h2
              id="testimonials-heading"
              className="mt-1.5 font-display text-2xl font-bold tracking-tight text-white sm:text-3xl text-balance"
            >
              Dipercaya Pelanggan Keluarga, Wisatawan, dan Korporat
            </h2>
          </div>

          <div className="mt-8 grid grid-cols-1 gap-6 md:grid-cols-2">
            {TESTIMONIALS.map((item) => (
              <article
                key={item.id}
                className="flex flex-col justify-between rounded-xl border border-white/15 bg-white/5 p-6"
              >
                <div>
                  <p className="text-xs font-medium text-[#F5B700]">
                    {item.vehicleUsed} · {item.tripRoute}
                  </p>
                  <blockquote className="mt-3 text-sm leading-relaxed text-slate-200">
                    &ldquo;{item.quote}&rdquo;
                  </blockquote>
                </div>
                <footer className="mt-5 border-t border-white/10 pt-4">
                  <p className="font-display text-sm font-bold text-white">{item.name}</p>
                  <p className="text-xs text-slate-400">
                    {item.role} · {item.organization}
                  </p>
                </footer>
              </article>
            ))}
          </div>
        </div>
      </section>

      {/* FAQ Section */}
      <section aria-labelledby="faq-heading" className="bg-white py-16 sm:py-20">
        <div className="mx-auto max-w-4xl px-4 sm:px-6 lg:px-8">
          <div className="text-center">
            <p className="text-xs font-semibold tracking-wide text-[#0A2540]">
              Pertanyaan Umum
            </p>
            <h2
              id="faq-heading"
              className="mt-1.5 font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl text-balance"
            >
              Informasi Penting Sebelum Memesan
            </h2>
          </div>

          <div className="mt-8">
            <FaqAccordion items={FAQS} />
          </div>
        </div>
      </section>

      {/* Cakupan Wilayah Layanan Malang Raya & Jawa Timur */}
      <section
        aria-labelledby="coverage-heading"
        className="border-t border-slate-200 bg-[#F4F8FB] py-14 sm:py-16"
      >
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="flex flex-col justify-between gap-4 sm:flex-row sm:items-end">
            <div className="max-w-2xl">
              <p className="text-xs font-semibold tracking-wide text-[#0A2540]">
                Jangkauan Layanan Resmi · {SITE_CONFIG.companyName}
              </p>
              <h2
                id="coverage-heading"
                className="mt-1.5 font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl text-balance"
              >
                Cakupan Wilayah Layanan Malang Raya &amp; Jawa Timur
              </h2>
              <p className="mt-2 text-sm leading-relaxed text-slate-600">
                Armada Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long siap melayani
                penjemputan dari hotel, stasiun, bandara, hingga tujuan wisata di seluruh Jawa Timur.
              </p>
            </div>
            <Link
              href="/armada"
              className="inline-flex min-h-[40px] items-center gap-2 text-sm font-semibold text-[#0A2540] hover:underline whitespace-nowrap shrink-0"
            >
              <span>Lihat Semua Armada</span>
              <ArrowRight className="h-4 w-4" aria-hidden="true" />
            </Link>
          </div>

          <div className="mt-8 grid grid-cols-1 gap-5 sm:grid-cols-2 lg:grid-cols-4">
            {COVERAGE_AREAS.map((area) => (
              <article
                key={area.region}
                className="rounded-xl border border-slate-200 bg-white p-5"
              >
                <div className="flex items-center gap-2 text-[#0A2540]">
                  <MapPin className="h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
                  <h3 className="font-display text-base font-bold">{area.region}</h3>
                </div>
                <p className="mt-2.5 text-xs leading-relaxed text-slate-600">{area.summary}</p>
              </article>
            ))}
          </div>
        </div>
      </section>

      {/* Final CTA WhatsApp Banner */}
      <section aria-labelledby="final-cta-heading" className="border-t border-slate-200 bg-white py-14 sm:py-16">
        <div className="mx-auto flex max-w-6xl flex-col items-start justify-between gap-6 px-4 sm:px-6 md:flex-row md:items-center lg:px-8">
          <div className="max-w-2xl space-y-2">
            <h2
              id="final-cta-heading"
              className="font-display text-2xl font-bold tracking-tight text-[#0A2540] sm:text-3xl text-balance"
            >
              Siap Merencanakan Perjalanan Anda di Malang & Jawa Timur?
            </h2>
            <p className="text-sm leading-relaxed text-slate-600">
              {SITE_CONFIG.priceNoticeTitle}. {SITE_CONFIG.priceNoticeDescription}
            </p>
          </div>
          <div className="flex flex-wrap items-center gap-3 shrink-0">
            <a
              href={ctaWaUrl}
              target="_blank"
              rel="noopener noreferrer"
              className="inline-flex min-h-[48px] items-center justify-center gap-2 rounded-lg bg-[#F5B700] px-6 py-3 text-sm font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800] whitespace-nowrap"
            >
              <MessageCircle className="h-4 w-4" aria-hidden="true" />
              <span>Booking via WhatsApp</span>
            </a>
            <Link
              href="/kontak"
              className="inline-flex min-h-[48px] items-center justify-center rounded-lg border border-slate-300 bg-white px-5 py-3 text-sm font-semibold text-[#0A2540] transition-colors hover:bg-slate-50 whitespace-nowrap"
            >
              Halaman Kontak
            </Link>
          </div>
        </div>
      </section>
    </>
  );
}
