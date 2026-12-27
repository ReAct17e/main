#!/system/bin/sh
MODDIR=${0%/*}
LOG=/data/local/tmp/qcrilam.log

(
until [ "$(getprop sys.boot_completed)" = "1" ]; do sleep 2; done
sleep 10

echo "=== $(date) QcRilAm starting ===" >> "$LOG"
settings put global hidden_api_policy 1 2>/dev/null

export CLASSPATH=$MODDIR/QcRilAm.jar
nohup app_process /system/bin --nice-name=qcrilam me.phh.qcrilam.Main >> "$LOG" 2>&1 &
) &
