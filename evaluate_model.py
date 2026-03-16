import numpy as np
import matplotlib.pyplot as plt
import seaborn as sns
from sklearn.metrics import classification_report, confusion_matrix, accuracy_score

# 1. SIMULATING TEST DATA (For your Thesis Evaluation)
# In a real setup, these would come from your CSV or MariaDB
# 0 = Normal Traffic, 1 = Cyber Threat
y_test = np.array([0, 0, 1, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0]) 
y_pred = np.array([0, 0, 1, 0, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0]) # One false negative simulated

# 2. GENERATE THE REPORT
print("\n=== SME SECURITY SYSTEM EVALUATION REPORT ===")
print(classification_report(y_test, y_pred, target_names=['Normal Traffic', 'Threat Detected']))

# 3. CALCULATE SPECIFIC METRICS
acc = accuracy_score(y_test, y_pred)
print(f"Overall Accuracy: {acc * 100:.2f}%")

# 4. GENERATE CONFUSION MATRIX VISUAL
plt.figure(figsize=(8, 6))
cm = confusion_matrix(y_test, y_pred)
sns.heatmap(cm, annot=True, fmt='d', cmap='Blues', 
            xticklabels=['Normal', 'Threat'], 
            yticklabels=['Normal', 'Threat'])
plt.title('SME Threat Detection: Confusion Matrix')
plt.xlabel('Predicted Label')
plt.ylabel('True Label')

# Save the image for your Chapter 4
plt.savefig('confusion_matrix_results.png')
print("\nSUCCESS: Confusion matrix saved as 'confusion_matrix_results.png'")
plt.show()