from flask import Flask, request, jsonify
import joblib
import numpy as np

app = Flask(__name__)

# 1. Load the "Brain" and Scaler from Phase 2
try:
    model = joblib.load('sme_security_model.pkl')
    scaler = joblib.load('sme_scaler.pkl')
    print("AI Model and Scaler loaded successfully.")
except Exception as e:
    print(f"Error loading model: {e}")

@app.route('/analyze', methods=['POST'])
def analyze():
    try:
        # 2. Receive JSON data
        data = request.get_json()
        
        # 3. Extract features in the correct order
        # Ensure these match the features used in Phase 2
        features = [
            data['Destination Port'],
            data['Flow Duration'],
            data['Total Fwd Packets'],
            data['Total Backward Packets'],
            data['Flow Bytes/s'],
            data['Flow Packets/s']
        ]
        
        # 4. Preprocess & Predict
        # Reshape for a single sample and scale
        features_scaled = scaler.transform([features])
        
        # Isolation Forest: 1 = Normal, -1 = Anomaly
        prediction = model.predict(features_scaled)[0]
        
        # Calculate a simple confidence score (optional)
        # decision_function returns negative for anomalies, positive for normal
        score = model.decision_function(features_scaled)[0]
        
        # 5. Return JSON result
        result = {
            "status": "Anomaly" if prediction == -1 else "Normal",
            "score": round(float(score), 4)
        }
        return jsonify(result)

    except Exception as e:
        return jsonify({"error": str(e)}), 400

if __name__ == '__main__':
    # Run the microservice on port 5000
    app.run(debug=True, port=5000)