package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f15970a;

    public g(f fVar) {
        this.f15970a = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f15970a.f15967v != null) {
            this.f15970a.f15967v.onGeoFenceCreateFinished(null, 10, this.f15970a.w);
        }
    }
}
