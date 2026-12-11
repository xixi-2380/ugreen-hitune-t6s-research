package com.baidu.platform.comapi.util;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a.C0111a f19056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f19057b;
    final /* synthetic */ a c;

    public b(a aVar, a.C0111a c0111a, Object obj) {
        this.c = aVar;
        this.f19056a = c0111a;
        this.f19057b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.a(this.f19056a, this.f19057b);
    }
}
