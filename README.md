# Task Tracker Backend

REST API для регистрации, входа и работы с задачами. Backend хранит пользователей, задачи и последний успешно сгенерированный отчёт каждого пользователя в PostgreSQL. После регистрации он ставит приветственное письмо в очередь Kafka (`EMAIL_SENDING_TASKS`).

Java 17, Spring Boot, Spring MVC, Spring Security с JWT, Spring Data JPA, PostgreSQL, Liquibase и Kafka. Миграции лежат в `src/main/resources/db/changelog` и применяются при запуске.

## API

| Маршрут | Что делает |
| --- | --- |
| `POST /user`, `POST /auth/login` | Регистрация и вход, выдача JWT |
| `GET /user` | Данные текущего пользователя |
| `GET /tasks`, `POST /tasks` | Список задач и создание задачи |
| `PUT /tasks/{id}`, `PATCH /tasks/{id}/status`, `DELETE /tasks/{id}` | Редактирование, смена статуса и удаление |
| `GET /reports/latest` | Последний отчёт текущего пользователя. Пока отчёта нет, возвращает `404` |

Внутренние маршруты требуют служебный JWT. Планировщик получает задачи по `GET /internal/users/tasks?since=…` и записывает отчёт через `PUT /internal/reports/latest`. Сохранённый отчёт обновляется, если пришёл другой `requestId` и новый `requestedAt` позже сохранённого.

## Запуск

Backend запускается в составе Task Tracker. Docker Compose и инструкция запуска всего проекта находятся в [`task-tracker-deploy`](https://github.com/XanderGI/task-tracker-deploy#полный-стек).

Для локального запуска нужны PostgreSQL (`localhost:5430`, база `postgres_db`) и Kafka (`localhost:9094`). Задайте `JWT_SECRET_PHRASE` и `INTERNAL_JWT_SECRET_PHRASE` в окружении приложения. Если меняли учётные данные PostgreSQL в Compose, передайте те же `DB_USERNAME` и `DB_PASSWORD`. [Запуск из исходников](https://github.com/XanderGI/task-tracker-deploy#локальная-инфраструктура).

Локальный API слушает порт `8080`. На пустой базе сначала выполните `Sign up JSON` в `auth-requests.http`. Затем войдите под тем же пользователем в `task-crud-operations.http` и создайте задачи. Для редактирования, смены статуса и удаления подставьте ID из ответов на создание задач. [auth-requests.http](auth-requests.http), [task-crud-operations.http](task-crud-operations.http).