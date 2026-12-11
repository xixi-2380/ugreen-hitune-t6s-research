package com.baidu.platform.comjni.map.basemap;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f19103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f19104b;
    final /* synthetic */ NABaseMap c;

    public n(NABaseMap nABaseMap, long j, long j2) {
        this.c = nABaseMap;
        this.f19103a = j;
        this.f19104b = j2;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zTryLock = false;
        try {
            zTryLock = this.c.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock && !this.c.a(this.f19103a) && !this.c.a(this.f19104b)) {
                NABaseMap nABaseMap = this.c;
                nABaseMap.nativeSwitchLayer(nABaseMap.f19076b, this.f19103a, this.f19104b);
            }
        } catch (Exception unused) {
        } finally {
            if (zTryLock) {
                androidx.media3.common.d.v(this.c);
            }
        }
    }
}
