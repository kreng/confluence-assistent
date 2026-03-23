# Confluence AI Enhancement Service

Микросервис для автоматического улучшения документации в Confluence с помощью AI (OpenAI-compatible API).

## Features

- Получение страницы из Confluence
- Отправка контента в AI для улучшения
- Обновление страницы в Confluence с увеличением версии
- Конфигурация через переменные окружения
- Валидация входных данных
- Глобальная обработка ошибок

## Requirements

- Java 17+
- Maven 3.8+

## Installation

```bash
mvn clean package
```

## Configuration

### Environment Variables

Создайте файл `.env` или установите переменные окружения:

```bash
# Confluence Configuration
CONFLUENCE_BASE_URL=https://your-domain.atlassian.net
CONFLUENCE_EMAIL=your-email@example.com
CONFLUENCE_API_TOKEN=your-api-token

# AI Configuration
AI_BASE_URL=https://api.openai.com/v1
AI_API_KEY=your-openai-api-key
AI_MODEL=gpt-4
AI_MOCK_ENABLED=false
```

### application.yml

Создайте файл `src/main/resources/application.yml`:

```yaml
confluence:
  base-url: ${CONFLUENCE_BASE_URL}
  email: ${CONFLUENCE_EMAIL}
  api-token: ${CONFLUENCE_API_TOKEN}

ai:
  base-url: ${AI_BASE_URL}
  api-key: ${AI_API_KEY}
  model: ${AI_MODEL}
  mock-enabled: ${AI_MOCK_ENABLED:false}
```

## Running the Application

### Development Mode

```bash
mvn mn:run
```

### Production Mode

```bash
mvn exec:java -Dexec.mainClass=org.example.ApplicationKt
```

### With Environment Variables

```bash
export CONFLUENCE_BASE_URL=https://your-domain.atlassian.net
export CONFLUENCE_EMAIL=your-email@example.com
export CONFLUENCE_API_TOKEN=your-api-token
export AI_BASE_URL=https://api.openai.com/v1
export AI_API_KEY=your-openai-api-key
export AI_MODEL=gpt-4

mvn exec:java -Dexec.mainClass=org.example.ApplicationKt
```

## API Endpoint

### POST /api/v1/enhance

Улучшает документацию для указанной страницы Confluence.

#### Request Body

```json
{
  "pageId": "12345",
  "instruction": "Добавить раздел про безопасность и обновить примеры кода"
}
```

#### Request Parameters

| Field | Type | Required | Description |
|-------|------|----------|-------------|
| pageId | string | Yes | ID страницы Confluence |
| instruction | string | Yes | Инструкция для улучшения |

#### Response

```json
{
  "status": "success",
  "version": 5,
  "url": "https://your-domain.atlassian.net/wiki/spaces/KEY/pages/12345/Page+Title"
}
```

#### Response Fields

| Field | Type | Description |
|-------|------|-------------|
| status | string | Статус операции (success/error) |
| version | int | Новая версия страницы |
| url | string | Ссылка на обновленную страницу |

## Error Handling

### Validation Errors

```json
{
  "error": "Bad Request",
  "message": "Request body is missing or invalid"
}
```

### Enhancement Errors

```json
{
  "error": "Enhancement failed",
  "message": "Failed to enhance documentation: <error details>"
}
```

### Internal Server Errors

```json
{
  "error": "Internal server error",
  "message": "An unexpected error occurred"
}
```

## Mock Mode

Для тестирования можно включить mock режим:

```bash
export AI_MOCK_ENABLED=true
```

В этом режиме сервис будет возвращать исходный контент с небольшой модификацией вместо вызова AI API.


## Testing

```bash
mvn test
```

## Deployment

### Docker (optional)

Создайте `Dockerfile`:

```dockerfile
FROM eclipse-temurin:17-jdk-alpine

RUN apk add --no-cache bash

WORKDIR /app

COPY target/confluence-assistent-1.0-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
```

Build and run:

```bash
mvn clean package
docker build -t confluence-assistent .
docker run -p 8080:8080 --env-file .env confluence-assistent
```

## License

MIT
