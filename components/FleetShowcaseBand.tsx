import Link from 'next/link';
import { Plane, Mountain, UserCheck, Users, Info, ArrowRight } from 'lucide-react';
import { VEHICLES } from '../data/vehicles';
import { SITE_CONFIG } from '../config/site';
import VehicleCard from './VehicleCard';

const QUICK_SERVICES = [
  { label: 'Antar Jemput Bandara', href: '/layanan#antar-jemput-bandara', icon: Plane },
  { label: 'Wisata Bromo & Batu', href: '/layanan#perjalanan-wisata', icon: Mountain },
  { label: 'Rental Dengan Sopir', href: '/layanan#dengan-sopir', icon: UserCheck },
  { label: 'Sewa Rombongan', href: '/layanan#sewa-rombongan', icon: Users },
];

export default function FleetShowcaseBand() {
  return (
    <section
      aria-labelledby="fleet-showcase-heading"
      className="relative bg-[#0A2540] text-white"
    >
      {/* Sweeping Organic Curve Transition from White to Navy */}
      <div aria-hidden="true" className="w-full overflow-hidden bg-white leading-none">
        <svg
          viewBox="0 0 1440 80"
          fill="none"
          xmlns="http://www.w3.org/2000/svg"
          className="h-10 w-full sm:h-16"
          preserveAspectRatio="none"
        >
          <path
            d="M0 70C360 0 1060 0 1440 70V80H0V70Z"
            fill="#0A2540"
          />
        </svg>
      </div>

      <div className="mx-auto max-w-6xl px-4 pt-6 pb-16 sm:px-6 lg:px-8 lg:pb-20">
        {/* Section Header */}
        <div className="flex flex-col justify-between gap-4 sm:flex-row sm:items-end">
          <div className="max-w-2xl">
            <p className="text-xs font-semibold tracking-wide text-[#F5B700]">
              Armada Resmi & Terawat
            </p>
            <h2
              id="fleet-showcase-heading"
              className="mt-1.5 font-display text-2xl font-bold tracking-tight text-white sm:text-3xl text-balance"
            >
              Pilihan Kendaraan Unggulan Kami
            </h2>
            <p className="mt-2 text-sm leading-relaxed text-slate-300">
              Empat kategori armada andalan yang siap melayani kebutuhan perjalanan pribadi,
              keluarga, dinas perusahaan, hingga rombongan wisata di Malang Raya dan Jawa Timur.
            </p>
          </div>
          <Link
            href="/armada"
            className="inline-flex min-h-[40px] items-center gap-2 text-sm font-semibold text-[#F5B700] transition-colors hover:text-white whitespace-nowrap shrink-0"
          >
            <span>Lihat Semua Armada</span>
            <ArrowRight className="h-4 w-4" aria-hidden="true" />
          </Link>
        </div>

        {/* 4 Vehicle Cards Grid */}
        <div className="mt-8 grid grid-cols-1 gap-6 sm:grid-cols-2 lg:grid-cols-4">
          {VEHICLES.map((vehicle) => (
            <VehicleCard key={vehicle.id} vehicle={vehicle} variant="dark-band" />
          ))}
        </div>

        {/* Quick Services Strip */}
        <div className="mt-10 grid grid-cols-2 gap-3 border-t border-white/15 pt-8 sm:grid-cols-4">
          {QUICK_SERVICES.map((item) => {
            const IconComponent = item.icon;
            return (
              <Link
                key={item.label}
                href={item.href}
                className="flex min-h-[48px] items-center gap-3 rounded-lg bg-white/5 px-4 py-3 text-xs font-semibold text-white transition-colors hover:bg-white/10"
              >
                <IconComponent className="h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
                <span>{item.label}</span>
              </Link>
            );
          })}
        </div>

        {/* Single-line Notice Bar matching reference bottom strip */}
        <div className="mt-6 flex flex-col items-start justify-between gap-3 rounded-xl bg-[#071A2E] px-5 py-4 sm:flex-row sm:items-center">
          <div className="flex items-center gap-3">
            <Info className="h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
            <p className="text-xs leading-relaxed text-slate-200">
              <span className="font-semibold text-white">{SITE_CONFIG.priceNoticeTitle}:</span>{' '}
              {SITE_CONFIG.priceNoticeDescription}
            </p>
          </div>
          <Link
            href="/layanan"
            className="text-xs font-semibold text-[#F5B700] hover:underline whitespace-nowrap shrink-0"
          >
            Pelajari Layanan →
          </Link>
        </div>
      </div>
    </section>
  );
}
