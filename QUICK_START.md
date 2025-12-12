# 🎬 Film Management System - Quick Start

## Quick Commands

### Backend (Terminal 1)
```bash
cd film-management
gradlew.bat bootRun
```
Wait for: "Started FilmManagementApplication"
Backend runs on: **http://localhost:8085**

### Frontend (Terminal 2)
```bash
cd film-management/frontend
npm install
npm run dev
```
Wait for: "Local: http://localhost:3001"
Frontend runs on: **http://localhost:3001**

## First Time Setup

1. **Install dependencies** (first time only):
   ```bash
   cd film-management/frontend
   npm install
   ```

2. **Start backend**:
   ```bash
   cd film-management
   gradlew.bat bootRun
   ```

3. **Start frontend** (in new terminal):
   ```bash
   cd film-management/frontend
   npm run dev
   ```

4. **Open browser**: http://localhost:3001

5. **Register** with ADMIN role to test all features

## Key Differences from Product Management

| Feature | Product Management | Film Management |
|---------|-------------------|-----------------|
| Main Entity | Product | Film |
| Backend Port | 8084 | 8085 |
| Frontend Port | 3000 | 3001 |
| Database | testdb | filmdb |
| Entity Fields | name, price, quantity | title, director, releaseYear, duration, rating |

## Film Entity Structure

```javascript
{
  id: 1,
  title: "The Shawshank Redemption",
  description: "Two imprisoned men bond...",
  director: "Frank Darabont",
  releaseYear: 1994,
  duration: 142,  // minutes
  rating: 9.3,    // out of 10
  category: {
    id: 1,
    name: "Drama"
  }
}
```

## Sample Film Categories

- Action
- Comedy
- Drama
- Horror
- Science Fiction
- Romance
- Thriller
- Documentary
- Animation
- Adventure

## API Examples

### Create a Film (ADMIN only)
```bash
curl -X POST http://localhost:8085/api/films \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "title": "Inception",
    "description": "A thief who steals corporate secrets...",
    "director": "Christopher Nolan",
    "releaseYear": 2010,
    "duration": 148,
    "rating": 8.8,
    "category": {"id": 1, "name": "Science Fiction"}
  }'
```

### Search Films by Director
```bash
curl http://localhost:8085/api/films/search/director?director=Nolan \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### Filter by Year Range
```bash
curl "http://localhost:8085/api/films/year-range?startYear=2000&endYear=2020" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## Troubleshooting

**Port 8085 already in use?**
```bash
netstat -ano | findstr :8085
taskkill /PID <PID> /F
```

**Port 3001 already in use?**
Change port in `frontend/vite.config.js`:
```javascript
server: {
  port: 3002,  // Change to any available port
  ...
}
```

## Running Both Systems Together

You can run both Product Management and Film Management at the same time:

- Product Management: http://localhost:3000 (backend: 8084)
- Film Management: http://localhost:3001 (backend: 8085)

They use different ports and databases, so they won't conflict!

## 🎉 Ready to Go!

1. Backend running on 8085? ✅
2. Frontend running on 3001? ✅
3. Browser open to http://localhost:3001? ✅
4. Registered as ADMIN? ✅

Start managing your film collection! 🎬🍿



