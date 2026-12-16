'use client';

import {
  DESTINATION_CATEGORIES,
  MARKER_COLOR_STYLES,
  type DestinationCategoryId,
} from '../../data/destinationCategories';

interface MapFiltersProps {
  selectedCategory: DestinationCategoryId;
  onSelectCategory: (category: DestinationCategoryId) => void;
}

export default function MapFilters({ selectedCategory, onSelectCategory }: MapFiltersProps) {
  return (
    <div className="space-y-3">
      {/* Horizontal Scrollable Category Filter Tabs */}
      <div
        role="tablist"
        aria-label="Filter kategori destinasi wisata"
        className="flex items-center gap-2 overflow-x-auto pb-1 scrollbar-none"
      >
        {DESTINATION_CATEGORIES.map((cat) => {
          const isActive = selectedCategory === cat.id;
          const colorHex = MARKER_COLOR_STYLES[cat.colorTheme].hex;
          return (
            <button
              key={cat.id}
              type="button"
              role="tab"
              aria-selected={isActive}
              onClick={() => onSelectCategory(cat.id)}
              className={`inline-flex min-h-[40px] shrink-0 items-center gap-2 rounded-lg px-3.5 py-2 text-xs font-semibold transition-colors whitespace-nowrap focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#F5B700] ${
                isActive
                  ? 'bg-[#0A2540] text-white shadow-sm'
                  : 'border border-slate-200 bg-white text-slate-700 hover:bg-slate-50 hover:text-[#0A2540]'
              }`}
            >
              {cat.id !== 'semua' && (
                <span
                  aria-hidden="true"
                  className="h-2.5 w-2.5 shrink-0 rounded-full"
                  style={{ backgroundColor: colorHex }}
                />
              )}
              <span>{cat.label}</span>
            </button>
          );
        })}
      </div>

      {/* Compact Color Legend (Unboxed typographic markers) */}
      <div className="flex flex-wrap items-center gap-x-4 gap-y-1 text-[11px] text-slate-600">
        <span className="font-semibold text-[#0A2540]">Warna Marker:</span>
        {Object.entries(MARKER_COLOR_STYLES).map(([key, meta]) => (
          <span key={key} className="inline-flex items-center gap-1.5 whitespace-nowrap">
            <span
              aria-hidden="true"
              className="h-2.5 w-2.5 rounded-full"
              style={{ backgroundColor: meta.hex }}
            />
            <span>{meta.label}</span>
          </span>
        ))}
      </div>
    </div>
  );
}
