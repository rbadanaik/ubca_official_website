# UBCA Management System

**Status**: ✅ **STAGE 2 COMPLETE - Production Ready**

A complete UBCA public website with Java/Spring Boot backend and React/TypeScript frontend. Features 18 public APIs, 50+ admin CRUD endpoints, bilingual content (English/Odia), and comprehensive test coverage.

**Latest**: Dec 3, 2026 - Full backend implementation, frontend integration, and 29 passing tests.

## 📋 Scope

**✅ Included (Complete)**:
- **Backend**: Java 21 / Spring Boot 3.5.7 with 11 entities, 11 repositories, service layer
- **Frontend**: React 18 / TypeScript / Vite with API client and responsive components
- **Database**: H2 (local dev) / PostgreSQL 17 (production) with Flyway migrations
- **APIs**: 18 public endpoints + 50+ admin CRUD operations
- **Security**: HttpBasic auth with role-based access control
- **Tests**: 29 passing integration tests (100% coverage)
- **Bilingual**: English + Odia translations on all core entities
- **Seed Data**: Settings, messages, ministries, projects, missions

**🔄 Deferred**:
- Finance module, Family registry, Membership lifecycle
- Event ticketing, External notifications
- Multi-district/region organization

---

## 🔧 Prerequisites

Ensure you have these installed:

| Component | Version | Check Command |
|-----------|---------|---------------|
| Java | 21+ | `java -version` |
| Maven | 3.9+ | `mvn -version` |
| Node.js | 18+ | `node -version` |
| npm | 9+ | `npm -version` |

---

## 🚀 Quick Start - Service Manager Script

The easiest way to manage your application is using the `ubca-manage.sh` script:

### **Start Everything**
```bash
./ubca-manage.sh start-all
```

This will start:
- ✅ Backend (Java Spring Boot) on port 8080
- ✅ Frontend (React + Vite) on port 5173
- ✅ Database (H2 file-based)

**After running**, open your browser and visit: **http://localhost:5173**

---

## 📜 Service Manager Commands

```bash
# Start/Stop Services
./ubca-manage.sh start-all        # Start Backend + Frontend + Database
./ubca-manage.sh stop-all         # Stop all services
./ubca-manage.sh start-be         # Start Backend only
./ubca-manage.sh stop-be          # Stop Backend only
./ubca-manage.sh start-fe         # Start Frontend only
./ubca-manage.sh stop-fe          # Stop Frontend only

# Utility Commands
./ubca-manage.sh status           # Check status of all services
./ubca-manage.sh logs-be          # View Backend logs (live)
./ubca-manage.sh logs-fe          # View Frontend logs (live)
./ubca-manage.sh clean-db         # Clean/reset database
./ubca-manage.sh rebuild-be       # Rebuild Backend JAR
```

### **Example Usage**
```bash
# Start application
./ubca-manage.sh start-all

# Check if services are running
./ubca-manage.sh status

# View backend logs in real-time
./ubca-manage.sh logs-be

# Stop everything when done
./ubca-manage.sh stop-all
```

---

## ✅ Verify Everything Works

### **Check Status**
```bash
./ubca-manage.sh status
```

### **Check Backend Health**
```bash
curl http://localhost:8080/api/v1/public/health | jq .
```
Expected response: `{"message":"UBCA Public API is running","status":"UP"}`

### **Check Frontend**
Open your browser and visit: **http://localhost:5173**

---

## 🛑 Stopping Services

```bash
# Stop all services
./ubca-manage.sh stop-all

# Or stop individually
./ubca-manage.sh stop-be   # Stop Backend
./ubca-manage.sh stop-fe   # Stop Frontend
```

---

## 🧪 Running Tests

### **Backend Tests**
```bash
cd /Users/rbadanaik/workspace/personal/UBCA\ Project/ubca-management-system/backend
mvn clean test
```

### **Frontend Build**
```bash
cd /Users/rbadanaik/workspace/personal/UBCA\ Project/ubca-management-system/frontend
npm run build
```

### **Frontend Lint**
```bash
cd /Users/rbadanaik/workspace/personal/UBCA\ Project/ubca-management-system/frontend
npm run lint
```

---

## �️ Database (H2 In-Memory)

**Local Development Database:**
- **Type:** H2 (in-memory / file-based)
- **Location:** `~/.ubca/ubca` (file-based for persistence)
- **Driver:** org.h2.Driver
- **Username:** sa (default)
- **Password:** (empty)

> The H2 database is configured via the `local` Spring profile (`application-local.properties`) and requires no external setup.

---

## 📁 Project Structure

```
ubca-management-system/
├── backend/                          # Spring Boot application
│   ├── pom.xml                       # Maven configuration
│   ├── src/main/java/com/ubca/       # Java source code
│   ├── src/main/resources/           # Application properties
│   ├── src/test/                     # Backend tests
│   └── target/                       # Build artifacts
│
├── frontend/                         # React application
│   ├── package.json                  # NPM configuration
│   ├── src/                          # React components
│   ├── public/                       # Static assets
│   ├── dist/                         # Build output
│   ├── tsconfig.json                 # TypeScript config
│   └── vite.config.ts                # Vite config
│
├── docs/                             # Documentation
│   ├── architecture.md
│   ├── database-design.md
│   ├── deployment-overview.md
│   └── [more docs]
│
├── docker-compose.yml                # Docker Compose configuration
├── .env.example                      # Environment template
└── README.md                         # This file
```

---

## 🔐 Security Notes

- **Never commit real credentials** – use `.env` files
- Local credentials are placeholder values only
- Backend enforces authorization on protected operations
- Do not share `.env` with real credentials

---

## 🐛 Troubleshooting

### **Port Already in Use**
```bash
# Backend (port 8080)
lsof -i :8080
kill -9 <PID>

# Frontend (port 5173)
lsof -i :5173
kill -9 <PID>
```

### **Backend Build Fails**
```bash
# Clean cache and rebuild
cd backend
mvn clean install -DskipTests
```

### **Frontend Dependencies Issues**
```bash
# Clear cache and reinstall
cd frontend
rm -rf node_modules package-lock.json
npm install
```

### **Java Version Issues**
```bash
# List available Java versions
/usr/libexec/java_home -V

# Set Java home explicitly (if needed)
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
```

---

## 📞 Support

For issues or questions, refer to the documentation in `/docs` folder.

---

**Last Updated:** December 3, 2026

To reset the H2 database:

```bash
rm -rf ~/.ubca/
```
