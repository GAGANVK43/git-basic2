# NourishLink AI — Every Meal Matters

> **Enterprise AI-Powered Food Rescue & Redistribution SaaS Platform**

NourishLink AI connects Restaurants, Hotels, Cloud Kitchens, Corporate Cafeterias, Bakeries, and Event Caterers with Corporate Sponsors, CSR Companies, NGOs, Orphanages, Old Age Homes, and Delivery Partners via an AI-powered matching, real-time logistics, CSR reporting, carbon footprint calculator, and automated donation ecosystem.

---

## 🌟 Key Features & Ecosystem Roles

- **Restaurants / Food Providers**: Upload surplus food inventory with prepared time, expiry window, temperature instructions, and quantity.
- **Sponsors & CSR Corporate**: Fund surplus food rescue, monitor transparent live tracking, download verified tax/CSR impact certificates.
- **NGOs & Beneficiaries**: Receive automated AI recommendations for surplus food matching based on capacity, distance, and urgency.
- **Delivery Partners**: Accept rescue delivery jobs with route optimization, live GPS, QR pickup, and proof-of-delivery photo verification.
- **Super Admin & Auditors**: Manage role permissions, dispute resolutions, platform compliance, fraud detection, and aggregated impact analytics.
- **AI Microservice**: Real-time freshness scoring (0-100), automated demand forecasting, intelligent NGO matching, delivery route optimization, and carbon footprint reduction estimates ($CO_2$, water, landfill).

---

## 🏗 System Architecture & Technology Stack

```
                     ┌────────────────────────────────┐
                     │   Frontend (Next.js 15 App)    │
                     │ React 19, TypeScript, Tailwind │
                     └───────────────┬────────────────┘
                                     │ REST / WebSocket
                     ┌───────────────▼────────────────┐
                     │    Backend (Spring Boot 3.5)   │
                     │  Java 21, Security, JPA, JWT   │
                     └───────┬──────────────┬─────────┘
                             │              │
             ┌───────────────▼┐           ┌─▼──────────────┐
             │ PostgreSQL 16  │           │ AI Microservice│
             │ Flyway Schema  │           │ Python FastAPI │
             └────────────────┘           └────────────────┘
```

- **Frontend**: Next.js 15, React 19, TypeScript, Tailwind CSS 4, Lucide Icons, Redux Toolkit, TanStack Query.
- **Backend**: Java 21, Spring Boot 3.5, Spring Security (Stateless JWT), Spring Data JPA, Hibernate, PostgreSQL 16, Flyway Migrations.
- **AI Microservice**: Python 3.12, FastAPI, Scikit-learn, NumPy.
- **Infrastructure & Cache**: Redis 7, RabbitMQ 3, Docker, Docker Compose, GitHub Actions.

---

## 🚀 Quick Start (Local Development)

### Prerequisites
- Docker & Docker Compose
- Java 21 LTS (for local backend compilation)
- Node.js 20+ (for local frontend execution)
- Python 3.12+ (for local AI engine)

### Launch Local Infrastructure Stack

```bash
cd nourishlink-ai
docker-compose up -d
```

### Access Platform Endpoints
- **Frontend Dashboard**: `http://localhost:3000`
- **Backend REST API**: `http://localhost:8080/api/v1`
- **Swagger / OpenAPI Documentation**: `http://localhost:8080/swagger-ui.html`
- **AI Microservice API**: `http://localhost:8000/docs`
- **RabbitMQ Management UI**: `http://localhost:15672` (User: `nourishlink_mq`, Pass: `nourishlink_mq_pass_2026`)
- **MailHog Web UI**: `http://localhost:8025`

---

## 🧪 Testing

### Backend Unit & Integration Tests
```bash
cd backend
./mvnw clean test
```

### AI Microservice Unit Tests
```bash
cd ai-service
pytest
```

---

## 📄 License & Compliance

Confidential & Proprietary Enterprise Platform Software — NourishLink AI Inc. 2026.
