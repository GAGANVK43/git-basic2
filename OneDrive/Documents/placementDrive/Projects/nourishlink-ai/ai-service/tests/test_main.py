from fastapi.testclient import TestClient
from app.main import app

client = TestClient(app)

def test_health_check():
    response = client.get("/health")
    assert response.status_code == 200
    assert response.json()["status"] == "HEALTHY"

def test_predict_freshness():
    payload = {
        "category": "GRAINS",
        "prepared_hours_ago": 2.0,
        "expiry_hours_left": 8.0,
        "storage_temperature_c": 4.0,
        "packaging_type": "SEALED_CONTAINER"
    }
    response = client.post("/predict/freshness", json=payload)
    assert response.status_code == 200
    data = response.json()
    assert data["freshness_score"] >= 80
    assert data["is_safe_for_donation"] is True

def test_calculate_carbon():
    payload = {
        "food_weight_kg": 50.0,
        "servings_count": 125
    }
    response = client.post("/calculate/carbon", json=payload)
    assert response.status_code == 200
    data = response.json()
    assert data["co2_saved_kg"] == 125.0
    assert data["water_saved_liters"] == 750.0
