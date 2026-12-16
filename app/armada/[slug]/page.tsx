import type { Metadata } from 'next';
import { notFound } from 'next/navigation';
import VehicleDetailClient from '../../../components/VehicleDetailClient';
import { VEHICLES, getVehicleBySlug } from '../../../data/vehicles';
import {
  buildBreadcrumbJsonLd,
  buildPageMetadata,
  buildVehicleServiceJsonLd,
} from '../../../utils/seo';

interface PageProps {
  params: Promise<{ slug: string }>;
}

export function generateStaticParams() {
  return VEHICLES.map((vehicle) => ({
    slug: vehicle.slug,
  }));
}

export async function generateMetadata({ params }: PageProps): Promise<Metadata> {
  const { slug } = await params;
  const vehicle = getVehicleBySlug(slug);

  if (!vehicle) {
    return {
      title: 'Armada Tidak Ditemukan',
    };
  }

  return buildPageMetadata({
    title: `Sewa ${vehicle.name} Malang Raya`,
    description: `Sewa ${vehicle.name} Malang Raya kapasitas ${vehicle.capacity} di Sahabat Holiday. Armada terawat & nyaman. Hubungi WhatsApp 0823 4371 7712.`,
    path: `/armada/${vehicle.slug}`,
    keywords: [
      `Sewa ${vehicle.name} Malang`,
      `Rental ${vehicle.name} Malang Raya`,
      `${vehicle.name} Sahabat Holiday`,
      'Rental mobil Malang',
    ],
  });
}

export default async function VehicleDetailPage({ params }: PageProps) {
  const { slug } = await params;
  const vehicle = getVehicleBySlug(slug);

  if (!vehicle) {
    notFound();
  }

  const serviceJsonLd = buildVehicleServiceJsonLd(vehicle);
  const breadcrumbJsonLd = buildBreadcrumbJsonLd([
    { name: 'Home', path: '/' },
    { name: 'Armada', path: '/armada' },
    { name: vehicle.name, path: `/armada/${vehicle.slug}` },
  ]);

  return (
    <>
      <script
        type="application/ld+json"
        dangerouslySetInnerHTML={{ __html: JSON.stringify(serviceJsonLd) }}
      />
      <script
        type="application/ld+json"
        dangerouslySetInnerHTML={{ __html: JSON.stringify(breadcrumbJsonLd) }}
      />
      <VehicleDetailClient vehicle={vehicle} />
    </>
  );
}
