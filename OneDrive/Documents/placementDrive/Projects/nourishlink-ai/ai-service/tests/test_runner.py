import unittest
from fastapi.testclient import TestClient
import sys
import os

sys.path.insert(0, os.path.abspath(os.path.join(os.path.dirname(__file__), '..')))
from app.main import app

class TestAIService(unittest.TestCase):
    def setUp(self):
        self.client = TestClient(app)

    def test_health(self):
        res = self.client.get("/health")
        self.assertEqual(res.status_code, 200)
        self.assertEqual(res.json()["status"], "HEALTHY")

    def test_freshness_prediction(self):
        payload = {
            "category": "GRAINS",
            "prepared_hours_ago": 2.0,
            "expiry_hours_left": 8.0,
            "storage_temperature_c": 4.0,
            "packaging_type": "SEALED_CONTAINER"
        }
        res = self.client.post("/predict/freshness", json=payload)
        self.assertEqual(res.status_code, 200)
        data = res.json()
        self.assertGreaterEqual(data["freshness_score"], 80)
        self.assertTrue(data["is_safe_for_donation"])

    def test_carbon_impact(self):
        payload = {"food_weight_kg": 50.0, "servings_count": 125}
        res = self.client.post("/calculate/carbon", json=payload)
        self.assertEqual(res.status_code, 200)
        data = res.json()
        self.assertEqual(data["co2_saved_kg"], 125.0)

if __name__ == "__main__":
    unittest.main()
