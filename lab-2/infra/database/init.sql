-- Docker выполняет этот файл один раз при создании новой БД.
CREATE USER lab2_app WITH PASSWORD 'lab2_app_local';
GRANT CONNECT ON DATABASE lab2 TO lab2_app;
CREATE SCHEMA music AUTHORIZATION lab2_app;
