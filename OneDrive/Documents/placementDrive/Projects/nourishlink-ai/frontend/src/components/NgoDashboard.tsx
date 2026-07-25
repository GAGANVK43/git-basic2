'use client';

import React, { useState } from 'react';
import { Building2, Utensils, CheckCircle2, Clock, MapPin, AlertCircle, Sparkles, UserCheck } from 'lucide-react';

export const NgoDashboard: React.FC = () => {
  const [requestedFood, setRequestedFood] = useState([
    {
      id: '201',
      restaurantName: 'ITC Grand Central',
      foodTitle: 'Buffet Rice, Dal & Veg Subzi (35 kg)',
      servings: 80,
      distanceKm: '1.4 km away',
      freshnessScore: 98,
      status: 'MATCHED_PENDING_PICKUP',
      sponsorName: 'TechCorp CSR Foundation',
      eta: '18 mins'
    },
    {
      id: '202',
      restaurantName: 'Modern Bakery & Cafe',
      foodTitle: 'Fresh Bread Loaves & Muffins (15 kg)',
      servings: 40,
      distanceKm: '3.2 km away',
      freshnessScore: 94,
      status: 'DELIVERED',
      sponsorName: 'Direct Donation',
      eta: 'Completed'
    }
  ]);

  return (
    <div className="space-y-8">
      
      {/* Top NGO Stats */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">Total Meals Received</span>
            <Utensils className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-2xl font-bold text-white">4,250 Meals</p>
          <span className="text-xs text-slate-400 mt-1">Serves 150 Children &amp; Seniors Daily</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-sky-500/20 bg-sky-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-sky-400">Active Incoming Rescue</span>
            <Clock className="w-5 h-5 text-sky-400" />
          </div>
          <p className="text-2xl font-bold text-white">1 Delivery</p>
          <span className="text-xs text-slate-400 mt-1">Driver ETA: 18 Minutes</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">Verification Status</span>
            <UserCheck className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-sm font-bold text-emerald-300">Verified NGO 80G Compliant</p>
          <span className="text-xs text-slate-400 mt-1">Reg #NGO/2024/9988</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-amber-500/20 bg-amber-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-amber-400">AI Match Rating</span>
            <Sparkles className="w-5 h-5 text-amber-400" />
          </div>
          <p className="text-2xl font-bold text-white">99.4% Match</p>
          <span className="text-xs text-slate-400 mt-1">Optimal Capacity Match</span>
        </div>
      </div>

      {/* AI Matched Surplus Food Options */}
      <div>
        <div className="flex items-center justify-between mb-4">
          <div>
            <h2 className="text-xl font-bold text-white">Surplus Food Requests &amp; AI Allocations</h2>
            <p className="text-xs text-slate-400">AI recommends top surplus listings based on your location, dietary requirements, and shelter capacity.</p>
          </div>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
          {requestedFood.map((item) => (
            <div key={item.id} className="p-6 rounded-2xl glass-panel border border-slate-800 space-y-4">
              <div className="flex items-start justify-between">
                <div>
                  <span className="text-xs font-semibold px-2.5 py-1 rounded-full bg-emerald-500/20 text-emerald-400 border border-emerald-500/30 mb-2 inline-block">
                    {item.distanceKm}
                  </span>
                  <h3 className="text-base font-bold text-white">{item.foodTitle}</h3>
                  <p className="text-xs text-slate-400">Provider: {item.restaurantName}</p>
                </div>
                <span className={`px-3 py-1 rounded-full text-xs font-bold ${
                  item.status === 'DELIVERED'
                    ? 'bg-emerald-500/20 text-emerald-400 border border-emerald-500/30'
                    : 'bg-amber-500/20 text-amber-400 border border-amber-500/30'
                }`}>
                  {item.status === 'DELIVERED' ? 'DELIVERED' : `ETA ${item.eta}`}
                </span>
              </div>

              <div className="p-3 rounded-xl bg-slate-900 border border-slate-800 text-xs flex items-center justify-between">
                <span className="text-slate-400">Sponsor: <strong className="text-white">{item.sponsorName}</strong></span>
                <span className="text-emerald-400 font-semibold flex items-center gap-1">
                  <Sparkles className="w-3.5 h-3.5" /> Freshness {item.freshnessScore}%
                </span>
              </div>

              {item.status !== 'DELIVERED' && (
                <div className="flex items-center gap-3">
                  <button className="flex-1 py-2.5 rounded-xl bg-emerald-600 hover:bg-emerald-500 text-white font-semibold text-xs shadow-md shadow-emerald-600/20">
                    Confirm Receipt &amp; Scan QR
                  </button>
                </div>
              )}
            </div>
          ))}
        </div>
      </div>

    </div>
  );
};
