import type { Metadata } from 'next';
import { SITE_CONFIG } from '../config/site';
import type { TourismDestination } from '../data/destinations';

export interface SeoFaqItem {
  question: string;
  answer: string;
}

export interface SeoVehicleItem {
  slug: string;
  name: string;
  category: string;
  capacity: string;
  shortDescription: string;
  fullDescription: string;
}

export function getBaseUrl(): string {
  const raw = process.env.APP_URL || SITE_CONFIG.website;
  return raw.replace(/\/+$/, '');
}

export function buildPageMetadata({
  title,
  description,
  path,
  keywords = [],
  ogImage = '/images/og-hero.jpg',
}: {
  title: string;
  description: string;
  path: string;
  keywords?: string[];
  ogImage?: string;
}): Metadata {
  const baseUrl = getBaseUrl();
  const normalizedPath = path.startsWith('/') ? path : `/${path}`;
  const fullUrl = normalizedPath === '/' ? baseUrl : `${baseUrl}${normalizedPath}`;

  return {
    title,
    description,
    keywords: keywords.length > 0 ? keywords : undefined,
    alternates: {
      canonical: normalizedPath,
    },
    openGraph: {
      type: 'website',
      locale: 'id_ID',
      siteName: SITE_CONFIG.companyName,
      url: fullUrl,
      title: `${title} | ${SITE_CONFIG.companyName}`,
      description,
      images: [
        {
          url: ogImage,
          width: 1200,
          height: 675,
          alt: `${title} – ${SITE_CONFIG.companyName}`,
        },
      ],
    },
    twitter: {
      card: 'summary_large_image',
      title: `${title} | ${SITE_CONFIG.companyName}`,
      description,
      images: [ogImage],
    },
  };
}

export function buildLocalBusinessGraphJsonLd(vehicles: SeoVehicleItem[]) {
  const baseUrl = getBaseUrl();

  return {
    '@context': 'https://schema.org',
    '@graph': [
      {
        '@type': ['AutoRental', 'TravelAgency', 'LocalBusiness'],
        '@id': `${baseUrl}/#organization`,
        name: SITE_CONFIG.companyName,
        alternateName: `${SITE_CONFIG.companyName} Malang`,
        slogan: SITE_CONFIG.tagline,
        description:
          'Rental mobil dan travel Malang Raya terpercaya dengan unit Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long.',
        url: baseUrl,
        telephone: `+${SITE_CONFIG.whatsappNumber}`,
        logo: {
          '@type': 'ImageObject',
          url: `${baseUrl}/images/sahabat-holiday-logo.png`,
        },
        image: `${baseUrl}/images/og-hero.jpg`,
        address: {
          '@type': 'PostalAddress',
          streetAddress: 'Jl. Soekarno-Hatta No. 88, Lowokwaru',
          addressLocality: 'Malang',
          addressRegion: 'Jawa Timur',
          postalCode: '65141',
          addressCountry: 'ID',
        },
        geo: {
          '@type': 'GeoCoordinates',
          latitude: -7.9467,
          longitude: 112.6156,
        },
        areaServed: [
          { '@type': 'City', name: 'Kota Malang' },
          { '@type': 'City', name: 'Kota Batu' },
          { '@type': 'AdministrativeArea', name: 'Kabupaten Malang' },
          { '@type': 'Place', name: 'Gunung Bromo' },
          { '@type': 'Airport', name: 'Bandara Juanda Surabaya' },
          { '@type': 'Airport', name: 'Bandara Abdulrachman Saleh Malang' },
        ],
        openingHoursSpecification: [
          {
            '@type': 'OpeningHoursSpecification',
            dayOfWeek: [
              'Monday',
              'Tuesday',
              'Wednesday',
              'Thursday',
              'Friday',
              'Saturday',
              'Sunday',
            ],
            opens: '06:00',
            closes: '22:00',
          },
        ],
        contactPoint: [
          {
            '@type': 'ContactPoint',
            telephone: `+${SITE_CONFIG.whatsappNumber}`,
            contactType: 'reservations',
            areaServed: 'ID',
            availableLanguage: ['Indonesian'],
          },
        ],
        hasOfferCatalog: {
          '@type': 'OfferCatalog',
          name: 'Armada Rental Mobil Sahabat Holiday',
          itemListElement: vehicles.map((vehicle) => ({
            '@type': 'Offer',
            itemOffered: {
              '@type': 'Service',
              name: `Rental ${vehicle.name} Malang Raya`,
              description: vehicle.shortDescription,
              url: `${baseUrl}/armada/${vehicle.slug}`,
            },
          })),
        },
        sameAs: [SITE_CONFIG.instagramUrl, SITE_CONFIG.facebookUrl],
      },
      {
        '@type': 'WebSite',
        '@id': `${baseUrl}/#website`,
        url: baseUrl,
        name: SITE_CONFIG.companyName,
        description: SITE_CONFIG.tagline,
        inLanguage: 'id-ID',
        publisher: {
          '@id': `${baseUrl}/#organization`,
        },
      },
    ],
  };
}

export function buildBreadcrumbJsonLd(items: { name: string; path: string }[]) {
  const baseUrl = getBaseUrl();

  return {
    '@context': 'https://schema.org',
    '@type': 'BreadcrumbList',
    itemListElement: items.map((item, idx) => ({
      '@type': 'ListItem',
      position: idx + 1,
      name: item.name,
      item: item.path === '/' ? baseUrl : `${baseUrl}${item.path}`,
    })),
  };
}

export function buildFaqPageJsonLd(faqs: SeoFaqItem[]) {
  return {
    '@context': 'https://schema.org',
    '@type': 'FAQPage',
    mainEntity: faqs.map((faq) => ({
      '@type': 'Question',
      name: faq.question,
      acceptedAnswer: {
        '@type': 'Answer',
        text: faq.answer,
      },
    })),
  };
}

export function buildVehicleServiceJsonLd(vehicle: SeoVehicleItem) {
  const baseUrl = getBaseUrl();

  return {
    '@context': 'https://schema.org',
    '@type': 'Service',
    name: `Sewa ${vehicle.name} Malang Raya – ${SITE_CONFIG.companyName}`,
    serviceType: `Rental ${vehicle.category} (${vehicle.capacity})`,
    description: vehicle.fullDescription,
    url: `${baseUrl}/armada/${vehicle.slug}`,
    provider: {
      '@type': 'AutoRental',
      name: SITE_CONFIG.companyName,
      telephone: `+${SITE_CONFIG.whatsappNumber}`,
    },
    areaServed: ['Kota Malang', 'Kota Batu', 'Kabupaten Malang', 'Gunung Bromo', 'Jawa Timur'],
  };
}

export function buildTourismDestinationsJsonLd(destinations: TourismDestination[]) {
  const baseUrl = getBaseUrl();

  return {
    '@context': 'https://schema.org',
    '@type': 'ItemList',
    name: 'Destinasi Wisata Malang Raya – Sahabat Holiday',
    url: `${baseUrl}/peta-wisata`,
    numberOfItems: destinations.length,
    itemListElement: destinations.map((dest, idx) => ({
      '@type': 'ListItem',
      position: idx + 1,
      item: {
        '@type': 'TouristAttraction',
        name: dest.name,
        description: dest.shortDescription,
        address: {
          '@type': 'PostalAddress',
          addressLocality: dest.district,
          addressRegion: dest.region,
          addressCountry: 'ID',
        },
        geo: {
          '@type': 'GeoCoordinates',
          latitude: dest.lat,
          longitude: dest.lng,
        },
      },
    })),
  };
}
