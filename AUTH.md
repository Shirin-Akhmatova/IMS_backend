# ИНСТРУКЦИЯ: АУТЕНТИФИКАЦИЯ И АВТОРИЗАЦИЯ(JWT)
Начиная с этого релиза, все API-эндпоинты (кроме /api/auth/**) требуют JWT-токен.

# Для удобства создан общий аккаунт в ims_db:
- username: admin
- password: admin123
- role: ADMIN(полный доступ)
# (Если используете локальную базу данных , нужно создать роли и юзера в ручную)

## Как получить токен?
1. Отправьте POST запрос:
   {
   "username": "admin",
   "password": "admin123"
   }

2. В ответе получите токен:
   {
   "data": {
   "token": "eyJhbGciOiJIUzUxMiJ9.xxxxx",  <---
   "type": "Bearer",
   "username": "admin",
   "role": "ADMIN"
   }
   }

## Как использовать токен?
-  Добавьте заголовок ко всем последующим запросам:
   Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.xxxxx
-                       (тут должен быть ваш токен)

