import rawDestinations from './destinations.json';
import type {
  DestinationCategoryId,
  DestinationRegion,
  MarkerAnimationType,
  MarkerColorTheme,
} from './destinationCategories';

export interface TourismDestination {
  id: string;
  name: string;
  region: Exclude<DestinationRegion, 'Semua Wilayah'>;
  district: string;
  category: Exclude<DestinationCategoryId, 'semua'>;
  categoryLabel: string;
  colorTheme: MarkerColorTheme;
  animationType: MarkerAnimationType;
  isFeatured: boolean;
  lat: number;
  lng: number;
  image: string;
  imageAlt: string;
  shortDescription: string;
  recommendedVehicle: string;
}

export const DESTINATIONS: TourismDestination[] = rawDestinations as TourismDestination[];

export const DEFAULT_TRIP_IDS = [
  'kayutangan-heritage',
  'jatim-park-2',
  'museum-angkut',
  'paralayang-gunung-banyak',
];
