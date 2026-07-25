'use client';

import React from 'react';
import Link from 'next/link';
import { Utensils, HeartHandshake, Shield, Truck, Building2, UserCheck, Sparkles, LogIn } from 'lucide-react';

interface HeaderProps {
  currentRole?: string;
  onRoleChange?: (role: string) => void;
}

export const Header: React.FC<HeaderProps> = ({ currentRole = 'RESTAURANT', onRoleChange }) => {
  return (
    <header className="sticky top-0 z-50 glass-panel border-b border-slate-800/80">
      <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 h-20 flex items-center justify-between">
        
        {/* Brand Logo */}
        <Link href="/" className="flex items-center gap-3 group">
          <div className="w-12 h-12 rounded-xl bg-gradient-to-tr from-emerald-600 to-sky-500 flex items-center justify-center shadow-lg shadow-emerald-500/20 group-hover:scale-105 transition-transform">
            <Utensils className="w-6 h-6 text-white" />
          </div>
          <div>
            <div className="flex items-center gap-1.5">
              <span className="font-bold text-xl text-white tracking-tight">NourishLink</span>
              <span className="text-xs font-semibold px-2 py-0.5 rounded-full bg-emerald-500/20 text-emerald-400 border border-emerald-500/30">AI</span>
            </div>
            <p className="text-xs text-slate-400 font-medium">Every Meal Matters</p>
          </div>
        </Link>

        {/* Role Selector Tabs (if inside Dashboard) */}
        {onRoleChange && (
          <nav className="hidden md:flex items-center gap-1 p-1 bg-slate-900/90 rounded-xl border border-slate-800">
            <button
              onClick={() => onRoleChange('RESTAURANT')}
              className={`flex items-center gap-2 px-3 py-1.5 rounded-lg text-xs font-semibold transition-all ${
                currentRole === 'RESTAURANT'
                  ? 'bg-emerald-600 text-white shadow-md shadow-emerald-600/30'
                  : 'text-slate-400 hover:text-slate-200'
              }`}
            >
              <Utensils className="w-3.5 h-3.5" /> Restaurant
            </button>

            <button
              onClick={() => onRoleChange('SPONSOR')}
              className={`flex items-center gap-2 px-3 py-1.5 rounded-lg text-xs font-semibold transition-all ${
                currentRole === 'SPONSOR'
                  ? 'bg-emerald-600 text-white shadow-md shadow-emerald-600/30'
                  : 'text-slate-400 hover:text-slate-200'
              }`}
            >
              <HeartHandshake className="w-3.5 h-3.5" /> Sponsor/CSR
            </button>

            <button
              onClick={() => onRoleChange('NGO')}
              className={`flex items-center gap-2 px-3 py-1.5 rounded-lg text-xs font-semibold transition-all ${
                currentRole === 'NGO'
                  ? 'bg-emerald-600 text-white shadow-md shadow-emerald-600/30'
                  : 'text-slate-400 hover:text-slate-200'
              }`}
            >
              <Building2 className="w-3.5 h-3.5" /> NGO
            </button>

            <button
              onClick={() => onRoleChange('DELIVERY')}
              className={`flex items-center gap-2 px-3 py-1.5 rounded-lg text-xs font-semibold transition-all ${
                currentRole === 'DELIVERY'
                  ? 'bg-emerald-600 text-white shadow-md shadow-emerald-600/30'
                  : 'text-slate-400 hover:text-slate-200'
              }`}
            >
              <Truck className="w-3.5 h-3.5" /> Logistics
            </button>

            <button
              onClick={() => onRoleChange('ADMIN')}
              className={`flex items-center gap-2 px-3 py-1.5 rounded-lg text-xs font-semibold transition-all ${
                currentRole === 'ADMIN'
                  ? 'bg-emerald-600 text-white shadow-md shadow-emerald-600/30'
                  : 'text-slate-400 hover:text-slate-200'
              }`}
            >
              <Shield className="w-3.5 h-3.5" /> Super Admin
            </button>
          </nav>
        )}

        {/* Action Buttons */}
        <div className="flex items-center gap-3">
          <Link
            href="/dashboard"
            className="flex items-center gap-2 px-4 py-2 rounded-xl bg-slate-900 border border-slate-700 hover:border-slate-600 text-slate-200 text-sm font-semibold transition-colors"
          >
            <Sparkles className="w-4 h-4 text-emerald-400" />
            Dashboard
          </Link>
          <Link
            href="/login"
            className="flex items-center gap-2 px-4 py-2 rounded-xl bg-gradient-to-r from-emerald-600 to-sky-600 hover:from-emerald-500 hover:to-sky-500 text-white text-sm font-semibold shadow-lg shadow-emerald-600/20 transition-all"
          >
            <LogIn className="w-4 h-4" />
            Sign In
          </Link>
        </div>

      </div>
    </header>
  );
};
