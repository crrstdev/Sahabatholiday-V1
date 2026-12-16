import type { StaticImageData } from 'next/image';
import heroRentalImg from '../src/assets/images/hero_rental_malang_1797400968233.jpg';
import hiaceImg from '../src/assets/images/fleet_toyota_hiace_1797400969638.jpg';
import avanzaImg from '../src/assets/images/fleet_toyota_avanza_1797400970287.jpg';
import brioImg from '../src/assets/images/fleet_honda_brio_1797400969538.jpg';
import elfLongImg from '../src/assets/images/fleet_isuzu_elf_long_1797400969344.jpg';
import cabinInteriorImg from '../src/assets/images/travel_cabin_interior_1797400969925.jpg';

export type VehicleCategoryId = 'all' | 'minibus' | 'mpv' | 'city-car' | 'rombongan';

export interface VehicleGalleryItem {
  id: string;
  src: StaticImageData;
  alt: string;
  caption: string;
}

export interface Vehicle {
  id: string;
  slug: string;
  name: string;
  category: string;
  categoryId: Exclude<VehicleCategoryId, 'all'>;
  capacity: string;
  capacityNumber: number;
  transmission: string;
  fuel: string;
  luggage: string;
  mainImage: StaticImageData;
  mainImageAlt: string;
  gallery: VehicleGalleryItem[];
  facilities: string[];
  shortDescription: string;
  fullDescription: string;
  idealRoutes: string[];
  routeStops: string[];
  terms: string[];
}

export const VEHICLE_CATEGORIES: { id: VehicleCategoryId; label: string }[] = [
  { id: 'all', label: 'Semua Armada' },
  { id: 'minibus', label: 'Toyota Hiace' },
  { id: 'mpv', label: 'Toyota Avanza' },
  { id: 'city-car', label: 'Honda Brio' },
  { id: 'rombongan', label: 'Isuzu Elf Long' },
];

export const VEHICLES: Vehicle[] = [
  {
    id: 'hiace',
    slug: 'toyota-hiace',
    name: 'Toyota Hiace',
    category: 'Minibus Eksekutif',
    categoryId: 'minibus',
    capacity: '14–15 Penumpang',
    capacityNumber: 15,
    transmission: 'Manual / Executive',
    fuel: 'Diesel Hemat & Bertenaga',
    luggage: 'Bagasi Kabin Luas (12–15 Koper)',
    mainImage: hiaceImg,
    mainImageAlt: 'Rental Hiace Malang eksterior putih bersih siap antar jemput wisata',
    gallery: [
      {
        id: 'hiace-ext',
        src: hiaceImg,
        alt: 'Tampak depan dan samping Toyota Hiace armada rental mobil Malang',
        caption: 'Eksterior bersih terawat untuk perjalanan keluarga besar & korporat',
      },
      {
        id: 'hiace-int',
        src: cabinInteriorImg,
        alt: 'Interior kabin luas Toyota Hiace dengan kursi reclining untuk travel Malang',
        caption: 'Kabin tinggi dengan legroom lega dan AC merata hingga baris belakang',
      },
      {
        id: 'hiace-route',
        src: heroRentalImg,
        alt: 'Perjalanan travel Malang menuju Gunung Bromo menggunakan armada eksekutif',
        caption: 'Siap melayani rute Malang, Batu, Bromo, dan lintas kota Jawa Timur',
      },
    ],
    facilities: [
      'AC Ceiling Ducting Dingin Merata',
      'Kursi Reclining Seat Ergonomis',
      'Audio & Hiburan Multimedia',
      'Port Charger USB di Setiap Baris',
      'Suspensi Nyaman Perjalanan Jauh',
      'Driver Berpengalaman & Ramah',
    ],
    shortDescription:
      'Minibus premium berkapasitas hingga 15 penumpang dengan kabin lega untuk wisata keluarga, tamu VIP, dan perjalanan dinas.',
    fullDescription:
      'Toyota Hiace menjadi pilihan utama layanan rental Hiace Malang bagi rombongan keluarga, tamu perusahaan, maupun wisata eksekutif ke Bromo dan Batu. Desain kabin beratap tinggi memudahkan pergerakan di dalam kendaraan, dipadukan dengan suspensi stabil dan pendingin kabin yang merata di setiap baris kursi.',
    idealRoutes: ['Malang – Gunung Bromo', 'Kota Wisata Batu', 'Bandara Juanda – Malang', 'Tour Jawa & Bali'],
    routeStops: ['Pool Soekarno-Hatta', 'Stasiun Malang', 'Kota Wisata Batu', 'Bromo Sunrise', 'Bandara Juanda'],
    terms: [
      'Tersedia layanan dengan sopir profesional berpengalaman rute Malang & Jawa Timur.',
      'Ketersediaan unit dipastikan setelah konfirmasi jadwal melalui WhatsApp admin.',
      'Kondisi unit selalu dicek kelayakan mesin, ban, dan kebersihan kabin sebelum berangkat.',
      'Penyesuaian titik jemput (bandara, stasiun, hotel, atau rumah) tanpa ribet.',
    ],
  },
  {
    id: 'avanza',
    slug: 'toyota-avanza',
    name: 'Toyota Avanza',
    category: 'MPV Keluarga',
    categoryId: 'mpv',
    capacity: '6–7 Penumpang',
    capacityNumber: 7,
    transmission: 'Manual / Automatic',
    fuel: 'Bensin Efisien',
    luggage: '4–5 Koper Sedang',
    mainImage: avanzaImg,
    mainImageAlt: 'Rental Avanza Malang warna abu-abu metalik siap untuk perjalanan keluarga',
    gallery: [
      {
        id: 'avanza-ext',
        src: avanzaImg,
        alt: 'Toyota Avanza armada sewa mobil Malang di jalur wisata Batu',
        caption: 'Unit Toyota Avanza terbaru yang tangguh di tanjakan Batu maupun jalan tol',
      },
      {
        id: 'avanza-route',
        src: heroRentalImg,
        alt: 'Armada travel Malang melintasi jalur pegunungan Jawa Timur',
        caption: 'Nyaman untuk perjalanan keluarga, antar jemput bandara, dan agenda bisnis',
      },
      {
        id: 'avanza-int',
        src: cabinInteriorImg,
        alt: 'Suasana kabin bersih dan rapi armada rental mobil Malang',
        caption: 'Kabin bersih bebas asap rokok dengan pendingin udara ganda',
      },
    ],
    facilities: [
      'AC Double Blower Sejuk',
      'Kabin 3 Baris Fleksibel',
      'Head Unit Bluetooth & USB',
      'Kursi ISOFIX Ramah Anak',
      'Opsi Dengan Sopir atau Lepas Kunci',
      'Perawatan Berkala Bengkel Resmi',
    ],
    shortDescription:
      'MPV serbaguna andalan keluarga dan eksekutif untuk mobilitas di Malang Raya, Batu, hingga antar jemput Bandara Juanda.',
    fullDescription:
      'Layanan rental Avanza Malang kami menghadirkan unit generasi terbaru yang lincah menembus lalu lintas perkotaan sekaligus nyaman di rute pegunungan Batu dan Pujon. Sangat ideal untuk liburan keluarga kecil, perjalanan kerja, atau antar jemput bandara dengan bagasi fleksibel.',
    idealRoutes: ['City Tour Malang', 'Wisata Keluarga Batu', 'Drop Bandara Abdulrachman Saleh', 'Bandara Juanda Surabaya'],
    routeStops: ['Pool Soekarno-Hatta', 'Bandara Abd. Saleh', 'Jatim Park Batu', 'Pantai Malang Selatan'],
    terms: [
      'Tersedia pilihan sewa dengan sopir maupun lepas kunci (sesuai persyaratan verifikasi).',
      'Durasi pemakaian fleksibel untuk harian, mingguan, hingga kontrak bulanan perusahaan.',
      'Setiap unit diserahkan dalam kondisi bersih, wangi, dan tangki bahan bakar terukur.',
      'Konsultasi rute wisata dan penjadwalan langsung dibantu tim admin via WhatsApp.',
    ],
  },
  {
    id: 'brio',
    slug: 'honda-brio',
    name: 'Honda Brio',
    category: 'City Car',
    categoryId: 'city-car',
    capacity: '4–5 Penumpang',
    capacityNumber: 5,
    transmission: 'Automatic (CVT) / Manual',
    fuel: 'Irit Bahan Bakar',
    luggage: '2–3 Koper Kabin',
    mainImage: brioImg,
    mainImageAlt: 'Rental Brio Malang city car kompak modern di area hotel kota',
    gallery: [
      {
        id: 'brio-ext',
        src: brioImg,
        alt: 'Honda Brio RS kuning metalik armada rental mobil Malang',
        caption: 'Lincah untuk mobilitas jalanan kota Malang, kampus, dan destinasi kafe',
      },
      {
        id: 'brio-int',
        src: cabinInteriorImg,
        alt: 'Interior kabin nyaman armada sewa mobil Malang',
        caption: 'Kabin ringkas, modern, dan bersih untuk perjalanan personal maupun pasangan',
      },
      {
        id: 'brio-route',
        src: heroRentalImg,
        alt: 'Layanan travel dan sewa mobil Malang Raya',
        caption: 'Responsif dan efisien untuk kebutuhan harian maupun akhir pekan',
      },
    ],
    facilities: [
      'Transmisi Halus & Mudah Dikendarai',
      'Konsumsi BBM Sangat Efisien',
      'AC Digital Dingin',
      'Audio Touchscreen & Koneksi Smartphone',
      'Ukuran Ringkas Mudah Parkir',
      'Opsi Lepas Kunci atau Dengan Sopir',
    ],
    shortDescription:
      'City car gesit dan hemat bahan bakar untuk perjalanan personal, pasangan, mahasiswa, dan agenda kerja dalam kota Malang.',
    fullDescription:
      'Untuk kebutuhan rental Brio Malang yang praktis dan lincah, Honda Brio menawarkan kenyamanan berkendara di jalanan perkotaan yang padat maupun area parkir pusat perbelanjaan dan kuliner. Cocok untuk kunjungan kerja singkat, acara keluarga, maupun eksplorasi destinasi populer di Malang dan Batu.',
    idealRoutes: ['Pusat Kota Malang', 'Area Kampus & Bisnis', 'Kuliner & Kafe Batu', 'Stasiun Malang Kota Baru'],
    routeStops: ['Pool Soekarno-Hatta', 'Stasiun Malang', 'Kayutangan Heritage', 'Alun-Alun Batu'],
    terms: [
      'Dapat disewa dengan sopir maupun lepas kunci sesuai ketentuan dan ketersediaan unit.',
      'Wajib menunjukkan identitas resmi yang masih berlaku untuk opsi lepas kunci.',
      'Wilayah penggunaan meliputi Malang Raya dan kota tujuan sesuai kesepakatan awal.',
      'Pemesanan cepat tanpa sistem antre melalui konfirmasi WhatsApp admin.',
    ],
  },
  {
    id: 'elf-long',
    slug: 'isuzu-elf-long',
    name: 'Isuzu Elf Long',
    category: 'Microbus Rombongan',
    categoryId: 'rombongan',
    capacity: '18–19 Penumpang',
    capacityNumber: 19,
    transmission: 'Manual Heavy-Duty',
    fuel: 'Diesel Torsi Besar',
    luggage: 'Ruang Bagasi Rombongan Besar',
    mainImage: elfLongImg,
    mainImageAlt: 'Rental Elf Long Malang microbus wisata di kawasan pegunungan Jawa Timur',
    gallery: [
      {
        id: 'elf-ext',
        src: elfLongImg,
        alt: 'Isuzu Elf Long putih armada sewa kendaraan rombongan Malang',
        caption: 'Sasis panjang berkapasitas hingga 19 penumpang untuk rombongan besar',
      },
      {
        id: 'elf-int',
        src: cabinInteriorImg,
        alt: 'Interior kursi berbaris nyaman pada armada Isuzu Elf Long Malang',
        caption: 'Susunan kursi lega dengan jarak pandang luas dan AC individual',
      },
      {
        id: 'elf-route',
        src: heroRentalImg,
        alt: 'Perjalanan wisata rombongan Jawa Timur menggunakan Isuzu Elf Long',
        caption: 'Tangguh untuk jalur wisata pegunungan, pantai selatan, dan luar kota',
      },
    ],
    facilities: [
      'Kapasitas Hingga 19 Kursi Nyaman',
      'AC Ducting Per Kepala Sejuk',
      'Mikrofon & Sistem Audio Karaoke',
      'Bagasi Belakang & Rak Atas Lega',
      'Suspensi Kuat Jalur Pegunungan',
      'Sopir Spesialis Rute Rombongan',
    ],
    shortDescription:
      'Microbus berkapasitas hingga 19 kursi untuk study tour, outing kantor, ziarah, dan perjalanan wisata rombongan antar kota.',
    fullDescription:
      'Layanan rental Elf Long Malang hadir menjawab kebutuhan transportasi grup besar dalam satu kendaraan yang solid dan terkoordinasi. Dengan tenaga mesin diesel yang andal di jalur menanjak serta kabin lapang, perjalanan rombongan menuju Bromo, Pantai Tiga Warna, maupun luar kota Jawa-Bali tetap terasa nyaman.',
    idealRoutes: ['Outing & Gathering Kantor', 'Pantai Malang Selatan', 'Tour Bromo – Ijen', 'Ziarah & Study Tour'],
    routeStops: ['Pool Soekarno-Hatta', 'Pantai Balekambang', 'Kawasan Bromo', 'Surabaya / Banyuwangi'],
    terms: [
      'Disertakan pengemudi berpengalaman yang menguasai rute wisata dan medan tanjakan.',
      'Waktu penjemputan dan titik kumpul rombongan disesuaikan jadwal panitia.',
      'Kapasitas maksimal penumpang tetap memperhatikan kenyamanan dan ruang bagasi.',
      'Informasi ketersediaan tanggal dan detail penawaran dikonsultasikan via WhatsApp.',
    ],
  },
];

export function getVehicleBySlug(slug: string): Vehicle | undefined {
  return VEHICLES.find((v) => v.slug === slug);
}
