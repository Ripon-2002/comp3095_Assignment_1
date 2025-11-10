# GBC Student Wellness Hub (Dockerized)

Three Spring Boot microservices + Redis + PostgreSQL + MongoDB.

## Quickstart
```bash
docker compose up -d --build
# open another terminal:
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health
curl http://localhost:8083/actuator/health
```

### Wellness Resources (8081)
- `POST /resources` create
- `GET /resources` list
- `GET /resources?category=mindfulness` filter
- Uses Redis caching

### Goal Tracking (8082)
- `POST /goals`, `GET /goals?status=in-progress`
- `PATCH /goals/{id}/complete`
- `GET /goals/suggest/{category}` -> calls wellness service

### Events (8083)
- `POST /events`, `GET /events?date=YYYY-MM-DD`
- `POST /events/{id}/register?email=x@y.ca` (enforces capacity)
- `GET /events/{id}/resources` -> calls wellness service

## Databases
- PostgreSQL: wellnessdb (resources), eventdb (events)
- MongoDB: goaldb
- Redis: cache

## Tests
Run from each service directory:
```bash
gradle test
```
