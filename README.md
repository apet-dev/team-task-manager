# Team Task Management Application

# Rest API

Get All Tasks

```bash
curl -i -X GET "http://localhost:8080/api/v1/tasks"
```

Create Task

```bash
curl --X POST "http://localhost:8080/api/v1/tasks" -H "Content-Type:application/json" -d '{"title":"USB-C2", "description":"USB Descr 2", "priority":"LOW", "deadline":"2026-12-10T12:12:12.946359150Z", "assignee":"John Wick", "createdBy":"Bat Man"}'
```

Find Task By Id

```bash
curl -i -X GET "http://localhost:8080/api/v1/tasks/8aaec89d-76ce-4007-910b-0ff28c772c4f"
```

Update Task

```bash
curl -i -X PUT "http://localhost:8080/api/v1/tasks/9b2963ef-2853-4fc2-a1a9-b13643dfa6d0" -H "Content-Type:application/json" -d '{"title":"USB-C4", "description":"USB Descr 4", "priority":"LOW", "deadline":"2026-12-14T12:12:12.946359150Z", "status":"IN_PROGRESS", "assignee":"John Wick 4"}'

```

Delete Task

```bash
curl -i -X DELETE "http://localhost:8080/api/v1/tasks/74c53e44-8f82-4531-9ab8-7112bfc94321"
```

# Run Application with Docker Compose

-- Run application with docker compose detached

```bash
sudo docker compose up -d
```

-- Stop application

```bash
sudo docker compose down
```

-- Sto application and remove volume

```bash
sudo docker compose down -v
```

# URL 

-- Vew All Tasks

http://localhost:8080/api/v1/tasks

# Swagger-UI

http://localhost:8080/swagger-ui/index.html


# API Docs

http://localhost:8080/v3/api-docs

