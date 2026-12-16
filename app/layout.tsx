import type { Metadata } from 'next';
import { Plus_Jakarta_Sans, DM_Sans } from 'next/font/google';
import './globals.css';
import Navbar from '../components/Navbar';
import Footer from '../components/Footer';
import WhatsAppFloatingButton from '../components/WhatsAppFloatingButton';
import MotionProvider from '../components/MotionProvider';
import { SITE_CONFIG } from '../config/site';

const plusJakarta = Plus_Jakarta_Sans({
  subsets: ['latin'],
  weight: ['500', '600', '700', '800'],
  variable: '--font-jakarta',
  display: 'swap',
});

const dmSans = DM_Sans({
  subsets: ['latin'],
  weight: ['400', '500', '600', '700'],
  variable: '--font-dm-sans',
  display: 'swap',
});

const baseUrl = process.env.APP_URL || SITE_CONFIG.website;

export const metadata: Metadata = {
  metadataBase: new URL(baseUrl),
  title: {
    default: `${SITE_CONFIG.companyName} – ${SITE_CONFIG.tagline} | Rental Mobil & Travel Malang Raya`,
    template: `%s | ${SITE_CONFIG.companyName}`,
  },
  description:
    'Sahabat Holiday – Teman Terbaik Perjalanan Anda. Layanan rental mobil & travel Malang Raya dengan Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long. Hubungi WhatsApp 0823 4371 7712.',
  keywords: [
    'Sahabat Holiday',
    'Sahabat Holiday Malang',
    'Rental mobil Malang Raya',
    'Sewa mobil Malang',
    'Rental Hiace Malang',
    'Rental Avanza Malang',
    'Rental Brio Malang',
    'Rental Elf Long Malang',
    'Travel Malang Raya',
    'Sewa mobil Bromo Batu',
  ],
  icons: {
    icon: [
      { url: '/icon.png', type: 'image/png' },
      { url: '/favicon.ico', sizes: 'any' },
    ],
    apple: [{ url: '/apple-icon.png', type: 'image/png' }],
  },
  alternates: {
    canonical: '/',
  },
  openGraph: {
    type: 'website',
    locale: 'id_ID',
    siteName: SITE_CONFIG.companyName,
    title: `${SITE_CONFIG.companyName} – ${SITE_CONFIG.tagline}`,
    description:
      'Rental mobil & travel Malang Raya dengan armada Toyota Hiace, Avanza, Honda Brio, dan Isuzu Elf Long. Hubungi WhatsApp 0823 4371 7712 untuk informasi harga.',
    images: [
      {
        url: '/images/og-hero.jpg',
        width: 1200,
        height: 675,
        alt: `${SITE_CONFIG.companyName} – ${SITE_CONFIG.tagline}`,
      },
    ],
  },
  twitter: {
    card: 'summary_large_image',
    title: `${SITE_CONFIG.companyName} – ${SITE_CONFIG.tagline}`,
    description:
      'Layanan rental mobil dan travel Malang Raya dengan armada Hiace, Avanza, Brio, dan Elf Long.',
    images: ['/images/og-hero.jpg'],
  },
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  const jsonLd = {
    '@context': 'https://schema.org',
    '@type': ['LocalBusiness', 'AutoRental'],
    name: SITE_CONFIG.companyName,
    slogan: SITE_CONFIG.tagline,
    description:
      'Sahabat Holiday melayani rental mobil dan travel di Malang Raya dengan pilihan armada Toyota Hiace, Toyota Avanza, Honda Brio, dan Isuzu Elf Long.',
    url: baseUrl,
    telephone: `+${SITE_CONFIG.whatsappNumber}`,
    email: SITE_CONFIG.email,
    logo: `${baseUrl}/images/sahabat-holiday-logo.png`,
    image: `${baseUrl}/images/og-hero.jpg`,
    address: {
      '@type': 'PostalAddress',
      streetAddress: 'Jl. Soekarno-Hatta No. 88, Lowokwaru',
      addressLocality: 'Malang',
      addressRegion: 'Jawa Timur',
      postalCode: '65141',
      addressCountry: 'ID',
    },
    areaServed: ['Malang Raya', 'Kota Malang', 'Kota Batu', 'Kabupaten Malang', 'Bromo'],
    openingHours: 'Mo-Su 06:00-22:00',
    sameAs: [SITE_CONFIG.instagramUrl, SITE_CONFIG.facebookUrl],
  };

  return (
    <html lang="id" className={`${plusJakarta.variable} ${dmSans.variable}`}>
      <body className="min-h-screen flex flex-col bg-white text-slate-900" suppressHydrationWarning>
        <script
          type="application/ld+json"
          dangerouslySetInnerHTML={{ __html: JSON.stringify(jsonLd) }}
        />
        <MotionProvider>
          <Navbar />
          <main className="flex-1">{children}</main>
          <Footer />
          <WhatsAppFloatingButton />
        </MotionProvider>
      </body>
    </html>
  );
}
