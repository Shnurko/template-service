.PHONY: help up down logs run test check format

help:
	@echo "make up      - start local PostgreSQL"
	@echo "make down    - stop local PostgreSQL"
	@echo "make logs    - follow PostgreSQL logs"
	@echo "make run     - start the application"
	@echo "make test    - run tests"
	@echo "make check   - run tests and ktlint"
	@echo "make format  - format Kotlin sources"

up:
	docker compose up -d postgres

down:
	docker compose down

logs:
	docker compose logs -f postgres

run:
	./gradlew bootRun

test:
	./gradlew test

check:
	./gradlew check

format:
	./gradlew ktlintFormat
