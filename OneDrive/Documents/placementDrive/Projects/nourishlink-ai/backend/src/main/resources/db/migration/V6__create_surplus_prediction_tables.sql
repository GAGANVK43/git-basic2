CREATE TABLE IF NOT EXISTS surplus_predictions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    restaurant_id UUID NOT NULL REFERENCES restaurants(id) ON DELETE CASCADE,
    food_category VARCHAR(255) NOT NULL,
    predicted_quantity_kg DOUBLE PRECISION NOT NULL,
    confidence_score DOUBLE PRECISION NOT NULL,
    recommended_price_per_kg NUMERIC(10, 2),
    predicted_expiry_time TIMESTAMP WITH TIME ZONE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version BIGINT DEFAULT 0
);

CREATE INDEX idx_surplus_predictions_restaurant ON surplus_predictions(restaurant_id);
