# Art Comp Finder

A Spring Boot + React project that helps users find comparable art sales ("comps") and estimate value bands based on recent transactions.  
Built as both an ARTD.AI interview prep project and a portfolio piece to demonstrate full-stack skills with Java/Spring Boot, React, JPA, and relational databases.

---

## 🚀 Current Status

**Stage:** Backend skeleton complete

- ✅ Spring Boot app running on port `8081`
- ✅ Health check endpoint (`/api/health`)
- ✅ JPA + H2 in-memory database configured
- ✅ `ArtworkSale` entity and repository created
- ✅ `/api/sales/count` endpoint to verify DB + web integration

---

## ⚙️ Tech Stack

- **Backend:** Java 17, Spring Boot 3, Spring Data JPA
- **Database (dev):** H2 (in-memory, PostgreSQL mode)
- **Build Tool:** Maven
- **Dev Tools:** Spring Boot DevTools for auto-restart
- **Frontend:** _(to be added later)_ React + TypeScript

---

## 🛠 Setup & Run

**Prerequisites:**

- Java 17+
- Maven 3.8+

**Run backend locally:**

http://localhost:8081

```bash
cd backend
mvn spring-boot:run
```

## Endpoints:

- GET /api/health → App health status
- GET /api/sales/count → Row count in artwork_sale table

## Next Steps:

- Add CSV upload endpoint for ArtworkSale records
- Implement comparable search logic & value band calculation
- Build React frontend (upload form, search filters, results table)
- Integrate AWS for storage and deployment (stretch goal)
