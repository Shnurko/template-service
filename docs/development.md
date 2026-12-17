# Development guide

## Локальный запуск

```bash
cp .env.example .env
docker compose up -d postgres
./gradlew bootRun
```

Профиль `local` используется по умолчанию. Профиль `test` отключает Liquibase,
чтобы быстрые тесты не требовали работающей базы.

## Новая feature

1. Опиши use case и HTTP-контракт.
2. Создай feature-срез в `api`, `application`, `domain`, `infrastructure` только
   там, где слой реально нужен.
3. Добавь request/response DTO и OpenAPI-аннотации.
4. Добавь миграцию Liquibase при необходимости.
5. Покрой контроллер WebFlux-тестом и бизнес-правила unit-тестами.
6. Запусти `./gradlew check`.

## Интеграционные тесты

Для repository и SQL используй Testcontainers с PostgreSQL. Не подменяй
PostgreSQL на H2: различия SQL и типов приводят к ложноположительным тестам.

## Definition of done

- код и тесты сгруппированы по feature;
- контракт API и миграции обновлены;
- нет секретов в исходниках;
- `./gradlew check` проходит;
- README/docs отражают новые локальные команды или переменные окружения.
