# Film Management System

A full-stack web application for managing films, categories, and users with role-based access control.

## 🚀 Features

### Backend (Spring Boot)
- ✅ RESTful API with JAX-RS (Jersey)
- ✅ JWT Authentication & Authorization
- ✅ Spring Security with role-based access control
- ✅ H2 In-Memory Database
- ✅ JPA/Hibernate for data persistence
- ✅ BCrypt password encryption
- ✅ CORS enabled for frontend communication

### Frontend (React)
- ✅ Modern React application with Vite
- ✅ User Authentication (Login/Register)
- ✅ Role-based UI (USER/ADMIN)
- ✅ Film Management (CRUD with pagination & sorting)
- ✅ Category Management (CRUD with pagination & sorting)
- ✅ User Management (Admin only)
- ✅ Search and filter functionality
- ✅ Responsive design

## 📋 Prerequisites

- **Java 22+**
- **Node.js 16+**
- **Gradle** (included via wrapper)

## 🛠️ Installation & Setup

### Backend Setup

1. Navigate to project root:
```bash
cd film-management
```

2. Build the project:
```bash
# Windows
gradlew.bat build

# Linux/Mac
./gradlew build
```

3. Run the backend:
```bash
# Windows
.\gradlew.bat bootRun

# Linux/Mac
./gradlew bootRun
```

Backend will start on `http://localhost:8085`

### Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm run dev
```

Frontend will start on `http://localhost:3001`

## 📖 Usage

1. **Start Backend** (Terminal 1):
   ```bash
   gradlew.bat bootRun
   ```

2. **Start Frontend** (Terminal 2):
   ```bash
   cd frontend
   npm run dev
   ```

3. **Open Browser**: Navigate to `http://localhost:3001`

4. **Register/Login**: Create an account (choose ADMIN role to access all features)

## 🔐 Security & Authentication

- **JWT Tokens**: Secure token-based authentication
- **Role-Based Access**:
  - **USER**: Can view films and categories (read-only)
  - **ADMIN**: Can create, edit, delete films, categories, and manage users
- **Password Security**: BCrypt hashing for all passwords

## 📁 Project Structure

```
film-management/
├── src/                          # Backend (Spring Boot)
│   └── main/
│       ├── java/
│       │   └── com/jawher/filmmanagement/
│       │       ├── config/       # Security, CORS, Jersey config
│       │       ├── controller/   # REST controllers
│       │       ├── entity/       # JPA entities (Film, Category, User)
│       │       ├── repository/   # Data repositories
│       │       ├── service/      # Business logic
│       │       ├── filter/       # JWT authentication filter
│       │       ├── util/         # JWT utilities
│       │       └── dto/          # Data transfer objects
│       └── resources/
│           └── application.properties
├── frontend/                     # Frontend (React)
│   └── src/
│       ├── components/          # React components
│       ├── context/             # Auth context
│       ├── services/            # API services
│       └── App.jsx              # Main app
└── build.gradle                 # Gradle configuration
```

## 🔌 API Endpoints

### Authentication
- `POST /api/auth/login` - Login
- `POST /api/auth/register` - Register

### Films
- `GET /api/films` - Get all films
- `GET /api/films/{id}` - Get film by ID
- `POST /api/films` - Create film (ADMIN only)
- `PUT /api/films/{id}` - Update film (ADMIN only)
- `DELETE /api/films/{id}` - Delete film (ADMIN only)
- `GET /api/films/category/{categoryId}` - Get films by category
- `GET /api/films/search/title?title={title}` - Search by title
- `GET /api/films/search/director?director={director}` - Search by director
- `GET /api/films/year-range?startYear={start}&endYear={end}` - Filter by year
- `GET /api/films/rating?minRating={rating}` - Filter by rating

### Categories
- `GET /api/categories` - Get all categories
- `GET /api/categories/{id}` - Get category by ID
- `POST /api/categories` - Create category (ADMIN only)
- `PUT /api/categories/{id}` - Update category (ADMIN only)
- `DELETE /api/categories/{id}` - Delete category (ADMIN only)

### Users
- `GET /api/users` - Get all users (ADMIN only)
- `GET /api/users/{id}` - Get user by ID (ADMIN only)
- `POST /api/users` - Create user (ADMIN only)
- `PUT /api/users/{id}` - Update user (ADMIN only)
- `DELETE /api/users/{id}` - Delete user (ADMIN only)

## 🎯 Technologies Used

### Backend
- Spring Boot 3.5.8
- Spring Security
- Spring Data JPA
- Jersey (JAX-RS)
- JWT (jjwt 0.12.3)
- H2 Database
- Gradle

### Frontend
- React 18.2
- React Router 6.20
- Axios 1.6.2
- Vite 5.4.0

## 🛡️ Security Features

- JWT token authentication
- Role-based access control (USER/ADMIN)
- Password hashing with BCrypt
- CORS configuration
- Protected API endpoints
- Token expiration (24 hours)

## 📝 Film Entity Fields

- **Title**: Film title (required)
- **Description**: Film description
- **Director**: Film director (required)
- **Release Year**: Year of release (required)
- **Duration**: Duration in minutes
- **Rating**: Rating out of 10
- **Category**: Film category (required)

## 📝 License

This project is for educational purposes.

## 👤 Author

Jawher

## 🔗 Differences from Product Management

This Film Management System is based on the Product Management System with the following changes:
- **Product** → **Film** entity with film-specific fields (title, director, releaseYear, duration, rating)
- **Port 8084** → **Port 8085** (backend)
- **Port 3000** → **Port 3001** (frontend)
- Database name: `filmdb` instead of `testdb`
- Film-specific search and filter capabilities
- Film-themed UI with movie emojis 🎬

http://localhost:8085/h2-console