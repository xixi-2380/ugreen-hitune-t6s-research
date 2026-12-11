package com.baidu.mshield.x6.d;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f18543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f18544b;
    public com.baidu.mshield.x6.a.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18545d;

    public c(Context context, int i3) {
        this.f18543a = context;
        this.f18545d = i3;
        this.f18544b = new h(context, i3);
        this.c = new com.baidu.mshield.x6.a.b(this.f18543a);
    }

    public void a() {
        JSONObject jSONObjectA;
        try {
            com.baidu.mshield.b.c.a.a("report static alive for start");
            JSONObject jSONObjectA2 = this.f18544b.a();
            if (jSONObjectA2 != null) {
                jSONObjectA = com.baidu.mshield.x6.e.f.a(this.f18543a, jSONObjectA2, com.baidu.mshield.x6.e.g.c, true);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("11111", "-1");
                jSONObjectA = com.baidu.mshield.x6.e.f.a(this.f18543a, jSONObject, com.baidu.mshield.x6.e.g.c, true);
            }
            com.baidu.mshield.b.c.a.a("sendJson:" + jSONObjectA);
            if (!com.baidu.mshield.b.a.d.b(this.f18543a)) {
                i.c = false;
                i.c = false;
                return;
            }
            int iA = com.baidu.mshield.x6.e.l.a(this.f18543a, jSONObjectA.toString());
            com.baidu.mshield.b.c.a.c("result: " + iA);
            if (iA == 0) {
                this.c.k(com.baidu.mshield.x6.e.f.c());
                this.c.g(true);
                this.c.a(false);
            } else {
                long jB = b();
                if (com.baidu.mshield.b.a.d.b(this.f18543a) && jB > 0) {
                    f.a(this.f18543a).a(jB);
                }
            }
        } catch (Throwable th) {
            try {
                com.baidu.mshield.x6.e.f.a(th);
            } finally {
                i.c = false;
            }
        }
    }

    public final long b() {
        long j = 300000;
        try {
            int i3 = i.f18556d;
            if (i3 == 0 || i3 == 1 || i3 == 2) {
                j = 5000;
            } else if ((i3 < 3 || i3 >= 10) && i3 >= 10) {
                j = -1;
            }
            i.f18556d = i3 + 1;
            return j;
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
            return j;
        }
    }
}
