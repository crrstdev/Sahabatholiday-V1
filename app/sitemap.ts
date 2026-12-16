import type { MetadataRoute } from 'next';
import { SITE_CONFIG } from '../config/site';
import { VEHICLES } from '../data/vehicles';

export default function sitemap(): MetadataRoute.Sitemap {
  const baseUrl = process.env.APP_URL || SITE_CONFIG.website;
  const lastModified = new Date();

  const staticRoutes: MetadataRoute.Sitemap = [
    {
      url: baseUrl,
      lastModified,
      changeFrequency: 'weekly',
      priority: 1.0,
    },
    {
      url: `${baseUrl}/armada`,
      lastModified,
      changeFrequency: 'weekly',
      priority: 0.9,
    },
    {
      url: `${baseUrl}/layanan`,
      lastModified,
      changeFrequency: 'monthly',
      priority: 0.85,
    },
    {
      url: `${baseUrl}/peta-wisata`,
      lastModified,
      changeFrequency: 'weekly',
      priority: 0.9,
    },
    {
      url: `${baseUrl}/tentang-kami`,
      lastModified,
      changeFrequency: 'monthly',
      priority: 0.7,
    },
    {
      url: `${baseUrl}/kontak`,
      lastModified,
      changeFrequency: 'monthly',
      priority: 0.8,
    },
  ];

  const vehicleRoutes: MetadataRoute.Sitemap = VEHICLES.map((vehicle) => ({
    url: `${baseUrl}/armada/${vehicle.slug}`,
    lastModified,
    changeFrequency: 'weekly',
    priority: 0.85,
  }));

  return [...staticRoutes, ...vehicleRoutes];
}
