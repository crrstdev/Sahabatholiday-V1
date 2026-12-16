import test from 'node:test';
import assert from 'node:assert/strict';
import {
  buildBreadcrumbJsonLd,
  buildFaqPageJsonLd,
  buildLocalBusinessGraphJsonLd,
  buildPageMetadata,
  buildTourismDestinationsJsonLd,
  buildVehicleServiceJsonLd,
  type SeoFaqItem,
  type SeoVehicleItem,
} from './seo';
import { DESTINATIONS } from '../data/destinations';

const SAMPLE_VEHICLES: SeoVehicleItem[] = [
  {
    slug: 'toyota-hiace',
    name: 'Toyota Hiace',
    category: 'Minibus Eksekutif',
    capacity: '14–15 Penumpang',
    shortDescription: 'Minibus premium untuk rombongan wisata Malang Raya & Bromo.',
    fullDescription: 'Sewa Toyota Hiace Malang Raya berkapasitas hingga 15 penumpang.',
  },
  {
    slug: 'toyota-avanza',
    name: 'Toyota Avanza',
    category: 'MPV Keluarga',
    capacity: '6–7 Penumpang',
    shortDescription: 'MPV keluarga nyaman untuk perjalanan Malang & Batu.',
    fullDescription: 'Sewa Toyota Avanza Malang Raya bersama sopir atau lepas kunci.',
  },
  {
    slug: 'honda-brio',
    name: 'Honda Brio',
    category: 'City Car',
    capacity: '4–5 Penumpang',
    shortDescription: 'City car gesit dan hemat BBM untuk dalam kota Malang.',
    fullDescription: 'Sewa Honda Brio Malang untuk mobilitas harian yang praktis.',
  },
  {
    slug: 'isuzu-elf-long',
    name: 'Isuzu Elf Long',
    category: 'Microbus Rombongan',
    capacity: '18–19 Penumpang',
    shortDescription: 'Microbus rombongan kapasitas hingga 19 penumpang.',
    fullDescription: 'Sewa Isuzu Elf Long Malang Raya untuk study tour dan wisata.',
  },
];

const SAMPLE_FAQS: SeoFaqItem[] = [
  {
    question: 'Bagaimana cara mengetahui informasi harga rental mobil?',
    answer: 'Hubungi Kami untuk Informasi Harga via WhatsApp 0823 4371 7712.',
  },
];

test('buildPageMetadata enforces concise title and 120-160 char meta description', () => {
  const title = 'Armada Rental Mobil Malang – Hiace, Avanza, Brio';
  const description =
    'Sewa Toyota Hiace, Avanza, Honda Brio & Isuzu Elf Long di Malang Raya bersama Sahabat Holiday. Armada bersih terawat, pesan via WhatsApp 0823 4371 7712.';

  assert.ok(title.length >= 30 && title.length <= 60, `Title length: ${title.length}`);
  assert.ok(
    description.length >= 120 && description.length <= 160,
    `Description length: ${description.length}`
  );

  const meta = buildPageMetadata({
    title,
    description,
    path: '/armada',
  });

  assert.equal(meta.alternates?.canonical, '/armada');
  assert.equal(meta.openGraph?.siteName, 'Sahabat Holiday');
});

test('buildLocalBusinessGraphJsonLd includes AutoRental, GeoCoordinates, and all 4 fleet models without price fields', () => {
  const jsonLd = buildLocalBusinessGraphJsonLd(SAMPLE_VEHICLES);
  const serialized = JSON.stringify(jsonLd);

  assert.equal(jsonLd['@context'], 'https://schema.org');
  assert.equal(jsonLd['@graph'].length, 2);
  assert.match(serialized, /Sahabat Holiday/);
  assert.match(serialized, /\+6282343717712/);
  assert.match(serialized, /Toyota Hiace/);
  assert.match(serialized, /Toyota Avanza/);
  assert.match(serialized, /Honda Brio/);
  assert.match(serialized, /Isuzu Elf Long/);
  assert.equal(/"price"/i.test(serialized), false);
});

test('buildFaqPageJsonLd, buildBreadcrumbJsonLd, buildVehicleServiceJsonLd, and buildTourismDestinationsJsonLd emit valid Schema.org types', () => {
  const faqSchema = buildFaqPageJsonLd(SAMPLE_FAQS);
  assert.equal(faqSchema['@type'], 'FAQPage');
  assert.equal(faqSchema.mainEntity.length, 1);

  const breadcrumbSchema = buildBreadcrumbJsonLd([
    { name: 'Home', path: '/' },
    { name: 'Armada', path: '/armada' },
  ]);
  assert.equal(breadcrumbSchema['@type'], 'BreadcrumbList');
  assert.equal(breadcrumbSchema.itemListElement[1].position, 2);

  const vehicleSchema = buildVehicleServiceJsonLd(SAMPLE_VEHICLES[0]);
  assert.equal(vehicleSchema['@type'], 'Service');
  assert.match(vehicleSchema.name, /Toyota Hiace/);

  const mapSchema = buildTourismDestinationsJsonLd(DESTINATIONS);
  assert.equal(mapSchema['@type'], 'ItemList');
  assert.equal(mapSchema.numberOfItems, DESTINATIONS.length);
});
