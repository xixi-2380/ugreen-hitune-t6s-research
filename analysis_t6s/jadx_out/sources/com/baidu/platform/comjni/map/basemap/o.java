package com.baidu.platform.comjni.map.basemap;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f19105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NABaseMap f19106b;

    public o(NABaseMap nABaseMap, long j) {
        this.f19106b = nABaseMap;
        this.f19105a = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zTryLock = false;
        try {
            zTryLock = this.f19106b.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock && !this.f19106b.a(this.f19105a)) {
                NABaseMap nABaseMap = this.f19106b;
                nABaseMap.nativeSyncClearLayer(nABaseMap.f19076b, this.f19105a);
            }
        } catch (Exception unused) {
        } finally {
            if (zTryLock) {
                androidx.media3.common.d.v(this.f19106b);
            }
        }
    }
}
