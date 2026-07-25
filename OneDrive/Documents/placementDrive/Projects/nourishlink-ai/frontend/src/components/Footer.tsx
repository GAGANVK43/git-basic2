'use client';

import React from 'react';
import { Utensils, Heart, Leaf, Shield, Globe } from 'lucide-react';

export const Footer: React.FC = () => {
  return (
    <footer className="bg-slate-950 border-t border-slate-900 text-slate-400 py-12">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 grid grid-cols-1 md:grid-cols-4 gap-8">
        
        <div>
          <div className="flex items-center gap-2 mb-4">
            <div className="w-8 h-8 rounded-lg bg-emerald-600 flex items-center justify-center text-white">
              <Utensils className="w-5 h-5" />
            </div>
            <span className="font-bold text-lg text-white">NourishLink AI</span>
          </div>
          <p className="text-xs text-slate-400 leading-relaxed mb-4">
            Connecting food providers, sponsors, NGOs, and delivery partners via AI to eliminate edible food waste and combat global hunger.
          </p>
          <div className="flex items-center gap-2 text-xs text-emerald-400 font-medium">
            <Leaf className="w-4 h-4" /> 125,000+ Meals Rescued Globally
          </div>
        </div>

        <div>
          <h4 className="text-sm font-semibold text-white mb-4">Platform Roles</h4>
          <ul className="space-y-2 text-xs">
            <li><a href="/dashboard" className="hover:text-emerald-400 transition-colors">Restaurants &amp; Caterers</a></li>
            <li><a href="/dashboard" className="hover:text-emerald-400 transition-colors">CSR Corporate Sponsors</a></li>
            <li><a href="/dashboard" className="hover:text-emerald-400 transition-colors">NGOs &amp; Orphanages</a></li>
            <li><a href="/dashboard" className="hover:text-emerald-400 transition-colors">Logistics Partners</a></li>
          </ul>
        </div>

        <div>
          <h4 className="text-sm font-semibold text-white mb-4">AI Intelligence</h4>
          <ul className="space-y-2 text-xs">
            <li><span className="text-slate-400">Freshness Prediction Engine</span></li>
            <li><span className="text-slate-400">Smart NGO Matchmaking</span></li>
            <li><span className="text-slate-400">Route &amp; ETA Optimization</span></li>
            <li><span className="text-slate-400">Carbon &amp; ESG Impact Report</span></li>
          </ul>
        </div>

        <div>
          <h4 className="text-sm font-semibold text-white mb-4">Security &amp; Standards</h4>
          <ul className="space-y-2 text-xs">
            <li className="flex items-center gap-2"><Shield className="w-4 h-4 text-sky-400" /> FSSAI Verified Food Safety</li>
            <li className="flex items-center gap-2"><Globe className="w-4 h-4 text-emerald-400" /> ISO 27001 &amp; GDPR Compliant</li>
            <li className="flex items-center gap-2"><Heart className="w-4 h-4 text-red-400" /> 100% Tax Deductible CSR Receipts</li>
          </ul>
        </div>

      </div>
      
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 mt-12 pt-6 border-t border-slate-900 flex flex-col sm:flex-row items-center justify-between text-xs text-slate-500">
        <p>&copy; 2026 NourishLink AI Inc. All rights reserved. Every Meal Matters.</p>
        <div className="flex items-center gap-6 mt-4 sm:mt-0">
          <a href="#" className="hover:text-slate-300">Privacy Policy</a>
          <a href="#" className="hover:text-slate-300">Terms of Service</a>
          <a href="#" className="hover:text-slate-300">Security Audit</a>
        </div>
      </div>
    </footer>
  );
};
