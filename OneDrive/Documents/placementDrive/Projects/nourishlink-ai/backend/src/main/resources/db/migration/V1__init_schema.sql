-- ================================================================
-- NourishLink AI Database Schema Migration V1
-- Comprehensive Production-Ready Database Schema
-- ================================================================

CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- 1. USERS & AUTHENTICATION
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    phone_number VARCHAR(20) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    profile_photo_url VARCHAR(500),
    is_email_verified BOOLEAN DEFAULT FALSE,
    is_phone_verified BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    verification_status VARCHAR(50) DEFAULT 'PENDING',
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    is_deleted BOOLEAN DEFAULT FALSE,
    version BIGINT DEFAULT 0
);

CREATE TABLE roles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(50) UNIQUE NOT NULL,
    description VARCHAR(255),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_roles (
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    role_id UUID NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    PRIMARY KEY (user_id, role_id)
);

CREATE TABLE refresh_tokens (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    token VARCHAR(500) UNIQUE NOT NULL,
    expires_at TIMESTAMP WITH TIME ZONE NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Seed Initial Roles
INSERT INTO roles (name, description) VALUES
('SUPER_ADMIN', 'Platform Administrator with full control'),
('REGIONAL_ADMIN', 'Regional Manager overseeing localized operations'),
('RESTAURANT_OWNER', 'Food Provider listing surplus food'),
('SPONSOR', 'Corporate / Individual Donor funding meals'),
('NGO', 'Verified NGO receiving rescued food'),
('DELIVERY_PARTNER', 'Logistics Partner transporting meals'),
('AUDITOR', 'Government / CSR Auditor');

-- 2. RESTAURANTS
CREATE TABLE restaurants (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    owner_id UUID NOT NULL REFERENCES users(id),
    name VARCHAR(200) NOT NULL,
    fssai_license VARCHAR(50) UNIQUE NOT NULL,
    gst_number VARCHAR(50),
    address VARCHAR(300) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    pincode VARCHAR(20) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    contact_phone VARCHAR(20) NOT NULL,
    is_verified BOOLEAN DEFAULT FALSE,
    rating DOUBLE PRECISION DEFAULT 5.0,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    is_deleted BOOLEAN DEFAULT FALSE,
    version BIGINT DEFAULT 0
);

-- 3. FOOD MARKETPLACE
CREATE TABLE food_items (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    restaurant_id UUID NOT NULL REFERENCES restaurants(id),
    title VARCHAR(200) NOT NULL,
    description TEXT,
    category VARCHAR(100) NOT NULL, -- E.g. GRAINS, CURRY, BAKERY, MEALS
    cuisine VARCHAR(100),
    is_veg BOOLEAN NOT NULL DEFAULT TRUE,
    quantity_kg DOUBLE PRECISION NOT NULL,
    servings_count INT NOT NULL,
    prepared_time TIMESTAMP WITH TIME ZONE NOT NULL,
    expiry_time TIMESTAMP WITH TIME ZONE NOT NULL,
    storage_temp_celsius INT DEFAULT 4,
    packaging_type VARCHAR(100) DEFAULT 'PACKAGED_CONTAINER',
    image_url VARCHAR(500),
    status VARCHAR(50) DEFAULT 'AVAILABLE', -- AVAILABLE, RESERVED, PICKED_UP, DELIVERED, EXPIRED
    freshness_score INT DEFAULT 95,
    price_per_kg NUMERIC(10, 2) DEFAULT 0.00,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    is_deleted BOOLEAN DEFAULT FALSE,
    version BIGINT DEFAULT 0
);

-- 4. NGOs & BENEFICIARIES
CREATE TABLE ngos (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id),
    organization_name VARCHAR(200) NOT NULL,
    ngo_registration_number VARCHAR(100) UNIQUE NOT NULL,
    capacity_people INT NOT NULL,
    address VARCHAR(300) NOT NULL,
    city VARCHAR(100) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    is_verified BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP WITH TIME ZONE,
    is_deleted BOOLEAN DEFAULT FALSE,
    version BIGINT DEFAULT 0
);

-- 5. SPONSORS & CSR
CREATE TABLE sponsors (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id),
    company_name VARCHAR(200),
    csr_tax_id VARCHAR(100),
    total_funded_amount NUMERIC(12, 2) DEFAULT 0.00,
    total_meals_funded INT DEFAULT 0,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 6. DELIVERY PARTNERS
CREATE TABLE delivery_partners (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES users(id),
    driving_license_number VARCHAR(100) UNIQUE NOT NULL,
    vehicle_type VARCHAR(50) NOT NULL, -- BIKE, VAN, TRUCK
    vehicle_number VARCHAR(50) NOT NULL,
    current_latitude DOUBLE PRECISION,
    current_longitude DOUBLE PRECISION,
    is_available BOOLEAN DEFAULT TRUE,
    rating DOUBLE PRECISION DEFAULT 5.0,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 7. ORDERS & LOGISTICS
CREATE TABLE orders (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    food_item_id UUID NOT NULL REFERENCES food_items(id),
    restaurant_id UUID NOT NULL REFERENCES restaurants(id),
    ngo_id UUID NOT NULL REFERENCES ngos(id),
    sponsor_id UUID REFERENCES sponsors(id),
    delivery_partner_id UUID REFERENCES delivery_partners(id),
    order_status VARCHAR(50) DEFAULT 'CREATED', -- CREATED, RESERVED, ASSIGNED, PICKED_UP, DELIVERED, CANCELLED
    pickup_verification_qr VARCHAR(100),
    delivery_verification_qr VARCHAR(100),
    pickup_photo_url VARCHAR(500),
    delivery_photo_url VARCHAR(500),
    estimated_delivery_time TIMESTAMP WITH TIME ZONE,
    actual_delivery_time TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 8. PAYMENTS & TRANSACTIONS
CREATE TABLE payments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_id UUID REFERENCES orders(id),
    sponsor_id UUID REFERENCES sponsors(id),
    amount NUMERIC(10, 2) NOT NULL,
    payment_method VARCHAR(50) NOT NULL, -- RAZORPAY, UPI, CARDS, CSR_WALLET
    payment_status VARCHAR(50) DEFAULT 'PENDING', -- PENDING, SUCCESS, FAILED, REFUNDED
    transaction_reference VARCHAR(100) UNIQUE,
    receipt_url VARCHAR(500),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 9. CHAT & MESSAGING
CREATE TABLE chat_rooms (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_id UUID REFERENCES orders(id),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE chat_messages (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    room_id UUID NOT NULL REFERENCES chat_rooms(id),
    sender_id UUID NOT NULL REFERENCES users(id),
    message_text TEXT NOT NULL,
    attachment_url VARCHAR(500),
    sent_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 10. IMPACT METRICS & ANALYTICS
CREATE TABLE impact_metrics (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    total_meals_saved BIGINT DEFAULT 0,
    total_food_weight_kg DOUBLE PRECISION DEFAULT 0.0,
    co2_emissions_saved_kg DOUBLE PRECISION DEFAULT 0.0,
    water_saved_liters DOUBLE PRECISION DEFAULT 0.0,
    landfill_avoided_kg DOUBLE PRECISION DEFAULT 0.0,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Initialize global impact counters
INSERT INTO impact_metrics (total_meals_saved, total_food_weight_kg, co2_emissions_saved_kg, water_saved_liters, landfill_avoided_kg)
VALUES (125000, 50000.0, 125000.0, 750000.0, 48000.0);

-- INDEXES FOR HIGH-PERFORMANCE SEARCH
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_food_items_status ON food_items(status);
CREATE INDEX idx_food_items_expiry ON food_items(expiry_time);
CREATE INDEX idx_restaurants_location ON restaurants(latitude, longitude);
CREATE INDEX idx_ngos_location ON ngos(latitude, longitude);
CREATE INDEX idx_orders_status ON orders(order_status);
