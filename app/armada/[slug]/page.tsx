import type { Metadata } from 'next';
import { notFound } from 'next/navigation';
import VehicleDetailClient from '../../../components/VehicleDetailClient';
import { VEHICLES, getVehicleBySlug } from '../../../data/vehicles';
import { SITE_CONFIG } from '../../../config/site';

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

  return {
    title: `Rental ${vehicle.name} Malang – Kapasitas ${vehicle.capacity}`,
    description: `${vehicle.shortDescription} Pesan sewa ${vehicle.name} di ${SITE_CONFIG.city} langsung melalui WhatsApp tanpa login.`,
    alternates: {
      canonical: `/armada/${vehicle.slug}`,
    },
  };
}

export default async function VehicleDetailPage({ params }: PageProps) {
  const { slug } = await params;
  const vehicle = getVehicleBySlug(slug);

  if (!vehicle) {
    notFound();
  }

  return <VehicleDetailClient vehicle={vehicle} />;
}
