package com.baidu.location.indoor;

/* JADX INFO: loaded from: classes.dex */
class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ float[] f17189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ n f17190b;

    public r(n nVar, float[] fArr) {
        this.f17190b = nVar;
        this.f17189a = fArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        m.a(this.f17189a[0], System.currentTimeMillis());
    }
}
