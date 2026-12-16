'use client';

import {
  Plus,
  Minus,
  LocateFixed,
  Maximize2,
  Minimize2,
  RotateCcw,
  Layers,
} from 'lucide-react';

interface MapControlsProps {
  onZoomIn: () => void;
  onZoomOut: () => void;
  onLocateUser: () => void;
  onResetView: () => void;
  onToggleFullscreen: () => void;
  isFullscreen: boolean;
  showBoundaries: boolean;
  onToggleBoundaries: () => void;
  locatingUser: boolean;
}

export default function MapControls({
  onZoomIn,
  onZoomOut,
  onLocateUser,
  onResetView,
  onToggleFullscreen,
  isFullscreen,
  showBoundaries,
  onToggleBoundaries,
  locatingUser,
}: MapControlsProps) {
  const btnClass =
    'flex h-10 w-10 items-center justify-center bg-white text-[#0A2540] transition-colors hover:bg-slate-100 focus-visible:outline-2 focus-visible:outline-[#F5B700] disabled:opacity-50';

  return (
    <div
      aria-label="Kontrol Peta"
      className="absolute top-3 right-3 z-[400] flex flex-col gap-2"
    >
      {/* Zoom In / Out Group */}
      <div className="flex flex-col divide-y divide-slate-200 overflow-hidden rounded-lg border border-slate-200 shadow-md">
        <button
          type="button"
          onClick={onZoomIn}
          aria-label="Perbesar peta"
          title="Zoom In"
          className={btnClass}
        >
          <Plus className="h-4 w-4" aria-hidden="true" />
        </button>
        <button
          type="button"
          onClick={onZoomOut}
          aria-label="Perkecil peta"
          title="Zoom Out"
          className={btnClass}
        >
          <Minus className="h-4 w-4" aria-hidden="true" />
        </button>
      </div>

      {/* Location, Reset, Boundaries, Fullscreen Group */}
      <div className="flex flex-col divide-y divide-slate-200 overflow-hidden rounded-lg border border-slate-200 shadow-md">
        <button
          type="button"
          onClick={onLocateUser}
          disabled={locatingUser}
          aria-label="Lokasi saya"
          title="Temukan Lokasi Saya"
          className={btnClass}
        >
          <LocateFixed
            className={`h-4 w-4 ${locatingUser ? 'animate-spin text-[#F5B700]' : ''}`}
            aria-hidden="true"
          />
        </button>
        <button
          type="button"
          onClick={onResetView}
          aria-label="Reset posisi peta"
          title="Reset Posisi Peta Malang Raya"
          className={btnClass}
        >
          <RotateCcw className="h-4 w-4" aria-hidden="true" />
        </button>
        <button
          type="button"
          onClick={onToggleBoundaries}
          aria-label={showBoundaries ? 'Sembunyikan batas wilayah' : 'Tampilkan batas wilayah'}
          aria-pressed={showBoundaries}
          title="Batas Wilayah & Kecamatan"
          className={`${btnClass} ${showBoundaries ? 'bg-[#0A2540] text-[#F5B700] hover:bg-[#13385E]' : ''}`}
        >
          <Layers className="h-4 w-4" aria-hidden="true" />
        </button>
        <button
          type="button"
          onClick={onToggleFullscreen}
          aria-label={isFullscreen ? 'Keluar layar penuh' : 'Peta layar penuh'}
          title={isFullscreen ? 'Keluar Fullscreen' : 'Fullscreen Map'}
          className={btnClass}
        >
          {isFullscreen ? (
            <Minimize2 className="h-4 w-4" aria-hidden="true" />
          ) : (
            <Maximize2 className="h-4 w-4" aria-hidden="true" />
          )}
        </button>
      </div>
    </div>
  );
}
