# Foo-bar header starter

Spring Boot автоконфигурация, добавляющая заголовок `Foo: Bar` во все HTTP-ответы

## Использование

```kotlin
dependencies {
    implementation(project(":starter"))
}
```

Фильтр подключается автоматически

## Запуск

```bash
./gradlew :demo:bootRun
```

```bash
curl -i http://localhost:8080/hello
```
