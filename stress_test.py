import requests
import threading
import time
import random
import json

# Configuration
BASE_URL = "http://localhost:8081"
SMART_METERS = ["smart-meter-0", "smart-meter-1", "smart-meter-2", "smart-meter-3", "smart-meter-4"]
NUM_THREADS = 20
REQUESTS_PER_THREAD = 100

def store_readings(thread_id):
    for i in range(REQUESTS_PER_THREAD):
        meter_id = random.choice(SMART_METERS)
        
        # Generate 100 readings per request to consume memory
        readings = []
        current_time = int(time.time())
        for j in range(100):
            readings.append({
                "time": current_time - j,
                "reading": random.uniform(0.01, 0.1)
            })
            
        payload = {
            "smartMeterId": meter_id,
            "electricityReadings": readings
        }
        
        try:
            response = requests.post(
                f"{BASE_URL}/readings/store", 
                json=payload,
                auth=('admin', 'secret'),
                headers={"Content-Type": "application/json"}
            )
            print(f"Thread {thread_id} - Request {i}: Status {response.status_code}")
        except Exception as e:
            print(f"Thread {thread_id} - Error: {e}")

if __name__ == "__main__":
    print(f"Starting Stress Test with {NUM_THREADS} threads...")
    threads = []
    
    for i in range(NUM_THREADS):
        t = threading.Thread(target=store_readings, args=(i,))
        t.start()
        threads.append(t)
        
    for t in threads:
        t.join()
        
    print("Stress Test completed.")
