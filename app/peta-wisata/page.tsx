import type { Metadata } from 'next';
import TourismMapWorkspace from '../../components/tourism-map/TourismMapWorkspace';
import { SITE_CONFIG } from '../../config/site';
import { DESTINATIONS } from '../../data/destinations';
import {
  buildBreadcrumbJsonLd,
  buildPageMetadata,
  buildTourismDestinationsJsonLd,
} from '../../utils/seo';

export const metadata: Metadata = buildPageMetadata({
  title: 'Peta Wisata Interaktif Malang Raya',
  description:
    'Jelajahi peta wisata Malang, Batu, dan Bromo dengan rute jalan nyata serta pilih armada Sahabat Holiday langsung via WhatsApp 0823 4371 7712.',
  path: '/peta-wisata',
  keywords: [
    'Peta wisata Malang Raya',
    'Wisata Kota Batu Malang',
    'Rute wisata Bromo Malang',
    'Travel wisata Malang Sahabat Holiday',
  ],
});

export default function PetaWisataPage() {
  const breadcrumbJsonLd = buildBreadcrumbJsonLd([
    { name: 'Home', path: '/' },
    { name: 'Peta Wisata', path: '/peta-wisata' },
  ]);
  const destinationsJsonLd = buildTourismDestinationsJsonLd(DESTINATIONS);

  return (
    <>
      <script
        type="application/ld+json"
        dangerouslySetInnerHTML={{ __html: JSON.stringify(breadcrumbJsonLd) }}
      />
      <script
        type="application/ld+json"
        dangerouslySetInnerHTML={{ __html: JSON.stringify(destinationsJsonLd) }}
      />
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
