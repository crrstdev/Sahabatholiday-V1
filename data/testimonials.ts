import type { StaticImageData } from 'next/image';
import heroRentalImg from '../src/assets/images/hero_rental_malang_1797400968233.jpg';
import hiaceImg from '../src/assets/images/fleet_toyota_hiace_1797400969638.jpg';
import avanzaImg from '../src/assets/images/fleet_toyota_avanza_1797400970287.jpg';
import brioImg from '../src/assets/images/fleet_honda_brio_1797400969538.jpg';
import elfLongImg from '../src/assets/images/fleet_isuzu_elf_long_1797400969344.jpg';
import cabinInteriorImg from '../src/assets/images/travel_cabin_interior_1797400969925.jpg';

export interface TestimonialItem {
  id: string;
  name: string;
  role: string;
  organization: string;
  vehicleUsed: string;
  tripRoute: string;
  quote: string;
}

export interface FaqItem {
  id: string;
  question: string;
  answer: string;
}

export interface GalleryPhoto {
  id: string;
  src: StaticImageData;
  alt: string;
  title: string;
  location: string;
}

export const TESTIMONIALS: TestimonialItem[] = [
  {
    id: 'testi-1',
    name: 'Andi Prasetyo',
    role: 'Manajer Operasional',
    organization: 'PT Karya Mandiri Surabaya',
    vehicleUsed: 'Toyota Hiace',
    tripRoute: 'Bandara Juanda – Malang – Batu (3 Hari)',
    quote:
      'Penjemputan tim kami di Bandara Juanda berjalan sangat tepat waktu. Kabin Hiace bersih, AC dingin, dan sopirnya sangat memahami rute alternatif menuju Batu sehingga jadwal meeting kami tetap terjaga.',
  },
  {
    id: 'testi-2',
    name: 'Dewi Kartika',
    role: 'Koordinator Acara Keluarga',
    organization: 'Keluarga Besar Kartika',
    vehicleUsed: 'Isuzu Elf Long',
    tripRoute: 'Malang Kota – Kawasan Bromo – Pantai Selatan',
    quote:
      'Kami sewa Elf Long untuk 18 anggota keluarga. Dari komunikasi awal di WhatsApp sampai hari kepulangan semuanya jelas dan ramah. Tanjakan menuju Bromo dilalui dengan halus dan aman.',
  },
  {
    id: 'testi-3',
    name: 'Rizky Ramadhan',
    role: 'Konsultan Pendidikan',
    organization: 'Mitra Edukasi Brawijaya',
    vehicleUsed: 'Toyota Avanza',
    tripRoute: 'Stasiun Malang – Kampus & Kota Batu',
    quote:
      'Unit Avanza yang kami gunakan sangat terawat, wangi, dan nyaman untuk perjalanan kerja dua hari di Malang. Proses pemesanan langsung melalui WhatsApp jauh lebih praktis tanpa perlu membuat akun.',
  },
  {
    id: 'testi-4',
    name: 'Nadia Kusuma',
    role: 'Wisatawan & Fotografer',
    organization: 'Jakarta',
    vehicleUsed: 'Honda Brio',
    tripRoute: 'City Tour Malang & Kuliner Batu',
    quote:
      'Untuk perjalanan berdua keliling kafe dan pusat kota Malang, Honda Brio sangat gesit dan mudah parkir. Kondisi mobil saat diantar ke hotel benar-benar rapi dan siap jalan.',
  },
];

export const FAQS: FaqItem[] = [
  {
    id: 'faq-1',
    question: 'Bagaimana cara mengetahui informasi harga rental mobil atau travel?',
    answer:
      'Silakan klik tombol Booking WhatsApp atau Hubungi Kami yang tersedia di setiap halaman. Harga rental menyesuaikan tujuan perjalanan, durasi pemakaian, dan kebutuhan pelanggan sehingga admin kami akan memberikan penawaran terbaik yang paling sesuai dengan rencana Anda.',
  },
  {
    id: 'faq-2',
    question: 'Apakah saya harus membuat akun atau login untuk memesan kendaraan?',
    answer:
      'Tidak perlu. Seluruh pemesanan dilakukan secara langsung tanpa login dan tanpa registrasi. Cukup isi formulir pemesanan singkat atau klik tombol WhatsApp pada kendaraan pilihan Anda untuk langsung terhubung dengan admin kami.',
  },
  {
    id: 'faq-3',
    question: 'Apakah melayani antar jemput dari Bandara Juanda Surabaya atau Stasiun Malang?',
    answer:
      'Ya, kami melayani antar jemput dari dan ke Bandara Abdulrachman Saleh Malang, Bandara Internasional Juanda Surabaya, Stasiun Malang Kota Baru, serta hotel dan titik penjemputan pilihan Anda.',
  },
  {
    id: 'faq-4',
    question: 'Apakah tersedia pilihan sewa lepas kunci di Malang?',
    answer:
      'Layanan lepas kunci tersedia untuk kategori unit tertentu (seperti Honda Brio dan Toyota Avanza) sesuai ketersediaan unit serta kelengkapan syarat verifikasi identitas. Untuk Toyota Hiace dan Isuzu Elf Long disewakan bersama pengemudi berpengalaman.',
  },
  {
    id: 'faq-5',
    question: 'Kapan sebaiknya melakukan reservasi kendaraan?',
    answer:
      'Untuk perjalanan akhir pekan, musim liburan, atau pemesanan armada rombongan seperti Toyota Hiace dan Isuzu Elf Long, kami menyarankan melakukan konfirmasi minimal 3–7 hari sebelum tanggal keberangkatan agar unit pilihan Anda tersedia.',
  },
];

export const TRAVEL_GALLERY: GalleryPhoto[] = [
  {
    id: 'gal-1',
    src: heroRentalImg,
    alt: 'Perjalanan travel Malang menuju Gunung Bromo saat matahari terbit',
    title: 'Rute Wisata Bromo & Tengger',
    location: 'Jawa Timur',
  },
  {
    id: 'gal-2',
    src: hiaceImg,
    alt: 'Armada Toyota Hiace siap jemput tamu di hotel Malang',
    title: 'Layanan Tamu VIP & Resort',
    location: 'Malang & Batu',
  },
  {
    id: 'gal-3',
    src: cabinInteriorImg,
    alt: 'Interior kabin eksekutif bersih dan nyaman untuk perjalanan jarak jauh',
    title: 'Kenyamanan Kabin Eksekutif',
    location: 'Standar Kebersihan Armada',
  },
  {
    id: 'gal-4',
    src: elfLongImg,
    alt: 'Isuzu Elf Long melayani perjalanan rombongan wisata pegunungan',
    title: 'Perjalanan Rombongan Wisata',
    location: 'Highland East Java',
  },
  {
    id: 'gal-5',
    src: avanzaImg,
    alt: 'Toyota Avanza di kawasan wisata Kota Batu Malang',
    title: 'Mobilitas Keluarga & Bisnis',
    location: 'Kota Wisata Batu',
  },
  {
    id: 'gal-6',
    src: brioImg,
    alt: 'Honda Brio RS di area hotel pusat kota Malang',
    title: 'City Tour & Agenda Harian',
    location: 'Pusat Kota Malang',
  },
];
