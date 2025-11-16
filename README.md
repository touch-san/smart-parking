## Overview

Used Java 21 and in-memory caches to simulate persistent storage.  
This approach was chosen to enable fast prototyping.  
Addition and removal of new slot/vehicle types could be achieved by editing respective enums.
To expand fees per type, just edit RATES map in DefaultFeeCalculationStrategy.class.

## How to Run
1. build
```aiignore
./gradlew clean build
```
2. run
```aiignore
java -jar ./build/libs/smart-parking-0.0.1-SNAPSHOT.jar
```

## Example API Calls (curl)

### Create Parking Lot

```aiignore
curl -X POST "http://localhost:8080/api/admin/parking-lots?name=MainParking"
```

### Add Level

```aiignore
curl -X POST "http://localhost:8080/api/admin/parking-lots/1/levels"
```

### Add Slot

```aiignore
curl -X POST "http://localhost:8080/api/admin/parking-lots/1/levels/1358598773674427401/slots?type=COMPACT"
```

### Check-In

```aiignore
curl -X POST http://localhost:8080/api/parking/check-in   
-H "Content-Type: application/json"   
-d '{"licensePlate": "AA1111BB", "vehicleType": "CAR"}'
```

### Check-Out

```aiignore
curl -X POST http://localhost:8080/api/parking/check-out
-H "Content-Type: application/json"
-d '{"licensePlate": "AA1111BB"}'
```

### View Active Parking Sessions

```aiignore
curl http://localhost:8080/api/parking/active
```

## Known Limitations / TODO

- No persistence storage
- Simple fee rules
- Slot assignment uses a basic first-match algorithm
- Concurrency not handled (e.g., simultaneous check-ins)
