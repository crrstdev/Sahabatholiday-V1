import Link from 'next/link';
import Image from 'next/image';
import { Phone, Mail, MapPin, Clock, MessageCircle } from 'lucide-react';
import { SITE_CONFIG } from '../config/site';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../utils/whatsapp';

export default function Footer() {
  const quickWaUrl = buildWhatsAppUrl(
    generateVehicleInquiryMessage({ vehicleName: 'Informasi Layanan & Armada' })
  );

  return (
    <footer className="bg-[#071A2E] text-slate-300">
      <div className="mx-auto max-w-6xl px-4 py-14 sm:px-6 lg:px-8">
        <div className="grid grid-cols-1 gap-10 md:grid-cols-12">
          {/* Brand & Summary */}
          <div className="md:col-span-5 space-y-4">
            <Link href="/" className="inline-flex items-center gap-3">
              <Image
                src="/images/sahabat-holiday-logo.png"
                alt="Logo Sahabat Holiday"
                width={42}
                height={42}
                className="h-10 w-10 rounded-lg object-cover ring-1 ring-white/20 shrink-0"
              />
              <span>
                <span className="block font-display text-xl font-bold tracking-tight text-white">
                  {SITE_CONFIG.companyName}
                </span>
                <span className="block text-xs font-medium text-[#F5B700]">
                  {SITE_CONFIG.tagline}
                </span>
              </span>
            </Link>
            <p className="max-w-md text-sm leading-relaxed text-slate-300">
              Layanan rental mobil Malang Raya, travel wisata Bromo & Batu, antar jemput bandara,
              serta sewa kendaraan rombongan dengan armada terawat dan pengemudi berpengalaman.
            </p>
            <p className="text-xs leading-relaxed text-slate-400">
              {SITE_CONFIG.priceNoticeDescription}
            </p>
            <div className="pt-1">
              <a
                href={quickWaUrl}
                target="_blank"
                rel="noopener noreferrer"
                className="inline-flex items-center gap-2 rounded-lg bg-[#F5B700] px-4 py-2.5 text-xs font-semibold text-[#0A2540] transition-colors hover:bg-[#e0a800] whitespace-nowrap"
              >
                <MessageCircle className="h-4 w-4" aria-hidden="true" />
                <span>Hubungi Admin WhatsApp</span>
              </a>
            </div>
          </div>

          {/* Navigation Mirror */}
          <div className="md:col-span-3 space-y-3">
            <h2 className="text-sm font-semibold text-white">Navigasi</h2>
            <ul className="space-y-2.5 text-sm">
              <li>
                <Link href="/" className="hover:text-[#F5B700] transition-colors">
                  Home
                </Link>
              </li>
              <li>
                <Link href="/armada" className="hover:text-[#F5B700] transition-colors">
                  Armada Kami
                </Link>
              </li>
              <li>
                <Link href="/layanan" className="hover:text-[#F5B700] transition-colors">
                  Layanan Travel & Rental
                </Link>
              </li>
              <li>
                <Link href="/peta-wisata" className="hover:text-[#F5B700] transition-colors">
                  Peta Wisata Malang Raya
                </Link>
              </li>
              <li>
                <Link href="/tentang-kami" className="hover:text-[#F5B700] transition-colors">
                  Tentang Kami
                </Link>
              </li>
              <li>
                <Link href="/kontak" className="hover:text-[#F5B700] transition-colors">
                  Kontak & Lokasi
                </Link>
              </li>
            </ul>
          </div>

          {/* Contact & Address */}
          <div className="md:col-span-4 space-y-3">
            <h2 className="text-sm font-semibold text-white">Kantor & Operasional</h2>
            <ul className="space-y-3 text-sm text-slate-300">
              <li className="flex items-start gap-2.5">
                <MapPin className="mt-0.5 h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
                <span>{SITE_CONFIG.address}</span>
              </li>
              <li className="flex items-center gap-2.5">
                <Phone className="h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
                <a
                  href={quickWaUrl}
                  target="_blank"
                  rel="noopener noreferrer"
                  className="hover:text-[#F5B700] transition-colors tabular-nums"
                >
                  {SITE_CONFIG.whatsappDisplay}
                </a>
              </li>
              <li className="flex items-center gap-2.5">
                <Mail className="h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
                <a
                  href={`mailto:${SITE_CONFIG.email}`}
                  className="hover:text-[#F5B700] transition-colors break-all"
                >
                  {SITE_CONFIG.email}
                </a>
              </li>
              <li className="flex items-start gap-2.5">
                <Clock className="mt-0.5 h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
                <span>{SITE_CONFIG.operatingHours}</span>
              </li>
            </ul>
          </div>
        </div>

        <div className="mt-12 flex flex-col items-start justify-between gap-4 border-t border-white/10 pt-6 text-xs text-slate-400 sm:flex-row sm:items-center">
          <p>
            &copy; {new Date().getFullYear()} {SITE_CONFIG.companyName}. Seluruh hak cipta dilindungi.
          </p>
          <div className="flex items-center gap-4">
            <a
              href={SITE_CONFIG.instagramUrl}
              target="_blank"
              rel="noopener noreferrer"
              className="hover:text-white transition-colors"
            >
              Instagram
            </a>
            <span aria-hidden="true">·</span>
            <a
              href={SITE_CONFIG.facebookUrl}
              target="_blank"
              rel="noopener noreferrer"
              className="hover:text-white transition-colors"
            >
              Facebook
            </a>
          </div>
        </div>
      </div>
    </footer>
  );
}
