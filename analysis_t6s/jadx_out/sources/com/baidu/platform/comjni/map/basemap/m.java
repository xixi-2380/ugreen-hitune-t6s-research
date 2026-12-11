package com.baidu.platform.comjni.map.basemap;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f19101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NABaseMap f19102b;

    public m(NABaseMap nABaseMap, long j) {
        this.f19102b = nABaseMap;
        this.f19101a = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zTryLock = false;
        try {
            zTryLock = this.f19102b.f19077d.writeLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock) {
                this.f19102b.f19078e.add(Long.valueOf(this.f19101a));
                NABaseMap nABaseMap = this.f19102b;
                nABaseMap.nativeRemoveLayer(nABaseMap.f19076b, this.f19101a);
            }
        } catch (Exception unused) {
        } finally {
            if (zTryLock) {
                this.f19102b.f19077d.writeLock().unlock();
            }
        }
    }
}
