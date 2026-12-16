import test from 'node:test';
import assert from 'node:assert/strict';
import { DESTINATIONS } from '../data/destinations';
import {
  filterDestinations,
  clusterDestinations,
  buildGoogleMapsLink,
} from './mapHelpers';
import {
  formatDistanceKm,
  formatDurationMinutes,
  formatDurationReadable,
  buildOsrmRouteUrl,
} from './routeHelpers';

test('filterDestinations filters by category, region, and search query', () => {
  const pantaiKab = filterDestinations(DESTINATIONS, {
    category: 'pantai',
    region: 'Kabupaten Malang',
    searchQuery: '',
  });
  assert.ok(pantaiKab.length >= 2);
  assert.ok(pantaiKab.every((d) => d.category === 'pantai' && d.region === 'Kabupaten Malang'));

  const searchMuseum = filterDestinations(DESTINATIONS, {
    category: 'semua',
    region: 'Semua Wilayah',
    searchQuery: 'museum angkut',
  });
  assert.equal(searchMuseum.length, 1);
  assert.equal(searchMuseum[0].id, 'museum-angkut');
});

test('clusterDestinations groups nearby markers at low zoom but keeps active trip destinations unclustered', () => {
  const tripIds = ['kayutangan-heritage', 'jatim-park-2'];
  const clustersLowZoom = clusterDestinations(DESTINATIONS, 9, tripIds);
  assert.ok(clustersLowZoom.length < DESTINATIONS.length);
  assert.ok(clustersLowZoom.some((c) => c.items.length === 1 && c.items[0].id === 'kayutangan-heritage'));

  const unclusteredHighZoom = clusterDestinations(DESTINATIONS, 12, tripIds);
  assert.equal(unclusteredHighZoom.length, DESTINATIONS.length);
});

test('buildGoogleMapsLink creates valid Google Maps search URL', () => {
  const url = buildGoogleMapsLink(-7.8788, 112.5197, 'Museum Angkut');
  assert.ok(url.startsWith('https://www.google.com/maps/search/?api=1&query='));
  assert.match(url, /Museum%20Angkut/);
});

test('routeHelpers format distance, duration, and OSRM URL properly', () => {
  assert.equal(formatDistanceKm(23450), 23.5);
  assert.equal(formatDurationMinutes(3900), 65);
  assert.equal(formatDurationReadable(65), '1 jam 5 menit');
  assert.equal(formatDurationReadable(45), '45 menit');

  const osrmUrl = buildOsrmRouteUrl([
    { lat: -7.9774, lng: 112.6305 },
    { lat: -7.8889, lng: 112.5295 },
  ]);
  assert.equal(
    osrmUrl,
    'https://router.project-osrm.org/route/v1/driving/112.6305,-7.9774;112.5295,-7.8889?overview=full&geometries=geojson'
  );
});
