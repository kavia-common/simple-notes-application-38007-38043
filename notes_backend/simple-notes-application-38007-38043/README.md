# simple-notes-application-38007-38043

Simple Notes Application backend (Spring Boot) provides CRUD REST endpoints for managing notes.

- Swagger UI: /swagger-ui.html
- OpenAPI JSON: /openapi.json
- Health: /health
- Docs redirect: /docs

Base URL (preview): http://localhost:3001

## Endpoints

- GET /api/notes — list all notes
- GET /api/notes/{id} — get note by id
- POST /api/notes — create note
- PUT /api/notes/{id} — update note
- DELETE /api/notes/{id} — delete note

## Example curl

Create:
curl -sS -X POST http://localhost:3001/api/notes \
  -H "Content-Type: application/json" \
  -d '{"title":"First note","content":"Hello world"}'

List:
curl -sS http://localhost:3001/api/notes

Get by id:
curl -sS http://localhost:3001/api/notes/1

Update:
curl -sS -X PUT http://localhost:3001/api/notes/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"First note (edited)","content":"Updated content"}'

Delete:
curl -sS -X DELETE http://localhost:3001/api/notes/1 -i

Validation error example (missing title):
curl -sS -X POST http://localhost:3001/api/notes \
  -H "Content-Type: application/json" \
  -d '{"title":"","content":"content"}' -i
