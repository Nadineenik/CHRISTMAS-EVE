# Christmas Eve Countdown

Атмосферный обратный отсчёт до сочельника (24 декабря, 00:00 по локальному времени устройства) с ночным зимним небом, мерцающими звёздами, золотистыми частицами, медленно падающим снегом и сияющей Вифлеемской звездой. Когда наступает 24 декабря, таймер автоматически сменяется поздравительной карточкой **«Merry Christmas Eve!»**.

В репозитории находятся две версии приложения, точно повторяющие исходный дизайн из `design/`:

1. **Android (Kotlin + Jetpack Compose)** — в папке `android/` (пакет `com.nadinee.christmaseve`).
2. **Web (React + TypeScript + Vite + Tailwind CSS)** — в корне репозитория.

---

## Возможности

- **Живой обратный отсчёт** в формате `DAYS / HRS / MIN / SEC` с табличными цифрами и плавной анимацией смены значений.
- **Автоматический праздничный режим**: при достижении `24 декабря, 00:00` отображается карточка «Merry Christmas Eve!».
- **Анимированное ночное небо**: Canvas-сцена с мерцающими звёздами, поднимающимися золотистыми искрами и мягким снегопадом.
- **Вифлеемская звезда**: векторная иллюстрация с дышащим золотым ореолом и орбитальным кольцом.
- **Учёт reduced motion**: анимации отключаются, если в системе включено уменьшение движения.
- **Единая типографика**: `Cormorant Infant`, `Lato` и `Spline Sans Mono`.

---

## Android-приложение (`android/`)

- **Пакет:** `com.nadinee.christmaseve`
- **Стек:** Kotlin `2.2.0` (K2), Jetpack Compose (BOM `2025.08.00`), Material 3, Gradle `8.13`, AGP `8.12.1`
- **SDK:** `minSdk = 26`, `compileSdk = 36`, `targetSdk = 36`, Java `17`
- **IDE:** Android Studio Narwhal 3 Feature Drop (`2025.1.3`) и новее
- **Офлайн-шрифты:** TTF-файлы `Cormorant Infant`, `Lato` и `Spline Sans Mono` встроены в `res/font/`
- **Кастомная адаптивная иконка:** ночное небо с градиентом и звёздами (`ic_launcher_background.xml`), золотая Вифлеемская звезда (`ic_launcher_foreground.xml`) и монохромный вариант для Material You (`ic_launcher_monochrome.xml`)

### Запуск в Android Studio

1. Откройте Android Studio и выберите **Open** → папку `android/`.
2. Дождитесь завершения Gradle Sync.
3. Запустите конфигурацию `app` на эмуляторе или физическом устройстве с Android 8.0 (API 26) и выше.
4. Для быстрого просмотра состояний без ожидания даты доступны `@Preview` функции в `ChristmasEveScreen.kt` (*Countdown Active* и *Celebration State*).

### Структура Android-проекта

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

## Веб-приложение (корень репозитория)

- **Стек:** React `19`, TypeScript, Vite `8`, Tailwind CSS `4`

### Команды

```bash
npm install      # установка зависимостей
npm run dev      # запуск dev-сервера на порту 3000
npm run lint     # проверка типов (tsc --noEmit)
npm run build    # продакшн-сборка в dist/
npm run preview  # локальный просмотр собранного билда
```

### Структура веб-проекта

```text
.
├── index.html
├── package.json
├── vite.config.ts
├── tsconfig.json
├── design/
│   ├── Christmas_Eve_Countdown.html
│   └── prompt.txt
└── src/
    ├── main.tsx
    ├── index.css
    ├── App.tsx
    └── components/
        ├── ChristmasStar.tsx
        ├── CountdownDisplay.tsx
        └── WinterSkyCanvas.tsx
```

---

## Палитра

| Токен | Цвет | Назначение |
| --- | --- | --- |
| `night-sky-top` | `#060E1F` | Верхняя граница градиента ночного неба |
| `dark-surface` | `#0B1324` | Основной фон |
| `night-sky-bottom` | `#13294B` | Нижняя граница градиента |
| `gold-accent` | `#EEC052` | Акцент (секунды, звезда, рамка поздравления) |
| `gold-glow` | `#FFDF9B` | Подписи, ореол звезды, нижняя фраза |
| `milky-ivory` | `#F7F3E9` | Заголовок, цифры, снежинки и звёзды |
