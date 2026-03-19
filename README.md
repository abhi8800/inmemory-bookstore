# In-Memory Bookstore (Spring Boot)

Local REST API with an in-memory repository (no database).

## Run

From this folder:

```bash
mvn spring-boot:run
```

Server: `http://localhost:8080`

## Endpoints

`GET /api/books?title=...&author=...`

`GET /api/books/{id}`

`POST /api/books`

`PUT /api/books/{id}`

`DELETE /api/books/{id}`

## Example `POST`

```bash
curl -X POST "http://localhost:8080/api/books" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "The Pragmatic Programmer",
    "author": "Andrew Hunt",
    "isbn": "9780201616224",
    "price": 42.99,
    "availableCopies": 12
  }'
```

