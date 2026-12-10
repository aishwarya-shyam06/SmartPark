# SmartPark – Smart Parking Management System

## Overview
SmartPark is a Smart Parking Management System developed using Java, Spring Boot, MySQL, HTML, CSS, and JavaScript. It helps manage parking slots, vehicle entry and exit, parking fees, and parking history through an admin dashboard.

## Features
- Dashboard displaying total, available, and occupied parking slots.
- Real-time parking slot management.
- Park and release vehicles using vehicle registration numbers.
- Vehicle number validation.
- Automatic parking fee calculation.
- Parking fee: ₹20 per hour (partial hours rounded up).
- Parking history with vehicle number search.
- Responsive admin dashboard.

## Technology Stack
- **Backend:** Java, Spring Boot
- **Frontend:** HTML, CSS, JavaScript
- **Database:** MySQL
- **ORM:** Spring Data JPA, Hibernate
- **Build Tool:** Maven
- **Version Control:** Git and GitHub
- **IDE:** IntelliJ IDEA

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/parking` | Application status |
| GET | `/api/parking/slots` | View parking slots |
| GET | `/api/parking/summary` | View parking summary |
| POST | `/api/parking/park` | Park a vehicle |
| POST | `/api/parking/release` | Release a vehicle |
| GET | `/api/parking/history` | View parking history |
| GET | `/api/parking/history/{vehicleNumber}` | View vehicle history |

## Parking Fee Calculation
The system charges ₹20 per hour. Any partial hour is rounded up to the next full hour.

## Project Structure
```text
SmartPark/
├── src/
│   └── main/
│       ├── java/com/smartpark/
│       │   ├── controller/
│       │   ├── model/
│       │   ├── repository/
│       │   └── service/
│       └── resources/
│           └── static/
│               ├── index.html
│               ├── style.css
│               └── script.js
├── Dockerfile
├── pom.xml
└── README.md
```



## Author
**Aishwarya K**

GitHub: https://github.com/aishwarya-shyam06/SmartPark