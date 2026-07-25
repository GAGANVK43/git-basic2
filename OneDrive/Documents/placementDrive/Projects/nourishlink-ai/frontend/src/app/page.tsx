'use client';

import React from 'react';
import Link from 'next/link';
import { Header } from '@/components/Header';
import { Footer } from '@/components/Footer';
import { Utensils, HeartHandshake, ShieldCheck, Truck, Building2, Sparkles, ArrowRight, Leaf, Globe, TrendingUp, CheckCircle2 } from 'lucide-react';

export default function LandingPage() {
  return (
    <div className="flex flex-col min-h-screen">
      <Header />

      <main className="flex-1">
        {/* HERO SECTION */}
        <section className="relative pt-20 pb-32 overflow-hidden border-b border-slate-900">
          <div className="absolute inset-0 bg-[radial-gradient(ellipse_at_top,#059669_0%,transparent_60%)] opacity-20"></div>
          
          <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 relative z-10 text-center">
            
            <div className="inline-flex items-center gap-2 px-4 py-2 rounded-full glass-panel border border-emerald-500/30 text-emerald-400 text-xs font-semibold mb-8">
              <Sparkles className="w-4 h-4 text-emerald-400" />
              <span>World&apos;s Smartest AI-Powered Food Rescue Ecosystem</span>
            </div>

            <h1 className="text-4xl sm:text-6xl font-extrabold text-white tracking-tight leading-tight max-w-4xl mx-auto mb-6">
              Turn Surplus Food into Hope with <span className="gradient-text">NourishLink AI</span>
            </h1>

            <p className="text-lg text-slate-300 max-w-2xl mx-auto mb-10 leading-relaxed font-normal">
              Connecting Restaurants, Corporate Cafeterias, and Hotels with CSR Sponsors, Verified NGOs, and Logistics Partners. Zero Edible Waste. Every Meal Matters.
            </p>

            <div className="flex flex-col sm:flex-row items-center justify-center gap-4 max-w-md mx-auto">
              <Link
                href="/dashboard"
                className="w-full sm:w-auto px-8 py-4 rounded-xl bg-gradient-to-r from-emerald-600 to-sky-600 hover:from-emerald-500 hover:to-sky-500 text-white font-bold text-base shadow-xl shadow-emerald-600/30 flex items-center justify-center gap-2 transition-all group"
              >
                Launch Unified Portal <ArrowRight className="w-5 h-5 group-hover:translate-x-1 transition-transform" />
              </Link>
              <Link
                href="/login"
                className="w-full sm:w-auto px-8 py-4 rounded-xl glass-panel border border-slate-700 hover:border-slate-500 text-slate-200 font-bold text-base transition-all flex items-center justify-center"
              >
                Sign In / Register
              </Link>
            </div>

            {/* LIVE IMPACT COUNTER STRIP */}
            <div className="mt-16 grid grid-cols-2 md:grid-cols-4 gap-4 max-w-5xl mx-auto text-left">
              <div className="p-6 rounded-2xl glass-panel border border-slate-800">
                <span className="text-xs font-semibold text-emerald-400 block mb-1">Meals Rescued</span>
                <strong className="text-3xl font-extrabold text-white">125,000+</strong>
                <p className="text-xs text-slate-400 mt-1">Meals Delivered Safely</p>
              </div>

              <div className="p-6 rounded-2xl glass-panel border border-slate-800">
                <span className="text-xs font-semibold text-sky-400 block mb-1">Food Saved</span>
                <strong className="text-3xl font-extrabold text-white">50,000 kg</strong>
                <p className="text-xs text-slate-400 mt-1">Surplus Prevented</p>
              </div>

              <div className="p-6 rounded-2xl glass-panel border border-slate-800">
                <span className="text-xs font-semibold text-emerald-400 block mb-1">CO2 Prevented</span>
                <strong className="text-3xl font-extrabold text-white">125 Tons</strong>
                <p className="text-xs text-slate-400 mt-1">Carbon Emissions Saved</p>
              </div>

              <div className="p-6 rounded-2xl glass-panel border border-slate-800">
                <span className="text-xs font-semibold text-amber-400 block mb-1">Verified Partners</span>
                <strong className="text-3xl font-extrabold text-white">1,400+</strong>
                <p className="text-xs text-slate-400 mt-1">Restaurants &amp; NGOs</p>
              </div>
            </div>

          </div>
        </section>

        {/* HOW IT WORKS ECOSYSTEM */}
        <section className="py-24 bg-slate-950/80 border-b border-slate-900">
          <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
            <div className="text-center mb-16">
              <h2 className="text-3xl font-bold text-white mb-3">How NourishLink AI Works</h2>
              <p className="text-sm text-slate-400 max-w-xl mx-auto">A seamless 4-step AI workflow powering zero-waste food rescue and redistribution.</p>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-4 gap-8">
              
              <div className="p-6 rounded-2xl glass-panel border border-slate-800 relative">
                <div className="w-12 h-12 rounded-xl bg-emerald-600/20 text-emerald-400 flex items-center justify-center font-bold text-xl mb-4 border border-emerald-500/30">
                  1
                </div>
                <h3 className="text-base font-bold text-white mb-2">1. Upload Food Listing</h3>
                <p className="text-xs text-slate-400 leading-relaxed">
                  Restaurants &amp; caterers list surplus meals with prepared timestamp, temperature, packaging, and safe expiry window.
                </p>
              </div>

              <div className="p-6 rounded-2xl glass-panel border border-slate-800 relative">
                <div className="w-12 h-12 rounded-xl bg-sky-600/20 text-sky-400 flex items-center justify-center font-bold text-xl mb-4 border border-sky-500/30">
                  2
                </div>
                <h3 className="text-base font-bold text-white mb-2">2. AI Evaluation &amp; CSR Funding</h3>
                <p className="text-xs text-slate-400 leading-relaxed">
                  AI predicts freshness score (0-100), validates FSSAI compliance, and sponsors fund food rescue with 80G tax benefits.
                </p>
              </div>

              <div className="p-6 rounded-2xl glass-panel border border-slate-800 relative">
                <div className="w-12 h-12 rounded-xl bg-amber-600/20 text-amber-400 flex items-center justify-center font-bold text-xl mb-4 border border-amber-500/30">
                  3
                </div>
                <h3 className="text-base font-bold text-white mb-2">3. Smart NGO Match &amp; Dispatch</h3>
                <p className="text-xs text-slate-400 leading-relaxed">
                  AI matches top nearby verified NGOs based on capacity &amp; urgency, assigning nearby delivery partners with route optimization.
                </p>
              </div>

              <div className="p-6 rounded-2xl glass-panel border border-slate-800 relative">
                <div className="w-12 h-12 rounded-xl bg-emerald-600/20 text-emerald-400 flex items-center justify-center font-bold text-xl mb-4 border border-emerald-500/30">
                  4
                </div>
                <h3 className="text-base font-bold text-white mb-2">4. Verified Delivery &amp; Carbon Audit</h3>
                <p className="text-xs text-slate-400 leading-relaxed">
                  QR scan pickup &amp; delivery proof photo complete the transaction. Real-time carbon dashboard updates automatically.
                </p>
              </div>

            </div>
          </div>
        </section>

        {/* CALL TO ACTION */}
        <section className="py-20 relative overflow-hidden bg-gradient-to-b from-slate-950 to-emerald-950/40">
          <div className="max-w-4xl mx-auto px-4 text-center relative z-10">
            <h2 className="text-3xl font-extrabold text-white mb-4">Ready to Make Every Meal Matter?</h2>
            <p className="text-sm text-slate-300 mb-8 max-w-xl mx-auto">
              Join thousands of restaurants, sponsors, NGOs, and drivers creating a world with zero food waste.
            </p>
            <Link
              href="/dashboard"
              className="inline-flex items-center gap-2 px-8 py-4 rounded-xl bg-emerald-600 hover:bg-emerald-500 text-white font-bold text-base shadow-xl shadow-emerald-600/30 transition-all"
            >
              Get Started Now <ArrowRight className="w-5 h-5" />
            </Link>
          </div>
        </section>
      </main>

      <Footer />
    </div>
  );
}
