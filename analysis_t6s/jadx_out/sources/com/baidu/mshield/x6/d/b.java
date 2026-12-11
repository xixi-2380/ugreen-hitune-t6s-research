package com.baidu.mshield.x6.d;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.x6.EngineImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f18541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.baidu.mshield.x6.a.b f18542b;

    public b(Context context) {
        this.f18541a = context;
        this.f18542b = new com.baidu.mshield.x6.a.b(context);
    }

    public void a() {
        try {
            String strN = this.f18542b.n();
            String propertyByType = EngineImpl.getInstance(this.f18541a).getPropertyByType("arid");
            TextUtils.isEmpty("");
            if (TextUtils.isEmpty(propertyByType)) {
                propertyByType = "";
            }
            if (TextUtils.isEmpty(strN)) {
                String strA = com.baidu.mshield.b.f.e.a("" + propertyByType);
                if (!TextUtils.isEmpty(strA)) {
                    this.f18542b.l(strA);
                }
            } else {
                String strA2 = com.baidu.mshield.b.f.e.a("" + propertyByType);
                if (!TextUtils.equals(strN, strA2)) {
                    this.f18542b.l(strA2);
                    i.a(this.f18541a).a(3, true);
                }
            }
            this.f18542b.f(true);
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }
}
