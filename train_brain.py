import pandas as pd
import numpy as np
from sklearn.ensemble import IsolationForest
from sklearn.preprocessing import MinMaxScaler
import joblib

#Data loading
print("Loading datasets...")
monday = pd.read_csv('data/Monday-WorkingHours.pcap_ISCX.csv')
wednesday = pd.read_csv('data/Wednesday-workingHours.pcap_ISCX.csv')

df = pd.concat([monday, wednesday])

#cleaning
print("Cleaning data...")
df.columns = df.columns.str.strip()

df.replace([np.inf, -np.inf], np.nan, inplace=True)
df.dropna(inplace=True)

features = ['Destination Port', 'Flow Duration', 'Total Fwd Packets', 
            'Total Backward Packets', 'Flow Bytes/s', 'Flow Packets/s']
X = df[features]

#normalization
scaler = MinMaxScaler()
X_scaled = scaler.fit_transform(X)

#training
print("Training Isolation Forest (The Brain)...")
# contamination=0.05 means we assume 5% of this data is 'suspicious'
model = IsolationForest(n_estimators=100, contamination=0.05, random_state=42)
model.fit(X_scaled)

#Exporting
print("Saving model for SME use...")
joblib.dump(model, 'sme_security_model.pkl')
joblib.dump(scaler, 'sme_scaler.pkl')

print("Phase 2 Complete! You now have the 'Brain' files in your folder.")