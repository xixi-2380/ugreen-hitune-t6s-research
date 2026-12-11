package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f19081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NABaseMap f19082b;

    public c(NABaseMap nABaseMap, Bundle bundle) {
        this.f19082b = nABaseMap;
        this.f19081a = bundle;
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public void run() {
        boolean zTryLock = false;
        try {
            zTryLock = this.f19082b.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock) {
                Bundle bundle = this.f19081a;
                if (bundle != null) {
                    if (this.f19082b.a(bundle.getLong("itemaddr", 0L))) {
                        if (!zTryLock) {
                            return;
                        }
                    }
                }
                NABaseMap nABaseMap = this.f19082b;
                nABaseMap.nativeRemoveItemData(nABaseMap.f19076b, this.f19081a);
            }
        } catch (Exception unused) {
        } finally {
            if (zTryLock) {
                androidx.media3.common.d.v(this.f19082b);
            }
        }
    }
}
