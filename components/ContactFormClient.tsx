'use client';

import { useState, type FormEvent } from 'react';
import { MessageCircle, AlertCircle, CheckCircle2 } from 'lucide-react';
import {
  buildWhatsAppUrl,
  generateContactMessage,
  validateContactForm,
  type ContactFormInput,
  type ValidationErrors,
} from '../utils/whatsapp';
import { SITE_CONFIG } from '../config/site';

export default function ContactFormClient() {
  const [form, setForm] = useState<ContactFormInput>({
    name: '',
    whatsapp: '',
    subject: '',
    message: '',
  });

  const [errors, setErrors] = useState<ValidationErrors<ContactFormInput>>({});
  const [submitted, setSubmitted] = useState<{ message: string; url: string } | null>(null);

  const handleChange = (field: keyof ContactFormInput, value: string) => {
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
    const validationErrors = validateContactForm(form);
    if (Object.keys(validationErrors).length > 0) {
      setErrors(validationErrors);
      setSubmitted(null);
      return;
    }

    const message = generateContactMessage(form);
    const url = buildWhatsAppUrl(message);
    setErrors({});
    setSubmitted({ message, url });

    const link = document.createElement('a');
    link.href = url;
    link.target = '_blank';
    link.rel = 'noopener noreferrer';
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  };

  const inputClass =
    'mt-1.5 block w-full rounded-lg border bg-white px-3.5 py-2.5 text-sm text-slate-900 placeholder:text-slate-400 focus:outline-none focus:ring-2';

  return (
    <div className="rounded-xl border border-slate-200 bg-white p-6 sm:p-8">
      <h2 className="font-display text-xl font-bold text-[#0A2540]">Hubungi Kami</h2>
      <p className="mt-1.5 text-sm text-slate-600">
        Kirimkan pertanyaan mengenai ketersediaan armada, jadwal antar jemput, atau kebutuhan
        rombongan langsung ke WhatsApp admin kami.
      </p>

      <form onSubmit={handleSubmit} noValidate className="mt-6 space-y-4">
        <div className="grid grid-cols-1 gap-4 sm:grid-cols-2">
          <div>
            <label htmlFor="contact-name" className="block text-xs font-semibold text-slate-800">
              Nama Lengkap <span className="text-red-600">*</span>
            </label>
            <input
              id="contact-name"
              name="name"
              type="text"
              value={form.name}
              onChange={(e) => handleChange('name', e.target.value)}
              placeholder="Contoh: Hendra Wijaya"
              aria-invalid={Boolean(errors.name)}
              className={`${inputClass} ${
                errors.name
                  ? 'border-red-500 focus:ring-red-200'
                  : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
              }`}
            />
            {errors.name && (
              <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
                <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
                <span>{errors.name}</span>
              </p>
            )}
          </div>

          <div>
            <label htmlFor="contact-whatsapp" className="block text-xs font-semibold text-slate-800">
              Nomor WhatsApp <span className="text-red-600">*</span>
            </label>
            <input
              id="contact-whatsapp"
              name="whatsapp"
              type="tel"
              value={form.whatsapp}
              onChange={(e) => handleChange('whatsapp', e.target.value)}
              placeholder="Contoh: 082343717712"
              aria-invalid={Boolean(errors.whatsapp)}
              className={`${inputClass} ${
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

        <div>
          <label htmlFor="contact-subject" className="block text-xs font-semibold text-slate-800">
            Topik Keperluan <span className="text-red-600">*</span>
          </label>
          <input
            id="contact-subject"
            name="subject"
            type="text"
            value={form.subject}
            onChange={(e) => handleChange('subject', e.target.value)}
            placeholder="Contoh: Tanya Sewa Toyota Hiace Wisata Bromo"
            aria-invalid={Boolean(errors.subject)}
            className={`${inputClass} ${
              errors.subject
                ? 'border-red-500 focus:ring-red-200'
                : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
            }`}
          />
          {errors.subject && (
            <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
              <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
              <span>{errors.subject}</span>
            </p>
          )}
        </div>

        <div>
          <label htmlFor="contact-message" className="block text-xs font-semibold text-slate-800">
            Pesan Anda <span className="text-red-600">*</span>
          </label>
          <textarea
            id="contact-message"
            name="message"
            rows={4}
            value={form.message}
            onChange={(e) => handleChange('message', e.target.value)}
            placeholder="Tuliskan tanggal rencana perjalanan, jumlah penumpang, dan rute tujuan..."
            aria-invalid={Boolean(errors.message)}
            className={`${inputClass} ${
              errors.message
                ? 'border-red-500 focus:ring-red-200'
                : 'border-slate-300 focus:border-[#0A2540] focus:ring-[#0A2540]/15'
            }`}
          />
          {errors.message && (
            <p className="mt-1 flex items-center gap-1 text-xs text-red-600">
              <AlertCircle className="h-3.5 w-3.5 shrink-0" aria-hidden="true" />
              <span>{errors.message}</span>
            </p>
          )}
        </div>

        <div className="flex flex-col gap-3 pt-2 sm:flex-row sm:items-center sm:justify-between">
          <p className="text-xs text-slate-500">{SITE_CONFIG.priceNoticeTitle}</p>
          <button
            type="submit"
            className="inline-flex min-h-[48px] items-center justify-center gap-2 rounded-lg bg-[#0A2540] px-6 py-3 text-sm font-bold text-white transition-colors hover:bg-[#13385E] whitespace-nowrap shrink-0"
          >
            <MessageCircle className="h-4 w-4 text-[#F5B700]" aria-hidden="true" />
            <span>Kirim Pesan via WhatsApp</span>
          </button>
        </div>
      </form>

      {submitted && (
        <div
          role="status"
          aria-live="polite"
          className="mt-6 rounded-xl border border-emerald-200 bg-emerald-50/70 p-4"
        >
          <div className="flex items-start gap-3">
            <CheckCircle2 className="mt-0.5 h-5 w-5 shrink-0 text-emerald-700" aria-hidden="true" />
            <div className="space-y-2">
              <p className="text-sm font-bold text-emerald-950">Pesan Siap Dikirim ke WhatsApp</p>
              <a
                href={submitted.url}
                target="_blank"
                rel="noopener noreferrer"
                className="inline-flex min-h-[40px] items-center gap-2 rounded-lg bg-[#F5B700] px-4 py-2 text-xs font-bold text-[#0A2540] hover:bg-[#e0a800]"
              >
                <MessageCircle className="h-4 w-4" aria-hidden="true" />
                <span>Buka WhatsApp Sekarang</span>
              </a>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
