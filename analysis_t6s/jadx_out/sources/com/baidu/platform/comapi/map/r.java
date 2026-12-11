package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bitmap f19013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o f19014b;

    public r(o oVar, Bitmap bitmap) {
        this.f19014b = oVar;
        this.f19013a = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f19014b.j.a(this.f19013a);
    }
}
