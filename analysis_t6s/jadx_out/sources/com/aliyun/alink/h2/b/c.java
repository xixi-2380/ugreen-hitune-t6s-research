package com.aliyun.alink.h2.b;

import android.util.Log;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.h2.api.HLog;
import com.aliyun.alink.h2.utils.ILogger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements ILogger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14993a;

    public c(String str) {
        this.f14993a = str;
    }

    private void a(int i3, String str, String str2) {
        if (b.a()) {
            b.a(i3, this.f14993a + str, str2);
            return;
        }
        if (i3 >= HLog.getLogLevel()) {
            Log.println(i3, this.f14993a + str, str2);
        }
    }

    @Override // com.aliyun.alink.h2.utils.ILogger
    public void d(String str, String str2) {
        a(3, str, str2);
    }

    @Override // com.aliyun.alink.h2.utils.ILogger
    public void e(String str, String str2) {
        a(6, str, str2);
    }

    @Override // com.aliyun.alink.h2.utils.ILogger
    public void i(String str, String str2) {
        a(4, str, str2);
    }

    @Override // com.aliyun.alink.h2.utils.ILogger
    public void w(String str, String str2) {
        a(5, str, str2);
    }

    @Override // com.aliyun.alink.h2.utils.ILogger
    public void e(String str, String str2, Exception exc) {
        if (exc == null) {
            StringBuilder sb2 = new StringBuilder();
            if (str2 == null) {
                str2 = "";
            }
            a(6, str, d1.p(str2, " EXCEPTION: unknown", sb2));
            return;
        }
        StringBuilder sb3 = new StringBuilder();
        if (str2 == null) {
            str2 = "";
        }
        sb3.append(str2);
        sb3.append(" EXCEPTION: ");
        sb3.append(exc.getMessage());
        a(6, str, sb3.toString());
        exc.printStackTrace();
    }
}
