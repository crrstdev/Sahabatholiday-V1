import type { Metadata } from 'next';
import { Plus_Jakarta_Sans, DM_Sans } from 'next/font/google';
import './globals.css';
import Navbar from '../components/Navbar';
import Footer from '../components/Footer';
import WhatsAppFloatingButton from '../components/WhatsAppFloatingButton';
import MotionProvider from '../components/MotionProvider';
import { SITE_CONFIG } from '../config/site';
import { VEHICLES } from '../data/vehicles';
import { buildLocalBusinessGraphJsonLd, getBaseUrl } from '../utils/seo';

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

const baseUrl = getBaseUrl();

const DEFAULT_TITLE = 'Sahabat Holiday – Rental Mobil & Travel Malang Raya';
const DEFAULT_DESCRIPTION =
  'Rental mobil & travel Malang Raya terpercaya bersama Sahabat Holiday. Tersedia Toyota Hiace, Avanza, Brio & Elf Long. Hubungi WhatsApp 0823 4371 7712.';

export const metadata: Metadata = {
  metadataBase: new URL(baseUrl),
  title: {
    default: DEFAULT_TITLE,
    template: `%s | ${SITE_CONFIG.companyName}`,
  },
  description: DEFAULT_DESCRIPTION,
  applicationName: SITE_CONFIG.companyName,
  authors: [{ name: SITE_CONFIG.companyName, url: baseUrl }],
  creator: SITE_CONFIG.companyName,
  publisher: SITE_CONFIG.companyName,
  category: 'Travel & Transportation',
  keywords: [
    'Sahabat Holiday',
    'Sahabat Holiday Malang',
    'Rental mobil Malang',
    'Rental mobil Malang Raya',
    'Sewa mobil Malang',
    'Sewa Hiace Malang',
    'Rental Hiace Malang',
    'Sewa Avanza Malang',
    'Rental Brio Malang',
    'Sewa Elf Long Malang',
    'Travel Malang Batu Bromo',
    'Carter mobil Bandara Juanda Malang',
  ],
  robots: {
    index: true,
    follow: true,
    googleBot: {
      index: true,
      follow: true,
      'max-image-preview': 'large',
      'max-snippet': -1,
      'max-video-preview': -1,
    },
  },
  icons: {
    icon: [
      { url: '/icon.png', type: 'image/png' },
      { url: '/favicon.ico', sizes: 'any' },
    ],
    apple: [{ url: '/apple-icon.png', type: 'image/png' }],
  },
  manifest: '/manifest.webmanifest',
  alternates: {
    canonical: '/',
    languages: {
      'id-ID': '/',
    },
  },
  openGraph: {
    type: 'website',
    locale: 'id_ID',
    siteName: SITE_CONFIG.companyName,
    url: baseUrl,
    title: DEFAULT_TITLE,
    description: DEFAULT_DESCRIPTION,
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
    title: DEFAULT_TITLE,
    description: DEFAULT_DESCRIPTION,
    images: ['/images/og-hero.jpg'],
  },
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  const jsonLd = buildLocalBusinessGraphJsonLd(VEHICLES);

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
