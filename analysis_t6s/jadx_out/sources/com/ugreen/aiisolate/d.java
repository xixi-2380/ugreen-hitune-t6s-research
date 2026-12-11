package com.ugreen.aiisolate;

import com.google.android.exoplayer2.AbstractC1141j;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.rnmodule.ear.ai.isolate.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Function1 f27488b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f27487a = new d();
    public static final d c = new d();

    public void a(String mac) {
        l lVar;
        h.g(mac, "mac");
        Function1 function1 = f27488b;
        G g3 = function1 != null ? (G) function1.invoke(mac) : null;
        if (g3 instanceof E) {
            boolean z10 = com.ugreen.common.l.f27667a;
            AbstractC1141j.z("invalidate authentication failed: ", ((E) g3).f26980a.getMessage(), "DomesticJoyGemDisconnect");
        }
        boolean z11 = false;
        if (g.c == null) {
            g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, z11);
        }
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = g.c;
        if (cVar == null || (lVar = (l) cVar.f29910b) == null) {
            return;
        }
        lVar.invoke(Boolean.FALSE, 0, "");
    }
}
