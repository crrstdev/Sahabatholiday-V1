import type { Metadata } from 'next';
import TourismMapWorkspace from '../../components/tourism-map/TourismMapWorkspace';
import { SITE_CONFIG } from '../../config/site';

export const metadata: Metadata = {
  title: 'Peta Wisata Interaktif Malang Raya – Kota Malang, Batu & Kabupaten Malang',
  description:
    'Jelajahi peta wisata interaktif Malang Raya bersama Sahabat Holiday lengkap dengan rute jalan OSRM, filter destinasi wisata, dan pemesanan armada via WhatsApp 0823 4371 7712.',
  alternates: {
    canonical: '/peta-wisata',
  },
};

export default function PetaWisataPage() {
  return (
    <>
      <section className="bg-[#0A2540] py-12 text-white sm:py-14">
        <div className="mx-auto max-w-6xl px-4 sm:px-6 lg:px-8">
          <div className="max-w-3xl space-y-2.5">
            <p className="text-xs font-semibold tracking-wide text-[#F5B700]">
              {SITE_CONFIG.companyName} · {SITE_CONFIG.city}
            </p>
            <h1 className="font-display text-3xl font-bold tracking-tight text-white sm:text-4xl text-balance">
              Peta Wisata Interaktif Malang Raya
            </h1>
            <p className="text-sm leading-relaxed text-slate-300 sm:text-base">
              Temukan destinasi unggulan di Kota Malang, Kota Batu, dan Kabupaten Malang bersama{' '}
              {SITE_CONFIG.companyName}, susun urutan perjalanan Anda dengan estimasi rute jalan
              nyata, lalu kirim langsung ke admin WhatsApp untuk penawaran armada.
            </p>
          </div>
        </div>
      </section>

      <section className="bg-white py-10 sm:py-12">
        <div className="mx-auto max-w-7xl px-4 sm:px-6 lg:px-8">
          <TourismMapWorkspace />
        </div>
      </section>
    </>
  );
}
