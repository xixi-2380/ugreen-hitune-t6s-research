package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle[] f19085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f19086b;
    final /* synthetic */ NABaseMap c;

    public e(NABaseMap nABaseMap, Bundle[] bundleArr, int i3) {
        this.c = nABaseMap;
        this.f19085a = bundleArr;
        this.f19086b = i3;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c.b()) {
            boolean zTryLock = false;
            try {
                zTryLock = this.c.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap nABaseMap = this.c;
                    nABaseMap.nativeAddOverlayItems(nABaseMap.f19076b, this.f19085a, this.f19086b);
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
