package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f15954a;

    public c(b bVar) {
        this.f15954a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f15954a.f15952e != null) {
            this.f15954a.f15952e.onGeoFenceCreateFinished(null, 10, null);
        }
    }
}
