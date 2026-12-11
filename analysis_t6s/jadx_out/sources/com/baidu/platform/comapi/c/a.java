package com.baidu.platform.comapi.c;

import com.baidu.platform.comapi.a.d;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f18619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static JSONObject f18620b;
    private d c = null;

    public static a a() {
        if (f18619a == null) {
            f18619a = new a();
        }
        if (f18620b == null) {
            f18620b = new JSONObject();
        }
        return f18619a;
    }

    private void b() {
        f18620b = null;
        f18620b = new JSONObject();
    }

    public synchronized boolean a(String str) {
        boolean zA;
        try {
            if (this.c == null) {
                this.c = d.a();
            }
            if (this.c != null) {
                JSONObject jSONObject = f18620b;
                if (jSONObject != null && jSONObject.length() > 0) {
                    zA = this.c.a(1100, 1, str, f18620b.toString());
                } else {
                    zA = this.c.a(1100, 1, str, (String) null);
                }
                b();
            } else {
                zA = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zA;
    }
}
