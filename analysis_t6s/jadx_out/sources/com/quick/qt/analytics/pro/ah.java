package com.quick.qt.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.quick.qt.commonsdk.config.FieldManager;
import com.quick.qt.commonsdk.debug.UMRTLog;
import com.quick.qt.commonsdk.framework.UMWorkDispatch;
import com.quick.qt.commonsdk.service.UMGlobalContext;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ah {
    private static volatile ah c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private af f23954a = new ag();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23955b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<a> f23956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23957e;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface a {
        void a(String str, long j, long j2, long j3);

        void a(String str, String str2, long j, long j2, long j3);
    }

    private ah() {
    }

    public static ah a() {
        if (c == null) {
            synchronized (ah.class) {
                try {
                    if (c == null) {
                        c = new ah();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    private String f(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString(aa.f23917d, d(context));
            editorEdit.commit();
        } catch (Exception unused) {
        }
        long jH = h(context);
        long jI = i(context);
        String str = this.f23955b;
        long jA = aa.a(context);
        long j = jA * 5000;
        UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + jA);
        if (!FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E)) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** foreground count druation云控参数关闭。");
        } else if (UMWorkDispatch.eventHasExist()) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
            UMWorkDispatch.removeEvent();
        } else {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。");
        }
        a(jI, jH, j, str, false);
        this.f23955b = this.f23954a.a(context);
        a(jI, jH, j, str, true);
        this.f23954a.a(context, this.f23955b);
        return this.f23955b;
    }

    private boolean g(Context context) {
        return !TextUtils.isEmpty(this.f23955b) && o.a(context).a(this.f23955b) > 0;
    }

    private long h(Context context) {
        return a(context, aa.f23919f);
    }

    private long i(Context context) {
        return a(context, aa.f23915a);
    }

    private boolean j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j = sharedPreferences.getLong(aa.f23918e, 0L);
            long j2 = sharedPreferences.getLong(aa.f23919f, 0L);
            if (FieldManager.allow(com.quick.qt.commonsdk.utils.b.f25035E) && j > 0 && j2 == 0) {
                long jA = aa.a(appContext);
                if (jA > 0) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j2 = j + (jA * 5000);
                }
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j2 - j));
            return this.f23954a.a(j, j2);
        } catch (Exception unused) {
            return false;
        }
    }

    public long b() {
        return this.f23954a.a();
    }

    public String c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f23955b = f(appContext);
        } catch (Exception unused) {
        }
        return this.f23955b;
    }

    public String d(Context context) {
        if (TextUtils.isEmpty(this.f23955b)) {
            try {
                this.f23955b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f23955b;
    }

    public boolean e(Context context) {
        if (TextUtils.isEmpty(this.f23955b)) {
            this.f23955b = d(context);
        }
        return TextUtils.isEmpty(this.f23955b) || j(context) || g(context);
    }

    public synchronized String b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f23955b = d(appContext);
        if (e(appContext)) {
            try {
                this.f23955b = f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f23955b;
    }

    public void a(long j) {
        this.f23954a.a(j);
    }

    public String a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String string = "";
        try {
            synchronized (ah.class) {
                string = PreferenceWrapper.getDefault(appContext).getString(aa.f23917d, "");
            }
            return string;
        } catch (Exception unused) {
            return string;
        }
    }

    public void b(a aVar) {
        List<a> list;
        if (aVar == null || (list = this.f23956d) == null || list.size() == 0) {
            return;
        }
        this.f23956d.remove(aVar);
    }

    public String a(Context context, long j) {
        if (TextUtils.isEmpty(this.f23957e)) {
            String strI = androidx.compose.foundation.text.o.i(j, "SUB");
            StringBuilder sbW = androidx.compose.foundation.text.o.w(strI);
            sbW.append(String.format("%0" + (32 - strI.length()) + LinkFormat.DOMAIN, 0));
            this.f23957e = sbW.toString();
        }
        return this.f23957e;
    }

    private long a(Context context, String str) {
        long j;
        try {
            j = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j = 0;
        }
        return j <= 0 ? System.currentTimeMillis() : j;
    }

    private void a(long j, long j2, long j3, String str, boolean z10) {
        List<a> list = this.f23956d;
        if (list != null) {
            for (a aVar : list) {
                if (z10) {
                    try {
                        aVar.a(str, this.f23955b, j, j2, j3);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.a(this.f23955b, j, j2, j3);
                }
            }
        }
    }

    public void a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f23956d == null) {
            this.f23956d = new ArrayList();
        }
        if (this.f23956d.contains(aVar)) {
            return;
        }
        this.f23956d.add(aVar);
    }
}
