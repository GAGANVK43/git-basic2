import api from './authService';

export interface InitiatePaymentRequest {
  amount: number;
  paymentMethod?: string;
}

export interface PaymentResponseDto {
  id: string;
  sponsorId: string;
  sponsorName: string;
  amount: number;
  mealsFunded: number;
  paymentMethod: String;
  paymentStatus: string;
  transactionReference: string;
  receiptUrl: string;
  createdAt: string;
}

export const paymentService = {
  async initiatePayment(data: InitiatePaymentRequest): Promise<PaymentResponseDto> {
    const response = await api.post('/payments/initiate', data);
    return response.data.data;
  },

  async getHistory(): Promise<PaymentResponseDto[]> {
    const response = await api.get('/payments/history');
    return response.data.data;
  }
};
