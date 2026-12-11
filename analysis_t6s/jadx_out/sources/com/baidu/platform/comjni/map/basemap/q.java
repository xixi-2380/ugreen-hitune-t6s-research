package com.baidu.platform.comjni.map.basemap;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f19109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f19110b;
    final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f19111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ NABaseMap f19112e;

    public q(NABaseMap nABaseMap, long j, long j2, boolean z10, Bundle bundle) {
        this.f19112e = nABaseMap;
        this.f19109a = j;
        this.f19110b = j2;
        this.c = z10;
        this.f19111d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zTryLock = false;
        try {
            zTryLock = this.f19112e.f19077d.readLock().tryLock(2000L, TimeUnit.MILLISECONDS);
            if (zTryLock && !this.f19112e.a(this.f19109a)) {
                NABaseMap nABaseMap = this.f19112e;
                nABaseMap.nativeSetFocus(nABaseMap.f19076b, this.f19109a, this.f19110b, this.c, this.f19111d);
            }
        } catch (Exception unused) {
        } finally {
            if (zTryLock) {
                androidx.media3.common.d.v(this.f19112e);
            }
        }
    }
}
