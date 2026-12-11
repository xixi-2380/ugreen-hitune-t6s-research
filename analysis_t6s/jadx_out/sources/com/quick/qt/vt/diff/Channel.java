package com.quick.qt.vt.diff;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.statistics.idtracking.ImprintHandler;
import com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.quick.qt.vt.diff.util.ClassLoadUtil;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class Channel {
    private static final String UM_VISUAL_IMPRINT = "utm-visual";

    private void download() {
        Method method;
        try {
            Class<?> clsFindClass = ClassLoadUtil.findClass("com.umeng.vt.vismode.config.ConfigTools");
            if (clsFindClass == null || (method = clsFindClass.getMethod("download", null)) == null) {
                return;
            }
            method.invoke(clsFindClass.getMethod("getInstance", null).invoke(null, null), null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void storeConfig(Map<String, String> map) {
        Method method;
        try {
            Class<?> clsFindClass = ClassLoadUtil.findClass("com.umeng.vt.vismode.config.ConfigTools");
            if (clsFindClass == null || (method = clsFindClass.getMethod("storeConfig", Map.class)) == null) {
                return;
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "---@@@>>> call storeConfig... ");
            method.invoke(clsFindClass.getMethod("getInstance", null).invoke(null, null), map);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void init(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        loadConfig(applicationContext);
        registerListener(applicationContext);
    }

    public void loadConfig(Context context) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, UM_VISUAL_IMPRINT, null);
        if (TextUtils.isEmpty(strImprintProperty)) {
            return;
        }
        String str = new String(Base64.decode(strImprintProperty, 0));
        HashMap map = new HashMap();
        map.put("data-track", str);
        storeConfig(map);
    }

    public void registerListener(final Context context) {
        ImprintHandler.getImprintService(context).registImprintCallback(UM_VISUAL_IMPRINT, new UMImprintChangeCallback() { // from class: com.quick.qt.vt.diff.Channel.1
            @Override // com.quick.qt.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                if (Channel.UM_VISUAL_IMPRINT.equals(str)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "---@@@>>> visual imprint key changed ... value = " + str2);
                    Channel.this.loadConfig(context);
                    ImprintHandler.getImprintService(context).unregistImprintCallback(Channel.UM_VISUAL_IMPRINT, this);
                }
            }
        });
    }
}
