'use client';

import { memo } from 'react';
import L from 'leaflet';
import { Marker, Popup } from 'react-leaflet';
import { MARKER_COLOR_STYLES } from '../../data/destinationCategories';
import type { TourismDestination } from '../../data/destinations';
import type { DestinationCluster } from '../../utils/mapHelpers';
import MapPopup from './MapPopup';

interface MapMarkersProps {
  clusters: DestinationCluster[];
  activeDestinationId: string | null;
  tripDestinationIds: string[];
  onSelectDestination: (dest: TourismDestination) => void;
  onToggleTripDestination: (dest: TourismDestination) => void;
  onZoomToCluster: (lat: number, lng: number) => void;
}

function buildDestinationDivIcon(
  dest: TourismDestination,
  isActive: boolean,
  tripOrder: number | null
): L.DivIcon {
  const colorMeta = MARKER_COLOR_STYLES[dest.colorTheme];
  const animClass = `tm-anim-${dest.animationType}`;
  const activeClass = isActive ? 'tm-marker-active' : '';
  const innerLabel = tripOrder !== null ? String(tripOrder) : '';

  return L.divIcon({
    className: '',
    iconSize: [34, 34],
    iconAnchor: [17, 17],
    popupAnchor: [0, -18],
    html: `
      <div class="tm-marker-wrapper ${animClass} ${activeClass}" aria-label="${dest.name}">
        <span class="tm-marker-ring" style="background-color: ${colorMeta.ringRgba};"></span>
        <span class="tm-marker-core" style="background-color: ${
          tripOrder !== null ? '#0A2540' : colorMeta.hex
        };">
          ${innerLabel}
        </span>
      </div>
    `,
  });
}

function buildClusterDivIcon(count: number): L.DivIcon {
  return L.divIcon({
    className: '',
    iconSize: [36, 36],
    iconAnchor: [18, 18],
    html: `<div class="tm-marker-cluster">${count}</div>`,
  });
}

const MapMarkers = memo(function MapMarkers({
  clusters,
  activeDestinationId,
  tripDestinationIds,
  onSelectDestination,
  onToggleTripDestination,
  onZoomToCluster,
}: MapMarkersProps) {
  return (
    <>
      {clusters.map((cluster) => {
        if (cluster.items.length > 1) {
          return (
            <Marker
              key={cluster.id}
              position={[cluster.lat, cluster.lng]}
              icon={buildClusterDivIcon(cluster.items.length)}
              eventHandlers={{
                click: () => onZoomToCluster(cluster.lat, cluster.lng),
              }}
            />
          );
        }

        const dest = cluster.items[0];
        const isActive = dest.id === activeDestinationId;
        const tripIdx = tripDestinationIds.indexOf(dest.id);
        const tripOrder = tripIdx >= 0 ? tripIdx + 1 : null;

        return (
          <Marker
            key={dest.id}
            position={[dest.lat, dest.lng]}
            icon={buildDestinationDivIcon(dest, isActive, tripOrder)}
            zIndexOffset={isActive ? 900 : tripOrder !== null ? 600 : 100}
            eventHandlers={{
              click: () => onSelectDestination(dest),
            }}
          >
            <Popup>
              <MapPopup
                destination={dest}
                tripOrder={tripOrder}
                onToggleTrip={() => onToggleTripDestination(dest)}
              />
            </Popup>
          </Marker>
        );
      })}
    </>
  );
});

export default MapMarkers;
