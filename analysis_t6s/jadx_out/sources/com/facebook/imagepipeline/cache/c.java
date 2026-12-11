package com.facebook.imagepipeline.cache;

import Z5.s;
import android.bluetooth.BluetoothGatt;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import java.io.IOException;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import p045d6.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20035b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f20034a = i3;
        this.f20035b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f20034a) {
            case 0:
                d dVar = (d) this.f20035b;
                dVar.f20041g.a();
                com.facebook.cache.disk.h hVar = (com.facebook.cache.disk.h) dVar.f20036a;
                synchronized (hVar.f19908l) {
                    try {
                        hVar.f19905g.d();
                        hVar.f19902d.clear();
                    } catch (IOException | NullPointerException e10) {
                        p192p2.c cVar = hVar.f19907i;
                        CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                        e10.getMessage();
                        cVar.getClass();
                    }
                    p030c4.b bVar = hVar.j;
                    synchronized (bVar) {
                        bVar.f13983a = false;
                        bVar.c = -1L;
                        bVar.f13984b = -1L;
                    }
                    break;
                }
                return null;
            case 1:
                return (x) ((Z5.h) ((U2.j) this.f20035b).f5140l).get();
            case 2:
                return new p056e1.f((JsReplyProxyBoundaryInterface) this.f20035b);
            default:
                return new s(((BluetoothGatt) this.f20035b).getServices());
        }
    }
}
