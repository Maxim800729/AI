# BookHub
Полноценное приложение (Front + Back + DB).

## Dev режим (H2 + Vite)
- backend: `cd backend && mvn spring-boot:run` → http://localhost:8080/swagger-ui/index.html  
- frontend: `cd ../frontend && npm i && npm run dev` → http://localhost:5173

## Docker (PostgreSQL + прод-сборки)
```bash
docker compose up --build
```
