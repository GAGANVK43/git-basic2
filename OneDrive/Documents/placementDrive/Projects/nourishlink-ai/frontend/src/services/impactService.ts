import api from './authService';

export interface ImpactSummaryDto {
  totalFoodRescuedKg: number;
  co2AvoidedKg: number;
  waterSavedLiters: number;
  totalMealsRedistributed: number;
  equivalentCarsRemoved: number;
}

export interface EsgReportDto {
  reportId: string;
  organizationName: string;
  csrTaxId: string;
  totalFundingProvided: number;
  foodWasteDivertedKg: number;
  scope3EmissionsAvoidedCo2eKg: number;
  waterConservedLiters: number;
  mealsSponsored: number;
  auditCertificateUrl: string;
  generatedAt: string;
}

export const impactService = {
  async getSystemSummary(): Promise<ImpactSummaryDto> {
    const response = await api.get('/analytics/summary');
    return response.data.data;
  },

  async getEntitySummary(entityId: string, entityType: string = 'RESTAURANT'): Promise<ImpactSummaryDto> {
    const response = await api.get(`/analytics/entity/${entityId}?entityType=${entityType}`);
    return response.data.data;
  },

  async generateEsgReport(): Promise<EsgReportDto> {
    const response = await api.get('/analytics/esg-report');
    return response.data.data;
  }
};
