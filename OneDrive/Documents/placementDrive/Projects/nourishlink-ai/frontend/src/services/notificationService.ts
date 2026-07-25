import api from './authService';

export interface SendNotificationRequestDto {
  userId: string;
  title: string;
  message: string;
  channel?: string;
  type?: string;
}

export interface NotificationDto {
  id: string;
  userId: string;
  title: string;
  message: string;
  channel: string;
  type: string;
  isRead: boolean;
  readAt?: string;
  createdAt: string;
}

export const notificationService = {
  async sendNotification(data: SendNotificationRequestDto): Promise<NotificationDto> {
    const response = await api.post('/notifications/send', data);
    return response.data.data;
  },

  async getMyNotifications(): Promise<NotificationDto[]> {
    const response = await api.get('/notifications/my-notifications');
    return response.data.data;
  },

  async getUnreadCount(): Promise<number> {
    const response = await api.get('/notifications/unread-count');
    return response.data.data;
  },

  async markAsRead(id: string): Promise<NotificationDto> {
    const response = await api.patch(`/notifications/${id}/read`);
    return response.data.data;
  },

  async markAllAsRead(): Promise<void> {
    await api.patch('/notifications/read-all');
  }
};
