package com.ugreen.aiisolate.bridge;

import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.C1446h;
import com.ugreen.aiaudio.contract.C1448i;
import com.ugreen.common.l;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.channels.i;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1446h f27480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f27481b;
    public final /* synthetic */ String c;

    public d(C1446h c1446h, g gVar, String str) {
        this.f27480a = c1446h;
        this.f27481b = gVar;
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String receivedServiceId = (String) obj2;
        byte[] payload = (byte[]) obj3;
        String str = (String) obj4;
        h.g((String) obj, "<unused var>");
        h.g(receivedServiceId, "receivedServiceId");
        h.g(payload, "payload");
        boolean zN0 = q.N0(receivedServiceId);
        C1446h c1446h = this.f27480a;
        if (zN0) {
            receivedServiceId = c1446h.f27060a;
        }
        if (str == null) {
            str = c1446h.f27061b;
        } else {
            if (q.N0(str)) {
                str = null;
            }
            if (str == null) {
                str = c1446h.f27061b;
            }
        }
        C1448i c1448i = new C1448i(this.c, new C1446h(receivedServiceId, str), payload);
        g gVar = this.f27481b;
        gVar.getClass();
        if (gVar.f27484a.g(c1448i) instanceof i) {
            boolean z10 = l.f27667a;
            Log.w("DomesticJoyGemPorts", "packet rejected: queueClosed=true");
        }
        return m.f33901a;
    }
}
