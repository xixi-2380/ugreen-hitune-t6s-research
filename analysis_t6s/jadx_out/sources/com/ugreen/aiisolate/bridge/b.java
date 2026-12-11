package com.ugreen.aiisolate.bridge;

import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.C1446h;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.InterfaceC1450j;
import com.ugreen.common.l;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.flow.C2072d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements InterfaceC1450j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f27475b;
    public final g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2072d f27476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f27477e;

    public b(String deviceId, List endpoints, g packetQueue) {
        h.g(deviceId, "deviceId");
        h.g(endpoints, "endpoints");
        h.g(packetQueue, "packetQueue");
        this.f27474a = deviceId;
        this.f27475b = endpoints;
        this.c = packetQueue;
        this.f27476d = packetQueue.f27485b;
        this.f27477e = new AtomicBoolean(false);
    }

    public final F a() {
        boolean zCompareAndSet = this.f27477e.compareAndSet(false, true);
        m mVar = m.f33901a;
        if (!zCompareAndSet) {
            return new F(mVar);
        }
        List<C1446h> list = this.f27475b;
        for (C1446h c1446h : list) {
            try {
                HashMap map = I5.f.f2672a;
                Result.m708constructorimpl(Boolean.valueOf(I5.f.h(this.f27474a, c1446h.f27060a, c1446h.f27061b)));
            } catch (Throwable th) {
                Result.m708constructorimpl(kotlin.f.a(th));
            }
        }
        this.c.f27484a.q(null);
        boolean z10 = l.f27667a;
        Log.i("DomesticJoyGemPorts", "subscription released: endpointCount=" + list.size());
        return new F(mVar);
    }
}
