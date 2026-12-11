package com.baidu.mshield.x6.e;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends com.baidu.mshield.x6.e.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f18584b;

    public m(int i3, Context context) {
        this.f18583a = i3;
        this.f18584b = context;
    }

    @Override // com.baidu.mshield.x6.e.a.a
    public void a() {
        try {
            com.baidu.mshield.b.c.a.a("token respone order trigger token delay : " + this.f18583a);
            Thread.sleep((long) (this.f18583a * 1000));
            com.baidu.mshield.x6.d.i.a(this.f18584b).a(7);
        } catch (Throwable th) {
            f.a(th);
        }
    }
}
