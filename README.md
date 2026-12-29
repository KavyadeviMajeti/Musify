# Musify – Music Streaming Application

Musify is a full-stack music streaming application designed to provide users with a platform to explore and listen to music, while offering administrative capabilities for managing music content.

## Project Structure

```text
Musify-App/
│
├── musify-app/          # User-facing React application
├── musify-admin-app/    # Admin React application
├── musify-api/          # Spring Boot REST API
├── .gitignore
└── README.md
```

## Technology Stack

### Frontend
- React
- Vite
- JavaScript
- Axios
- React Router

### Admin Frontend
- React
- Vite
- Tailwind CSS

### Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data MongoDB
- JWT Authentication
- Maven

### Storage and Media
- MongoDB
- Cloudinary

## Application Modules

### 1. User Application (`musify-app`)
The user-facing application provides the frontend for interacting with the Musify platform.

### 2. Admin Application (`musify-admin-app`)
A separate frontend application intended for administrative operations.

### 3. Backend API (`musify-api`)
The Spring Boot backend handles application logic, REST APIs, authentication, database interactions and media-related operations.

## Getting Started

### Prerequisites
- Java 21
- Node.js and npm
- MongoDB
- Maven

### Backend Setup

```bash
cd musify-api
```

Configure the required environment variables using your local `.env` file. Refer to `.env.example` for the required variable names.

Run the application:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### User Frontend Setup

```bash
cd musify-app
npm install
npm run dev
```

### Admin Frontend Setup

```bash
cd musify-admin-app
npm install
npm run dev
```

## Environment Variables

The backend requires the following environment variables:

- `MONGODB_URI`
- `CLOUDINARY_CLOUD_NAME`
- `CLOUDINARY_API_KEY`
- `CLOUDINARY_API_SECRET`
- `JWT_SECRET`

Never commit your actual `.env` file or credentials to GitHub.

## License

This project is available for learning and demonstration purposes. Add an explicit license if you intend to grant others permission to reuse or distribute the code.