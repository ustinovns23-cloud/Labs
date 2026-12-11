-- Docker выполняет этот файл один раз при создании новой БД.
CREATE USER lab3_app WITH PASSWORD 'lab3_app_local';
GRANT CONNECT ON DATABASE lab3 TO lab3_app;
CREATE SCHEMA music AUTHORIZATION lab3_app;
