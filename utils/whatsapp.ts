import { SITE_CONFIG } from '../config/site';

export interface BookingFormInput {
  fullName: string;
  whatsapp: string;
  vehicle: string;
  departureDate: string;
  returnDate: string;
  pickupLocation: string;
  destination: string;
  passengers: string;
  notes?: string;
}

export interface ContactFormInput {
  name: string;
  whatsapp: string;
  subject: string;
  message: string;
}

export type ValidationErrors<T> = Partial<Record<keyof T, string>>;

export function sanitizeWhatsAppNumber(rawNumber: string): string {
  const digits = rawNumber.replace(/\D/g, '');
  if (digits.startsWith('0')) {
    return `62${digits.slice(1)}`;
  }
  return digits;
}

export function isValidIndonesianPhone(rawPhone: string): boolean {
  const digits = rawPhone.replace(/\D/g, '');
  return digits.length >= 9 && digits.length <= 15;
}

export function buildWhatsAppUrl(message: string, phoneNumber: string = SITE_CONFIG.whatsappNumber): string {
  const cleanNumber = sanitizeWhatsAppNumber(phoneNumber);
  return `https://wa.me/${cleanNumber}?text=${encodeURIComponent(message)}`;
}

export function generateVehicleInquiryMessage(params: {
  vehicleName: string;
  fullName?: string;
  departureDate?: string;
  returnDate?: string;
  pickupLocation?: string;
  destination?: string;
  passengers?: string;
  notes?: string;
}): string {
  const lines = [
    'Halo, saya ingin menanyakan informasi rental kendaraan.',
    `Kendaraan: ${params.vehicleName.trim()}`,
    `Nama: ${params.fullName?.trim() || ''}`,
    `Tanggal penggunaan: ${params.departureDate?.trim() || ''}`,
    `Tanggal pengembalian: ${params.returnDate?.trim() || ''}`,
    `Lokasi penjemputan: ${params.pickupLocation?.trim() || ''}`,
    `Tujuan perjalanan: ${params.destination?.trim() || ''}`,
    `Jumlah penumpang: ${params.passengers?.trim() || ''}`,
  ];

  if (params.notes && params.notes.trim().length > 0) {
    lines.push(`Catatan tambahan: ${params.notes.trim()}`);
  }

  lines.push('Mohon informasi ketersediaan kendaraan dan harga rental. Terima kasih.');

  return lines.join('\n');
}

export function generateServiceInquiryMessage(serviceTitle: string): string {
  return [
    'Halo, saya ingin menanyakan informasi layanan rental mobil & travel.',
    `Layanan yang diminati: ${serviceTitle.trim()}`,
    'Mohon informasi ketersediaan jadwal dan estimasi biaya sesuai kebutuhan perjalanan kami. Terima kasih.',
  ].join('\n');
}

export function validateBookingForm(input: BookingFormInput): ValidationErrors<BookingFormInput> {
  const errors: ValidationErrors<BookingFormInput> = {};

  if (!input.fullName.trim() || input.fullName.trim().length < 2) {
    errors.fullName = 'Mohon masukkan nama lengkap Anda (minimal 2 karakter).';
  }

  if (!input.whatsapp.trim()) {
    errors.whatsapp = 'Nomor WhatsApp wajib diisi.';
  } else if (!isValidIndonesianPhone(input.whatsapp)) {
    errors.whatsapp = 'Masukkan nomor WhatsApp yang valid (9–15 digit angka).';
  }

  if (!input.vehicle.trim()) {
    errors.vehicle = 'Pilih kendaraan yang ingin Anda gunakan.';
  }

  if (!input.departureDate.trim()) {
    errors.departureDate = 'Tanggal keberangkatan wajib dipilih.';
  }

  if (!input.returnDate.trim()) {
    errors.returnDate = 'Tanggal pengembalian wajib dipilih.';
  } else if (input.departureDate && input.returnDate < input.departureDate) {
    errors.returnDate = 'Tanggal pengembalian tidak boleh sebelum tanggal keberangkatan.';
  }

  if (!input.pickupLocation.trim()) {
    errors.pickupLocation = 'Lokasi penjemputan wajib diisi.';
  }

  if (!input.destination.trim()) {
    errors.destination = 'Tujuan perjalanan wajib diisi.';
  }

  const passengerCount = Number(input.passengers);
  if (!input.passengers.trim() || Number.isNaN(passengerCount) || passengerCount < 1 || passengerCount > 30) {
    errors.passengers = 'Masukkan jumlah penumpang yang valid (1–30 orang).';
  }

  return errors;
}

export function validateContactForm(input: ContactFormInput): ValidationErrors<ContactFormInput> {
  const errors: ValidationErrors<ContactFormInput> = {};

  if (!input.name.trim() || input.name.trim().length < 2) {
    errors.name = 'Nama wajib diisi (minimal 2 karakter).';
  }

  if (!input.whatsapp.trim()) {
    errors.whatsapp = 'Nomor WhatsApp wajib diisi.';
  } else if (!isValidIndonesianPhone(input.whatsapp)) {
    errors.whatsapp = 'Masukkan nomor WhatsApp yang valid (9–15 digit angka).';
  }

  if (!input.subject.trim()) {
    errors.subject = 'Topik pertanyaan wajib diisi.';
  }

  if (!input.message.trim() || input.message.trim().length < 8) {
    errors.message = 'Mohon tuliskan detail pesan Anda (minimal 8 karakter).';
  }

  return errors;
}

export function generateContactMessage(input: ContactFormInput): string {
  return [
    `Halo Admin ${SITE_CONFIG.companyName}, saya ingin menghubungi melalui halaman Kontak.`,
    `Nama: ${input.name.trim()}`,
    `Nomor WhatsApp: ${input.whatsapp.trim()}`,
    `Keperluan: ${input.subject.trim()}`,
    `Pesan: ${input.message.trim()}`,
  ].join('\n');
}

export interface TourismTripWhatsAppInput {
  vehicle?: string;
  travelDate?: string;
  passengers?: string;
  pickupLocation?: string;
  destinations: string[];
}

export function generateTourismTripMessage(input: TourismTripWhatsAppInput): string {
  const destinationLines =
    input.destinations.length > 0
      ? input.destinations.map((name, idx) => `${idx + 1}. ${name}`).join('\n')
      : '1. Konsultasi Rute Wisata Malang Raya';

  return [
    'Halo, saya ingin memesan kendaraan untuk wisata Malang Raya.',
    '',
    `Kendaraan: ${input.vehicle?.trim() || ''}`,
    `Tanggal perjalanan: ${input.travelDate?.trim() || ''}`,
    `Jumlah penumpang: ${input.passengers?.trim() || ''}`,
    `Lokasi penjemputan: ${input.pickupLocation?.trim() || ''}`,
    '',
    'Daftar destinasi:',
    '',
    destinationLines,
    '',
    'Mohon informasi ketersediaan kendaraan dan penawaran harga.',
  ].join('\n');
}

