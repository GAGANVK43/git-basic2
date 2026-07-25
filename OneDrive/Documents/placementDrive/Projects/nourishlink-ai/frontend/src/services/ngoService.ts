import api from './authService';

export interface NgoResponse {
  id: string;
  userId: string;
  organizationName: string;
  ngoRegistrationNumber: string;
  capacityPeople: number;
  address: string;
  city: string;
  latitude: number;
  longitude: number;
  verified: boolean;
  createdAt: string;
}

export interface CreateNgoRequest {
  organizationName: string;
  ngoRegistrationNumber: string;
  capacityPeople: number;
  address: string;
  city: string;
  latitude: number;
  longitude: number;
}

export const ngoService = {
  async registerNgo(data: CreateNgoRequest): Promise<NgoResponse> {
    const res = await api.post('/ngos/register', data);
    return res.data.data;
  },

  async getMyProfile(): Promise<NgoResponse> {
    const res = await api.get('/ngos/me');
    return res.data.data;
  }
};
