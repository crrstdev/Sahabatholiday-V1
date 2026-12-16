import Image from 'next/image';
import Link from 'next/link';
import { MessageCircle, ArrowRight } from 'lucide-react';
import heroRentalImg from '../src/assets/images/hero_rental_malang_1797400968233.jpg';
import { SITE_CONFIG } from '../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../utils/whatsapp';

export default function Hero() {
  const heroBookingUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({
      vehicleName: 'Rental Mobil & Travel Malang',
    })
  );

  return (
    <section className="relative overflow-hidden bg-[#071A2E] text-white">
      {/* Full-bleed Background Image */}
      <div className="absolute inset-0">
        <Image
          src={heroRentalImg}
          alt="Armada rental mobil dan travel Malang melintasi jalur pegunungan Bromo saat matahari terbit"
          fill
          priority
          sizes="100vw"
          className="object-cover object-center"
          referrerPolicy="no-referrer"
        />
        {/* Measured Contrast Scrim */}
        <div
          aria-hidden="true"
          className="absolute inset-0 bg-gradient-to-r from-[#071A2E]/92 via-[#0A2540]/75 to-[#0A2540]/35"
        />
        <div
          aria-hidden="true"
          className="absolute inset-0 bg-gradient-to-t from-[#071A2E]/65 via-transparent to-[#071A2E]/40"
        />
      </div>

      {/* Content */}
      <div className="relative z-10 mx-auto max-w-6xl px-4 pt-16 pb-28 sm:px-6 sm:pt-24 sm:pb-36 lg:px-8 lg:pt-28 lg:pb-40">
        <div className="max-w-2xl space-y-6">
          {/* Unboxed typographic trust marker */}
          <p className="text-xs font-semibold tracking-wide text-[#F5B700]">
            {SITE_CONFIG.companyName} · {SITE_CONFIG.city}
          </p>

          <h1
            className="font-display font-bold tracking-tight text-white text-balance"
            style={{ fontSize: 'clamp(2.25rem, 4vw, 3.75rem)', lineHeight: 1.12 }}
          >
            {SITE_CONFIG.tagline}
          </h1>

          <p className="max-w-xl text-base leading-relaxed text-slate-200 sm:text-lg">
            {SITE_CONFIG.companyName} menghadirkan layanan rental mobil dan travel profesional di
            Malang Raya, Kota Wisata Batu, Gunung Bromo, hingga antar jemput Bandara Juanda. Tersedia
            Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long yang bersih serta siap
            jalan.
          </p>

          {/* Primary & Secondary CTAs */}
          <div className="flex flex-wrap items-center gap-3.5 pt-2">
            <a
              href={heroBookingUrl}
              target="_blank"
              rel="noopener noreferrer"
              className="inline-flex min-h-[48px] items-center justify-center gap-2.5 rounded-lg bg-[#F5B700] px-6 py-3 text-sm font-bold text-[#0A2540] shadow-sm transition-colors duration-150 hover:bg-[#e0a800] whitespace-nowrap focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-white"
            >
              <MessageCircle className="h-4 w-4" aria-hidden="true" />
              <span>Booking WhatsApp</span>
            </a>

            <Link
              href="/armada"
              className="inline-flex min-h-[48px] items-center justify-center gap-2 rounded-lg border border-white/40 bg-white/10 px-6 py-3 text-sm font-semibold text-white backdrop-blur-sm transition-colors duration-150 hover:bg-white/20 whitespace-nowrap focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#F5B700]"
            >
              <span>Lihat Armada</span>
              <ArrowRight className="h-4 w-4" aria-hidden="true" />
            </Link>
          </div>

          <p className="text-xs text-slate-300">
            {SITE_CONFIG.priceNoticeTitle} · {SITE_CONFIG.priceNoticeDescription}
          </p>
        </div>
      </div>

      {/* Organic Curved Wave Transition to White Section */}
      <div aria-hidden="true" className="pointer-events-none absolute inset-x-0 bottom-0 leading-none">
        <svg
          viewBox="0 0 1440 110"
          fill="none"
          xmlns="http://www.w3.org/2000/svg"
          className="h-14 w-full sm:h-20 lg:h-24"
          preserveAspectRatio="none"
        >
          <path
            d="M0 48C220 110 460 110 740 62C1020 14 1240 18 1440 68V110H0V48Z"
            fill="#ffffff"
          />
        </svg>
      </div>
    </section>
  );
}
