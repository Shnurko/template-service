# Prompt for creating a new service

Скопируй этот prompt в AI-агент после создания репозитория из template.

```text
Ты работаешь в репозитории, созданном из Backend Service Template.
Сначала прочитай AGENTS.md, docs/architecture.md и README.md. Не меняй стек:
Kotlin, Java 21, Spring Boot, WebFlux, PostgreSQL/R2DBC, Liquibase, OpenAPI.

Задача: создать сервис <SERVICE_NAME>.

Бизнес-контекст:
<КРАТКОЕ ОПИСАНИЕ>

Основные use cases:
1. <USE_CASE_1>
2. <USE_CASE_2>

HTTP API:
<ОПИШИ ENDPOINTS, REQUESTS, RESPONSES, КОДЫ ОШИБОК>

Данные:
<ОПИШИ СУЩНОСТИ, СВЯЗИ, ИНДЕКСЫ И ОГРАНИЧЕНИЯ>

Сначала составь план с изменяемыми файлами и открытыми вопросами. Затем
реализуй задачу вертикальными feature-срезами. Для каждого endpoint добавь
WebFlux-тест, для бизнес-правил — unit-тесты, для PostgreSQL repository —
Testcontainers-тесты. Добавь Liquibase migration и OpenAPI-аннотации.

В конце запусти ./gradlew check и сообщи точный результат.
```
