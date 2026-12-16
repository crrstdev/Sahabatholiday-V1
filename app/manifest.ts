import type { MetadataRoute } from 'next';
import { SITE_CONFIG } from '../config/site';

export default function manifest(): MetadataRoute.Manifest {
  return {
    name: `${SITE_CONFIG.companyName} – Rental Mobil & Travel Malang Raya`,
    short_name: SITE_CONFIG.shortName,
    description:
      'Layanan rental mobil dan travel Malang Raya bersama Sahabat Holiday. Tersedia Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long.',
    start_url: '/',
    display: 'standalone',
    background_color: '#ffffff',
    theme_color: '#0A2540',
    lang: 'id',
    icons: [
      {
        src: '/icon.png',
        sizes: '512x512',
        type: 'image/png',
      },
      {
        src: '/apple-icon.png',
        sizes: '180x180',
        type: 'image/png',
      },
    ],
  };
}
