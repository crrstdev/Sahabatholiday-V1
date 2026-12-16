'use client';

import { useState } from 'react';
import { VEHICLES, VEHICLE_CATEGORIES, type VehicleCategoryId } from '../data/vehicles';
import VehicleCard from './VehicleCard';

export default function FleetCatalogClient() {
  const [selectedCategory, setSelectedCategory] = useState<VehicleCategoryId>('all');

  const filteredVehicles =
    selectedCategory === 'all'
      ? VEHICLES
      : VEHICLES.filter((v) => v.categoryId === selectedCategory);

  return (
    <div>
      {/* Segmented Category Filter Controls */}
      <div className="flex flex-col gap-4 border-b border-slate-200 pb-6 sm:flex-row sm:items-center sm:justify-between">
        <div
          role="tablist"
          aria-label="Filter kategori armada"
          className="flex flex-wrap items-center gap-2"
        >
          {VEHICLE_CATEGORIES.map((category) => {
            const isActive = selectedCategory === category.id;
            return (
              <button
                key={category.id}
                type="button"
                role="tab"
                aria-selected={isActive}
                onClick={() => setSelectedCategory(category.id)}
                className={`min-h-[40px] rounded-lg px-4 py-2 text-xs font-semibold transition-colors whitespace-nowrap focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#F5B700] ${
                  isActive
                    ? 'bg-[#0A2540] text-white'
                    : 'bg-slate-100 text-slate-700 hover:bg-slate-200 hover:text-[#0A2540]'
                }`}
              >
                {category.label}
              </button>
            );
          })}
        </div>

        <p className="text-xs font-medium text-slate-500 tabular-nums">
          Menampilkan {filteredVehicles.length} unit armada tersedia
        </p>
      </div>

      {/* Vehicle Grid */}
      <div className="mt-8 grid grid-cols-1 gap-6 sm:grid-cols-2 lg:grid-cols-4">
        {filteredVehicles.map((vehicle) => (
          <VehicleCard key={vehicle.id} vehicle={vehicle} variant="light" />
        ))}
      </div>
    </div>
  );
}
