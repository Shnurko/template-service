# Архитектура шаблона

## Базовая модель

Шаблон использует модульный монолитный подход внутри одного Spring Boot-сервиса.
Каждый новый use case добавляется вертикальным feature-срезом:

```text
api/orders/             HTTP-контроллеры и request/response DTO
application/orders/     use cases, транзакционные сценарии
domain/orders/          entities, value objects, бизнес-правила
infrastructure/orders/ repositories, внешние клиенты, мапперы
```

Такой формат проще масштабировать, тестировать и передавать AI-агенту, чем
глобальные папки `controllers`, `services`, `repositories` для всего проекта.

## Runtime

- WebFlux обрабатывает HTTP-запросы реактивно.
- R2DBC используется для PostgreSQL-доступа приложения.
- Liquibase выполняет миграции через JDBC до запуска приложения.
- Actuator публикует health endpoints для оркестратора.
- OpenAPI описывает внешний HTTP-контракт.
- `CorrelationIdWebFilter` добавляет идентификатор трассировки в ответы.

## Конфигурация

Обязательные настройки имеют безопасные локальные значения для запуска с
`docker compose`. В production их следует передавать через environment/secrets:

| Переменная | Назначение | Локальное значение |
|---|---|---|
| `APP_NAME` | Имя сервиса | `template-service` |
| `SERVER_PORT` | HTTP-порт | `8080` |
| `DB_R2DBC_URL` | URL R2DBC | PostgreSQL на localhost |
| `DB_JDBC_URL` | URL Liquibase | PostgreSQL на localhost |
| `DB_DATABASE` | Имя базы по умолчанию | `template` |
| `DB_USERNAME` | Пользователь БД | `template` |
| `DB_PASSWORD` | Пароль БД | `template` |
| `LIQUIBASE_ENABLED` | Включить миграции | `true` |

## Правила БД

Master changelog — [`db.changelog-master.yaml`](../src/main/resources/db/changelog/db.changelog-master.yaml).
Каждая новая миграция подключается явно и после применения больше не изменяется.
Для rollback добавляй явный rollback-блок там, где это безопасно и возможно.
