import { apiClient } from './apiClient';

export interface CreateFoodPayload {
  restaurantId: string;
  title: string;
  description?: string;
  category: string;
  quantityKg: number;
  servingsCount: number;
  expiryHoursLeft: number;
  storageTempCelsius?: number;
  packagingType?: string;
  imageUrl?: string;
}

export const foodService = {
  getAvailableFoods: async (category?: string) => {
    const response = await apiClient.get('/foods', { params: { category } });
    return response.data;
  },

  createFoodListing: async (payload: CreateFoodPayload) => {
    const response = await apiClient.post('/foods', payload);
    return response.data;
  },

  reserveFoodItem: async (id: string) => {
    const response = await apiClient.post(`/foods/${id}/reserve`);
    return response.data;
  }
};
