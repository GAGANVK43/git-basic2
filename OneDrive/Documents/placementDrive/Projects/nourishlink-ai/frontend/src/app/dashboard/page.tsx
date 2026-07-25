'use client';

import React, { useState } from 'react';
import { Header } from '@/components/Header';
import { Footer } from '@/components/Footer';
import { RestaurantDashboard } from '@/components/RestaurantDashboard';
import { SponsorDashboard } from '@/components/SponsorDashboard';
import { NgoDashboard } from '@/components/NgoDashboard';
import { DeliveryDashboard } from '@/components/DeliveryDashboard';
import { AdminDashboard } from '@/components/AdminDashboard';
import { Utensils, HeartHandshake, Building2, Truck, Shield } from 'lucide-react';

export default function DashboardPage() {
  const [currentRole, setCurrentRole] = useState('RESTAURANT');

  const renderDashboardContent = () => {
    switch (currentRole) {
      case 'RESTAURANT':
        return <RestaurantDashboard />;
      case 'SPONSOR':
        return <SponsorDashboard />;
      case 'NGO':
        return <NgoDashboard />;
      case 'DELIVERY':
        return <DeliveryDashboard />;
      case 'ADMIN':
        return <AdminDashboard />;
      default:
        return <RestaurantDashboard />;
    }
  };

  return (
    <div className="flex flex-col min-h-screen">
      <Header currentRole={currentRole} onRoleChange={(role) => setCurrentRole(role)} />

      <main className="flex-1 max-w-7xl w-full mx-auto px-4 sm:px-6 lg:px-8 py-8">
        
        {/* Role Quick Bar (Mobile & Small screens) */}
        <div className="md:hidden mb-6 flex items-center gap-2 overflow-x-auto pb-2">
          <button
            onClick={() => setCurrentRole('RESTAURANT')}
            className={`px-3 py-1.5 rounded-lg text-xs font-semibold whitespace-nowrap flex items-center gap-1.5 ${
              currentRole === 'RESTAURANT' ? 'bg-emerald-600 text-white' : 'bg-slate-900 text-slate-400'
            }`}
          >
            <Utensils className="w-3.5 h-3.5" /> Restaurant
          </button>

          <button
            onClick={() => setCurrentRole('SPONSOR')}
            className={`px-3 py-1.5 rounded-lg text-xs font-semibold whitespace-nowrap flex items-center gap-1.5 ${
              currentRole === 'SPONSOR' ? 'bg-emerald-600 text-white' : 'bg-slate-900 text-slate-400'
            }`}
          >
            <HeartHandshake className="w-3.5 h-3.5" /> Sponsor/CSR
          </button>

          <button
            onClick={() => setCurrentRole('NGO')}
            className={`px-3 py-1.5 rounded-lg text-xs font-semibold whitespace-nowrap flex items-center gap-1.5 ${
              currentRole === 'NGO' ? 'bg-emerald-600 text-white' : 'bg-slate-900 text-slate-400'
            }`}
          >
            <Building2 className="w-3.5 h-3.5" /> NGO
          </button>

          <button
            onClick={() => setCurrentRole('DELIVERY')}
            className={`px-3 py-1.5 rounded-lg text-xs font-semibold whitespace-nowrap flex items-center gap-1.5 ${
              currentRole === 'DELIVERY' ? 'bg-emerald-600 text-white' : 'bg-slate-900 text-slate-400'
            }`}
          >
            <Truck className="w-3.5 h-3.5" /> Logistics
          </button>

          <button
            onClick={() => setCurrentRole('ADMIN')}
            className={`px-3 py-1.5 rounded-lg text-xs font-semibold whitespace-nowrap flex items-center gap-1.5 ${
              currentRole === 'ADMIN' ? 'bg-emerald-600 text-white' : 'bg-slate-900 text-slate-400'
            }`}
          >
            <Shield className="w-3.5 h-3.5" /> Admin
          </button>
        </div>

        {renderDashboardContent()}

      </main>

      <Footer />
    </div>
  );
}
