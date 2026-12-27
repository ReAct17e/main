SKIPUNZIP=0
ui_print "- QcRilAm bridge (app_process)"
ui_print "- Logs: /data/local/tmp/qcrilam.log"
set_perm_recursive "$MODPATH" 0 0 0755 0644
set_perm "$MODPATH/service.sh" 0 0 0755
