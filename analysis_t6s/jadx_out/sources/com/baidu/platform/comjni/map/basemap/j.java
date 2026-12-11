package com.baidu.platform.comjni.map.basemap;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f19095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NABaseMap f19096b;

    public j(NABaseMap nABaseMap, boolean z10) {
        this.f19096b = nABaseMap;
        this.f19095a = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f19096b.b()) {
            boolean zTryLock = false;
            try {
                zTryLock = this.f19096b.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && this.f19096b.f19076b != 0) {
                    NABaseMap nABaseMap = this.f19096b;
                    nABaseMap.nativeSetCustomStyleEnable(nABaseMap.f19076b, this.f19095a);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    androidx.media3.common.d.v(this.f19096b);
                }
            }
        }
    }
}
