package com.baidu.mapapi.utils;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f17980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f17981b;

    public f(Context context, int i3) {
        this.f17980a = context;
        this.f17981b = i3;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        do {
            if (System.currentTimeMillis() - jCurrentTimeMillis > 3000) {
                b.a(this.f17980a);
                b.a(this.f17981b, this.f17980a);
            }
        } while (!b.x.isInterrupted());
    }
}
