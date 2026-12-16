'use client';

import { MessageCircle } from 'lucide-react';
import { buildWhatsAppUrl, generateVehicleInquiryMessage } from '../utils/whatsapp';

export default function WhatsAppFloatingButton() {
  const url = buildWhatsAppUrl(
    generateVehicleInquiryMessage({
      vehicleName: 'Konsultasi Rental & Travel Malang',
    })
  );

  return (
    <a
      href={url}
      target="_blank"
      rel="noopener noreferrer"
      aria-label="Chat Admin via WhatsApp"
      className="fixed bottom-4 right-4 z-40 inline-flex h-12 items-center gap-2 rounded-full bg-[#0A2540] px-4 text-sm font-semibold text-white shadow-lg ring-2 ring-[#F5B700] transition-transform duration-150 hover:scale-[1.03] hover:bg-[#13385E] focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-[#F5B700]"
    >
      <MessageCircle className="h-5 w-5 text-[#F5B700] shrink-0" aria-hidden="true" />
      <span className="hidden sm:inline whitespace-nowrap">Chat WhatsApp</span>
    </a>
  );
}
