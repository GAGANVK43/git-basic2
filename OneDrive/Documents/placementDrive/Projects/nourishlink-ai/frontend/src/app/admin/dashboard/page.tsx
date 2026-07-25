'use client';

import React, { useEffect, useState } from 'react';
import { useRouter } from 'next/navigation';
import { useAuth } from '@/context/AuthContext';
import { adminService, AuditLogDto } from '@/services/adminService';
import { ShieldCheck, Building2, UserCheck, Activity, Search, CheckCircle2, XCircle, FileSpreadsheet, Lock, AlertTriangle } from 'lucide-react';

export default function AdminDashboardPage() {
  const { user, isAuthenticated, isLoading } = useAuth();
  const router = useRouter();

  const [auditLogs, setAuditLogs] = useState<AuditLogDto[]>([]);
  const [targetEntityId, setTargetEntityId] = useState('');
  const [isLoadingData, setIsLoadingData] = useState(true);
  const [errorMsg, setErrorMsg] = useState('');
  const [successMsg, setSuccessMsg] = useState('');

  useEffect(() => {
    if (!isLoading && !isAuthenticated) {
      router.push('/login');
    } else if (isAuthenticated) {
      loadLogs();
    }
  }, [isAuthenticated, isLoading, router]);

  const loadLogs = async () => {
    try {
      setIsLoadingData(true);
      const logs = await adminService.getAuditLogs().catch(() => []);
      setAuditLogs(logs);
    } catch (err: any) {
      setErrorMsg('Failed to load system audit logs.');
    } finally {
      setIsLoadingData(false);
    }
  };

  const handleVerifyRestaurant = async () => {
    if (!targetEntityId) return;
    try {
      setErrorMsg('');
      await adminService.verifyRestaurant(targetEntityId);
      setSuccessMsg(`Restaurant (${targetEntityId}) FSSAI License verified!`);
      setTargetEntityId('');
      loadLogs();
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'Verification failed');
    }
  };

  const handleVerifyNgo = async () => {
    if (!targetEntityId) return;
    try {
      setErrorMsg('');
      await adminService.verifyNgo(targetEntityId);
      setSuccessMsg(`NGO (${targetEntityId}) registration verified!`);
      setTargetEntityId('');
      loadLogs();
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'Verification failed');
    }
  };

  return (
    <div className="min-h-screen bg-slate-900 text-white p-6 md:p-10">
      <div className="max-w-6xl mx-auto space-y-8">
        
        {/* Banner Header */}
        <div className="bg-gradient-to-r from-red-700 via-rose-700 to-pink-800 rounded-3xl p-8 shadow-2xl flex flex-col md:flex-row items-center justify-between gap-6">
          <div className="space-y-2 text-center md:text-left">
            <span className="bg-red-900/60 text-red-200 text-xs font-semibold uppercase px-3 py-1 rounded-full border border-red-400/30">
              Module 9 • Super Admin & Governance Core
            </span>
            <h1 className="text-3xl font-extrabold flex items-center gap-3">
              <ShieldCheck className="w-8 h-8 text-rose-300" /> Super Admin Operations Console
            </h1>
            <p className="text-rose-100 text-sm max-w-xl">
              FSSAI license verification, NGO registration compliance, user account suspension, and real-time immutable audit streams.
            </p>
          </div>

          <div className="bg-slate-950/50 backdrop-blur-md px-6 py-4 rounded-2xl border border-white/10 text-center space-y-1">
            <div className="text-xs text-rose-300 font-bold uppercase">Audit Events</div>
            <div className="text-3xl font-extrabold text-white">{auditLogs.length}</div>
          </div>
        </div>

        {errorMsg && (
          <div className="bg-rose-500/20 border border-rose-500/50 text-rose-200 px-4 py-3 rounded-2xl text-sm">
            {errorMsg}
          </div>
        )}

        {successMsg && (
          <div className="bg-emerald-500/20 border border-emerald-500/50 text-emerald-200 px-4 py-3 rounded-2xl text-sm">
            {successMsg}
          </div>
        )}

        {/* Verification Control Console */}
        <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-4">
          <h3 className="text-xl font-bold flex items-center gap-2 text-rose-400">
            <Building2 className="w-5 h-5" /> FSSAI & NGO Verification Queue
          </h3>

          <div className="flex flex-col sm:flex-row gap-4">
            <input
              type="text"
              value={targetEntityId}
              onChange={(e) => setTargetEntityId(e.target.value)}
              placeholder="Enter Restaurant UUID or NGO UUID"
              className="flex-1 bg-slate-900 border border-slate-700 rounded-xl p-3.5 text-sm text-white focus:outline-none focus:border-rose-500"
            />

            <button
              onClick={handleVerifyRestaurant}
              className="bg-emerald-600 hover:bg-emerald-500 font-bold px-5 py-3.5 rounded-xl transition flex items-center justify-center gap-2"
            >
              <CheckCircle2 className="w-4 h-4" /> Verify Restaurant FSSAI
            </button>

            <button
              onClick={handleVerifyNgo}
              className="bg-blue-600 hover:bg-blue-500 font-bold px-5 py-3.5 rounded-xl transition flex items-center justify-center gap-2"
            >
              <UserCheck className="w-4 h-4" /> Verify NGO Account
            </button>
          </div>
        </div>

        {/* Real-time System Audit Stream */}
        <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-4">
          <h3 className="text-xl font-bold flex items-center gap-2 text-white">
            <Activity className="w-5 h-5 text-rose-400" /> Immutable System Audit Log Feed
          </h3>

          <div className="space-y-3">
            {auditLogs.length === 0 ? (
              <p className="text-slate-400 text-sm">No administrative audit events recorded yet.</p>
            ) : (
              auditLogs.map((log) => (
                <div key={log.id} className="bg-slate-900/90 rounded-2xl p-4 border border-slate-800 flex justify-between items-center">
                  <div className="space-y-1">
                    <div className="flex items-center gap-3">
                      <span className="bg-rose-500/20 text-rose-300 text-xs font-bold px-2.5 py-0.5 rounded-full border border-rose-500/30">
                        {log.action}
                      </span>
                      <span className="font-bold text-white text-sm">{log.entityName}</span>
                    </div>
                    <p className="text-xs text-slate-300">{log.details}</p>
                    <div className="text-xs text-slate-500">By: {log.actorEmail} • IP: {log.ipAddress || '127.0.0.1'}</div>
                  </div>

                  <div className="text-xs text-slate-400">
                    {new Date(log.timestamp).toLocaleString()}
                  </div>
                </div>
              ))
            )}
          </div>
        </div>

      </div>
    </div>
  );
}
