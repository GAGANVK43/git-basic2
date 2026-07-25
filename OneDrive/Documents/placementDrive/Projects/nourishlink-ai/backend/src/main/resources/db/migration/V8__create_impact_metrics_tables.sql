CREATE TABLE IF NOT EXISTS impact_metrics (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    entity_id UUID,
    entity_type VARCHAR(255) NOT NULL DEFAULT 'SYSTEM',
    total_food_rescued_kg DOUBLE PRECISION NOT NULL DEFAULT 0.0,
    co2_avoided_kg DOUBLE PRECISION NOT NULL DEFAULT 0.0,
    water_saved_liters DOUBLE PRECISION NOT NULL DEFAULT 0.0,
    total_meals_redistributed INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    version BIGINT DEFAULT 0
);

CREATE INDEX idx_impact_metrics_type ON impact_metrics(entity_type);
CREATE INDEX idx_impact_metrics_food_rescued ON impact_metrics(total_food_rescued_kg DESC);
