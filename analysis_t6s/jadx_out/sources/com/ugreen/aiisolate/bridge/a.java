package com.ugreen.aiisolate.bridge;

import com.tencent.mars.xlog.Log;
import com.ugreen.aiaudio.contract.C1440e;
import com.ugreen.aiaudio.contract.C1442f;
import com.ugreen.aiaudio.contract.C1458n;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.InterfaceC1438d;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.common.l;
import java.util.UUID;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC1438d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27473a = new a();

    @Override // com.ugreen.aiaudio.contract.InterfaceC1438d
    public final Object f(C1440e c1440e, ContinuationImpl continuationImpl) {
        String str = c1440e.f27051a;
        C1442f c1442f = c1440e.c;
        if (!h.b(str, O.f27014a)) {
            boolean z10 = l.f27667a;
            Log.w("DomesticJoyGemPorts", "auth rejected: aiType=" + str);
            return new E(new C1464q("JoyGem auth gateway received another vendor"));
        }
        UUID uuid = p102ha.a.f30822a;
        boolean zD = p102ha.a.d(c1442f.f27056a);
        boolean zE = p102ha.a.e(c1442f.f27056a);
        boolean z11 = l.f27667a;
        Log.i("DomesticJoyGemPorts", "auth precondition: connected=" + zD + ", baseNotificationReady=" + zE);
        return (zD && zE) ? new F(m.f33901a) : new E(new C1458n("JoyGem BLE device is not ready"));
    }
}
