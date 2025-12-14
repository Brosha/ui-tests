# UI Tests (Selenium + Appium, Java)

Учебный проект: автотесты для веб-сайта и Android-приложения Wikipedia.

## Технологии

- Java 17
- Maven
- Selenium WebDriver 4
- TestNG
- WebDriverManager
- Appium Java Client 10
- Appium Server 2.x
- Android Emulator (Android Studio)

## Структура проекта

- `src/test/java/web/pages` — Page Object'ы для сайта https://the-internet.herokuapp.com
- `src/test/java/web/tests` — веб-тесты (Selenium + TestNG)
- `src/test/java/mobile/pages` — Page Object для Wikipedia Android
- `src/test/java/mobile/tests` — мобильные тесты (Appium + TestNG)
- `src/test/java/base` — базовые классы `BaseWebTest`, `BaseMobileTest`
- `src/test/resources/testng.xml` — конфигурация TestNG
- `apps/wikipedia.apk` — APK Wikipedia (нужно скачать самостоятельно)

## Настройка окружения

1. Установить JDK 11+ (рекомендуется 17) и Maven.
2. Установить Android Studio и Android SDK.
3. Создать Android Virtual Device (эмулятор) и убедиться, что команда `adb devices` показывает устройство.
4. Установить Appium Server:
    - через Appium Desktop **или**
    - `npm install -g appium`
5. Скачать APK Wikipedia (официальное приложение) и положить в `apps/org.wikipedia.apk`
   (по желанию можно использовать уже установленное приложение и запуск по `appPackage/appActivity`).

## Запуск веб-тестов

1. Убедиться, что установлен веб‑браузер (например, Google Chrome).
2. В корне проекта выполнить:
```bash
mvn -Dtest=web.tests.WebSmokeTests test
```
## Запуск мобильных тестов

1. Убедиться, что запущен Android‑эмулятор с нужным AVD:
   - посмотреть список доступных: `emulator -list-avds`
   - запустить нужный, например: `emulator -avd Pixel_6`
2. Проверить, что устройство видно в `adb devices`.
3. Запустить Appium Server (через Appium Desktop или командой `appium`).
4. В корне проекта выполнить одну из команд:
   - только Wikipedia‑тесты:  
     `mvn -Dtest=mobile.tests.WikipediaTests test`
   - все web + mobile тесты по `testng.xml`:  
     `mvn -DsuiteXmlFile=src/test/resources/testng.xml test`

