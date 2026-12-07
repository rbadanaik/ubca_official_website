#!/bin/bash

# UBCA Management System - Service Manager Script
# This script helps manage the Backend (Java), Frontend (React), and Database (H2)

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

case "$1" in
  start-be)
    echo "🚀 Starting Backend (Java Spring Boot)..."
    cd "$PROJECT_DIR"
    mvn clean package -q && java -jar backend/target/management-0.0.1-SNAPSHOT.jar > /tmp/backend.log 2>&1 &
    sleep 2
    echo "✅ Backend is starting..."
    curl -s http://localhost:8080/api/v1/public/health | jq . || echo "⏳ Backend warming up... try again in a moment"
    ;;
  
  stop-be)
    echo "⛔ Stopping Backend..."
    pkill -f "java -jar.*management"
    echo "✅ Backend stopped"
    ;;
  
  start-fe)
    echo "🚀 Starting Frontend (React + Vite)..."
    cd "$PROJECT_DIR/frontend"
    npm run dev > /tmp/frontend.log 2>&1 &
    sleep 2
    echo "✅ Frontend is starting on http://localhost:5173"
    ;;
  
  stop-fe)
    echo "⛔ Stopping Frontend..."
    pkill -f "vite --host"
    echo "✅ Frontend stopped"
    ;;
  
  start-all)
    echo "🚀 Starting all services..."
    $0 start-be &
    sleep 3
    $0 start-fe &
    echo "✅ All services started!"
    echo "   Backend: http://localhost:8080"
    echo "   Frontend: http://localhost:5173"
    ;;
  
  stop-all)
    echo "⛔ Stopping all services..."
    $0 stop-be
    $0 stop-fe
    echo "✅ All services stopped"
    ;;
  
  status)
    echo "📊 Checking service status..."
    echo ""
    echo "=== Backend Status ==="
    if curl -s http://localhost:8080/api/v1/public/health 2>/dev/null | jq . > /dev/null 2>&1; then
      curl -s http://localhost:8080/api/v1/public/health | jq .
    else
      echo "❌ Backend not running"
    fi
    
    echo ""
    echo "=== Frontend Status ==="
    if curl -s http://localhost:5173 > /dev/null 2>&1; then
      echo "✅ Frontend is running on port 5173"
    else
      echo "❌ Frontend not running"
    fi
    
    echo ""
    echo "=== Database Status ==="
    if [ -f ~/.ubca/ubca ]; then
      SIZE=$(du -h ~/.ubca/ubca | cut -f1)
      echo "✅ H2 Database initialized ($SIZE)"
    else
      echo "❌ Database not found"
    fi
    ;;
  
  logs-be)
    echo "📋 Backend logs (Ctrl+C to exit):"
    tail -f /tmp/backend.log
    ;;
  
  logs-fe)
    echo "📋 Frontend logs (Ctrl+C to exit):"
    tail -f /tmp/frontend.log
    ;;
  
  clean-db)
    echo "🧹 Cleaning database..."
    pkill -f "java -jar.*management"
    sleep 1
    rm -f ~/.ubca/ubca*
    mkdir -p ~/.ubca
    echo "✅ Database cleaned. Backend will recreate schema on next start."
    ;;
  
  rebuild-be)
    echo "🔨 Rebuilding Backend..."
    cd "$PROJECT_DIR"
    mvn clean package -q
    echo "✅ Backend rebuilt successfully"
    ;;
  
  *)
    echo "UBCA Management System - Service Manager"
    echo ""
    echo "Usage: $0 {command}"
    echo ""
    echo "Service Commands:"
    echo "  start-all       Start Backend, Frontend, and Database"
    echo "  stop-all        Stop all services"
    echo "  start-be        Start Backend only"
    echo "  stop-be         Stop Backend only"
    echo "  start-fe        Start Frontend only"
    echo "  stop-fe         Stop Frontend only"
    echo ""
    echo "Utility Commands:"
    echo "  status          Check status of all services"
    echo "  logs-be         View Backend logs (live)"
    echo "  logs-fe         View Frontend logs (live)"
    echo "  clean-db        Clean database (removes ~/.ubca/ubca)"
    echo "  rebuild-be      Rebuild Backend JAR"
    echo ""
    echo "Examples:"
    echo "  $0 start-all"
    echo "  $0 status"
    echo "  $0 logs-be"
    echo ""
    exit 1
    ;;
esac
