'use client';

import React, { useState } from 'react';
import { Truck, MapPin, Navigation, QrCode, CheckCircle2, ShieldAlert, DollarSign, Clock } from 'lucide-react';

export const DeliveryDashboard: React.FC = () => {
  const [activeJob, setActiveJob] = useState({
    jobId: 'JOB-9081',
    pickupName: 'Grand Hyatt Hotel & Buffet',
    pickupAddress: '24 MG Road, Downtown',
    deliveryName: 'Hope Foundation Orphanage',
    deliveryAddress: '102 Civil Lines, North Sector',
    distanceKm: 3.4,
    estimatedMinutes: 14,
    quantityKg: 25.0,
    earningPayout: '$18.50',
    status: 'IN_TRANSIT'
  });

  return (
    <div className="space-y-8">

      {/* Driver Wallet & Performance Header */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">Total Rescue Earnings</span>
            <DollarSign className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-2xl font-bold text-white">$485.00</p>
          <span className="text-xs text-slate-400 mt-1">Instant Payout Available</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-sky-500/20 bg-sky-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-sky-400">Deliveries Completed</span>
            <Truck className="w-5 h-5 text-sky-400" />
          </div>
          <p className="text-2xl font-bold text-white">42 Deliveries</p>
          <span className="text-xs text-slate-400 mt-1">100% On-Time Success Rate</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-amber-500/20 bg-amber-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-amber-400">Driver Rating</span>
            <Clock className="w-5 h-5 text-amber-400" />
          </div>
          <p className="text-2xl font-bold text-white">4.95 / 5.0</p>
          <span className="text-xs text-slate-400 mt-1">Top Rated Food Rescue Hero</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">Current Status</span>
            <Navigation className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-sm font-bold text-emerald-300">ONLINE (Active Job)</p>
          <span className="text-xs text-slate-400 mt-1">GPS Location Live</span>
        </div>
      </div>

      {/* Active Food Rescue Job */}
      <div className="p-6 rounded-2xl glass-panel border border-emerald-500/30 bg-slate-900/90 space-y-6">
        <div className="flex items-center justify-between">
          <div>
            <span className="text-xs font-bold px-3 py-1 rounded-full bg-emerald-500/20 text-emerald-400 border border-emerald-500/30">
              Active Job #{activeJob.jobId}
            </span>
            <h2 className="text-lg font-bold text-white mt-2">Food Rescue Route Navigation</h2>
          </div>
          <span className="text-xl font-bold text-emerald-400">{activeJob.earningPayout} Payout</span>
        </div>

        {/* Route Map Simulation */}
        <div className="relative w-full h-48 rounded-xl bg-slate-950 border border-slate-800 flex items-center justify-center overflow-hidden">
          <div className="absolute inset-0 bg-[radial-gradient(#10b981_1px,transparent_1px)] [background-size:16px_16px] opacity-20"></div>
          <div className="relative z-10 flex items-center gap-12">
            <div className="flex flex-col items-center">
              <div className="w-10 h-10 rounded-full bg-emerald-600 flex items-center justify-center text-white font-bold shadow-lg shadow-emerald-500/50">
                <MapPin className="w-5 h-5" />
              </div>
              <span className="text-xs font-bold text-white mt-1">Restaurant</span>
            </div>
            
            <div className="w-32 h-1 bg-gradient-to-r from-emerald-500 to-sky-500 relative">
              <div className="w-3 h-3 rounded-full bg-white absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 shadow-lg animate-pulse"></div>
            </div>

            <div className="flex flex-col items-center">
              <div className="w-10 h-10 rounded-full bg-sky-600 flex items-center justify-center text-white font-bold shadow-lg shadow-sky-500/50">
                <Navigation className="w-5 h-5" />
              </div>
              <span className="text-xs font-bold text-white mt-1">NGO Destination</span>
            </div>
          </div>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div className="p-4 rounded-xl bg-slate-950 border border-slate-800">
            <span className="text-xs text-slate-400 block mb-1">Pickup Location</span>
            <strong className="text-white text-sm block">{activeJob.pickupName}</strong>
            <span className="text-xs text-slate-400">{activeJob.pickupAddress}</span>
          </div>

          <div className="p-4 rounded-xl bg-slate-950 border border-slate-800">
            <span className="text-xs text-slate-400 block mb-1">Delivery Destination</span>
            <strong className="text-white text-sm block">{activeJob.deliveryName}</strong>
            <span className="text-xs text-slate-400">{activeJob.deliveryAddress}</span>
          </div>
        </div>

        <div className="flex items-center gap-4">
          <button className="flex-1 py-3 rounded-xl bg-slate-900 border border-slate-700 text-slate-200 font-semibold text-xs flex items-center justify-center gap-2">
            <QrCode className="w-4 h-4 text-emerald-400" /> Scan Restaurant Pickup QR
          </button>
          <button className="flex-1 py-3 rounded-xl bg-gradient-to-r from-emerald-600 to-sky-600 text-white font-semibold text-xs flex items-center justify-center gap-2 shadow-lg shadow-emerald-600/30">
            <CheckCircle2 className="w-4 h-4" /> Confirm NGO Delivery Proof
          </button>
        </div>
      </div>

    </div>
  );
};
