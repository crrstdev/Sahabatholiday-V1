'use client';

import { useState, type FormEvent } from 'react';
import { MessageCircle, CheckCircle2, AlertCircle } from 'lucide-react';
import { VEHICLES } from '../data/vehicles';
import { SITE_CONFIG } from '../config/site';
import {
  buildWhatsAppUrl,
  generateVehicleInquiryMessage,
  validateBookingForm,
  type BookingFormInput,
  type ValidationErrors,
} from '../utils/whatsapp';

interface BookingFormProps {
  defaultVehicle?: string;
  compact?: boolean;
}

export default function BookingForm({ defaultVehicle = 'Toyota Hiace', compact = false }: BookingFormProps) {
  const [form, setForm] = useState<BookingFormInput>({
    fullName: '',
    whatsapp: '',
    vehicle: defaultVehicle,
    departureDate: '',
    returnDate: '',
    pickupLocation: '',
    destination: '',
    passengers: '',
    notes: '',
  });

  const [errors, setErrors] = useState<ValidationErrors<BookingFormInput>>({});
  const [submittedState, setSubmittedState] = useState<{
    message: string;
    whatsappUrl: string;
  } | null>(null);

  const handleFieldChange = (field: keyof BookingFormInput, value: string) => {
    setForm((prev) => ({ ...prev, [field]: value }));
    if (errors[field]) {
      setErrors((prev) => {
        const next = { ...prev };
        delete next[field];
        return next;
      });
    }
  };

  const handleSubmit = (e: FormEvent<HTMLFormElement>) => {
    e.preventDefault();
    const validationErrors = validateBookingForm(form);
    if (Object.keys(validationErrors).length > 0) {
      setErrors(validationErrors);
      setSubmittedState(null);
      return;
    }

    const message = generateVehicleInquiryMessage({
      vehicleName: form.vehicle,
      fullName: form.fullName,
      departureDate: form.departureDate,
      returnDate: form.returnDate,
      pickupLocation: form.pickupLocation,
      destination: form.destination,
      passengers: form.passengers,
      notes: form.notes,
    });

    const whatsappUrl = buildWhatsAppUrl(message);
    setErrors({});
    setSubmittedState({ message, whatsappUrl });

    // Trigger anchor navigation cleanly without using window.open or window.alert
    const link = document.createElement('a');
    link.href = whatsappUrl;
    link.target = '_blank';
    link.rel = 'noopener noreferrer';
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  };

  const inputBaseClass =
    'mt-1.5 block w-full rounded-lg border bg-white px-3.5 py-2.5 text-sm text-slate-900 placeholder:text-slate-400 transition-colors focus:outline-none focus:ring-2';

  return (
    <div className={compact ? '' : 'rounded-xl border border-slate-200 bg-white p-6 sm:p-8'}>
      <div className="mb-6">
        <p className="text-xs font-semibold text-[#0A2540]">Reservasi Tanpa Login</p>
        <h3 className="mt-1 font-display text-xl font-bold text-[#0A2540] sm:text-2xl">
          Formulir Permintaan Booking WhatsApp
        </h3>
        <p className="mt-1.5 text-sm text-slate-600">
          Lengkapi rencana perjalanan Anda di bawah ini. Pesan booking otomatis akan dibuat dan
          diarahkan langsung ke WhatsApp admin kami.
        </p>
      </div>

      <form onSubmit={handleSubmit} noValidate className="space-y-4">
        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
          {/* Nama Lengkap */}
          <div>
            <label htmlFor="booking-fullName" className="block text-xs font-semibold text-slate-800">
              Nama Lengkap <span className="text-red-600">*</span>
            </label>
            <input
              id="booking-fullName"
              name="fullName"
              type="text"
              value={form.fullName}
              onChange={(e) => handleFieldChange('fullName', e.target.value)}
              placeholder="Contoh: Budi Santoso"
              aria-invalid={Boolean(errors.fullName)}
              className={`${inputBaseClass} ${
                errors.fullName
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            />
            {errors.fullName && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.fullName}</span>
              </p>
            )}
          </div>

          {/* Nomor WhatsApp */}
          <div>
            <label htmlFor="booking-whatsapp" className="block text-xs font-semibold text-slate-800">
              Nomor WhatsApp <span className="text-red-600">*</span>
            </label>
            <input
              id="booking-whatsapp"
              name="whatsapp"
              type="tel"
              value={form.whatsapp}
              onChange={(e) => handleFieldChange('whatsapp', e.target.value)}
              placeholder="Contoh: 082343717712"
              aria-invalid={Boolean(errors.whatsapp)}
              className={`${inputBaseClass} ${
                errors.whatsapp
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            />
            {errors.whatsapp && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.whatsapp}</span>
              </p>
            )}
          </div>
        </div>

        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
          {/* Pilihan Kendaraan */}
          <div>
            <label htmlFor="booking-vehicle" className="block text-xs font-semibold text-slate-800">
              Pilihan Kendaraan <span className="text-red-600">*</span>
            </label>
            <select
              id="booking-vehicle"
              name="vehicle"
              value={form.vehicle}
              onChange={(e) => handleFieldChange('vehicle', e.target.value)}
              aria-invalid={Boolean(errors.vehicle)}
              className={`${inputBaseClass} ${
                errors.vehicle
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            >
              {VEHICLES.map((v) => (
                <option key={v.id} value={v.name}>
                  {v.name} ({v.capacity})
                </option>
              ))}
            </select>
            {errors.vehicle && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.vehicle}</span>
              </p>
            )}
          </div>

          {/* Jumlah Penumpang */}
          <div>
            <label htmlFor="booking-passengers" className="block text-xs font-semibold text-slate-800">
              Jumlah Penumpang <span className="text-red-600">*</span>
            </label>
            <input
              id="booking-passengers"
              name="passengers"
              type="number"
              min={1}
              max={30}
              value={form.passengers}
              onChange={(e) => handleFieldChange('passengers', e.target.value)}
              placeholder="Contoh: 10"
              aria-invalid={Boolean(errors.passengers)}
              className={`${inputBaseClass} tabular-nums ${
                errors.passengers
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            />
            {errors.passengers && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.passengers}</span>
              </p>
            )}
          </div>
        </div>

        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
          {/* Tanggal Keberangkatan */}
          <div>
            <label htmlFor="booking-departureDate" className="block text-xs font-semibold text-slate-800">
              Tanggal Keberangkatan <span className="text-red-600">*</span>
            </label>
            <input
              id="booking-departureDate"
              name="departureDate"
              type="date"
              value={form.departureDate}
              onChange={(e) => handleFieldChange('departureDate', e.target.value)}
              aria-invalid={Boolean(errors.departureDate)}
              className={`${inputBaseClass} tabular-nums ${
                errors.departureDate
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            />
            {errors.departureDate && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.departureDate}</span>
              </p>
            )}
          </div>

          {/* Tanggal Pengembalian */}
          <div>
            <label htmlFor="booking-returnDate" className="block text-xs font-semibold text-slate-800">
              Tanggal Pengembalian <span className="text-red-600">*</span>
            </label>
            <input
              id="booking-returnDate"
              name="returnDate"
              type="date"
              value={form.returnDate}
              onChange={(e) => handleFieldChange('returnDate', e.target.value)}
              aria-invalid={Boolean(errors.returnDate)}
              className={`${inputBaseClass} tabular-nums ${
                errors.returnDate
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            />
            {errors.returnDate && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.returnDate}</span>
              </p>
            )}
          </div>
        </div>

        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
          {/* Lokasi Penjemputan */}
          <div>
            <label htmlFor="booking-pickupLocation" className="block text-xs font-semibold text-slate-800">
              Lokasi Penjemputan <span className="text-red-600">*</span>
            </label>
            <input
              id="booking-pickupLocation"
              name="pickupLocation"
              type="text"
              value={form.pickupLocation}
              onChange={(e) => handleFieldChange('pickupLocation', e.target.value)}
              placeholder="Contoh: Stasiun Malang / Hotel / Bandara Juanda"
              aria-invalid={Boolean(errors.pickupLocation)}
              className={`${inputBaseClass} ${
                errors.pickupLocation
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            />
            {errors.pickupLocation && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.pickupLocation}</span>
              </p>
            )}
          </div>

          {/* Tujuan Perjalanan */}
          <div>
            <label htmlFor="booking-destination" className="block text-xs font-semibold text-slate-800">
              Tujuan Perjalanan <span className="text-red-600">*</span>
            </label>
            <input
              id="booking-destination"
              name="destination"
              type="text"
              value={form.destination}
              onChange={(e) => handleFieldChange('destination', e.target.value)}
              placeholder="Contoh: Gunung Bromo & Kota Wisata Batu"
              aria-invalid={Boolean(errors.destination)}
              className={`${inputBaseClass} ${
                errors.destination
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            />
            {errors.destination && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.destination}</span>
              </p>
            )}
          </div>
        </div>

        {/* Catatan Tambahan */}
        <div>
          <label htmlFor="booking-notes" className="block text-xs font-semibold text-slate-800">
            Catatan Tambahan (Opsional)
          </label>
          <textarea
            id="booking-notes"
            name="notes"
            rows={2}
            value={form.notes}
            onChange={(e) => handleFieldChange('notes', e.target.value)}
            placeholder="Jam penjemputan, permintaan baby seat, atau informasi itinerary singkat"
            className={`${inputBaseClass} border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15`}
          />
        </div>

        <div className="flex flex-col gap-3 pt-2 sm:flex-row sm:items-center sm:justify-between">
          <p className="text-xs text-slate-500">
            {SITE_CONFIG.priceNoticeTitle} · {SITE_CONFIG.priceNoticeDescription}
          </p>
          <button
            type="submit"
            className="inline-flex min-h-[48px] items-center justify-center gap-2 rounded-lg bg-[#0A2540] px-6 py-3 text-sm font-bold text-white transition-colors hover:bg-[#13385E] whitespace-nowrap shrink-0 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#F5B700]"
          >
            <MessageCircle className="h-4 w-4 text-[#F5B700]" aria-hidden="true" />
            <span>Kirim Permintaan Booking</span>
          </button>
        </div>
      </form>

      {/* Confirmation State & Generated WhatsApp Message Preview */}
      {submittedState && (
        <div
          role="status"
          aria-live="polite"
          className="mt-6 rounded-xl border border-emerald-200 bg-emerald-50/70 p-5"
        >
          <div className="flex items-start gap-3">
            <CheckCircle2 className="mt-0.5 h-5 w-5 shrink-0 text-emerald-700" aria-hidden="true" />
            <div className="flex-1 space-y-3">
              <div>
                <h4 className="text-sm font-bold text-emerald-950">
                  Pesan Booking WhatsApp Siap Dikirim
                </h4>
                <p className="mt-0.5 text-xs text-emerald-800">
                  Jika WhatsApp belum terbuka otomatis, klik tombol di bawah untuk mengirim pesan
                  langsung ke admin kami ({SITE_CONFIG.whatsappDisplay}).
                </p>
              </div>
              <pre className="whitespace-pre-wrap rounded-lg border border-emerald-200 bg-white p-3.5 font-sans text-xs leading-relaxed text-slate-800">
                {submittedState.message}
              </pre>
              <a
                href={submittedState.whatsappUrl}
                target="_blank"
                rel="noopener noreferrer"
                className="inline-flex min-h-[44px] items-center gap-2 rounded-lg bg-[#F5B700] px-5 py-2.5 text-xs font-bold text-[#0A2540] transition-colors hover:bg-[#e0a800]"
              >
                <MessageCircle className="h-4 w-4" aria-hidden="true" />
                <span>Lanjutkan ke WhatsApp Admin</span>
              </a>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
