package com.baidu.platform.comjni.map.basemap;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f19093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19094b;
    final /* synthetic */ NABaseMap c;

    public i(NABaseMap nABaseMap, String str, String str2) {
        this.c = nABaseMap;
        this.f19093a = str;
        this.f19094b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c.b()) {
            boolean zTryLock = false;
            try {
                zTryLock = this.c.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock && this.c.f19076b != 0) {
                    NABaseMap nABaseMap = this.c;
                    nABaseMap.nativeInitCustomStyle(nABaseMap.f19076b, this.f19093a, this.f19094b);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    androidx.media3.common.d.v(this.c);
                }
            }
        }
    }
}
