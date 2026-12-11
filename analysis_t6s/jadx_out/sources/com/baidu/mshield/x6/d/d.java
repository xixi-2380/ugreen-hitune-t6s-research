package com.baidu.mshield.x6.d;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f18546a;

    public d(Context context) {
        this.f18546a = context;
    }

    public void a() {
        try {
            com.baidu.mshield.x6.a.b bVar = new com.baidu.mshield.x6.a.b(this.f18546a);
            String strA = com.baidu.mshield.x6.b.a.a(this.f18546a);
            String strB = com.baidu.mshield.x6.b.a.b(this.f18546a);
            String strD = bVar.d();
            String strE = bVar.e();
            if (!TextUtils.isEmpty(strD)) {
                strD = com.baidu.mshield.b.f.e.a(strD);
                bVar.d(strD);
            }
            if (!TextUtils.isEmpty(strE)) {
                strE = com.baidu.mshield.b.f.e.a(strE);
                bVar.e(strE);
            }
            if (TextUtils.isEmpty(strA)) {
                if (TextUtils.isEmpty(strB)) {
                    if (TextUtils.isEmpty(strD)) {
                        return;
                    }
                    bVar.a(true);
                    bVar.d("");
                    bVar.e("");
                    return;
                }
                if (strE.equals(com.baidu.mshield.b.f.e.a(strB))) {
                    return;
                }
                bVar.a(true);
                bVar.d("");
                bVar.e(com.baidu.mshield.b.f.e.a(strB));
                return;
            }
            if (TextUtils.isEmpty(strB)) {
                if (strD.equals(com.baidu.mshield.b.f.e.a(strA))) {
                    return;
                }
                bVar.a(true);
                bVar.d(com.baidu.mshield.b.f.e.a(strA));
                bVar.e("");
                return;
            }
            if (strD.equals(com.baidu.mshield.b.f.e.a(strA)) && strE.equals(com.baidu.mshield.b.f.e.a(strB))) {
                return;
            }
            bVar.a(true);
            bVar.d(com.baidu.mshield.b.f.e.a(strA));
            bVar.e(com.baidu.mshield.b.f.e.a(strB));
        } catch (Throwable th) {
            com.baidu.mshield.x6.e.f.a(th);
        }
    }
}
