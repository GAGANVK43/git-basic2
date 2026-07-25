import { apiClient } from './apiClient';

export interface LoginPayload {
  email: string;
  password: string;
}

export interface RegisterPayload {
  fullName: string;
  email: string;
  phoneNumber: string;
  password: string;
  role: 'RESTAURANT_OWNER' | 'SPONSOR' | 'NGO' | 'DELIVERY_PARTNER' | 'SUPER_ADMIN';
}

export interface AuthResponseData {
  userId: string;
  fullName: string;
  email: string;
  phoneNumber: string;
  roles: string[];
  accessToken: string;
  refreshToken: string;
  tokenType: string;
}

export interface ApiResponse<T> {
  success: boolean;
  message: string;
  data: T;
}

export const authService = {
  async login(payload: LoginPayload): Promise<AuthResponseData> {
    const response = await apiClient.post<ApiResponse<AuthResponseData>>('/auth/login', payload);
    return response.data.data;
  },

  async register(payload: RegisterPayload): Promise<AuthResponseData> {
    const response = await apiClient.post<ApiResponse<AuthResponseData>>('/auth/register', payload);
    return response.data.data;
  },

  async getCurrentUser(): Promise<AuthResponseData> {
    const response = await apiClient.get<ApiResponse<AuthResponseData>>('/auth/me');
    return response.data.data;
  },

  async refreshToken(refreshToken: string): Promise<AuthResponseData> {
    const response = await apiClient.post<ApiResponse<AuthResponseData>>('/auth/refresh', { refreshToken });
    return response.data.data;
  },

  async logout(): Promise<void> {
    await apiClient.post('/auth/logout');
    if (typeof window !== 'undefined') {
      localStorage.removeItem('nourishlink_token');
      localStorage.removeItem('nourishlink_refresh_token');
      localStorage.removeItem('nourishlink_user');
    }
  }
};
