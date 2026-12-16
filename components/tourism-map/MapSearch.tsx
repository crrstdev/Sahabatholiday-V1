'use client';

import { useState } from 'react';
import { Search, MapPin, X } from 'lucide-react';
import { REGIONS, type DestinationRegion } from '../../data/destinationCategories';
import type { TourismDestination } from '../../data/destinations';

interface MapSearchProps {
  searchQuery: string;
  onSearchChange: (q: string) => void;
  selectedRegion: DestinationRegion;
  onRegionChange: (r: DestinationRegion) => void;
  results: TourismDestination[];
  onPickResult: (dest: TourismDestination) => void;
}

export default function MapSearch({
  searchQuery,
  onSearchChange,
  selectedRegion,
  onRegionChange,
  results,
  onPickResult,
}: MapSearchProps) {
  const [isFocused, setIsFocused] = useState(false);
  const showDropdown = isFocused && searchQuery.trim().length > 0;

  return (
    <div className="grid grid-cols-1 gap-3 sm:grid-cols-12">
      {/* Search Input with Instant Dropdown */}
      <div className="relative sm:col-span-8">
        <label htmlFor="tourism-map-search" className="sr-only">
          Cari nama destinasi wisata Malang Raya
        </label>
        <div className="relative flex items-center">
          <Search
            className="pointer-events-none absolute left-3.5 h-4 w-4 text-slate-400"
            aria-hidden="true"
          />
          <input
            id="tourism-map-search"
            type="text"
            value={searchQuery}
            onFocus={() => setIsFocused(true)}
            onBlur={() => setTimeout(() => setIsFocused(false), 180)}
            onChange={(e) => onSearchChange(e.target.value)}
            placeholder="Cari destinasi wisata (mis. Jatim Park 2, Bromo, Balekambang)..."
            className="block w-full rounded-lg border border-slate-300 bg-white py-2.5 pl-10 pr-9 text-sm text-slate-900 placeholder:text-slate-400 focus:border-[#0A2540] focus:outline-none focus:ring-2 focus:ring-[#0A2540]/15"
          />
          {searchQuery && (
            <button
              type="button"
              aria-label="Hapus pencarian"
              onClick={() => onSearchChange('')}
              className="absolute right-2.5 flex h-7 w-7 items-center justify-center rounded-md text-slate-400 hover:bg-slate-100 hover:text-slate-700"
            >
              <X className="h-4 w-4" aria-hidden="true" />
            </button>
          )}
        </div>

        {/* Instant Search Results */}
        {showDropdown && (
          <div
            role="listbox"
            aria-label="Hasil pencarian destinasi"
            className="absolute left-0 right-0 top-full z-[450] mt-1.5 max-h-64 overflow-y-auto rounded-xl border border-slate-200 bg-white py-1.5 shadow-lg"
          >
            {results.length === 0 ? (
              <p className="px-4 py-3 text-xs text-slate-500">
                Tidak ada destinasi yang cocok dengan &ldquo;{searchQuery}&rdquo;.
              </p>
            ) : (
              results.map((dest) => (
                <button
                  key={dest.id}
                  type="button"
                  role="option"
                  aria-selected={false}
                  onMouseDown={(e) => {
                    e.preventDefault();
                    onPickResult(dest);
                    setIsFocused(false);
                  }}
                  className="flex w-full items-center justify-between gap-3 px-4 py-2.5 text-left transition-colors hover:bg-slate-50"
                >
                  <div className="min-w-0">
                    <p className="truncate text-sm font-semibold text-[#0A2540]">{dest.name}</p>
                    <p className="truncate text-xs text-slate-500">
                      {dest.categoryLabel} · {dest.district}, {dest.region}
                    </p>
                  </div>
                  <MapPin className="h-4 w-4 shrink-0 text-[#F5B700]" aria-hidden="true" />
                </button>
              ))
            )}
          </div>
        )}
      </div>

      {/* Region Filter */}
      <div className="sm:col-span-4">
        <label htmlFor="tourism-region-filter" className="sr-only">
          Filter wilayah Malang Raya
        </label>
        <select
          id="tourism-region-filter"
          value={selectedRegion}
          onChange={(e) => onRegionChange(e.target.value as DestinationRegion)}
          className="block w-full rounded-lg border border-slate-300 bg-white px-3.5 py-2.5 text-sm font-medium text-slate-800 focus:border-[#0A2540] focus:outline-none focus:ring-2 focus:ring-[#0A2540]/15"
        >
          {REGIONS.map((region) => (
            <option key={region} value={region}>
              {region}
            </option>
          ))}
        </select>
      </div>
    </div>
  );
}
