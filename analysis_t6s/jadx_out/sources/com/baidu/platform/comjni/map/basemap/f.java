package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f19087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NABaseMap f19088b;

    public f(NABaseMap nABaseMap, Bundle bundle) {
        this.f19088b = nABaseMap;
        this.f19087a = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f19088b.b()) {
            boolean zTryLock = false;
            try {
                zTryLock = this.f19088b.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
                if (zTryLock) {
                    NABaseMap nABaseMap = this.f19088b;
                    nABaseMap.nativeUpdateOneOverlayItem(nABaseMap.f19076b, this.f19087a);
                }
            } catch (Exception unused) {
            } finally {
                if (zTryLock) {
                    androidx.media3.common.d.v(this.f19088b);
                }
            }
        }
    }
}
