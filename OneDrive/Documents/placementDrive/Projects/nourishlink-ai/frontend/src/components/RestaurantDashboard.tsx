'use client';

import React, { useState } from 'react';
import { PlusCircle, Utensils, Clock, AlertCircle, CheckCircle2, Thermometer, ShieldCheck, Sparkles, TrendingUp } from 'lucide-react';

export const RestaurantDashboard: React.FC = () => {
  const [showModal, setShowModal] = useState(false);
  const [foodItems, setFoodItems] = useState([
    {
      id: '1',
      title: 'Buffet Surplus - Biryani & Gravy',
      category: 'GRAINS',
      quantityKg: 25.0,
      servings: 60,
      preparedAgo: '1.5 Hours Ago',
      expiryHours: '6.5 Hours Left',
      temp: '4°C',
      status: 'AVAILABLE',
      freshnessScore: 96,
      aiRecommendation: 'Safe for Immediate Donation. AI matched with Hope Foundation NGO (1.8 km away).'
    },
    {
      id: '2',
      title: 'Artisan Bakery Bread & Pastries',
      category: 'BAKERY',
      quantityKg: 12.0,
      servings: 35,
      preparedAgo: '3.0 Hours Ago',
      expiryHours: '12.0 Hours Left',
      temp: '18°C',
      status: 'RESERVED',
      freshnessScore: 91,
      aiRecommendation: 'Reserved by TechCorp CSR Sponsor. Pickup assigned to Driver Rajesh (ETA 12 mins).'
    }
  ]);

  const [newFood, setNewFood] = useState({
    title: '',
    category: 'GRAINS',
    quantityKg: '',
    servings: '',
    expiryHours: '8'
  });

  const handleAddFood = (e: React.FormEvent) => {
    e.preventDefault();
    if (!newFood.title || !newFood.quantityKg) return;

    const newItem = {
      id: Date.now().toString(),
      title: newFood.title,
      category: newFood.category,
      quantityKg: parseFloat(newFood.quantityKg),
      servings: parseInt(newFood.servings) || 20,
      preparedAgo: 'Just Now',
      expiryHours: `${newFood.expiryHours} Hours Left`,
      temp: '4°C',
      status: 'AVAILABLE',
      freshnessScore: 98,
      aiRecommendation: 'AI Evaluated Freshness 98%. Validated FSSAI standards.'
    };

    setFoodItems([newItem, ...foodItems]);
    setShowModal(false);
    setNewFood({ title: '', category: 'GRAINS', quantityKg: '', servings: '', expiryHours: '8' });
  };

  return (
    <div className="space-y-8">
      
      {/* Top Banner Stats */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">Total Food Rescued</span>
            <Utensils className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-2xl font-bold text-white">1,480 kg</p>
          <span className="text-xs text-slate-400 flex items-center gap-1 mt-1"><TrendingUp className="w-3 h-3 text-emerald-400" /> +18% this month</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-sky-500/20 bg-sky-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-sky-400">Meals Served</span>
            <Sparkles className="w-5 h-5 text-sky-400" />
          </div>
          <p className="text-2xl font-bold text-white">3,700 Meals</p>
          <span className="text-xs text-slate-400 mt-1">To 12 Local Partner NGOs</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-amber-500/20 bg-amber-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-amber-400">Active Listings</span>
            <Clock className="w-5 h-5 text-amber-400" />
          </div>
          <p className="text-2xl font-bold text-white">{foodItems.filter(f => f.status === 'AVAILABLE').length} Active</p>
          <span className="text-xs text-slate-400 mt-1">Ready for Sponsor Reservation</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">FSSAI Verification</span>
            <ShieldCheck className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-sm font-bold text-emerald-300">License #112233445566</p>
          <span className="text-xs text-slate-400 mt-1">Status: Verified &amp; Compliant</span>
        </div>
      </div>

      {/* Action Header & Food Upload Button */}
      <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4">
        <div>
          <h2 className="text-xl font-bold text-white">Surplus Food Inventory &amp; Live Rescue</h2>
          <p className="text-xs text-slate-400">List surplus food before expiration. AI matches nearby NGOs &amp; CSR sponsors instantly.</p>
        </div>
        <button
          onClick={() => setShowModal(true)}
          className="flex items-center justify-center gap-2 px-5 py-3 rounded-xl bg-gradient-to-r from-emerald-600 to-sky-600 hover:from-emerald-500 hover:to-sky-500 text-white font-semibold text-sm shadow-lg shadow-emerald-600/30 transition-all"
        >
          <PlusCircle className="w-5 h-5" />
          Upload Surplus Food
        </button>
      </div>

      {/* Food Listings Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
        {foodItems.map((item) => (
          <div key={item.id} className="p-6 rounded-2xl glass-panel border border-slate-800 hover:border-slate-700 transition-all relative overflow-hidden group">
            
            <div className="flex items-start justify-between mb-3">
              <div>
                <span className="text-xs font-semibold px-2.5 py-1 rounded-full bg-slate-800 text-slate-300 border border-slate-700 mb-2 inline-block">
                  {item.category}
                </span>
                <h3 className="text-lg font-bold text-white group-hover:text-emerald-400 transition-colors">{item.title}</h3>
              </div>
              <span className={`px-3 py-1 rounded-full text-xs font-bold border ${
                item.status === 'AVAILABLE'
                  ? 'bg-emerald-500/20 text-emerald-400 border-emerald-500/30'
                  : 'bg-sky-500/20 text-sky-400 border-sky-500/30'
              }`}>
                {item.status}
              </span>
            </div>

            <div className="grid grid-cols-3 gap-3 py-3 border-y border-slate-800/80 my-4 text-xs text-slate-300">
              <div>
                <span className="text-slate-500 block">Quantity</span>
                <strong className="text-sm text-white">{item.quantityKg} kg</strong> ({item.servings} Servings)
              </div>
              <div>
                <span className="text-slate-500 block">Expiry Window</span>
                <strong className="text-sm text-amber-400 flex items-center gap-1">
                  <Clock className="w-3.5 h-3.5" /> {item.expiryHours}
                </strong>
              </div>
              <div>
                <span className="text-slate-500 block">Storage Temp</span>
                <strong className="text-sm text-sky-400 flex items-center gap-1">
                  <Thermometer className="w-3.5 h-3.5" /> {item.temp}
                </strong>
              </div>
            </div>

            {/* AI Freshness & Recommendation Box */}
            <div className="p-3.5 rounded-xl bg-slate-900/90 border border-emerald-500/30 text-xs">
              <div className="flex items-center justify-between mb-1.5">
                <span className="font-semibold text-emerald-400 flex items-center gap-1.5">
                  <Sparkles className="w-4 h-4" /> AI Freshness Score: {item.freshnessScore}%
                </span>
                <span className="text-emerald-400 font-bold">FSSAI Compliant</span>
              </div>
              <p className="text-slate-300 leading-relaxed">{item.aiRecommendation}</p>
            </div>

          </div>
        ))}
      </div>

      {/* Upload Food Modal */}
      {showModal && (
        <div className="fixed inset-0 z-50 flex items-center justify-center p-4 bg-black/80 backdrop-blur-md">
          <div className="w-full max-w-lg p-6 rounded-2xl glass-panel border border-slate-700 bg-slate-900 shadow-2xl">
            <h3 className="text-lg font-bold text-white mb-1">List Surplus Food Item</h3>
            <p className="text-xs text-slate-400 mb-6">AI will evaluate freshness score, FSSAI compliance, and broadcast to nearby verified NGOs &amp; sponsors.</p>
            
            <form onSubmit={handleAddFood} className="space-y-4">
              <div>
                <label className="block text-xs font-semibold text-slate-300 mb-1">Food Title / Description</label>
                <input
                  type="text"
                  required
                  placeholder="e.g. Deluxe Dinner Buffet Surplus (Rice, Paneer, Roti)"
                  value={newFood.title}
                  onChange={(e) => setNewFood({ ...newFood, title: e.target.value })}
                  className="w-full px-4 py-2.5 rounded-xl bg-slate-950 border border-slate-800 text-white text-sm focus:outline-none focus:border-emerald-500"
                />
              </div>

              <div className="grid grid-cols-2 gap-4">
                <div>
                  <label className="block text-xs font-semibold text-slate-300 mb-1">Category</label>
                  <select
                    value={newFood.category}
                    onChange={(e) => setNewFood({ ...newFood, category: e.target.value })}
                    className="w-full px-4 py-2.5 rounded-xl bg-slate-950 border border-slate-800 text-white text-sm focus:outline-none focus:border-emerald-500"
                  >
                    <option value="GRAINS">GRAINS / RICE</option>
                    <option value="CURRY">CURRY / GRAVY</option>
                    <option value="BAKERY">BAKERY &amp; BREAD</option>
                    <option value="MEALS">PACKAGED MEALS</option>
                  </select>
                </div>
                <div>
                  <label className="block text-xs font-semibold text-slate-300 mb-1">Quantity (in kg)</label>
                  <input
                    type="number"
                    step="0.5"
                    required
                    placeholder="25.0"
                    value={newFood.quantityKg}
                    onChange={(e) => setNewFood({ ...newFood, quantityKg: e.target.value })}
                    className="w-full px-4 py-2.5 rounded-xl bg-slate-950 border border-slate-800 text-white text-sm focus:outline-none focus:border-emerald-500"
                  />
                </div>
              </div>

              <div className="grid grid-cols-2 gap-4">
                <div>
                  <label className="block text-xs font-semibold text-slate-300 mb-1">Est. Servings</label>
                  <input
                    type="number"
                    placeholder="60"
                    value={newFood.servings}
                    onChange={(e) => setNewFood({ ...newFood, servings: e.target.value })}
                    className="w-full px-4 py-2.5 rounded-xl bg-slate-950 border border-slate-800 text-white text-sm focus:outline-none focus:border-emerald-500"
                  />
                </div>
                <div>
                  <label className="block text-xs font-semibold text-slate-300 mb-1">Safe Expiry Window</label>
                  <select
                    value={newFood.expiryHours}
                    onChange={(e) => setNewFood({ ...newFood, expiryHours: e.target.value })}
                    className="w-full px-4 py-2.5 rounded-xl bg-slate-950 border border-slate-800 text-white text-sm focus:outline-none focus:border-emerald-500"
                  >
                    <option value="4">4 Hours</option>
                    <option value="8">8 Hours</option>
                    <option value="12">12 Hours</option>
                    <option value="24">24 Hours</option>
                  </select>
                </div>
              </div>

              <div className="flex items-center justify-end gap-3 mt-6 pt-4 border-t border-slate-800">
                <button
                  type="button"
                  onClick={() => setShowModal(false)}
                  className="px-4 py-2 rounded-xl bg-slate-800 hover:bg-slate-700 text-slate-300 text-sm font-semibold"
                >
                  Cancel
                </button>
                <button
                  type="submit"
                  className="px-5 py-2 rounded-xl bg-emerald-600 hover:bg-emerald-500 text-white text-sm font-semibold shadow-lg shadow-emerald-600/30"
                >
                  Publish Surplus Food
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

    </div>
  );
};
