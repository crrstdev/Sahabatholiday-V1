import test from 'node:test';
import assert from 'node:assert/strict';
import {
  sanitizeWhatsAppNumber,
  isValidIndonesianPhone,
  buildWhatsAppUrl,
  generateVehicleInquiryMessage,
  validateBookingForm,
  validateContactForm,
  generateTourismTripMessage,
  type BookingFormInput,
} from './whatsapp';

test('sanitizeWhatsAppNumber normalizes leading 0 to 62 and strips formatting', () => {
  assert.equal(sanitizeWhatsAppNumber('0823 4371 7712'), '6282343717712');
  assert.equal(sanitizeWhatsAppNumber('+62 823-4371-7712'), '6282343717712');
});

test('isValidIndonesianPhone checks digit bounds', () => {
  assert.equal(isValidIndonesianPhone('082343717712'), true);
  assert.equal(isValidIndonesianPhone('12345'), false);
});

test('generateVehicleInquiryMessage formats exact required template with vehicle name', () => {
  const msg = generateVehicleInquiryMessage({
    vehicleName: 'Toyota Hiace',
    fullName: 'Budi Santoso',
    departureDate: '2026-07-10',
    returnDate: '2026-07-12',
    pickupLocation: 'Stasiun Malang',
    destination: 'Gunung Bromo & Batu',
    passengers: '10',
  });

  assert.match(msg, /Kendaraan: Toyota Hiace/);
  assert.match(msg, /Nama: Budi Santoso/);
  assert.match(msg, /Tanggal penggunaan: 2026-07-10/);
  assert.match(msg, /Tanggal pengembalian: 2026-07-12/);
  assert.match(msg, /Lokasi penjemputan: Stasiun Malang/);
  assert.match(msg, /Tujuan perjalanan: Gunung Bromo & Batu/);
  assert.match(msg, /Jumlah penumpang: 10/);
  assert.match(msg, /Mohon informasi ketersediaan kendaraan dan harga rental\. Terima kasih\./);
});

test('buildWhatsAppUrl encodes message cleanly to wa.me URL using centralized Sahabat Holiday number', () => {
  const defaultUrl = buildWhatsAppUrl('Halo Toyota Avanza');
  assert.equal(defaultUrl, 'https://wa.me/6282343717712?text=Halo%20Toyota%20Avanza');
  const formattedUrl = buildWhatsAppUrl('Halo Toyota Hiace', '0823 4371 7712');
  assert.equal(formattedUrl, 'https://wa.me/6282343717712?text=Halo%20Toyota%20Hiace');
});

test('validateBookingForm rejects empty required fields and invalid return date', () => {
  const emptyInput: BookingFormInput = {
    fullName: '',
    whatsapp: '123',
    vehicle: '',
    departureDate: '2026-08-15',
    returnDate: '2026-08-10',
    pickupLocation: '',
    destination: '',
    passengers: '0',
  };

  const errors = validateBookingForm(emptyInput);
  assert.ok(errors.fullName);
  assert.ok(errors.whatsapp);
  assert.ok(errors.vehicle);
  assert.ok(errors.returnDate);
  assert.ok(errors.pickupLocation);
  assert.ok(errors.destination);
  assert.ok(errors.passengers);
});

test('validateBookingForm passes for complete valid booking input', () => {
  const validInput: BookingFormInput = {
    fullName: 'Siti Aminah',
    whatsapp: '082398765432',
    vehicle: 'Isuzu Elf Long',
    departureDate: '2026-08-15',
    returnDate: '2026-08-17',
    pickupLocation: 'Bandara Juanda Surabaya',
    destination: 'Kota Wisata Batu',
    passengers: '16',
    notes: 'Butuh penjemputan pukul 08.00 WIB',
  };

  const errors = validateBookingForm(validInput);
  assert.deepEqual(errors, {});
});

test('validateContactForm validates all contact inputs', () => {
  const invalid = validateContactForm({
    name: 'A',
    whatsapp: 'abc',
    subject: '',
    message: 'Hi',
  });
  assert.ok(invalid.name);
  assert.ok(invalid.whatsapp);
  assert.ok(invalid.subject);
  assert.ok(invalid.message);

  const valid = validateContactForm({
    name: 'Hendra Wijaya',
    whatsapp: '081345678901',
    subject: 'Sewa Hiace Rombongan',
    message: 'Ingin menanyakan ketersediaan untuk perjalanan wisata keluarga ke Bromo.',
  });
  assert.deepEqual(valid, {});
});

test('generateTourismTripMessage formats ordered Malang Raya destinations for WhatsApp', () => {
  const msg = generateTourismTripMessage({
    vehicle: 'Toyota Hiace',
    travelDate: '2026-09-12',
    passengers: '12',
    pickupLocation: 'Stasiun Malang',
    destinations: [
      'Kayutangan Heritage',
      'Jatim Park 2',
      'Museum Angkut',
      'Paralayang Gunung Banyak',
    ],
  });

  assert.match(msg, /Halo, saya ingin memesan kendaraan untuk wisata Malang Raya\./);
  assert.match(msg, /Kendaraan: Toyota Hiace/);
  assert.match(msg, /1\. Kayutangan Heritage/);
  assert.match(msg, /2\. Jatim Park 2/);
  assert.match(msg, /3\. Museum Angkut/);
  assert.match(msg, /4\. Paralayang Gunung Banyak/);
  assert.match(msg, /Mohon informasi ketersediaan kendaraan dan penawaran harga\./);
});

