'use client';

import React, { useState } from 'react';
import { aiService, PredictionResponseDto, DynamicPricingResponseDto } from '@/services/aiService';
import { BrainCircuit, Sparkles, TrendingDown, Clock, Percent, Sliders, Zap, Tag, ShieldAlert } from 'lucide-react';

export default function AiForecastingPage() {
  const [restaurantId, setRestaurantId] = useState('11111111-2222-3333-4444-555555555555');
  const [category, setCategory] = useState('COOKED_MEAL');
  const [servings, setServings] = useState(200);
  
  const [basePrice, setBasePrice] = useState(120);
  const [hoursRemaining, setHoursRemaining] = useState(3);

  const [prediction, setPrediction] = useState<PredictionResponseDto | null>(null);
  const [dynamicPricing, setDynamicPricing] = useState<DynamicPricingResponseDto | null>(null);
  
  const [isLoadingPred, setIsLoadingPred] = useState(false);
  const [isLoadingPrice, setIsLoadingPrice] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');

  const handlePredictSurplus = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      setIsLoadingPred(true);
      setErrorMsg('');
      const res = await aiService.predictSurplus({
        restaurantId,
        foodCategory: category,
        estimatedDailyServings: servings
      });
      setPrediction(res);
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'AI prediction failed. Ensure restaurant ID is valid.');
    } finally {
      setIsLoadingPred(false);
    }
  };

  const handleCalculatePrice = async () => {
    try {
      setIsLoadingPrice(true);
      setErrorMsg('');
      const now = new Date();
      const prepTime = new Date(now.getTime() - (8 - hoursRemaining) * 60 * 60 * 1000).toISOString();
      const expTime = new Date(now.getTime() + hoursRemaining * 60 * 60 * 1000).toISOString();

      const res = await aiService.calculateDynamicPrice({
        basePricePerKg: basePrice,
        preparedTime: prepTime,
        expiryTime: expTime
      });
      setDynamicPricing(res);
    } catch (err: any) {
      setErrorMsg(err.response?.data?.message || 'Dynamic price calculation failed');
    } finally {
      setIsLoadingPrice(false);
    }
  };

  return (
    <div className="min-h-screen bg-slate-900 text-white p-6 md:p-10">
      <div className="max-w-6xl mx-auto space-y-8">
        
        {/* Banner Header */}
        <div className="bg-gradient-to-r from-purple-600 via-indigo-600 to-blue-700 rounded-3xl p-8 shadow-2xl flex flex-col md:flex-row items-center justify-between gap-6">
          <div className="space-y-2 text-center md:text-left">
            <span className="bg-purple-900/60 text-purple-200 text-xs font-semibold uppercase px-3 py-1 rounded-full border border-purple-400/30">
              Module 6 • AI Forecasting & Dynamic Decay Engine
            </span>
            <h1 className="text-3xl font-extrabold flex items-center gap-3">
              <BrainCircuit className="w-8 h-8 text-purple-300" /> AI Demand & Dynamic Pricing Matrix
            </h1>
            <p className="text-purple-100 text-sm max-w-xl">
              Forecast surplus food volume before waste occurs and calculate decaying pricing curves to accelerate NGO claims.
            </p>
          </div>

          <div className="bg-slate-950/40 backdrop-blur-md p-6 rounded-2xl border border-white/10 text-center space-y-1">
            <div className="text-xs text-purple-300 font-bold uppercase">AI Model Accuracy</div>
            <div className="text-4xl font-extrabold text-white">88%</div>
            <div className="text-xs text-purple-200">Confidence Score</div>
          </div>
        </div>

        {errorMsg && (
          <div className="bg-rose-500/20 border border-rose-500/50 text-rose-200 px-4 py-3 rounded-2xl text-sm">
            {errorMsg}
          </div>
        )}

        <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
          
          {/* AI Surplus Prediction Section */}
          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-6">
            <h3 className="text-xl font-bold flex items-center gap-2 text-purple-400">
              <Sparkles className="w-5 h-5" /> Predict Surplus Food Volume
            </h3>

            <form onSubmit={handlePredictSurplus} className="space-y-4">
              <div>
                <label className="text-xs text-slate-400 font-semibold uppercase">Food Category</label>
                <select
                  value={category}
                  onChange={(e) => setCategory(e.target.value)}
                  className="w-full mt-1 bg-slate-900 border border-slate-700 rounded-xl p-3 text-sm text-white focus:outline-none focus:border-purple-500"
                >
                  <option value="COOKED_MEAL">Cooked Meal / Buffet</option>
                  <option value="BAKERY">Bakery & Pastry</option>
                  <option value="PRODUCE">Raw Fruits & Vegetables</option>
                  <option value="DAIRY">Dairy Products</option>
                </select>
              </div>

              <div>
                <label className="text-xs text-slate-400 font-semibold uppercase">Daily Servings Capacity</label>
                <input
                  type="number"
                  value={servings}
                  onChange={(e) => setServings(Number(e.target.value))}
                  className="w-full mt-1 bg-slate-900 border border-slate-700 rounded-xl p-3 text-sm text-white focus:outline-none focus:border-purple-500"
                  min="10"
                  required
                />
              </div>

              <button
                type="submit"
                disabled={isLoadingPred}
                className="w-full bg-gradient-to-r from-purple-600 to-indigo-600 hover:from-purple-500 hover:to-indigo-500 font-bold py-3.5 rounded-xl transition shadow-xl flex items-center justify-center gap-2"
              >
                <Zap className="w-5 h-5" /> Generate AI Surplus Forecast
              </button>
            </form>

            {prediction && (
              <div className="bg-slate-950 p-6 rounded-2xl border border-purple-500/30 space-y-3">
                <div className="text-xs text-purple-400 font-bold uppercase">AI Forecast Result</div>
                <div className="flex justify-between items-center">
                  <div className="text-3xl font-extrabold text-white">{prediction.predictedQuantityKg} kg</div>
                  <span className="bg-purple-500/20 text-purple-300 text-xs font-bold px-3 py-1 rounded-full border border-purple-500/40">
                    {(prediction.confidenceScore * 100).toFixed(0)}% Confidence
                  </span>
                </div>
                <div className="text-xs text-slate-400">
                  Recommended Base Price: <span className="text-amber-400 font-bold">₹{prediction.recommendedPricePerKg} / kg</span>
                </div>
              </div>
            )}
          </div>

          {/* Dynamic Decay Price Simulator */}
          <div className="bg-slate-800/60 rounded-3xl p-6 border border-slate-700/50 space-y-6">
            <h3 className="text-xl font-bold flex items-center gap-2 text-indigo-400">
              <Sliders className="w-5 h-5" /> Dynamic Shelf-Life Decay Pricing
            </h3>

            <div className="space-y-5">
              <div>
                <div className="flex justify-between text-xs font-semibold mb-1">
                  <span className="text-slate-400 uppercase">Original Base Price</span>
                  <span className="text-indigo-300 font-bold">₹{basePrice} / kg</span>
                </div>
                <input
                  type="range"
                  min="20"
                  max="300"
                  step="10"
                  value={basePrice}
                  onChange={(e) => setBasePrice(Number(e.target.value))}
                  className="w-full accent-indigo-500 cursor-pointer"
                />
              </div>

              <div>
                <div className="flex justify-between text-xs font-semibold mb-1">
                  <span className="text-slate-400 uppercase">Hours Remaining Before Expiry</span>
                  <span className="text-indigo-300 font-bold">{hoursRemaining} Hours</span>
                </div>
                <input
                  type="range"
                  min="0.5"
                  max="8"
                  step="0.5"
                  value={hoursRemaining}
                  onChange={(e) => setHoursRemaining(Number(e.target.value))}
                  className="w-full accent-indigo-500 cursor-pointer"
                />
              </div>

              <button
                type="button"
                onClick={handleCalculatePrice}
                disabled={isLoadingPrice}
                className="w-full bg-slate-900 hover:bg-slate-950 text-indigo-300 border border-indigo-500/40 font-bold py-3 rounded-xl transition flex items-center justify-center gap-2"
              >
                <TrendingDown className="w-5 h-5" /> Calculate Decay Price Curve
              </button>
            </div>

            {dynamicPricing && (
              <div className="bg-slate-950 p-6 rounded-2xl border border-indigo-500/30 space-y-4">
                <div className="flex justify-between items-center">
                  <div>
                    <div className="text-xs text-slate-400 font-bold uppercase">Dynamic Price</div>
                    <div className="text-3xl font-extrabold text-indigo-400">
                      ₹{dynamicPricing.calculatedDynamicPrice} <span className="text-xs font-normal text-slate-400">/ kg</span>
                    </div>
                  </div>

                  <div className="bg-rose-500/20 border border-rose-500/40 text-rose-300 px-4 py-2 rounded-xl text-center">
                    <div className="text-xs font-bold uppercase">Discount</div>
                    <div className="text-lg font-extrabold">{dynamicPricing.discountPercentage}% OFF</div>
                  </div>
                </div>

                <div className="bg-indigo-950/40 p-3 rounded-xl border border-indigo-500/20 text-xs text-indigo-200">
                  <span className="font-bold text-white">Strategy:</span> {dynamicPricing.priceStrategyRecommendation}
                </div>
              </div>
            )}
          </div>

        </div>

      </div>
    </div>
  );
}
