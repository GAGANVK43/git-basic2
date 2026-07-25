'use client';

import React, { useEffect, useState } from 'react';
import { useRouter } from 'next/navigation';
import { useAuth } from '@/context/AuthContext';
import { notificationService, NotificationDto } from '@/services/notificationService';
import { Bell, BellOff, CheckCircle2, MessageSquare, Smartphone, Mail, AlertTriangle, Truck, DollarSign, Filter, RefreshCw } from 'lucide-react';

export default function NotificationsPage() {
  const { user, isAuthenticated, isLoading } = useAuth();
  const router = useRouter();

  const [notifications, setNotifications] = useState<NotificationDto[]>([]);
  const [unreadCount, setUnreadCount] = useState<number>(0);
  const [selectedChannel, setSelectedChannel] = useState<string>('ALL');
  const [isFetching, setIsFetching] = useState(false);
  const [errorMsg, setErrorMsg] = useState('');

  useEffect(() => {
    if (!isLoading && !isAuthenticated) {
      router.push('/login');
    } else if (isAuthenticated) {
      loadNotifications();
    }
  }, [isAuthenticated, isLoading, router]);

  const loadNotifications = async () => {
    try {
      setIsFetching(true);
      setErrorMsg('');
      const [list, count] = await Promise.all([
        notificationService.getMyNotifications(),
        notificationService.getUnreadCount()
      ]);
      setNotifications(list);
      setUnreadCount(count);
    } catch (err: any) {
      setErrorMsg('Failed to load notifications');
    } finally {
      setIsFetching(false);
    }
  };

  const handleMarkAsRead = async (id: string) => {
    try {
      await notificationService.markAsRead(id);
      loadNotifications();
    } catch (err: any) {
      console.error(err);
    }
  };

  const handleMarkAllAsRead = async () => {
    try {
      await notificationService.markAllAsRead();
      loadNotifications();
    } catch (err: any) {
      console.error(err);
    }
  };

  const filteredNotifications = notifications.filter((n) => {
    if (selectedChannel === 'ALL') return true;
    return n.channel === selectedChannel;
  });

  const getChannelIcon = (channel: string) => {
    switch (channel) {
      case 'SMS': return <Smartphone className="w-4 h-4 text-emerald-400" />;
      case 'WHATSAPP': return <MessageSquare className="w-4 h-4 text-green-400" />;
      case 'EMAIL': return <Mail className="w-4 h-4 text-blue-400" />;
      default: return <Bell className="w-4 h-4 text-purple-400" />;
    }
  };

  const getTypeBadge = (type: string) => {
    switch (type) {
      case 'ORDER_CLAIMED':
        return <span className="bg-emerald-500/20 text-emerald-300 text-xs px-2.5 py-0.5 rounded-full border border-emerald-500/30">Order Claimed</span>;
      case 'DELIVERY_DISPATCHED':
        return <span className="bg-blue-500/20 text-blue-300 text-xs px-2.5 py-0.5 rounded-full border border-blue-500/30">Delivery Dispatch</span>;
      case 'FOOD_EXPIRING_SOON':
        return <span className="bg-amber-500/20 text-amber-300 text-xs px-2.5 py-0.5 rounded-full border border-amber-500/30">Expiring Soon</span>;
      case 'PAYMENT_RECEIVED':
        return <span className="bg-purple-500/20 text-purple-300 text-xs px-2.5 py-0.5 rounded-full border border-purple-500/30">CSR Payment</span>;
      default:
        return <span className="bg-slate-700 text-slate-300 text-xs px-2.5 py-0.5 rounded-full">General</span>;
    }
  };

  return (
    <div className="min-h-screen bg-slate-900 text-white p-6 md:p-10">
      <div className="max-w-4xl mx-auto space-y-8">
        
        {/* Banner Header */}
        <div className="bg-gradient-to-r from-blue-600 via-indigo-600 to-purple-700 rounded-3xl p-8 shadow-2xl flex flex-col md:flex-row items-center justify-between gap-6">
          <div className="space-y-2 text-center md:text-left">
            <span className="bg-blue-900/60 text-blue-200 text-xs font-semibold uppercase px-3 py-1 rounded-full border border-blue-400/30">
              Module 7 • Broadcast & Telemetry Center
            </span>
            <h1 className="text-3xl font-extrabold flex items-center gap-3">
              <Bell className="w-8 h-8 text-blue-300" /> Notifications & Alert Feed
            </h1>
            <p className="text-blue-100 text-sm max-w-md">
              Real-time In-App, SMS, and WhatsApp broadcast messages for food redistribution, delivery dispatches, and CSR grants.
            </p>
          </div>

          <div className="flex items-center gap-4">
            <div className="bg-slate-950/50 backdrop-blur-md px-6 py-4 rounded-2xl border border-white/10 text-center">
              <div className="text-xs text-blue-300 font-bold uppercase">Unread</div>
              <div className="text-3xl font-extrabold text-white">{unreadCount}</div>
            </div>

            <button
              onClick={handleMarkAllAsRead}
              className="bg-white/10 hover:bg-white/20 text-white text-xs font-bold px-4 py-3 rounded-xl border border-white/20 transition flex items-center gap-2"
            >
              <CheckCircle2 className="w-4 h-4 text-emerald-400" /> Mark All Read
            </button>
          </div>
        </div>

        {errorMsg && (
          <div className="bg-rose-500/20 border border-rose-500/50 text-rose-200 px-4 py-3 rounded-2xl text-sm">
            {errorMsg}
          </div>
        )}

        {/* Channel Filters */}
        <div className="flex flex-wrap items-center justify-between gap-4 bg-slate-800/60 p-4 rounded-2xl border border-slate-700/50">
          <div className="flex items-center gap-2 text-xs font-bold text-slate-400 uppercase">
            <Filter className="w-4 h-4 text-blue-400" /> Channel Filter:
          </div>

          <div className="flex flex-wrap gap-2">
            {['ALL', 'IN_APP', 'SMS', 'WHATSAPP', 'EMAIL'].map((ch) => (
              <button
                key={ch}
                onClick={() => setSelectedChannel(ch)}
                className={`px-4 py-2 rounded-xl text-xs font-bold transition border ${
                  selectedChannel === ch
                    ? 'bg-blue-600 text-white border-blue-400 shadow-md'
                    : 'bg-slate-900 text-slate-400 border-slate-700 hover:text-white'
                }`}
              >
                {ch.replace('_', ' ')}
              </button>
            ))}
          </div>

          <button
            onClick={loadNotifications}
            className="p-2 bg-slate-900 hover:bg-slate-700 text-slate-300 rounded-xl transition"
            title="Refresh Feed"
          >
            <RefreshCw className={`w-4 h-4 ${isFetching ? 'animate-spin' : ''}`} />
          </button>
        </div>

        {/* Notifications Feed List */}
        <div className="space-y-4">
          {filteredNotifications.length === 0 ? (
            <div className="bg-slate-800/40 rounded-3xl p-12 text-center text-slate-400 space-y-3">
              <BellOff className="w-12 h-12 text-slate-600 mx-auto" />
              <p className="text-sm font-semibold">No notifications found for this channel.</p>
            </div>
          ) : (
            filteredNotifications.map((n) => (
              <div
                key={n.id}
                className={`p-6 rounded-3xl border transition flex flex-col md:flex-row justify-between items-start md:items-center gap-4 ${
                  !n.isRead
                    ? 'bg-slate-800/90 border-blue-500/50 shadow-lg shadow-blue-500/5'
                    : 'bg-slate-900/60 border-slate-800 opacity-75'
                }`}
              >
                <div className="space-y-2 max-w-2xl">
                  <div className="flex items-center gap-3">
                    <div className="p-2 bg-slate-950 rounded-xl border border-slate-800">
                      {getChannelIcon(n.channel)}
                    </div>
                    <h3 className="font-bold text-white text-base">{n.title}</h3>
                    {getTypeBadge(n.type)}
                    {!n.isRead && (
                      <span className="w-2.5 h-2.5 bg-blue-500 rounded-full animate-pulse"></span>
                    )}
                  </div>

                  <p className="text-sm text-slate-300">{n.message}</p>
                  <div className="text-xs text-slate-500">{new Date(n.createdAt).toLocaleString()}</div>
                </div>

                {!n.isRead && (
                  <button
                    onClick={() => handleMarkAsRead(n.id)}
                    className="bg-slate-800 hover:bg-slate-700 text-xs text-blue-300 font-bold px-4 py-2 rounded-xl border border-slate-700 transition"
                  >
                    Mark Read
                  </button>
                )}
              </div>
            ))
          )}
        </div>

      </div>
    </div>
  );
}
