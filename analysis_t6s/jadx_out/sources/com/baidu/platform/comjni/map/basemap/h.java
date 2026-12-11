package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle[] f19091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NABaseMap f19092b;

    public h(NABaseMap nABaseMap, Bundle[] bundleArr) {
        this.f19092b = nABaseMap;
        this.f19091a = bundleArr;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        boolean zTryLock;
        Throwable th;
        if (!this.f19092b.b()) {
            return;
        }
        boolean z10 = false;
        try {
            zTryLock = this.f19092b.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock) {
                try {
                    for (Bundle bundle : this.f19091a) {
                        if (this.f19092b.c) {
                            break;
                        }
                        NABaseMap nABaseMap = this.f19092b;
                        nABaseMap.nativeRemoveOneOverlayItem(nABaseMap.f19076b, bundle);
                    }
                } catch (Exception unused) {
                    z10 = zTryLock;
                    if (z10) {
                        androidx.media3.common.d.v(this.f19092b);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    if (zTryLock) {
                        androidx.media3.common.d.v(this.f19092b);
                    }
                    throw th;
                }
            }
            if (zTryLock) {
                androidx.media3.common.d.v(this.f19092b);
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            zTryLock = false;
            th = th3;
        }
    }
}
