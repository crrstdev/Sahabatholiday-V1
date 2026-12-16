export interface SiteConfig {
  companyName: string;
  shortName: string;
  tagline: string;
  whatsappNumber: string;
  whatsappDisplay: string;
  email: string;
  address: string;
  city: string;
  website: string;
  instagramUrl: string;
  instagramHandle: string;
  facebookUrl: string;
  facebookHandle: string;
  operatingHours: string;
  operatingHoursDetail: string;
  googleMapsUrl: string;
  googleMapsEmbedUrl: string;
  priceNoticeTitle: string;
  priceNoticeDescription: string;
}

export const SITE_CONFIG: SiteConfig = {
  companyName: 'Sahabat Holiday',
  shortName: 'Sahabat Holiday',
  tagline: 'Teman Terbaik Perjalanan Anda',
  // Format internasional tanpa tanda '+' untuk WhatsApp Click to Chat API (https://wa.me/NOMOR)
  whatsappNumber: '6282343717712',
  whatsappDisplay: '0823 4371 7712',
  email: 'reservasi@sahabatholiday.id',
  address: 'Jl. Soekarno-Hatta No. 88, Lowokwaru, Kota Malang, Jawa Timur 65141',
  city: 'Malang Raya',
  website: 'https://sahabatholiday.id',
  instagramUrl: 'https://instagram.com/sahabatholiday',
  instagramHandle: '@sahabatholiday',
  facebookUrl: 'https://facebook.com/sahabatholiday',
  facebookHandle: 'Sahabat Holiday',
  operatingHours: 'Senin – Minggu · 06.00 – 22.00 WIB',
  operatingHoursDetail:
    'Layanan reservasi WhatsApp aktif setiap hari, penjemputan darurat & bandara 24 jam sesuai jadwal kesepakatan.',
  googleMapsUrl: 'https://maps.google.com/?q=Jalan+Soekarno+Hatta+Malang+Jawa+Timur',
  googleMapsEmbedUrl:
    'https://www.google.com/maps?q=Jalan+Soekarno+Hatta+Malang&output=embed',
  priceNoticeTitle: 'Hubungi Kami untuk Informasi Harga',
  priceNoticeDescription:
    'Harga rental menyesuaikan tujuan perjalanan, durasi pemakaian, dan kebutuhan pelanggan.',
};
