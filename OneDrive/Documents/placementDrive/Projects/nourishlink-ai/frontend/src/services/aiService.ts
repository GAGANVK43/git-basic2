import api from './authService';

export interface PredictionRequestDto {
  restaurantId: string;
  foodCategory: string;
  estimatedDailyServings?: number;
}

export interface PredictionResponseDto {
  id: string;
  restaurantId: string;
  restaurantName: string;
  foodCategory: string;
  predictedQuantityKg: number;
  confidenceScore: number;
  recommendedPricePerKg: number;
  predictedExpiryTime: string;
  createdAt: string;
}

export interface DynamicPricingRequestDto {
  basePricePerKg: number;
  preparedTime?: string;
  expiryTime?: string;
}

export interface DynamicPricingResponseDto {
  originalBasePrice: number;
  calculatedDynamicPrice: number;
  discountPercentage: number;
  hoursRemaining: number;
  priceStrategyRecommendation: string;
}

export const aiService = {
  async predictSurplus(data: PredictionRequestDto): Promise<PredictionResponseDto> {
    const response = await api.post('/ai/predict-surplus', data);
    return response.data.data;
  },

  async calculateDynamicPrice(data: DynamicPricingRequestDto): Promise<DynamicPricingResponseDto> {
    const response = await api.post('/ai/dynamic-price', data);
    return response.data.data;
  },

  async getRestaurantHistory(restaurantId: string): Promise<PredictionResponseDto[]> {
    const response = await api.get(`/ai/predictions/restaurant/${restaurantId}`);
    return response.data.data;
  }
};
