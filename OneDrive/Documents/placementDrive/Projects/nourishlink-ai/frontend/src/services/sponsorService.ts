import api from './authService';

export interface CreateSponsorRequest {
  companyName: string;
  csrTaxId?: string;
}

export interface SponsorDto {
  id: string;
  userId: string;
  fullName: string;
  email: string;
  companyName?: string;
  csrTaxId?: string;
  totalFundedAmount: number;
  totalMealsFunded: number;
  createdAt: string;
}

export const sponsorService = {
  async registerSponsor(data: CreateSponsorRequest): Promise<SponsorDto> {
    const response = await api.post('/sponsors/register', data);
    return response.data.data;
  },

  async getMyProfile(): Promise<SponsorDto> {
    const response = await api.get('/sponsors/me');
    return response.data.data;
  },

  async getLeaderboard(): Promise<SponsorDto[]> {
    const response = await api.get('/sponsors/leaderboard');
    return response.data.data;
  }
};
