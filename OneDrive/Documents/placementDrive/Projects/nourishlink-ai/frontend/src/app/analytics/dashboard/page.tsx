'use client';

import React, { useEffect, useState } from 'react';
import { impactService, ImpactSummaryDto, EsgReportDto } from '@/services/impactService';
import { Leaf, Droplets, Utensils, Car, FileText, Download, Award, ShieldCheck, Sparkles, TrendingUp, BarChart3 } from 'lucide-react';

export default function AnalyticsDashboardPage() {
  const [summary, setSummary] = useState<ImpactSummaryDto | null>(null);
  const [esgReport, setEsgReport] = useState<EsgReportDto | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [isGeneratingEsg, setIsGeneratingEsg] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');

  useEffect(() => {
    loadSummary();
  }, []);

  const loadSummary = async () => {
    try {
      setIsLoading(true);
      const data = await impactService.getSystemSummary();
      setSummary(data);
    } catch (err: any) {
      console.log('Error loading impact summary');
    } finally {
      setIsLoading(false);
    }
  };

  const handleGenerateEsgReport = async () => {
    try {
      setIsGeneratingEsg(true);
      setErrorMsg('');
      const report = await impactService.generateEsgReport();
      setEsgReport(report);
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'Failed to generate ESG Report. Ensure you are logged in as a Corporate Sponsor.');
    } finally {
      setIsGeneratingEsg(false);
    }
  };

  return (
    <div className="min-h-screen bg-slate-900 text-white p-6 md:p-10">
      <div className="max-w-6xl mx-auto space-y-8">
        
        {/* Banner Header */}
        <div className="bg-gradient-to-r from-emerald-600 via-teal-600 to-cyan-700 rounded-3xl p-8 shadow-2xl flex flex-col md:flex-row items-center justify-between gap-6">
          <div className="space-y-2 text-center md:text-left">
            <span className="bg-emerald-900/60 text-emerald-200 text-xs font-semibold uppercase px-3 py-1 rounded-full border border-emerald-400/30">
              Module 8 • Carbon Offset & ESG Intelligence
            </span>
            <h1 className="text-3xl font-extrabold flex items-center gap-3">
              <Leaf className="w-8 h-8 text-emerald-300" /> Environmental & ESG Impact Dashboard
            </h1>
            <p className="text-emerald-100 text-sm max-w-xl">
              Audited environmental metrics: CO₂e emissions avoided, water conserved, and Scope 3 ESG compliance reporting.
            </p>
          </div>

          <button
            onClick={handleGenerateEsgReport}
            disabled={isGeneratingEsg}
            className="bg-slate-950/60 hover:bg-slate-950 text-emerald-300 hover:text-white font-bold px-6 py-4 rounded-2xl border border-emerald-400/30 transition shadow-xl flex items-center gap-3"
          >
            <FileText className="w-5 h-5 text-emerald-400" /> Generate Audited ESG Report
          </button>
        </div>

        {errorMsg && (
          <div className="bg-rose-500/20 border border-rose-500/50 text-rose-200 px-4 py-3 rounded-2xl text-sm">
            {errorMsg}
          </div>
        )}

        {/* 4 Core Impact Metrics Matrix */}
        <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-6">
          
          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-2">
            <div className="flex items-center justify-between">
              <span className="text-xs text-slate-400 font-bold uppercase">Food Rescued</span>
              <div className="p-2.5 bg-emerald-500/10 text-emerald-400 rounded-xl border border-emerald-500/20">
                <Utensils className="w-5 h-5" />
              </div>
            </div>
            <div className="text-3xl font-extrabold text-white">
              {summary ? summary.totalFoodRescuedKg.toLocaleString() : 1250} <span className="text-sm font-normal text-slate-400">kg</span>
            </div>
            <div className="text-xs text-emerald-400">Diverted from Landfills</div>
          </div>

          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-2">
            <div className="flex items-center justify-between">
              <span className="text-xs text-slate-400 font-bold uppercase">CO₂e Avoided</span>
              <div className="p-2.5 bg-teal-500/10 text-teal-400 rounded-xl border border-teal-500/20">
                <Leaf className="w-5 h-5" />
              </div>
            </div>
            <div className="text-3xl font-extrabold text-teal-300">
              {summary ? summary.co2AvoidedKg.toLocaleString() : 3125} <span className="text-sm font-normal text-slate-400">kg</span>
            </div>
            <div className="text-xs text-teal-400">2.5 kg CO₂e Saved per kg Food</div>
          </div>

          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-2">
            <div className="flex items-center justify-between">
              <span className="text-xs text-slate-400 font-bold uppercase">Water Conserved</span>
              <div className="p-2.5 bg-cyan-500/10 text-cyan-400 rounded-xl border border-cyan-500/20">
                <Droplets className="w-5 h-5" />
              </div>
            </div>
            <div className="text-3xl font-extrabold text-cyan-300">
              {summary ? (summary.waterSavedLiters / 1000).toLocaleString() : 1250} <span className="text-sm font-normal text-slate-400">kL</span>
            </div>
            <div className="text-xs text-cyan-400">1,000 Liters Saved per kg Food</div>
          </div>

          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-2">
            <div className="flex items-center justify-between">
              <span className="text-xs text-slate-400 font-bold uppercase">Equiv. Cars Off Road</span>
              <div className="p-2.5 bg-purple-500/10 text-purple-400 rounded-xl border border-purple-500/20">
                <Car className="w-5 h-5" />
              </div>
            </div>
            <div className="text-3xl font-extrabold text-purple-300">
              {summary ? summary.equivalentCarsRemoved : 0.68} <span className="text-sm font-normal text-slate-400">Vehicles</span>
            </div>
            <div className="text-xs text-purple-400">Annual Emissions Equivalent</div>
          </div>

        </div>

        {/* ESG Corporate Compliance Section */}
        {esgReport && (
          <div className="bg-gradient-to-br from-slate-800 via-slate-900 to-slate-950 rounded-3xl p-8 border border-emerald-500/40 shadow-2xl space-y-6">
            <div className="flex flex-col md:flex-row justify-between items-start md:items-center gap-4">
              <div>
                <span className="bg-emerald-500/20 text-emerald-300 text-xs font-bold px-3 py-1 rounded-full border border-emerald-500/30">
                  Verified ESG Compliance Certificate
                </span>
                <h3 className="text-2xl font-extrabold text-white mt-2">{esgReport.organizationName}</h3>
                <p className="text-xs text-slate-400">Tax Registration: {esgReport.csrTaxId}</p>
              </div>

              <a
                href={esgReport.auditCertificateUrl}
                target="_blank"
                rel="noreferrer"
                className="bg-emerald-500 hover:bg-emerald-400 text-slate-950 font-bold px-5 py-3 rounded-xl transition flex items-center gap-2"
              >
                <Download className="w-4 h-4" /> Download Audited ESG PDF
              </a>
            </div>

            <div className="grid grid-cols-1 md:grid-cols-3 gap-4 pt-4 border-t border-slate-800">
              <div className="bg-slate-950 p-4 rounded-2xl border border-slate-800">
                <div className="text-xs text-slate-400 font-bold uppercase">Scope 3 Emissions Diverted</div>
                <div className="text-xl font-bold text-emerald-400 mt-1">{esgReport.scope3EmissionsAvoidedCo2eKg} kg CO₂e</div>
              </div>

              <div className="bg-slate-950 p-4 rounded-2xl border border-slate-800">
                <div className="text-xs text-slate-400 font-bold uppercase">Water Conserved</div>
                <div className="text-xl font-bold text-cyan-400 mt-1">{esgReport.waterConservedLiters.toLocaleString()} Liters</div>
              </div>

              <div className="bg-slate-950 p-4 rounded-2xl border border-slate-800">
                <div className="text-xs text-slate-400 font-bold uppercase">Total CSR Investment</div>
                <div className="text-xl font-bold text-amber-400 mt-1">₹{esgReport.totalFundingProvided.toLocaleString()}</div>
              </div>
            </div>
          </div>
        )}

      </div>
    </div>
  );
}
