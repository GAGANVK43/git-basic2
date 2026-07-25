'use client';

import React, { useState } from 'react';
import { Shield, Users, Building2, Utensils, AlertTriangle, CheckCircle2, FileSpreadsheet, Activity, Search } from 'lucide-react';

export const AdminDashboard: React.FC = () => {
  const [users, setUsers] = useState([
    { id: '1', name: 'Grand Hyatt Hotel', email: 'contact@hyatt.com', role: 'RESTAURANT', status: 'VERIFIED', fssai: '112233445566' },
    { id: '2', name: 'Sunshine Orphanage Trust', email: 'info@sunshine.org', role: 'NGO', status: 'VERIFIED', fssai: 'NGO-887766' },
    { id: '3', name: 'Rajesh Kumar Logistics', email: 'rajesh@expresslogistics.com', role: 'DELIVERY_PARTNER', status: 'PENDING_APPROVAL', fssai: 'DL-99887766' }
  ]);

  const handleApprove = (id: string) => {
    setUsers(users.map(u => u.id === id ? { ...u, status: 'VERIFIED' } : u));
  };

  return (
    <div className="space-y-8">

      {/* Global Platform Overview */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-4">
        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">Registered Platform Users</span>
            <Users className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-2xl font-bold text-white">1,420 Users</p>
          <span className="text-xs text-slate-400 mt-1">450 Restaurants • 280 NGOs</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-sky-500/20 bg-sky-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-sky-400">Total Food Saved</span>
            <Utensils className="w-5 h-5 text-sky-400" />
          </div>
          <p className="text-2xl font-bold text-white">50,000 kg</p>
          <span className="text-xs text-slate-400 mt-1">125,000 Meals Distributed</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-amber-500/20 bg-amber-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-amber-400">Pending Approvals</span>
            <AlertTriangle className="w-5 h-5 text-amber-400" />
          </div>
          <p className="text-2xl font-bold text-amber-400">3 Verification Queue</p>
          <span className="text-xs text-slate-400 mt-1">Requires FSSAI &amp; KYC Audit</span>
        </div>

        <div className="p-5 rounded-2xl glass-panel border border-emerald-500/20 bg-emerald-950/20">
          <div className="flex items-center justify-between mb-2">
            <span className="text-xs font-semibold text-emerald-400">Platform Uptime</span>
            <Activity className="w-5 h-5 text-emerald-400" />
          </div>
          <p className="text-2xl font-bold text-white">99.98%</p>
          <span className="text-xs text-slate-400 mt-1">AWS EKS Cluster Healthy</span>
        </div>
      </div>

      {/* Admin User & Entity Verification Table */}
      <div>
        <div className="flex flex-col sm:flex-row sm:items-center justify-between gap-4 mb-4">
          <div>
            <h2 className="text-xl font-bold text-white">Verification &amp; Compliance Management</h2>
            <p className="text-xs text-slate-400">Review entity registration licenses, FSSAI certificates, 80G tax exemptions, and driver licenses.</p>
          </div>
          <div className="flex items-center gap-2">
            <button className="px-4 py-2 rounded-xl bg-slate-900 border border-slate-800 text-xs font-semibold text-slate-300 hover:bg-slate-800 flex items-center gap-2">
              <FileSpreadsheet className="w-4 h-4 text-emerald-400" /> Export Audit Log
            </button>
          </div>
        </div>

        <div className="overflow-x-auto rounded-2xl glass-panel border border-slate-800">
          <table className="w-full text-left text-xs text-slate-300">
            <thead className="bg-slate-900 text-slate-400 uppercase font-semibold border-b border-slate-800">
              <tr>
                <th className="px-6 py-4">Entity Name / Email</th>
                <th className="px-6 py-4">Role</th>
                <th className="px-6 py-4">License / Reg Number</th>
                <th className="px-6 py-4">Verification Status</th>
                <th className="px-6 py-4">Action</th>
              </tr>
            </thead>
            <tbody className="divide-y divide-slate-800/80">
              {users.map((user) => (
                <tr key={user.id} className="hover:bg-slate-900/50 transition-colors">
                  <td className="px-6 py-4">
                    <strong className="text-white block">{user.name}</strong>
                    <span className="text-slate-400">{user.email}</span>
                  </td>
                  <td className="px-6 py-4 font-semibold text-slate-200">{user.role}</td>
                  <td className="px-6 py-4 font-mono text-slate-300">{user.fssai}</td>
                  <td className="px-6 py-4">
                    <span className={`px-2.5 py-1 rounded-full text-xs font-bold ${
                      user.status === 'VERIFIED'
                        ? 'bg-emerald-500/20 text-emerald-400 border border-emerald-500/30'
                        : 'bg-amber-500/20 text-amber-400 border border-amber-500/30'
                    }`}>
                      {user.status}
                    </span>
                  </td>
                  <td className="px-6 py-4">
                    {user.status !== 'VERIFIED' ? (
                      <button
                        onClick={() => handleApprove(user.id)}
                        className="px-3 py-1.5 rounded-lg bg-emerald-600 hover:bg-emerald-500 text-white font-semibold text-xs shadow-md shadow-emerald-600/20"
                      >
                        Approve License
                      </button>
                    ) : (
                      <span className="text-emerald-400 font-semibold flex items-center gap-1">
                        <CheckCircle2 className="w-4 h-4" /> Compliant
                      </span>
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
