# Pace

Консольный калькулятор темпа бега на Java 21. Первый аргумент задаёт дистанцию
в метрах, второй — время в секундах. Оба значения должны быть целыми и положительными.

## Запуск из GitHub Container Registry

Понадобится Docker с поддержкой Linux-контейнеров. Образ доступен для AMD64 и ARM64.

```sh
docker pull ghcr.io/mariyabelka/pace:v1.0.1
docker run --rm ghcr.io/mariyabelka/pace:v1.0.1 5000 1525
```

Для дистанции 5 км и времени 25 минут 25 секунд программа выведет
`5:05 min/km` и завершится с кодом 0. При ошибке ввода код возврата равен 1.

## Локальная сборка

```sh
docker build -t pace:local .
docker run --rm pace:local 5000 1525
```

В [Dockerfile](Dockerfile) этап `build` запускает тесты и собирает JAR с помощью
Maven и JDK 21. Этап `runtime` копирует только JAR в образ с JRE 21.
Приложение работает от непривилегированного пользователя.

## Выпуск версии

[GitHub Actions](.github/workflows/ci-cd.yml) проверяет каждый push и pull request.
При отправке тега вида `v1.0.1` после успешной сборки задание `deploy` публикует JAR,
а задание `docker` собирает образ для двух архитектур. Docker Buildx за один шаг
присваивает образу тег Git и отправляет его в GHCR. Затем задание скачивает
опубликованный образ, запускает контейнер и проверяет результат.

[Запуски пайплайна для v1.0.1](https://github.com/mariyabelka/java_app_github_actions/actions/workflows/ci-cd.yml?query=branch%3Av1.0.1)
