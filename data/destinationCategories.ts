export type DestinationCategoryId =
  | 'semua'
  | 'wisata-alam'
  | 'pantai'
  | 'air-terjun'
  | 'wisata-keluarga'
  | 'wisata-budaya'
  | 'wisata-pegunungan'
  | 'wisata-kota';

export type DestinationRegion = 'Semua Wilayah' | 'Kota Malang' | 'Kota Batu' | 'Kabupaten Malang';

export type MarkerColorTheme = 'hijau' | 'biru' | 'oranye' | 'ungu' | 'merah';

export type MarkerAnimationType = 'pulse' | 'glow' | 'float' | 'ripple';

export interface CategoryMeta {
  id: DestinationCategoryId;
  label: string;
  colorTheme: MarkerColorTheme;
}

export const DESTINATION_CATEGORIES: CategoryMeta[] = [
  { id: 'semua', label: 'Semua Destinasi', colorTheme: 'merah' },
  { id: 'wisata-alam', label: 'Wisata Alam', colorTheme: 'hijau' },
  { id: 'pantai', label: 'Pantai', colorTheme: 'biru' },
  { id: 'air-terjun', label: 'Air Terjun', colorTheme: 'biru' },
  { id: 'wisata-keluarga', label: 'Wisata Keluarga', colorTheme: 'oranye' },
  { id: 'wisata-budaya', label: 'Wisata Budaya', colorTheme: 'ungu' },
  { id: 'wisata-pegunungan', label: 'Wisata Pegunungan', colorTheme: 'hijau' },
  { id: 'wisata-kota', label: 'Wisata Kota', colorTheme: 'oranye' },
];

export const REGIONS: DestinationRegion[] = [
  'Semua Wilayah',
  'Kota Malang',
  'Kota Batu',
  'Kabupaten Malang',
];

export const MARKER_COLOR_STYLES: Record<
  MarkerColorTheme,
  { hex: string; ringRgba: string; label: string }
> = {
  hijau: {
    hex: '#16a34a',
    ringRgba: 'rgba(22, 163, 74, 0.38)',
    label: 'Wisata Alam & Pegunungan',
  },
  biru: {
    hex: '#0284c7',
    ringRgba: 'rgba(2, 132, 199, 0.38)',
    label: 'Wisata Air (Pantai & Air Terjun)',
  },
  oranye: {
    hex: '#ea580c',
    ringRgba: 'rgba(234, 88, 12, 0.38)',
    label: 'Wisata Keluarga & Kota',
  },
  ungu: {
    hex: '#7c3aed',
    ringRgba: 'rgba(124, 58, 237, 0.38)',
    label: 'Wisata Budaya & Sejarah',
  },
  merah: {
    hex: '#dc2626',
    ringRgba: 'rgba(220, 38, 38, 0.42)',
    label: 'Destinasi Unggulan',
  },
};
