# Christmas Eve Countdown

Атмосферное Android-приложение на **Kotlin + Jetpack Compose** с обратным отсчётом до сочельника (24 декабря, 00:00 по локальному времени устройства). Когда наступает 24 декабря, таймер автоматически сменяется поздравительной карточкой **«Merry Christmas Eve!»**.
![Christmas Eve Banner](docs/screenshots/banner.png)
---
## Скриншоты


| :---: |
| <img src="/docs/screenshots/christmasEve.jpg" alt="Illustrated mode screenshot" width="240" /> |
---
## Возможности

- **Живой обратный отсчёт** в формате `DAYS / HRS / MIN / SEC` с табличными цифрами и плавной анимацией смены значений.
- **Автоматический праздничный режим**: при достижении `24 декабря, 00:00` отображается карточка «Merry Christmas Eve!».
- **Анимированное ночное небо** (`WinterSkyCanvas`): мерцающие звёзды, поднимающиеся золотистые частицы и медленный снегопад на Compose `Canvas`.
- **Вифлеемская звезда** (`ChristmasStar`): векторная композиция с мягким пульсирующим золотым ореолом, пунктирной орбитой и искрами.
- **Учёт reduced motion**: анимации отключаются, если в системе отключена длительность анимаций (`ANIMATOR_DURATION_SCALE == 0`).
- **Офлайн-типографика**: шрифты **Cormorant Infant**, **Lato** и **Spline Sans Mono** встроены в `res/font/`.
- **Кастомная адаптивная иконка**: ночное небо с градиентом и звёздами, золотая Вифлеемская звезда и монохромный слой для Material You.

---

## Стек и требования

- **Пакет:** `com.nadinee.christmaseve`
- **Язык:** Kotlin `2.2.0` (K2)
- **UI:** Jetpack Compose (BOM `2025.08.00`), Material 3, edge-to-edge
- **Сборка:** Gradle `8.13`, AGP `8.12.1`, Java `17`
- **SDK:** `minSdk = 26`, `compileSdk = 36`, `targetSdk = 36`
- **IDE:** Android Studio Narwhal 3 Feature Drop (`2025.1.3`) и новее

---

## Запуск

1. Откройте **Android Studio** и выберите **Open** → папку `android/`.
2. Дождитесь завершения Gradle Sync.
3. Запустите конфигурацию `app` на эмуляторе или устройстве с Android 8.0 (API 26) и выше.
4. Для проверки состояний без ожидания 24 декабря в `ChristmasEveScreen.kt` есть два `@Preview`:
    - **Countdown Active** — активный отсчёт.
    - **Celebration State** — праздничная карточка.

---

## Структура проекта

```text
android/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/gradle-wrapper.properties
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/nadinee/christmaseve/
        │   ├── MainActivity.kt
        │   └── ui/
        │       ├── ChristmasEveScreen.kt
        │       ├── components/
        │       │   ├── ChristmasStar.kt
        │       │   ├── CountdownDisplay.kt
        │       │   └── WinterSkyCanvas.kt
        │       └── theme/
        │           ├── Color.kt
        │           ├── Theme.kt
        │           └── Type.kt
        └── res/
            ├── drawable/
            │   ├── ic_launcher_background.xml
            │   ├── ic_launcher_foreground.xml
            │   └── ic_launcher_monochrome.xml
            ├── font/
            │   ├── cormorant_infant.ttf
            │   ├── cormorant_infant_italic.ttf
            │   ├── lato_bold.ttf
            │   ├── lato_regular.ttf
            │   └── spline_sans_mono.ttf
            ├── mipmap-anydpi-v26/
            │   ├── ic_launcher.xml
            │   └── ic_launcher_round.xml
            └── values/
                ├── strings.xml
                └── themes.xml
```

---

## Палитра

| Токен | Цвет | Назначение |
| --- | --- | --- |
| `NightSkyTop` | `#060E1F` | Верхняя граница градиента ночного неба |
| `DarkSurface` | `#0B1324` | Основной фон |
| `NightSkyBottom` | `#13294B` | Нижняя граница градиента |
| `GoldAccent` | `#EEC052` | Акцент (секунды, звезда, рамка поздравления) |
| `GoldGlow` | `#FFDF9B` | Подписи, ореол звезды, нижняя фраза |
| `MilkyIvory` | `#F7F3E9` | Заголовок, цифры, снежинки и звёзды |
