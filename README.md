# Inventory API · Testing

Use Java 21, local PostgreSQL and a fresh empty `inventory` database. Set `DB_USER` and `DB_PASSWORD` in your terminal. For a different local database URL set `INVENTORY_DB_URL`. Generate a fresh key per local run: `export JWT_SECRET_BASE64="$(openssl rand -base64 32)"`. Never commit it. Start with `./mvnw spring-boot:run` (`.\mvnw.cmd spring-boot:run` in PowerShell). The server binds to 127.0.0.1. Flyway creates and seeds the tables (V1 to V6). Tests need an empty `inventory_test` database; set `INVENTORY_TEST_DB_URL` if yours is on a different URL.

The demo page in `demo-ui/` is served with `cd demo-ui` then `jwebserver -p 3000` (ships with Java 21).
