export interface ServiceItem {
  id: string;
  number: string;
  title: string;
  shortTitle: string;
  summary: string;
  highlights: string[];
  recommendedVehicles: string[];
  iconName:
    | 'Clock'
    | 'CalendarDays'
    | 'Building2'
    | 'UserCheck'
    | 'KeyRound'
    | 'Plane'
    | 'Mountain'
    | 'Users';
}

export interface AdvantageItem {
  number: string;
  title: string;
  description: string;
}

export const SERVICES: ServiceItem[] = [
  {
    id: 'harian',
    number: '01',
    title: 'Rental Mobil Harian',
    shortTitle: 'Sewa Harian',
    summary:
      'Solusi praktis untuk kebutuhan mobilitas singkat di Malang dan Batu, mulai dari agenda keluarga, wisuda, hingga kunjungan bisnis satu hari.',
    highlights: ['Jadwal penjemputan fleksibel', 'Pilihan City Car hingga Minibus', 'Unit bersih & siap pakai'],
    recommendedVehicles: ['Honda Brio', 'Toyota Avanza', 'Toyota Hiace'],
    iconName: 'Clock',
  },
  {
    id: 'mingguan',
    number: '02',
    title: 'Rental Mobil Mingguan',
    shortTitle: 'Sewa Mingguan',
    summary:
      'Paket sewa beberapa hari hingga mingguan untuk tamu proyek, liburan panjang keluarga besar, atau kegiatan operasional tim lapangan.',
    highlights: ['Perawatan unit terpantau rutin', 'Dukungan admin responsif setiap hari', 'Penggantian unit cepat bila darurat'],
    recommendedVehicles: ['Toyota Avanza', 'Honda Brio', 'Toyota Hiace'],
    iconName: 'CalendarDays',
  },
  {
    id: 'bulanan',
    number: '03',
    title: 'Rental Mobil Bulanan',
    shortTitle: 'Sewa Bulanan',
    summary:
      'Layanan kontrak operasional kendaraan untuk instansi, perusahaan, dan ekspatriat di area Malang Raya tanpa repot biaya perawatan.',
    highlights: ['Administrasi kontrak rapi & jelas', 'Servis berkala terjadwal', 'Penyesuaian armada sesuai kebutuhan divisi'],
    recommendedVehicles: ['Toyota Avanza', 'Honda Brio'],
    iconName: 'Building2',
  },
  {
    id: 'dengan-sopir',
    number: '04',
    title: 'Rental Mobil dengan Sopir',
    shortTitle: 'Dengan Sopir',
    summary:
      'Nikmati perjalanan santai tanpa lelah menyetir bersama pengemudi profesional yang santun, tepat waktu, dan menguasai rute Jawa Timur.',
    highlights: ['Driver hafal jalur wisata & alternatif', 'Berpenampilan rapi & komunikatif', 'Aman untuk rute pegunungan & luar kota'],
    recommendedVehicles: ['Toyota Avanza', 'Toyota Hiace', 'Isuzu Elf Long'],
    iconName: 'UserCheck',
  },
  {
    id: 'lepas-kunci',
    number: '05',
    title: 'Rental Mobil Lepas Kunci',
    shortTitle: 'Lepas Kunci',
    summary:
      'Kebebasan berkendara dengan privasi penuh untuk unit tertentu (tersedia sesuai syarat verifikasi data dan ketersediaan armada).',
    highlights: ['Privasi perjalanan terjaga penuh', 'Unit matic & manual terawat', 'Proses verifikasi cepat via WhatsApp'],
    recommendedVehicles: ['Honda Brio', 'Toyota Avanza'],
    iconName: 'KeyRound',
  },
  {
    id: 'antar-jemput-bandara',
    number: '06',
    title: 'Antar Jemput Bandara & Stasiun',
    shortTitle: 'Antar Jemput Bandara',
    summary:
      'Layanan penjemputan dan pengantaran tepat waktu ke Bandara Abdulrachman Saleh Malang, Bandara Juanda Surabaya, serta Stasiun Malang.',
    highlights: ['Pantauan jadwal kedatangan pesawat/kereta', 'Penjemputan langsung di pintu kedatangan', 'Kapasitas koper terjamin'],
    recommendedVehicles: ['Toyota Avanza', 'Toyota Hiace', 'Isuzu Elf Long'],
    iconName: 'Plane',
  },
  {
    id: 'perjalanan-wisata',
    number: '07',
    title: 'Perjalanan Wisata & Travel Malang',
    shortTitle: 'Wisata Bromo & Batu',
    summary:
      'Rencanakan trip nyaman ke Gunung Bromo, Kota Wisata Batu, Pantai Malang Selatan, hingga rute wisata Jawa Timur dan Bali.',
    highlights: ['Rute wisata fleksibel sesuai itinerary Anda', 'Rekomendasi spot & waktu tempuh optimal', 'Cocok untuk keluarga maupun private trip'],
    recommendedVehicles: ['Toyota Hiace', 'Toyota Avanza', 'Isuzu Elf Long'],
    iconName: 'Mountain',
  },
  {
    id: 'sewa-rombongan',
    number: '08',
    title: 'Sewa Kendaraan Rombongan',
    shortTitle: 'Sewa Rombongan',
    summary:
      'Transportasi terpadu untuk outing kantor, study tour, kunjungan kerja, maupun acara keluarga besar menggunakan Hiace dan Elf Long.',
    highlights: ['Kapasitas 14 hingga 19 penumpang per unit', 'Bisa pesan lebih dari satu armada sekaligus', 'Koordinasi titik kumpul bersama panitia'],
    recommendedVehicles: ['Toyota Hiace', 'Isuzu Elf Long'],
    iconName: 'Users',
  },
];

export const ADVANTAGES: AdvantageItem[] = [
  {
    number: '01',
    title: 'Armada Terawat & Bersih',
    description:
      'Setiap unit menjalani pemeriksaan mesin, pengereman, AC, dan sterilisasi kabin sebelum diserahkan kepada pelanggan.',
  },
  {
    number: '02',
    title: 'Pengemudi Andal & Santun',
    description:
      'Driver berpengalaman di jalur perkotaan Malang, tanjakan Batu, hingga rute pegunungan Bromo dengan standar berkendara aman.',
  },
  {
    number: '03',
    title: 'Respon Cepat via WhatsApp',
    description:
      'Tanpa formulir berbelit atau registrasi akun. Konsultasi unit, jadwal, dan penawaran langsung terhubung ke admin kami.',
  },
  {
    number: '04',
    title: 'Fleksibel Sesuai Rencana Anda',
    description:
      'Kebutuhan harian, antar jemput bandara, hingga wisata rombongan dapat disesuaikan dengan durasi, rute, dan jumlah peserta.',
  },
];
