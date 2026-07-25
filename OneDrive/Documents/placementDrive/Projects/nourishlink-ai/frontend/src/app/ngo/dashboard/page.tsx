'use client';

import React, { useEffect, useState } from 'react';
import { foodService, FoodItem } from '@/services/foodService';
import { orderService, OrderDto } from '@/services/orderService';
import { HeartHandshake, MapPin, Clock, CheckCircle, AlertTriangle, ArrowRight, ShieldCheck } from 'lucide-react';

export default function NgoDashboardPage() {
  const [availableFood, setAvailableFood] = useState<FoodItem[]>([]);
  const [activeClaims, setActiveClaims] = useState<OrderDto[]>([]);
  const [loading, setLoading] = useState(true);
  const [claimingId, setClaimingId] = useState<string | null>(null);
  const [error, setError] = useState<string | null>(null);
  const [successMsg, setSuccessMsg] = useState<string | null>(null);

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    setLoading(true);
    try {
      const foodData = await foodService.getAvailableFoodItems();
      setAvailableFood(foodData.content || []);

      const claimsData = await orderService.getMyClaims();
      setActiveClaims(claimsData.content || []);
    } catch (err: any) {
      setError('Failed to load NGO dashboard data.');
    } finally {
      setLoading(false);
    }
  };

  const handleClaim = async (foodId: string) => {
    setClaimingId(foodId);
    setError(null);
    setSuccessMsg(null);
    try {
      await orderService.claimFoodItem(foodId);
      setSuccessMsg('Surplus food claimed successfully! Reservation confirmed.');
      fetchData();
    } catch (err: any) {
      setError(err.response?.data?.message || 'Failed to claim food item.');
    } finally {
      setClaimingId(null);
    }
  };

  return (
    <div className="min-h-screen bg-slate-950 text-slate-100 p-8">
      <div className="max-w-7xl mx-auto space-y-8">

        {/* Top Header */}
        <div className="flex flex-col md:flex-row md:items-center justify-between gap-4 bg-slate-900 border border-slate-800 p-6 rounded-2xl">
          <div className="flex items-center gap-4">
            <div className="p-3 bg-emerald-500/10 text-emerald-400 rounded-xl">
              <HeartHandshake className="w-8 h-8" />
            </div>
            <div>
              <h1 className="text-2xl font-bold">NGO Surplus Food Matchmaker</h1>
              <p className="text-sm text-slate-400">Discover and claim fresh surplus meals in real-time within your radius.</p>
            </div>
          </div>
          <div className="flex gap-3">
            <span className="px-4 py-2 bg-emerald-500/10 border border-emerald-500/20 text-emerald-400 rounded-xl text-sm font-semibold flex items-center gap-2">
              <ShieldCheck className="w-4 h-4" /> Verified NGO Status
            </span>
          </div>
        </div>

        {error && (
          <div className="p-4 bg-rose-500/10 border border-rose-500/20 text-rose-400 rounded-xl text-sm">
            {error}
          </div>
        )}

        {successMsg && (
          <div className="p-4 bg-emerald-500/10 border border-emerald-500/20 text-emerald-400 rounded-xl text-sm">
            {successMsg}
          </div>
        )}

        {/* Available Surplus Food Section */}
        <div className="space-y-4">
          <h2 className="text-xl font-bold flex items-center gap-2 text-emerald-400">
            Available Surplus Food Batches Nearby
          </h2>

          {loading ? (
            <div className="p-8 text-center text-slate-500">Loading nearby surplus food listings...</div>
          ) : availableFood.length === 0 ? (
            <div className="p-8 bg-slate-900 border border-slate-800 rounded-2xl text-center text-slate-400">
              No active surplus food batches currently available in your radius.
            </div>
          ) : (
            <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
              {availableFood.map((food) => (
                <div key={food.id} className="bg-slate-900 border border-slate-800 hover:border-emerald-500/50 rounded-2xl p-6 transition flex flex-col justify-between">
                  <div className="space-y-3">
                    <div className="flex justify-between items-start">
                      <span className="px-3 py-1 bg-emerald-500/10 text-emerald-400 text-xs font-semibold rounded-full border border-emerald-500/20">
                        {food.category}
                      </span>
                      <span className="text-xs text-slate-400 flex items-center gap-1">
                        <Clock className="w-3.5 h-3.5" /> Expires in {Math.max(0, Math.round((new Date(food.expiresAt).getTime() - Date.now()) / (1000 * 60 * 60)))}h
                      </span>
                    </div>

                    <h3 className="text-lg font-bold text-slate-100">{food.title}</h3>
                    <p className="text-sm text-slate-400 line-clamp-2">{food.description || 'Fresh quality surplus food ready for immediate distribution.'}</p>

                    <div className="pt-2 border-t border-slate-800 space-y-2 text-xs text-slate-300">
                      <div className="flex items-center gap-2">
                        <MapPin className="w-4 h-4 text-emerald-400" />
                        <span>{food.restaurantName}</span>
                      </div>
                      <div className="flex justify-between text-slate-400">
                        <span>Quantity: <strong className="text-slate-200">{food.quantityKg} KG</strong></span>
                        <span>Estimated Meals: <strong className="text-emerald-400">{food.estimatedServings} servings</strong></span>
                      </div>
                    </div>
                  </div>

                  <button
                    onClick={() => handleClaim(food.id)}
                    disabled={claimingId === food.id}
                    className="w-full mt-6 py-3 bg-emerald-500 hover:bg-emerald-600 disabled:opacity-50 text-slate-950 font-bold rounded-xl transition flex items-center justify-center gap-2"
                  >
                    {claimingId === food.id ? 'Reserving...' : 'Claim Surplus Food'} <ArrowRight className="w-4 h-4" />
                  </button>
                </div>
              ))}
            </div>
          )}
        </div>

        {/* My Claimed Orders Section */}
        <div className="space-y-4 pt-6">
          <h2 className="text-xl font-bold text-slate-100">My Claimed Reservations & Orders</h2>

          {activeClaims.length === 0 ? (
            <div className="p-8 bg-slate-900 border border-slate-800 rounded-2xl text-center text-slate-400">
              No active food reservations claimed yet.
            </div>
          ) : (
            <div className="bg-slate-900 border border-slate-800 rounded-2xl overflow-hidden">
              <table className="w-full text-left text-sm text-slate-300">
                <thead className="bg-slate-950 text-slate-400 uppercase text-xs border-b border-slate-800">
                  <tr>
                    <th className="p-4">Food Dish</th>
                    <th className="p-4">Restaurant</th>
                    <th className="p-4">Servings</th>
                    <th className="p-4">Status</th>
                    <th className="p-4">Pickup QR</th>
                  </tr>
                </thead>
                <tbody className="divide-y divide-slate-800">
                  {activeClaims.map((order) => (
                    <tr key={order.id} className="hover:bg-slate-800/50">
                      <td className="p-4 font-semibold text-slate-100">{order.foodTitle}</td>
                      <td className="p-4">{order.restaurantName}</td>
                      <td className="p-4 text-emerald-400 font-bold">{order.estimatedServings} meals ({order.quantityKg} KG)</td>
                      <td className="p-4">
                        <span className="px-3 py-1 bg-amber-500/10 text-amber-400 border border-amber-500/20 text-xs font-semibold rounded-full">
                          {order.orderStatus}
                        </span>
                      </td>
                      <td className="p-4 font-mono text-xs text-slate-400">{order.pickupVerificationQr}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>

      </div>
    </div>
  );
}
