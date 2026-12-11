package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f15971a;

    public h(f fVar) {
        this.f15971a = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f15971a.f15967v != null) {
            this.f15971a.f15967v.onGeoFenceCreateFinished(null, 9, this.f15971a.w);
        }
    }
}
