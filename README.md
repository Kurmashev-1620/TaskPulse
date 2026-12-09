# TaskPulse
Android-задачник. Версия 0.2.0: обновления через Releases, предварительные напоминания, новый дизайн.

## Постоянная подпись
Один раз создайте локальный PKCS12: `keytool -genkeypair -storetype PKCS12 -keystore taskpulse.p12 -storepass taskpulse-release -keypass taskpulse-release -alias taskpulse -keyalg RSA -keysize 3072 -validity 10000 -dname "CN=TaskPulse"`. Добавьте Base64 содержимого в секрет GitHub Actions TASKPULSE_KEYSTORE_B64 (не в репозиторий). Сохраните резервную копию ключа. Запустите Android APK workflow вручную. Без секрета сборка только тестовая. Первый переход с debug потребует переустановки при несовместимой подписи. Для каждого релиза увеличивайте versionCode. Android подтверждает установку и проверяет подпись. Фоновая проверка обновлений приблизительно каждые 6 часов; при запуске и по кнопке. Точные интервалы напоминаний зависят от ОС.
