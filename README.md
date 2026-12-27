# QcRilAm bridge — сборка через GitHub Actions

Мост регистрирует колбэк `IQcRilAudioCallback` на rild и пересылает параметры
звонка в аудио-HAL через `AudioSystem.setParameters`.

## Что положить в репозиторий перед push

1. Два стаба из `system/framework` любого TrebleDroid/eOS GSI:
   `vendor.qti.hardware.radio.am-V1.0-java.jar` — обязательно,
   `vendor.qti.qcril.am-V1.0-java.jar` — если найдётся, иначе удалите
   `src/me/phh/qcrilam/QcRilAmLegacy.java`.
2. Положите их в папку `stubs/`.

## Как запустить сборку (без git, через веб)

1. Создайте на GitHub новый **приватный** репозиторий.
2. «Add file → Upload files» — закиньте туда все файлы этого архива
   (включая `.github/`, `src/`, `stubs/`, `magisk/`) и папку с джарами.
3. Откройте вкладку **Actions**, дождитесь зелёного workflow `build`
   (~3–5 минут).
4. В завершившемся прогоне — **Artifacts → qcrilam-build** → скачайте.
   Внутри: `QcRilAm.jar` и `QcRilAm-magisk.zip` (готовый к прошивке модуль).

## Если делаете через git

    git init && git add . && git commit -m qcrilam
    git remote add origin https://github.com/<ваш-логин>/qcrilam.git
    git push -u origin master

## Установка модуля

    adb push QcRilAm-magisk.zip /sdcard/
    (Magisk → Модули → Установить из хранилища) → перезагрузка

## Проверка

    adb shell logcat -d | findstr /I "QcRilAm"
    adb shell lshal | findstr /I "QcRilAudioCallback"

Ожидание: `Callback registered on slot1/slot2` в логе и
`IQcRilAudioCallback/...` в lshal. Затем контрольный звонок
(сеть 3G/2G, VoLTE выкл):

    adb logcat -c
    adb logcat -b main -b radio | findstr /I "call_state vsid start_call"

Целевая цепочка: `adev_set_parameters: enter: call_state=...` →
`voice_extn: update_calls` со сменой состояния → `start_call` →
PCM `voicemmode1-call` в RUNNING.

## Отладка

Логи моста: `adb shell cat /data/local/tmp/qcrilam.log`

Если процесс не стартует — смотрите тот же файл: там будет stacktrace
с конкретной причиной (обычно отсутствующая зависимость или неверный
путь к jar).
