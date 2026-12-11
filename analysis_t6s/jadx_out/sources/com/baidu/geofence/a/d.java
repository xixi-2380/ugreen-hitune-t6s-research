package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes.dex */
class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f15955a;

    public d(b bVar) {
        this.f15955a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f15955a.f15952e != null) {
            this.f15955a.f15952e.onGeoFenceCreateFinished(null, 9, null);
        }
    }
}
