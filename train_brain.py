import pandas as pd
import numpy as np
from sklearn.ensemble import IsolationForest
from sklearn.preprocessing import MinMaxScaler
import joblib

# 1. LOAD THE DATA
# We use Monday for "Normal" behavior and Wednesday to ensure the model sees "Some" anomalies
print("Loading datasets...")
monday = pd.read_csv('data/Monday-WorkingHours.pcap_ISCX.csv')
wednesday = pd.read_csv('data/Wednesday-workingHours.pcap_ISCX.csv')

# Combine them to give the AI a good mix
df = pd.concat([monday, wednesday])

# 2. CLEANING (The most important part)
print("Cleaning data...")
# Remove trailing spaces from column names
df.columns = df.columns.str.strip()

# Replace Infinity with NaN and drop them
df.replace([np.inf, -np.inf], np.nan, inplace=True)
df.dropna(inplace=True)

# 3. FEATURE SELECTION
# These 6 features are the "DNA" of a network packet for SMEs
features = ['Destination Port', 'Flow Duration', 'Total Fwd Packets', 
            'Total Backward Packets', 'Flow Bytes/s', 'Flow Packets/s']
X = df[features]

# 4. NORMALIZATION (Scaling to 0-1)
scaler = MinMaxScaler()
X_scaled = scaler.fit_transform(X)

# 5. TRAINING (The Brain)
print("Training Isolation Forest (The Brain)...")
# contamination=0.05 means we assume 5% of this data is 'suspicious'
model = IsolationForest(n_estimators=100, contamination=0.05, random_state=42)
model.fit(X_scaled)

# 6. EXPORTING
print("Saving model for SME use...")
joblib.dump(model, 'sme_security_model.pkl')
joblib.dump(scaler, 'sme_scaler.pkl')

print("Phase 2 Complete! You now have the 'Brain' files in your folder.")