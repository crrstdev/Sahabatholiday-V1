import type { TourismDestination } from '../data/destinations';

export interface RouteResult {
  status: 'idle' | 'loading' | 'success' | 'unavailable';
  coordinates: [number, number][]; // [lat, lng] pairs from real OSRM road geometry
  distanceKm: number | null;
  durationMinutes: number | null;
  errorMessage?: string;
}

export function formatDistanceKm(distanceMeters: number): number {
  return Math.round((distanceMeters / 1000) * 10) / 10;
}

export function formatDurationMinutes(durationSeconds: number): number {
  return Math.max(1, Math.round(durationSeconds / 60));
}

export function formatDurationReadable(totalMinutes: number): string {
  if (totalMinutes < 60) {
    return `${totalMinutes} menit`;
  }
  const hours = Math.floor(totalMinutes / 60);
  const mins = totalMinutes % 60;
  return mins === 0 ? `${hours} jam` : `${hours} jam ${mins} menit`;
}

export function buildOsrmRouteUrl(waypoints: Pick<TourismDestination, 'lat' | 'lng'>[]): string {
  const coordsParam = waypoints.map((wp) => `${wp.lng},${wp.lat}`).join(';');
  return `https://router.project-osrm.org/route/v1/driving/${coordsParam}?overview=full&geometries=geojson`;
}

export async function fetchRoadRoute(
  waypoints: Pick<TourismDestination, 'lat' | 'lng'>[],
  signal?: AbortSignal
): Promise<RouteResult> {
  if (waypoints.length < 2) {
    return {
      status: 'idle',
      coordinates: [],
      distanceKm: null,
      durationMinutes: null,
    };
  }

  try {
    const url = buildOsrmRouteUrl(waypoints);
    const response = await fetch(url, { signal });

    if (!response.ok) {
      return {
        status: 'unavailable',
        coordinates: [],
        distanceKm: null,
        durationMinutes: null,
        errorMessage: 'Layanan rute jalan OSRM sedang sibuk. Daftar destinasi tetap dapat dipesan.',
      };
    }

    const data = (await response.json()) as {
      code?: string;
      routes?: Array<{
        distance: number;
        duration: number;
        geometry?: { coordinates?: [number, number][] };
      }>;
    };

    const route = data.routes?.[0];
    const geoCoords = route?.geometry?.coordinates;

    if (data.code !== 'Ok' || !route || !geoCoords || geoCoords.length === 0) {
      return {
        status: 'unavailable',
        coordinates: [],
        distanceKm: null,
        durationMinutes: null,
        errorMessage: 'Rute jalan tidak ditemukan oleh layanan routing.',
      };
    }

    // Convert GeoJSON [lng, lat] to Leaflet [lat, lng]
    const latLngCoordinates: [number, number][] = geoCoords.map(([lng, lat]) => [lat, lng]);

    return {
      status: 'success',
      coordinates: latLngCoordinates,
      distanceKm: formatDistanceKm(route.distance),
      durationMinutes: formatDurationMinutes(route.duration),
    };
  } catch (err) {
    if (err instanceof Error && err.name === 'AbortError') {
      throw err;
    }
    return {
      status: 'unavailable',
      coordinates: [],
      distanceKm: null,
      durationMinutes: null,
      errorMessage:
        'Rute jalan dari OSRM tidak dapat dimuat saat ini. Anda tetap dapat memesan rute destinasi ini via WhatsApp.',
    };
  }
}
