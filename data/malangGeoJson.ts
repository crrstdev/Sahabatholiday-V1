import type { FeatureCollection, Polygon } from 'geojson';

export interface RegionBoundaryProps {
  id: string;
  name: string;
  color: string;
  fillColor: string;
}

export const MALANG_RAYA_BOUNDARIES: FeatureCollection<Polygon, RegionBoundaryProps> = {
  type: 'FeatureCollection',
  features: [
    {
      type: 'Feature',
      properties: {
        id: 'kab-malang',
        name: 'Kabupaten Malang',
        color: '#0A2540',
        fillColor: '#0A2540',
      },
      geometry: {
        type: 'Polygon',
        coordinates: [
          [
            [112.35, -7.76],
            [112.56, -7.73],
            [112.74, -7.76],
            [112.92, -7.94],
            [112.91, -8.25],
            [112.78, -8.46],
            [112.48, -8.45],
            [112.34, -8.28],
            [112.33, -7.98],
            [112.35, -7.76],
          ],
        ],
      },
    },
    {
      type: 'Feature',
      properties: {
        id: 'kota-batu',
        name: 'Kota Batu',
        color: '#16a34a',
        fillColor: '#16a34a',
      },
      geometry: {
        type: 'Polygon',
        coordinates: [
          [
            [112.46, -7.76],
            [112.58, -7.76],
            [112.59, -7.89],
            [112.55, -7.94],
            [112.46, -7.91],
            [112.45, -7.83],
            [112.46, -7.76],
          ],
        ],
      },
    },
    {
      type: 'Feature',
      properties: {
        id: 'kota-malang',
        name: 'Kota Malang',
        color: '#F5B700',
        fillColor: '#F5B700',
      },
      geometry: {
        type: 'Polygon',
        coordinates: [
          [
            [112.58, -7.91],
            [112.68, -7.91],
            [112.69, -8.03],
            [112.6, -8.04],
            [112.57, -7.97],
            [112.58, -7.91],
          ],
        ],
      },
    },
  ],
};

export interface DistrictLabel {
  id: string;
  name: string;
  region: string;
  lat: number;
  lng: number;
}

export const KECAMATAN_LABELS: DistrictLabel[] = [
  { id: 'klojen', name: 'Kec. Klojen', region: 'Kota Malang', lat: -7.977, lng: 112.628 },
  { id: 'lowokwaru', name: 'Kec. Lowokwaru', region: 'Kota Malang', lat: -7.944, lng: 112.615 },
  { id: 'blimbing', name: 'Kec. Blimbing', region: 'Kota Malang', lat: -7.945, lng: 112.652 },
  { id: 'batu', name: 'Kec. Batu', region: 'Kota Batu', lat: -7.875, lng: 112.525 },
  { id: 'bumiaji', name: 'Kec. Bumiaji', region: 'Kota Batu', lat: -7.825, lng: 112.532 },
  { id: 'pujon', name: 'Kec. Pujon', region: 'Kabupaten Malang', lat: -7.855, lng: 112.465 },
  { id: 'lawang', name: 'Kec. Lawang', region: 'Kabupaten Malang', lat: -7.833, lng: 112.692 },
  { id: 'singosari', name: 'Kec. Singosari', region: 'Kabupaten Malang', lat: -7.892, lng: 112.668 },
  { id: 'tumpang', name: 'Kec. Tumpang', region: 'Kabupaten Malang', lat: -8.003, lng: 112.762 },
  { id: 'poncokusumo', name: 'Kec. Poncokusumo', region: 'Kabupaten Malang', lat: -8.032, lng: 112.82 },
  { id: 'kepanjen', name: 'Kec. Kepanjen', region: 'Kabupaten Malang', lat: -8.13, lng: 112.572 },
  { id: 'bantur', name: 'Kec. Bantur', region: 'Kabupaten Malang', lat: -8.352, lng: 112.565 },
];
