package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f15956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f15957b;

    public e(b bVar, int i3) {
        this.f15957b = bVar;
        this.f15956a = i3;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f15957b.f15953f != null) {
            this.f15957b.f15953f.a(this.f15956a);
        }
    }
}
