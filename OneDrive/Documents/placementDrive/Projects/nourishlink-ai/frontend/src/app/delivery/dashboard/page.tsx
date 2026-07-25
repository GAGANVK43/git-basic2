'use client';

import React, { useEffect, useState } from 'react';
import { useRouter } from 'next/navigation';
import { useAuth } from '@/context/AuthContext';
import { deliveryService, DeliveryAssignmentDto, DeliveryPartnerDto } from '@/services/deliveryService';
import { Truck, MapPin, Navigation, CheckCircle, Clock, ShieldCheck, Compass, Radio } from 'lucide-react';

export default function DeliveryDashboardPage() {
  const { user, isAuthenticated, isLoading } = useAuth();
  const router = useRouter();

  const [partnerProfile, setPartnerProfile] = useState<DeliveryPartnerDto | null>(null);
  const [assignments, setAssignments] = useState<DeliveryAssignmentDto[]>([]);
  const [isPinging, setIsPinging] = useState(false);
  const [lat, setLat] = useState<number>(19.0760);
  const [lng, setLng] = useState<number>(72.8777);
  const [vehicleType, setVehicleType] = useState('MOTORCYCLE');
  const [errorMsg, setErrorMsg] = useState('');
  const [successMsg, setSuccessMsg] = useState('');

  useEffect(() => {
    if (!isLoading && !isAuthenticated) {
      router.push('/login');
    } else if (isAuthenticated) {
      loadDeliveries();
    }
  }, [isAuthenticated, isLoading, router]);

  const loadDeliveries = async () => {
    try {
      const data = await deliveryService.getMyDeliveries();
      setAssignments(data);
    } catch (err: any) {
      // Driver profile might not exist yet
      console.log('Driver profile missing or no active deliveries');
    }
  };

  const handleRegisterDriver = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      setErrorMsg('');
      const res = await deliveryService.registerPartner({
        vehicleType,
        initialLatitude: lat,
        initialLongitude: lng,
      });
      setPartnerProfile(res);
      setSuccessMsg('Successfully registered as a Volunteer Delivery Partner!');
      loadDeliveries();
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'Failed to register partner profile');
    }
  };

  const handleSendTelemetry = async () => {
    try {
      setIsPinging(true);
      // Simulate minor movement
      const nextLat = lat + (Math.random() - 0.5) * 0.005;
      const nextLng = lng + (Math.random() - 0.5) * 0.005;
      setLat(nextLat);
      setLng(nextLng);

      const res = await deliveryService.updateLocation({
        latitude: nextLat,
        longitude: nextLng,
      });
      setPartnerProfile(res);
      setSuccessMsg('Live location telemetry updated successfully!');
      setTimeout(() => setSuccessMsg(''), 3000);
    } catch (err: any) {
      setErrorMsg('Failed to update telemetry location');
    } finally {
      setIsPinging(false);
    }
  };

  const handleUpdateStatus = async (id: string, newStatus: string) => {
    try {
      await deliveryService.updateAssignmentStatus(id, newStatus);
      setSuccessMsg(`Status updated to ${newStatus}`);
      loadDeliveries();
      setTimeout(() => setSuccessMsg(''), 3000);
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'Failed to update status');
    }
  };

  return (
    <div className="min-h-screen bg-slate-900 text-white p-6 md:p-10">
      <div className="max-w-6xl mx-auto space-y-8">
        
        {/* Header Banner */}
        <div className="bg-gradient-to-r from-emerald-600 to-teal-700 rounded-3xl p-8 shadow-2xl flex flex-col md:flex-row items-center justify-between gap-6">
          <div className="space-y-2 text-center md:text-left">
            <span className="bg-emerald-800/60 text-emerald-200 text-xs font-semibold uppercase px-3 py-1 rounded-full border border-emerald-400/30">
              Module 4 • Volunteer Dispatch & Telemetry
            </span>
            <h1 className="text-3xl font-extrabold flex items-center gap-3">
              <Truck className="w-8 h-8 text-emerald-300" /> Driver Dispatch & Live Telemetry
            </h1>
            <p className="text-emerald-100 text-sm max-w-xl">
              Real-time spatial dispatch, interactive route tracking, and proof-of-delivery verification for volunteer drivers.
            </p>
          </div>

          <div className="bg-slate-950/40 backdrop-blur-md p-4 rounded-2xl border border-white/10 flex items-center gap-4">
            <Radio className={`w-6 h-6 ${isPinging ? 'text-emerald-400 animate-ping' : 'text-emerald-400'}`} />
            <div>
              <div className="text-xs text-slate-400 uppercase font-semibold">GPS Telemetry Engine</div>
              <div className="text-sm font-bold text-white">Lat: {lat.toFixed(4)}, Lng: {lng.toFixed(4)}</div>
            </div>
            <button
              onClick={handleSendTelemetry}
              disabled={isPinging}
              className="bg-emerald-500 hover:bg-emerald-600 text-slate-950 font-bold px-4 py-2 rounded-xl text-xs transition shadow-md"
            >
              Ping GPS
            </button>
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

        {/* Setup / Status Grid */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
          {/* Driver Registration / Profile */}
          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-4">
            <h3 className="text-lg font-bold flex items-center gap-2 text-emerald-400">
              <Navigation className="w-5 h-5" /> Driver Profile Setup
            </h3>
            <form onSubmit={handleRegisterDriver} className="space-y-4">
              <div>
                <label className="text-xs text-slate-400 font-semibold uppercase">Vehicle Mode</label>
                <select
                  value={vehicleType}
                  onChange={(e) => setVehicleType(e.target.value)}
                  className="w-full mt-1 bg-slate-900 border border-slate-700 rounded-xl p-3 text-sm text-white focus:outline-none focus:border-emerald-500"
                >
                  <option value="BICYCLE">Bicycle / E-Bike</option>
                  <option value="MOTORCYCLE">Motorcycle / Scooter</option>
                  <option value="CAR">Four-Wheeler / Electric Car</option>
                  <option value="VAN">Commercial Cargo Van</option>
                </select>
              </div>

              <button
                type="submit"
                className="w-full bg-emerald-600 hover:bg-emerald-500 text-slate-950 font-bold py-3 rounded-xl transition shadow-lg"
              >
                Save / Go Active
              </button>
            </form>
          </div>

          {/* Active Route Telemetry Simulation */}
          <div className="md:col-span-2 bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-4">
            <h3 className="text-lg font-bold flex items-center gap-2 text-emerald-400">
              <Compass className="w-5 h-5" /> Active Route Simulation Matrix
            </h3>
            <div className="bg-slate-950/80 rounded-2xl p-6 border border-slate-800 flex flex-col md:flex-row items-center justify-around gap-6 text-center">
              <div className="space-y-1">
                <div className="text-xs text-slate-400 font-bold uppercase">Pickup Point</div>
                <div className="text-sm font-bold text-white flex items-center gap-1 justify-center">
                  <MapPin className="w-4 h-4 text-emerald-400" /> Restaurant Hub
                </div>
                <div className="text-xs text-slate-500">Powai, Mumbai</div>
              </div>

              <div className="w-full md:w-32 h-1 bg-gradient-to-r from-emerald-500 to-teal-500 rounded-full relative">
                <div className="absolute -top-2 left-1/2 -translate-x-1/2 bg-emerald-400 w-5 h-5 rounded-full flex items-center justify-center animate-bounce shadow-lg">
                  <Truck className="w-3 h-3 text-slate-950" />
                </div>
              </div>

              <div className="space-y-1">
                <div className="text-xs text-slate-400 font-bold uppercase">Dropoff Point</div>
                <div className="text-sm font-bold text-white flex items-center gap-1 justify-center">
                  <ShieldCheck className="w-4 h-4 text-teal-400" /> NGO Shelter Hub
                </div>
                <div className="text-xs text-slate-500">Robin Hood Army, Mumbai</div>
              </div>
            </div>
          </div>
        </div>

        {/* Assigned Deliveries List */}
        <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-6">
          <h3 className="text-xl font-bold flex items-center gap-2 text-white">
            <Clock className="w-6 h-6 text-emerald-400" /> Assigned Delivery Tasks
          </h3>

          {assignments.length === 0 ? (
            <div className="text-center py-12 bg-slate-900/50 rounded-2xl border border-dashed border-slate-700">
              <Truck className="w-12 h-12 text-slate-600 mx-auto mb-3" />
              <p className="text-slate-400 font-medium">No active delivery assignments at this moment.</p>
            </div>
          ) : (
            <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
              {assignments.map((item) => (
                <div key={item.id} className="bg-slate-900/90 rounded-2xl p-6 border border-slate-700 space-y-4 shadow-xl">
                  <div className="flex justify-between items-start border-b border-slate-800 pb-3">
                    <div>
                      <h4 className="font-bold text-emerald-300 text-lg">{item.foodTitle}</h4>
                      <p className="text-xs text-slate-400">Order ID: {item.orderId.substring(0, 8)}...</p>
                    </div>
                    <span className="bg-emerald-500/20 text-emerald-300 text-xs font-bold px-3 py-1 rounded-full border border-emerald-500/30">
                      {item.status}
                    </span>
                  </div>

                  <div className="space-y-2 text-sm">
                    <div className="flex items-center gap-2 text-slate-300">
                      <MapPin className="w-4 h-4 text-emerald-400 shrink-0" />
                      <div>
                        <span className="font-semibold text-white">{item.restaurantName}</span>
                        <span className="text-xs text-slate-400 block">{item.restaurantAddress}</span>
                      </div>
                    </div>
                    <div className="flex items-center gap-2 text-slate-300">
                      <ShieldCheck className="w-4 h-4 text-teal-400 shrink-0" />
                      <div>
                        <span className="font-semibold text-white">{item.ngoName}</span>
                        <span className="text-xs text-slate-400 block">{item.ngoAddress}</span>
                      </div>
                    </div>
                  </div>

                  <div className="bg-slate-950 p-3 rounded-xl border border-slate-800 flex justify-between items-center text-xs">
                    <div>
                      <span className="text-slate-400 block">Pickup Code</span>
                      <span className="font-mono font-bold text-emerald-400">{item.pickupVerificationQr}</span>
                    </div>
                    <div>
                      <span className="text-slate-400 block">Delivery Code</span>
                      <span className="font-mono font-bold text-teal-400">{item.deliveryVerificationQr}</span>
                    </div>
                  </div>

                  <div className="flex gap-3 pt-2">
                    {item.status === 'ASSIGNED' && (
                      <button
                        onClick={() => handleUpdateStatus(item.id, 'PICKED_UP')}
                        className="flex-1 bg-emerald-600 hover:bg-emerald-500 text-slate-950 font-bold py-2.5 rounded-xl text-xs transition"
                      >
                        Confirm Food Pickup
                      </button>
                    )}
                    {item.status === 'PICKED_UP' && (
                      <button
                        onClick={() => handleUpdateStatus(item.id, 'COMPLETED')}
                        className="flex-1 bg-teal-500 hover:bg-teal-400 text-slate-950 font-bold py-2.5 rounded-xl text-xs transition"
                      >
                        Confirm Delivery Completed
                      </button>
                    )}
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>

      </div>
    </div>
  );
}
