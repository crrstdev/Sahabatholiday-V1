import type { MetadataRoute } from 'next';
import { SITE_CONFIG } from '../config/site';

export default function robots(): MetadataRoute.Robots {
  const baseUrl = process.env.APP_URL || SITE_CONFIG.website;
  return {
    rules: {
      userAgent: '*',
      allow: '/',
    },
    sitemap: `${baseUrl}/sitemap.xml`,
  };
}
