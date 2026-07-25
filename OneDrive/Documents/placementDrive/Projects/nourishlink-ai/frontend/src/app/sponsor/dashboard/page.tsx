'use client';

import React, { useEffect, useState } from 'react';
import { useRouter } from 'next/navigation';
import { useAuth } from '@/context/AuthContext';
import { sponsorService, SponsorDto } from '@/services/sponsorService';
import { paymentService, PaymentResponseDto } from '@/services/paymentService';
import { HeartHandshake, Award, CreditCard, DollarSign, Download, Building2, ShieldCheck, Sparkles, TrendingUp } from 'lucide-react';

export default function SponsorDashboardPage() {
  const { user, isAuthenticated, isLoading } = useAuth();
  const router = useRouter();

  const [sponsorProfile, setSponsorProfile] = useState<SponsorDto | null>(null);
  const [leaderboard, setLeaderboard] = useState<SponsorDto[]>([]);
  const [history, setHistory] = useState<PaymentResponseDto[]>([]);
  const [donationAmount, setDonationAmount] = useState<number>(2500);
  const [companyName, setCompanyName] = useState('');
  const [csrTaxId, setCsrTaxId] = useState('');
  const [isSubmitting, setIsSubmitting] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');
  const [successMsg, setSuccessMsg] = useState('');

  useEffect(() => {
    if (!isLoading && !isAuthenticated) {
      router.push('/login');
    } else if (isAuthenticated) {
      loadData();
    }
  }, [isAuthenticated, isLoading, router]);

  const loadData = async () => {
    try {
      const [boardData, histData] = await Promise.all([
        sponsorService.getLeaderboard(),
        paymentService.getHistory().catch(() => [])
      ]);
      setLeaderboard(boardData);
      setHistory(histData);

      const me = await sponsorService.getMyProfile().catch(() => null);
      if (me) {
        setSponsorProfile(me);
        setCompanyName(me.companyName || '');
        setCsrTaxId(me.csrTaxId || '');
      }
    } catch (err: any) {
      console.log('Sponsor data load initial state');
    }
  };

  const handleRegisterSponsor = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      setErrorMsg('');
      const res = await sponsorService.registerSponsor({ companyName, csrTaxId });
      setSponsorProfile(res);
      setSuccessMsg('Corporate Sponsor Profile registered successfully!');
      loadData();
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'Failed to update sponsor profile');
    }
  };

  const handleDonate = async (amount: number) => {
    try {
      setIsSubmitting(true);
      setErrorMsg('');
      const res = await paymentService.initiatePayment({ amount, paymentMethod: 'RAZORPAY' });
      setSuccessMsg(`Thank you! ₹${amount} donated successfully. ${res.mealsFunded} meals funded!`);
      loadData();
      setTimeout(() => setSuccessMsg(''), 4000);
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'Payment processing failed');
    } finally {
      setIsSubmitting(false);
    }
  };

  const calculatedMeals = Math.floor(donationAmount / 25);

  return (
    <div className="min-h-screen bg-slate-900 text-white p-6 md:p-10">
      <div className="max-w-6xl mx-auto space-y-8">
        
        {/* Banner Header */}
        <div className="bg-gradient-to-r from-amber-600 via-amber-700 to-orange-800 rounded-3xl p-8 shadow-2xl flex flex-col md:flex-row items-center justify-between gap-6">
          <div className="space-y-2 text-center md:text-left">
            <span className="bg-amber-900/60 text-amber-200 text-xs font-semibold uppercase px-3 py-1 rounded-full border border-amber-400/30">
              Module 5 • Corporate CSR & Impact Engine
            </span>
            <h1 className="text-3xl font-extrabold flex items-center gap-3">
              <HeartHandshake className="w-8 h-8 text-amber-300" /> Sponsor & CSR Funding Portal
            </h1>
            <p className="text-amber-100 text-sm max-w-xl">
              Fund surplus food logistics, cold-chain transport, and packaging micro-grants with instant 80G tax receipts.
            </p>
          </div>

          <div className="bg-slate-950/40 backdrop-blur-md p-6 rounded-2xl border border-white/10 text-center space-y-1">
            <div className="text-xs text-amber-300 font-bold uppercase">Meals Funded Impact</div>
            <div className="text-4xl font-extrabold text-white">
              {sponsorProfile ? sponsorProfile.totalMealsFunded : 0}
            </div>
            <div className="text-xs text-amber-200">
              Total ₹{sponsorProfile ? sponsorProfile.totalFundedAmount : 0} Donated
            </div>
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

        {/* Corporate Profile & Micro-Grant Checkout */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
          
          {/* Corporate Profile Setup */}
          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-4">
            <h3 className="text-lg font-bold flex items-center gap-2 text-amber-400">
              <Building2 className="w-5 h-5" /> CSR Profile & 80G Tax Info
            </h3>

            <form onSubmit={handleRegisterSponsor} className="space-y-4">
              <div>
                <label className="text-xs text-slate-400 font-semibold uppercase">Company / Organization Name</label>
                <input
                  type="text"
                  value={companyName}
                  onChange={(e) => setCompanyName(e.target.value)}
                  placeholder="e.g. Tata Consultancy Services CSR"
                  className="w-full mt-1 bg-slate-900 border border-slate-700 rounded-xl p-3 text-sm text-white focus:outline-none focus:border-amber-500"
                  required
                />
              </div>

              <div>
                <label className="text-xs text-slate-400 font-semibold uppercase">80G / CSR Tax ID</label>
                <input
                  type="text"
                  value={csrTaxId}
                  onChange={(e) => setCsrTaxId(e.target.value)}
                  placeholder="e.g. CSR-80G-998822"
                  className="w-full mt-1 bg-slate-900 border border-slate-700 rounded-xl p-3 text-sm text-white focus:outline-none focus:border-amber-500"
                />
              </div>

              <button
                type="submit"
                className="w-full bg-amber-600 hover:bg-amber-500 text-slate-950 font-bold py-3 rounded-xl transition shadow-lg"
              >
                Save CSR Profile
              </button>
            </form>
          </div>

          {/* Micro-Grant Quick Donate Drawer */}
          <div className="md:col-span-2 bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-6">
            <h3 className="text-lg font-bold flex items-center gap-2 text-amber-400">
              <Sparkles className="w-5 h-5" /> Micro-Grant Sponsorship Checkout
            </h3>

            <div className="bg-slate-950/80 p-6 rounded-2xl border border-slate-800 space-y-4">
              <div className="flex flex-col md:flex-row justify-between items-center gap-4">
                <div>
                  <div className="text-xs text-slate-400 font-bold uppercase">Donation Amount</div>
                  <div className="text-2xl font-extrabold text-amber-400">₹{donationAmount.toLocaleString()}</div>
                </div>

                <div className="bg-amber-500/10 border border-amber-500/30 px-4 py-2 rounded-xl text-center">
                  <div className="text-xs text-amber-300 font-bold uppercase">Impact Math</div>
                  <div className="text-sm font-bold text-white">Provides ~{calculatedMeals} Meals</div>
                </div>
              </div>

              {/* Preset Buttons */}
              <div className="grid grid-cols-4 gap-3">
                {[1000, 2500, 5000, 10000].map((amt) => (
                  <button
                    key={amt}
                    type="button"
                    onClick={() => setDonationAmount(amt)}
                    className={`py-2.5 rounded-xl text-xs font-bold transition border ${
                      donationAmount === amt
                        ? 'bg-amber-500 text-slate-950 border-amber-400 shadow-md'
                        : 'bg-slate-900 text-slate-300 border-slate-700 hover:bg-slate-800'
                    }`}
                  >
                    ₹{amt.toLocaleString()}
                  </button>
                ))}
              </div>

              <button
                onClick={() => handleDonate(donationAmount)}
                disabled={isSubmitting}
                className="w-full bg-gradient-to-r from-amber-500 to-orange-500 hover:from-amber-400 hover:to-orange-400 text-slate-950 font-bold py-3.5 rounded-xl transition shadow-xl flex items-center justify-center gap-2"
              >
                <CreditCard className="w-5 h-5" /> Sponsor ₹{donationAmount.toLocaleString()} Now via Razorpay / UPI
              </button>
            </div>
          </div>
        </div>

        {/* Corporate Donors Leaderboard & History */}
        <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
          
          {/* Top CSR Donors Leaderboard */}
          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-4">
            <h3 className="text-xl font-bold flex items-center gap-2 text-amber-400">
              <Award className="w-6 h-6" /> Corporate CSR Leaderboard
            </h3>

            <div className="space-y-3">
              {leaderboard.length === 0 ? (
                <p className="text-slate-400 text-sm">No corporate sponsors listed yet.</p>
              ) : (
                leaderboard.map((item, idx) => (
                  <div key={item.id} className="bg-slate-900/90 rounded-2xl p-4 border border-slate-800 flex justify-between items-center">
                    <div className="flex items-center gap-3">
                      <div className="w-8 h-8 rounded-full bg-amber-500/20 border border-amber-400/40 text-amber-300 font-bold text-xs flex items-center justify-center">
                        #{idx + 1}
                      </div>
                      <div>
                        <div className="font-bold text-white text-sm">{item.companyName || item.fullName}</div>
                        <div className="text-xs text-slate-400">Tax ID: {item.csrTaxId || 'N/A'}</div>
                      </div>
                    </div>

                    <div className="text-right">
                      <div className="text-sm font-bold text-amber-400">{item.totalMealsFunded} Meals</div>
                      <div className="text-xs text-slate-400">₹{item.totalFundedAmount}</div>
                    </div>
                  </div>
                ))
              )}
            </div>
          </div>

          {/* Payment History */}
          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-4">
            <h3 className="text-xl font-bold flex items-center gap-2 text-white">
              <TrendingUp className="w-6 h-6 text-emerald-400" /> Donation & 80G History
            </h3>

            <div className="space-y-3">
              {history.length === 0 ? (
                <p className="text-slate-400 text-sm">No donation transactions recorded.</p>
              ) : (
                history.map((tx) => (
                  <div key={tx.id} className="bg-slate-900/90 rounded-2xl p-4 border border-slate-800 flex justify-between items-center">
                    <div>
                      <div className="font-bold text-emerald-400 text-sm">₹{tx.amount}</div>
                      <div className="text-xs text-slate-400">{tx.transactionReference}</div>
                    </div>

                    <div className="flex items-center gap-3">
                      <span className="bg-emerald-500/20 text-emerald-300 text-xs font-bold px-3 py-1 rounded-full border border-emerald-500/30">
                        {tx.mealsFunded} Meals
                      </span>
                      <a
                        href={tx.receiptUrl}
                        target="_blank"
                        rel="noreferrer"
                        className="bg-slate-800 hover:bg-slate-700 p-2 rounded-xl text-slate-300 hover:text-white transition"
                        title="Download 80G Tax Receipt"
                      >
                        <Download className="w-4 h-4" />
                      </a>
                    </div>
                  </div>
                ))
              )}
            </div>
          </div>

        </div>

      </div>
    </div>
  );
}
