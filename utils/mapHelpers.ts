import type { DestinationCategoryId, DestinationRegion } from '../data/destinationCategories';
import type { TourismDestination } from '../data/destinations';

export const MALANG_RAYA_CENTER: [number, number] = [-8.02, 112.61];
export const MALANG_RAYA_DEFAULT_ZOOM = 10;

export function filterDestinations(
  destinations: TourismDestination[],
  params: {
    category: DestinationCategoryId;
    region: DestinationRegion;
    searchQuery: string;
  }
): TourismDestination[] {
  const query = params.searchQuery.trim().toLowerCase();

  return destinations.filter((dest) => {
    const matchesCategory = params.category === 'semua' || dest.category === params.category;
    const matchesRegion =
      params.region === 'Semua Wilayah' || dest.region === params.region;
    const matchesSearch =
      query.length === 0 ||
      dest.name.toLowerCase().includes(query) ||
      dest.district.toLowerCase().includes(query) ||
      dest.region.toLowerCase().includes(query) ||
      dest.categoryLabel.toLowerCase().includes(query);

    return matchesCategory && matchesRegion && matchesSearch;
  });
}

export interface DestinationCluster {
  id: string;
  lat: number;
  lng: number;
  items: TourismDestination[];
}

/**
 * Simple deterministic spatial clustering when zoomed out (zoom <= 10)
 * so dense urban areas like Kota Malang & Kota Batu group cleanly without external peer-dep conflicts.
 */
export function clusterDestinations(
  destinations: TourismDestination[],
  zoom: number,
  tripDestinationIds: string[]
): DestinationCluster[] {
  if (zoom >= 11 || destinations.length <= 6) {
    return destinations.map((item) => ({
      id: item.id,
      lat: item.lat,
      lng: item.lng,
      items: [item],
    }));
  }

  const thresholdDeg = zoom <= 9 ? 0.085 : 0.045;
  const clusters: DestinationCluster[] = [];

  for (const dest of destinations) {
    // Never cluster destinations currently in the active Trip Planner sequence
    if (tripDestinationIds.includes(dest.id)) {
      clusters.push({
        id: dest.id,
        lat: dest.lat,
        lng: dest.lng,
        items: [dest],
      });
      continue;
    }

    const existing = clusters.find(
      (c) =>
        c.items.every((item) => !tripDestinationIds.includes(item.id)) &&
        Math.abs(c.lat - dest.lat) <= thresholdDeg &&
        Math.abs(c.lng - dest.lng) <= thresholdDeg
    );

    if (existing) {
      existing.items.push(dest);
      existing.lat =
        existing.items.reduce((acc, cur) => acc + cur.lat, 0) / existing.items.length;
      existing.lng =
        existing.items.reduce((acc, cur) => acc + cur.lng, 0) / existing.items.length;
    } else {
      clusters.push({
        id: `cluster-${dest.id}`,
        lat: dest.lat,
        lng: dest.lng,
        items: [dest],
      });
    }
  }

  return clusters;
}

export function buildGoogleMapsLink(lat: number, lng: number, label?: string): string {
  const query = label ? `${lat},${lng} (${label})` : `${lat},${lng}`;
  return `https://www.google.com/maps/search/?api=1&query=${encodeURIComponent(query)}`;
}
