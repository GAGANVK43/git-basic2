import api from './authService';

export interface AuditLogDto {
  id: string;
  actorId?: string;
  actorEmail: string;
  action: string;
  entityName: string;
  entityId?: string;
  details?: string;
  ipAddress?: string;
  timestamp: string;
}

export const adminService = {
  async verifyRestaurant(id: string): Promise<void> {
    await api.post(`/admin/verify-restaurant/${id}`);
  },

  async verifyNgo(id: string): Promise<void> {
    await api.post(`/admin/verify-ngo/${id}`);
  },

  async updateUserStatus(id: string, isActive: boolean): Promise<void> {
    await api.patch(`/admin/users/${id}/status`, { isActive });
  },

  async getAuditLogs(): Promise<AuditLogDto[]> {
    const response = await api.get('/admin/audit-logs');
    return response.data.data;
  }
};
