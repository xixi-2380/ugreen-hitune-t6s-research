package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f19113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f19114b;
    final /* synthetic */ NABaseMap c;

    public r(NABaseMap nABaseMap, Bundle bundle, boolean z10) {
        this.c = nABaseMap;
        this.f19113a = bundle;
        this.f19114b = z10;
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public void run() {
        boolean zTryLock = false;
        try {
            zTryLock = this.c.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock) {
                Bundle bundle = this.f19113a;
                if (bundle != null) {
                    if (this.c.a(bundle.getLong("itemaddr", 0L))) {
                        if (!zTryLock) {
                            return;
                        }
                    }
                }
                NABaseMap nABaseMap = this.c;
                nABaseMap.nativeAddItemData(nABaseMap.f19076b, this.f19113a, this.f19114b);
            }
        } catch (Exception unused) {
        } finally {
            if (zTryLock) {
                androidx.media3.common.d.v(this.c);
            }
        }
    }
}
