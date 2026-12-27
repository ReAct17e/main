Положите сюда два HIDL-стаба из system/framework GSI-образа:

  vendor.qti.hardware.radio.am-V1.0-java.jar   (обязательно)
  vendor.qti.qcril.am-V1.0-java.jar            (опционально)

Если второго нет — удалите src/me/phh/qcrilam/QcRilAmLegacy.java
и продолжайте со первым стабом.

Оба файла берутся из любого TrebleDroid/eOS GSI (см. README в корне репо).
