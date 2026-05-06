### REST-приложение для управления товарами компьютерного магазина

#### Стек
- Java 21
- Spring Boot 4
- Spring Data JPA + Hibernate
- PostgreSQL
- Liquibase (миграции БД)
- MapStruct (маппинг DTO ↔ Entity)
- Lombok
- SpringDoc OpenAPI (Swagger UI)
- Testcontainers (интеграционные тесты)
- Docker / Docker Compose


#### Развертывание (Docker Compose)
```bash
git clone https://github.com/Vlad1slavS/PC-Store.git
cd PC-Store

docker compose up --build
```
Приложение будет доступно на `http://localhost:8080`.  
Swagger UI: `http://localhost:8080/swagger-ui.html`

#### Запуск локально (без Docker)

**Предварительно:** PostgreSQL, Java 21+.

```bash
# 1. Создать БД
psql -U postgres -c "CREATE DATABASE pc_shop;"

# 2. Настроить окружение (или отредактировать application.yml)
export DB_URL=jdbc:postgresql://localhost:5432/pc_shop
export DB_USERNAME=postgres
export DB_PASSWORD=postgres

# 3. Собрать и запустить
./gradlew bootRun
```

#### Запуск тестов
Тесты используют Testcontainers — потребуется работающий Docker.
```bash
./gradlew test
```


