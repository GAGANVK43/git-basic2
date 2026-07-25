import api from './authService';

export interface OrderDto {
  id: string;
  foodItemId: string;
  foodTitle: string;
  foodCategory: string;
  quantityKg: number;
  estimatedServings: number;
  restaurantId: string;
  restaurantName: string;
  restaurantAddress: string;
  ngoId: string;
  ngoName: string;
  orderStatus: string;
  pickupVerificationQr: string;
  deliveryVerificationQr: string;
  estimatedDeliveryTime: string;
  actualDeliveryTime?: string;
  createdAt: string;
}

export interface ClaimFoodRequest {
  foodItemId: string;
  specialInstructions?: string;
}

export const orderService = {
  async claimFoodItem(foodItemId: string): Promise<OrderDto> {
    const res = await api.post('/orders/claim', { foodItemId });
    return res.data.data;
  },

  async getMyClaims(page = 0, size = 10) {
    const res = await api.get(`/orders/ngo-my-claims?page=${page}&size=${size}`);
    return res.data.data;
  },

  async updateOrderStatus(orderId: string, status: string): Promise<OrderDto> {
    const res = await api.patch(`/orders/${orderId}/status?status=${status}`);
    return res.data.data;
  }
};
