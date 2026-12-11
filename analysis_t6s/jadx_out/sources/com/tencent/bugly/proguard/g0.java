package com.tencent.bugly.proguard;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26720b;
    public final /* synthetic */ C1426u c;

    public /* synthetic */ g0(C1426u c1426u, int i3, int i10) {
        this.f26719a = i10;
        this.c = c1426u;
        this.f26720b = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1425t c1425t;
        switch (this.f26719a) {
            case 0:
                C1426u c1426u = this.c;
                try {
                    if (!TextUtils.isEmpty(c1426u.f26762d)) {
                        List<C1425t> listD = c1426u.d(1004);
                        if (listD == null) {
                            listD = new ArrayList();
                        }
                        if (c1426u.f26763e.get(1004) == null) {
                            c1426u.f26763e.put(1004, new HashMap());
                        }
                        Object obj = ((Map) c1426u.f26763e.get(1004)).get(c1426u.f26762d);
                        int i3 = this.f26720b;
                        if (obj == null) {
                            c1425t = new C1425t();
                            c1425t.f26754a = 1004;
                            c1425t.f26759g = C1426u.f26760a;
                            c1425t.f26755b = c1426u.f26762d;
                            c1425t.f26758f = aa.b().f26404o;
                            c1425t.f26757e = aa.b().f26399h;
                            c1425t.c = System.currentTimeMillis();
                            c1425t.f26756d = i3;
                            ((Map) c1426u.f26763e.get(1004)).put(c1426u.f26762d, c1425t);
                        } else {
                            c1425t = (C1425t) ((Map) c1426u.f26763e.get(1004)).get(c1426u.f26762d);
                            c1425t.f26756d = i3;
                        }
                        ArrayList arrayList = new ArrayList();
                        boolean z10 = false;
                        for (C1425t c1425t2 : listD) {
                            if (C1426u.a(c1425t2, c1425t)) {
                                c1425t2.f26756d = c1425t.f26756d;
                                z10 = true;
                            }
                            if (C1426u.b(c1425t2, c1425t)) {
                                arrayList.add(c1425t2);
                            }
                        }
                        listD.removeAll(arrayList);
                        if (!z10) {
                            listD.add(c1425t);
                        }
                        c1426u.a(1004, listD);
                    }
                } catch (Exception unused) {
                    al.e("saveCrashRecord failed", new Object[0]);
                    return;
                }
                break;
            default:
                C1426u c1426u2 = this.c;
                int i10 = this.f26720b;
                boolean zC = c1426u2.c(i10);
                c1426u2.f26764f.edit().putBoolean(i10 + "_" + c1426u2.f26762d, !zC).commit();
                break;
        }
    }
}
