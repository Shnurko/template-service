# Backend Service Template

Единый шаблон для реактивных backend-сервисов на Kotlin + Spring Boot. Репозиторий
предназначен для создания новых сервисов через GitHub Template repository и для
работы с AI-агентами по единым правилам.

## Стек

- Kotlin и Java 21;
- Spring Boot 4.2 + WebFlux;
- PostgreSQL через R2DBC;
- Liquibase для миграций;
- Actuator для health/readiness/liveness;
- OpenAPI/Swagger UI;
- Gradle Kotlin DSL;
- JUnit 5, WebFlux test и Testcontainers;
- ktlint и GitHub Actions CI.

## Быстрый старт

Требования: JDK 21+, Docker Desktop и Git.

```bash
cp .env.example .env
docker compose up -d postgres
./gradlew bootRun
```

Проверки:

```bash
./gradlew check
```

После запуска доступны:

- API: `http://localhost:8080/api/v1/system/info`;
- Swagger UI: `http://localhost:8080/swagger-ui.html`;
- Actuator health: `http://localhost:8080/actuator/health`.

Остановить локальную базу:

```bash
docker compose down
```

## Создание нового сервиса

1. На странице репозитория выберите **Use this template → Create a new repository**.
2. Клонируйте новый репозиторий.
3. Выполните скрипт переименования:

   ```bash
   ./scripts/init-project.sh orders-service com.acme.orders
   ```

   Скрипт обновит имя Gradle-проекта, Gradle group, package, имена
   application/test-классов и пути исходников.

4. Замените описание OpenAPI и endpoint `SystemController` на доменную API-модель.
5. Добавляйте код вертикальными feature-срезами, а не большими общими папками.
6. Включите **Settings → General → Template repository** в исходном репозитории.

## Структура

```text
src/main/kotlin/<package>/
├── api/                 # HTTP controllers и DTO
├── application/         # use cases / orchestration
├── domain/              # бизнес-правила и модели
├── infrastructure/      # БД, внешние клиенты, messaging
├── common/              # только действительно общие HTTP/error/web-компоненты
└── config/              # Spring-конфигурация

src/main/resources/
├── application.yaml
└── db/changelog/         # Liquibase migrations
```

## Команды

| Команда | Назначение |
|---|---|
| `./gradlew bootRun` | Запуск сервиса |
| `./gradlew test` | Запуск тестов |
| `./gradlew check` | Тесты + ktlint |
| `./gradlew ktlintFormat` | Автоформатирование Kotlin |
| `docker compose up -d postgres` | Локальный PostgreSQL |
| `docker compose logs -f postgres` | Логи PostgreSQL |

## Соглашения

- API версионируется через путь `/api/v1`.
- Каждый запрос получает или сохраняет `X-Correlation-Id`.
- Ошибки API возвращаются в едином формате `ApiErrorResponse`.
- Изменения схемы БД — только новой Liquibase migration.
- Секреты не коммитятся; локальные значения находятся в `.env`.
- Любое изменение поведения сопровождается тестом.
- Перед pull request обязательно выполняется `./gradlew check`.

Подробные правила для AI-агентов находятся в [`AGENTS.md`](AGENTS.md), а готовый
prompt для создания сервиса — в [`docs/AI_SERVICE_PROMPT.md`](docs/AI_SERVICE_PROMPT.md).
