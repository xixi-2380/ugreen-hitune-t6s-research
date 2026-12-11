package com.baidu.location.b;

import android.location.Location;

/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Location f16263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f16264b;

    public i(h hVar, Location location) {
        this.f16264b = hVar;
        this.f16263a = location;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f16264b.b(this.f16263a);
    }
}
