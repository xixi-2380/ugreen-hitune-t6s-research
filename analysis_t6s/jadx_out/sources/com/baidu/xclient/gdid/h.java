package com.baidu.xclient.gdid;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile h f19239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AtomicBoolean f19240b = new AtomicBoolean(false);

    public static h a() {
        if (f19239a == null) {
            synchronized (h.class) {
                try {
                    if (f19239a == null) {
                        f19239a = new h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f19239a;
    }

    public final JSONObject a(Context context, StringBuilder sb2) {
        try {
            JSONObject jSONObject = new JSONObject();
            String str = c.a().d()[0];
            String str2 = "";
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("15028", str);
            String strA = com.baidu.xclient.gdid.e.c.a("02018", c.a().c("arid"), sb2);
            if (!TextUtils.isEmpty(strA)) {
                str2 = strA;
            }
            jSONObject.put("02018", str2);
            jSONObject.put("15003", com.baidu.mshield.b.b.a.a(context));
            jSONObject.put("02003", c.a().c("mod"));
            jSONObject.put("02002", com.baidu.xclient.gdid.jni.c.a(context).f());
            String strC = com.baidu.mshield.b.a.g.c();
            String strD = com.baidu.mshield.b.a.g.d();
            jSONObject.put("15029", strC);
            jSONObject.put("15030", strD);
            jSONObject.put("p", com.baidu.mshield.b.a.e.a() ? "1" : "0");
            jSONObject.put("02020", com.baidu.xclient.gdid.e.d.b());
            jSONObject.put("02015", c.a().c("arv"));
            jSONObject.put("s", com.baidu.xclient.gdid.jni.c.a(context).a());
            return jSONObject;
        } catch (Throwable th) {
            com.baidu.xclient.gdid.e.d.a(th);
            return null;
        }
    }

    public void a(Context context) {
        if (this.f19240b.get()) {
            return;
        }
        try {
            this.f19240b.set(true);
            if (!f.a().t() && com.baidu.xclient.gdid.e.d.a(context) && com.baidu.mshield.b.e.a.c(context)) {
                long j = f.a().j();
                long jK = f.a().k();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - j >= jK) {
                    StringBuilder sb2 = new StringBuilder();
                    JSONObject jSONObjectA = a(context, sb2);
                    jSONObjectA.put("15057", sb2);
                    JSONObject jSONObjectA2 = com.baidu.xclient.gdid.e.d.a(context, jSONObjectA, "1072102");
                    if (jSONObjectA2 != null && new com.baidu.xclient.gdid.b.a(context, null).a(jSONObjectA2) != null) {
                        f.a().A();
                        f.a().g(jCurrentTimeMillis);
                    }
                }
            }
        } catch (Throwable th) {
            try {
                com.baidu.xclient.gdid.e.d.a(th);
            } finally {
                this.f19240b.set(false);
            }
        }
    }
}
