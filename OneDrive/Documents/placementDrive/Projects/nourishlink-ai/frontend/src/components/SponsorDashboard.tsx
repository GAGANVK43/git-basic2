'use client';

import React, { useState } from 'react';
import { HeartHandshake, Award, FileText, DollarSign, Leaf, Sparkles, CheckCircle2, Building2 } from 'lucide-react';

export const SponsorDashboard: React.FC = () => {
  const [fundedItems, setFundedItems] = useState([
    {
      id: '101',
      restaurantName: 'Grand Hyatt Hotel & Buffet',
      title: 'Biryani & Curry Surplus (30 kg)',
      ngoRecipient: 'St. Jude Children Orphanage',
      fundedAmount: '$120.00',
      mealsCount: 75,
      co2SavedKg: '75.0 kg',
      status: 'DELIVERED',
      certificateAvailable: true,
      date: '2026-07-24'
    },
    {
      id: '102',
      restaurantName: 'ITC Maurya Corporate Dining',
      title: 'Assorted Sandwich & Salad Trays',
      ngoRecipient: 'Senior Care Home',
      fundedAmount: '$85.00',
      mealsCount: 50,
      co2SavedKg: '50.0 kg',
      status: 'IN_TRANSIT',
      certificateAvailable: false,
      date: '2026-07-25'
    }
  ]);

  return (
    <div className="space-y-8">

      {/* CSR & Impact Header Stats */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">Total CSR Funded</span>
            <DollarSign className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-2xl font-bold text-white">$12,450.00</p>
          <span className="text-xs text-slate-400 mt-1">100% Tax Deductible (80G Verified)</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-sky-500/20 bg-sky-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-sky-400">Meals Sponsored</span>
            <HeartHandshake className="w-5 h-5 text-sky-400" />
          </div>
          <p className="text-2xl font-bold text-white">8,200 Meals</p>
          <span className="text-xs text-slate-400 mt-1">Distributed to 18 NGOs</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">CO2 Emissions Prevented</span>
            <Leaf className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-2xl font-bold text-white">20.5 Tons CO2</p>
          <span className="text-xs text-slate-400 mt-1">Equivalent to 975 Trees Planted</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-amber-500/20 bg-amber-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-amber-400">ESG Ranking</span>
            <Award className="w-5 h-5 text-amber-400" />
          </div>
          <p className="text-2xl font-bold text-amber-400">Gold CSR Tier</p>
          <span className="text-xs text-slate-400 mt-1">Top 5% Sustainable Sponsor</span>
        </div>
      </div>

      {/* Available Surplus Marketplace */}
      <div>
        <div className="flex items-center justify-between mb-4">
          <div>
            <h2 className="text-xl font-bold text-white">Surplus Food Marketplace</h2>
            <p className="text-xs text-slate-400">Fund food rescue deliveries directly. Real-time GPS tracking &amp; verified CSR impact receipts provided.</p>
          </div>
          <button className="px-4 py-2 rounded-xl bg-slate-900 border border-slate-800 text-xs font-semibold text-emerald-400 hover:bg-slate-800">
            Download CSR ESG Report (PDF)
          </button>
        </div>

        <div className="p-6 rounded-2xl glass-panel border border-slate-800 space-y-4">
          <div className="flex items-center justify-between p-4 rounded-xl bg-slate-900 border border-slate-800 hover:border-emerald-500/50 transition-all">
            <div className="flex items-center gap-4">
              <div className="w-12 h-12 rounded-xl bg-emerald-950 border border-emerald-500/30 flex items-center justify-center text-emerald-400 font-bold">
                <Utensils className="w-6 h-6" />
              </div>
              <div>
                <h4 className="text-sm font-bold text-white">Marriott Hotel — Deluxe Buffet Surplus (40 kg)</h4>
                <p className="text-xs text-slate-400">Target NGO: Sunshine Orphanage (2.1 km away) • Freshness Score: 97%</p>
              </div>
            </div>
            <div className="text-right">
              <span className="text-lg font-bold text-emerald-400 block">$150.00</span>
              <button className="mt-1 px-4 py-1.5 rounded-lg bg-emerald-600 hover:bg-emerald-500 text-white text-xs font-semibold shadow-md shadow-emerald-600/20">
                Fund Food Rescue
              </button>
            </div>
          </div>
        </div>
      </div>

      {/* Donation History Table */}
      <div>
        <h3 className="text-lg font-bold text-white mb-4">Funded Rescue History</h3>
        <div className="overflow-x-auto rounded-2xl glass-panel border border-slate-800">
          <table className="w-full text-left text-xs text-slate-300">
            <thead className="bg-slate-900 text-slate-400 uppercase font-semibold border-b border-slate-800">
              <tr>
                <th className="px-6 py-4">Provider / Item</th>
                <th className="px-6 py-4">NGO Recipient</th>
                <th className="px-6 py-4">Meals / Amount</th>
                <th className="px-6 py-4">Impact (CO2)</th>
                <th className="px-6 py-4">Status</th>
                <th className="px-6 py-4">Certificate</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/80">
              {fundedItems.map((item) => (
                <tr key={item.id} className="hover:bg-slate-900/50 transition-colors">
                  <td className="px-6 py-4">
                    <strong className="text-white block">{item.restaurantName}</strong>
                    <span className="text-slate-400">{item.title}</span>
                  </td>
                  <td className="px-6 py-4 font-medium text-slate-200">{item.ngoRecipient}</td>
                  <td className="px-6 py-4">
                    <span className="text-emerald-400 font-bold block">{item.fundedAmount}</span>
                    <span className="text-slate-400">{item.mealsCount} Meals</span>
                  </td>
                  <td className="px-6 py-4 text-emerald-400 font-medium">{item.co2SavedKg} Saved</td>
                  <td className="px-6 py-4">
                    <span className={`px-2.5 py-1 rounded-full text-xs font-bold ${
                      item.status === 'DELIVERED'
                        ? 'bg-emerald-500/20 text-emerald-400 border border-emerald-500/30'
                        : 'bg-sky-500/20 text-sky-400 border border-sky-500/30'
                    }`}>
                      {item.status}
                    </span>
                  </td>
                  <td className="px-6 py-4">
                    {item.certificateAvailable ? (
                      <button className="flex items-center gap-1.5 px-3 py-1.5 rounded-lg bg-slate-900 hover:bg-slate-800 text-emerald-400 font-semibold border border-slate-700">
                        <FileText className="w-3.5 h-3.5" /> Download
                      </button>
                    ) : (
                      <span className="text-slate-500 italic">Generating...</span>
                    )}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

    </div>
  );
};

function Utensils(props: any) {
  return <Building2 {...props} />;
}
