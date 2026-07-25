import api from './authService';

export interface RegisterPartnerRequest {
  vehicleType: string;
  vehicleNumber?: string;
  drivingLicenseNumber?: string;
  initialLatitude?: number;
  initialLongitude?: number;
}

export interface LocationUpdateRequest {
  latitude: number;
  longitude: number;
}

export interface DeliveryPartnerDto {
  id: string;
  userId: string;
  fullName: string;
  phoneNumber: string;
  vehicleType: string;
  vehicleNumber?: string;
  drivingLicenseNumber?: string;
  isAvailable: boolean;
  currentLatitude?: number;
  currentLongitude?: number;
  lastLocationUpdate?: string;
  rating: number;
}

export interface DeliveryAssignmentDto {
  id: string;
  orderId: string;
  foodItemId: string;
  foodTitle: string;
  restaurantName: string;
  restaurantAddress: string;
  ngoName: string;
  ngoAddress: string;
  deliveryPartnerId: string;
  deliveryPartnerName: string;
  status: string;
  pickupVerificationQr: string;
  deliveryVerificationQr: string;
  assignedAt: string;
  pickedUpAt?: string;
  deliveredAt?: string;
}

export const deliveryService = {
  async registerPartner(data: RegisterPartnerRequest): Promise<DeliveryPartnerDto> {
    const response = await api.post('/delivery/partners/register', data);
    return response.data.data;
  },

  async updateLocation(data: LocationUpdateRequest): Promise<DeliveryPartnerDto> {
    const response = await api.patch('/delivery/partners/location', data);
    return response.data.data;
  },

  async dispatchOrder(orderId: string): Promise<DeliveryAssignmentDto> {
    const response = await api.post(`/delivery/assignments/dispatch/${orderId}`);
    return response.data.data;
  },

  async updateAssignmentStatus(id: string, status: string): Promise<DeliveryAssignmentDto> {
    const response = await api.patch(`/delivery/assignments/${id}/status?status=${status}`);
    return response.data.data;
  },

  async getMyDeliveries(): Promise<DeliveryAssignmentDto[]> {
    const response = await api.get('/delivery/assignments/my-deliveries');
    return response.data.data;
  }
};
