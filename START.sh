#!/bin/bash
# UBCA Public Website - Quick Start Guide
# Run both backend and frontend with one script

set -e

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
BACKEND_DIR="$PROJECT_DIR/backend"
FRONTEND_DIR="$PROJECT_DIR/frontend"

echo "🚀 UBCA Public Website - Quick Start"
echo "===================================="
echo ""

# Step 1: Setup Java
echo "📌 Step 1: Verifying Java 21..."
export JAVA_HOME=$(/usr/libexec/java_home -v 21) || {
  echo "❌ Java 21 not found. Please install it first."
  exit 1
}
echo "✅ Java 21 found at $JAVA_HOME"

# Step 2: Clean database
echo ""
echo "📌 Step 2: Cleaning up previous database..."
rm -rf ~/.ubca/ubca* 2>/dev/null || true
echo "✅ Database cleaned"

# Step 3: Build Backend
echo ""
echo "📌 Step 3: Building backend (this may take 1-2 minutes)..."
cd "$BACKEND_DIR"
mvn clean package -DskipTests -q
echo "✅ Backend built successfully"

# Step 4: Start Backend
echo ""
echo "📌 Step 4: Starting backend on port 8080..."
java -jar -Dspring.profiles.active=local target/management-0.0.1-SNAPSHOT.jar > /tmp/ubca-backend.log 2>&1 &
BACKEND_PID=$!
echo "✅ Backend started (PID: $BACKEND_PID)"
echo "   Log file: /tmp/ubca-backend.log"

# Wait for backend to start
sleep 15
if ! ps -p $BACKEND_PID > /dev/null; then
  echo "❌ Backend failed to start. Check /tmp/ubca-backend.log"
  exit 1
fi

# Verify backend is responding
echo ""
echo "📌 Verifying backend health..."
if curl -s http://localhost:8080/api/v1/public/health | grep -q "UP"; then
  echo "✅ Backend is healthy"
else
  echo "⚠️ Backend health check failed"
fi

# Step 5: Install Frontend Dependencies
echo ""
echo "📌 Step 5: Installing frontend dependencies..."
cd "$FRONTEND_DIR"
npm install -q --legacy-peer-deps 2>/dev/null || npm install -q
echo "✅ Frontend dependencies installed"

# Step 6: Start Frontend
echo ""
echo "📌 Step 6: Starting frontend dev server on port 5173..."
npm run dev > /tmp/ubca-frontend.log 2>&1 &
FRONTEND_PID=$!
echo "✅ Frontend dev server started (PID: $FRONTEND_PID)"
echo "   Log file: /tmp/ubca-frontend.log"

# Step 7: Display instructions
sleep 3
echo ""
echo "✅✅✅ UBCA Public Website is Now Running! ✅✅✅"
echo ""
echo "📱 Access URLs:"
echo "   Public Website: http://localhost:5173/"
echo "   Backend API:    http://localhost:8080/api/v1/public/**"
echo "   Admin API:      http://localhost:8080/api/v1/admin/** (auth: admin/admin)"
echo ""
echo "📊 API Endpoints:"
echo "   Health:        curl http://localhost:8080/api/v1/public/health"
echo "   Settings:      curl http://localhost:8080/api/v1/public/settings"
echo "   Ministries:    curl http://localhost:8080/api/v1/public/ministries"
echo "   Projects:      curl http://localhost:8080/api/v1/public/projects"
echo "   Admin:         curl -u admin:admin http://localhost:8080/api/v1/admin/ministries"
echo ""
echo "📝 Available Seed Data:"
echo "   - Settings: Tagline, +91 9704281507, ubca1922@yahoo.co.in"
echo "   - Messages: 2 leadership messages (President, General Secretary)"
echo "   - Ministries: 4 (Youth, Sunday School, Women, Prayer Meeting)"
echo "   - Projects: 2 (Education Support, Computer Training)"
echo "   - Mission: Go or Send - Gospel Mission with 9 evangelists"
echo ""
echo "🛑 To Stop:"
echo "   kill $BACKEND_PID      (Backend)"
echo "   kill $FRONTEND_PID     (Frontend)"
echo "   Or press Ctrl+C in each terminal"
echo ""
echo "📚 Documentation:"
echo "   See STAGE2_COMPLETION_REPORT.md for full details"
echo ""
