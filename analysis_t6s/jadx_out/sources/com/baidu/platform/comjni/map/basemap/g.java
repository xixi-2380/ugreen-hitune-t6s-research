package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f19089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NABaseMap f19090b;

    public g(NABaseMap nABaseMap, Bundle bundle) {
        this.f19090b = nABaseMap;
        this.f19089a = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f19090b.b()) {
            boolean zTryLock = false;
            try {
                zTryLock = this.f19090b.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap nABaseMap = this.f19090b;
                    nABaseMap.nativeRemoveOneOverlayItem(nABaseMap.f19076b, this.f19089a);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    androidx.media3.common.d.v(this.f19090b);
                }
            }
        }
    }
}
