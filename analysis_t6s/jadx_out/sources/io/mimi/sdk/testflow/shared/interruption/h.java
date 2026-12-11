package io.mimi.sdk.testflow.shared.interruption;

import java.util.LinkedHashMap;
import kotlin.collections.s;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.n;
import kotlin.reflect.y;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;
import kotlinx.coroutines.i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final /* synthetic */ y[] j = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(h.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hb.a f32175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.testflow.shared.interruption.monitor.b f32176b;
    public final io.mimi.sdk.testflow.shared.interruption.monitor.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f32177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i0 f32180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U0 f32181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U0 f32182i;

    public h(Hb.a aVar, io.mimi.sdk.testflow.shared.interruption.monitor.b bVar, io.mimi.sdk.testflow.shared.interruption.monitor.f fVar) {
        this.f32175a = aVar;
        this.f32176b = bVar;
        this.c = fVar;
        p031c5.e eVar = Qa.b.f4319b;
        this.f32177d = new LinkedHashMap();
        this.f32180g = new i0((InterfaceC2117g0) aVar.c.get(C2134x.f35418b));
        U0 u0C = AbstractC2086k.c(c.f32170a);
        this.f32181h = u0C;
        this.f32182i = u0C;
    }

    public final Qa.b a() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, j[0]);
    }

    public final void b() {
        Qa.b bVarA = a();
        StringBuilder sb2 = new StringBuilder("handleLatestInterruption queuePaused=");
        sb2.append(this.f32179f);
        sb2.append(" inInterruption=");
        sb2.append(this.f32178e);
        sb2.append(" |interruptions|=");
        LinkedHashMap linkedHashMap = this.f32177d;
        sb2.append(linkedHashMap.size());
        p031c5.e.t(bVarA.f4320a, 2, sb2.toString(), null);
        if (this.f32179f || linkedHashMap.isEmpty()) {
            return;
        }
        boolean z10 = this.f32178e;
        U0 u3 = this.f32181h;
        if (!z10) {
            this.f32178e = true;
            b bVar = new b((k) s.J0(linkedHashMap.values()));
            u3.getClass();
            u3.l(null, bVar);
        }
        k kVar = (k) s.J0(linkedHashMap.values());
        p031c5.e.t(a().f4320a, 2, "handleInterruption " + kVar, null);
        b bVar2 = new b(kVar);
        u3.getClass();
        u3.l(null, bVar2);
    }

    public final void c() {
        Qa.b bVarA = a();
        StringBuilder sb2 = new StringBuilder("handleNextInterruptionOrFinish queuePaused=");
        sb2.append(this.f32179f);
        sb2.append(" inInterruption=");
        sb2.append(this.f32178e);
        sb2.append(" |interruptions|=");
        LinkedHashMap linkedHashMap = this.f32177d;
        sb2.append(linkedHashMap.size());
        p031c5.e.t(bVarA.f4320a, 2, sb2.toString(), null);
        if (!linkedHashMap.isEmpty()) {
            b();
            return;
        }
        p031c5.e.t(a().f4320a, 2, "finish queuePaused=" + this.f32179f + " inInterruption=" + this.f32178e + " |interruptions|=" + linkedHashMap.size(), null);
        if (!this.f32179f && this.f32178e && linkedHashMap.isEmpty()) {
            U0 u3 = this.f32181h;
            u3.getClass();
            u3.l(null, c.f32170a);
            this.f32178e = false;
        }
    }

    public final void d(Class cls) {
        Qa.b bVarA = a();
        p031c5.e.t(bVarA.f4320a, 2, "removeInterruption ".concat(cls.getSimpleName()), null);
        LinkedHashMap linkedHashMap = this.f32177d;
        boolean zB = kotlin.jvm.internal.h.b(s.L0(linkedHashMap.keySet()), cls);
        n.c(linkedHashMap).remove(cls);
        if (zB) {
            c();
        }
    }
}
