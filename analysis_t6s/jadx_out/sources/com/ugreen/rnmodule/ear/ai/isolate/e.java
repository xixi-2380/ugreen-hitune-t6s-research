package com.ugreen.rnmodule.ear.ai.isolate;

import com.ugreen.aiaudio.contract.C1442f;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1444g;
import com.ugreen.aiaudio.contract.P;
import com.ugreen.aiaudio.contract.Q;
import com.ugreen.aiaudio.contract.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Q, InterfaceC1444g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.ugreen.rnmodule.ear.ai.a f29474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f29475b;

    @Override // com.ugreen.aiaudio.contract.Q
    public final G a() {
        return kotlin.text.q.N0("") ? new E(new r("User is not initialized")) : new F(new P("", null));
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1444g
    public final G b(String str) {
        String string = kotlin.text.q.l1(str).toString();
        return kotlin.text.q.N0(string) ? new E(new r("Device is not initialized")) : new F(new C1442f(string, null, 6));
    }
}
