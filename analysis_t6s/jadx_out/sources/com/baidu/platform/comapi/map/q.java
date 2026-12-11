package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bitmap f19011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o f19012b;

    public q(o oVar, Bitmap bitmap) {
        this.f19012b = oVar;
        this.f19011a = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f19012b.j.a(this.f19011a);
    }
}
