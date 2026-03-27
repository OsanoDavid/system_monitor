from flask import Flask, request, jsonify
import joblib
import numpy as np
import requests
from datetime import datetime

app = Flask(__name__)

# URL of your Java SME Security Manager (Dashboard)
JAVA_DASHBOARD_URL = "http://127.0.0.1:8080/api/ai/report"

# GPS MAPPING: Ensures the map pins drop exactly in the Kisii region
LOCATION_COORDS = {
    "Network Traffic Analysis": {"lat": -0.6815, "lng": 34.7710},
    "Main Portal - Kisii Branch": {"lat": -0.6773, "lng": 34.7796},
    "ATM - Kisii University": {"lat": -0.6697, "lng": 34.7845},
    "Default": {"lat": -0.6773, "lng": 34.7796}
}

# Load the AI Models
try:
    model = joblib.load('sme_security_model.pkl')
    scaler = joblib.load('sme_scaler.pkl')
    print("AI Engine Online: Model and Scaler loaded.")
except Exception as e:
    print(f"Model Load Error: {e}")

@app.route('/analyze', methods=['POST'])
def analyze():
    try:
        data = request.get_json()
        
        # 1. Logic for Network Data vs Bank Events
        if 'Destination Port' in data:
            features = [
                data['Destination Port'], data['Flow Duration'], data['Total Fwd Packets'], 
                data['Total Backward Packets'], data['Flow Bytes/s'], data['Flow Packets/s']
            ]
            features_scaled = scaler.transform([features])
            prediction = model.predict(features_scaled)[0]
            score = model.decision_function(features_scaled)[0]
            
            # Use bool() to ensure it's a standard Python boolean for JSON serialization
            is_anomaly = bool(prediction == -1)
            loc_name = "Network Traffic Analysis"
        else:
            is_anomaly = True 
            score = -1.0
            loc_name = data.get('location', "Main Portal - Kisii Branch")

        # 2. Determine Firewall Status (Auto-Block)
        if is_anomaly:
            status = "IP_AUTO_BLOCKED" # Command to Java to Blacklist
            risk_level = 0.99
        else:
            status = "NORMAL"
            risk_level = 0.10

        geo = LOCATION_COORDS.get(loc_name, LOCATION_COORDS["Default"])

        # 3. Report to SME Dashboard
        if is_anomaly:
            payload = {
                "status": status,
                "anomalyScore": round(abs(float(score)), 4),
                "riskScore": risk_level,
                "sourceIp": data.get('sourceIp', '41.215.172.162'),
                "location": loc_name,
                "latitude": geo["lat"],
                "longitude": geo["lng"],
                "aiDescription": f"AI Action: {status} at {loc_name}. High risk anomaly.",
                "timestamp": datetime.now().isoformat()
            }
            try:
                requests.post(JAVA_DASHBOARD_URL, json=payload, timeout=5)
            except Exception as e:
                print(f"Warning: Could not send alert to Java: {e}")

        # Final return - ensuring is_anomaly is JSON serializable
        return jsonify({
            "status": status, 
            "isAnomaly": bool(is_anomaly),
            "score": round(float(score), 4)
        })

    except Exception as e:
        print(f"Error during analysis: {e}")
        return jsonify({"error": str(e)}), 400

if __name__ == '__main__':
    app.run(debug=True, port=8000)