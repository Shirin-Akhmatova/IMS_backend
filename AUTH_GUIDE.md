# ИНСТРУКЦИЯ: АУТЕНТИФИКАЦИЯ И АВТОРИЗАЦИЯ(JWT)

## Для удобства создан общий аккаунт в ims_db:
- username: admin
- password: mypassword123
- role: ADMIN(полный доступ)
## (Если используете локальную базу данных , нужно создать роли и юзера в ручную)

## Как получить токен?
1. Отправьте POST запрос: (http://195.38.164.168:5050/api/auth/login)

   {
   "username": "admin",
   "password": "mypassword123"
   }

2. В ответе получите токен(скопируйте без кавычек):

   {
   ...... 
   "token": "eyJhbGciOiJIUzUxMiJ9.xxxxx",
   ......
   }

## Как использовать токен?
-  Добавьте заголовок ко всем последующим запросам:
   Authorization: Bearer eyJhbGciOiJIUzUxMiJ9.xxxxx (<- ваш токен)

