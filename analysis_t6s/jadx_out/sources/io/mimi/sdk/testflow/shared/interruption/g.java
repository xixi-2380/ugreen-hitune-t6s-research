package io.mimi.sdk.testflow.shared.interruption;

import androidx.compose.foundation.text.o;
import kotlin.collections.p;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.C2068b;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements f {
    public static final /* synthetic */ y[] c = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(g.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f32173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f32174b;

    public g(h hVar, String str) {
        this.f32173a = hVar;
        this.f32174b = str;
        p031c5.e eVar = Qa.b.f4319b;
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void pause() {
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, c[0]).f4320a, 3, o.t(new StringBuilder("pauseInterruptions() ("), this.f32174b, ')'), null);
        h hVar = this.f32173a;
        p031c5.e.t(hVar.a().f4320a, 3, "Pausing Interruption Repository", null);
        p031c5.e.t(hVar.a().f4320a, 2, "pause queuePaused=" + hVar.f32179f, null);
        if (hVar.f32179f) {
            return;
        }
        hVar.f32179f = true;
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void resume() {
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, c[0]).f4320a, 3, o.t(new StringBuilder("resumeInterruptions() ("), this.f32174b, ')'), null);
        h hVar = this.f32173a;
        p031c5.e.t(hVar.a().f4320a, 3, "Resuming Interruption Repository", null);
        p031c5.e.t(hVar.a().f4320a, 2, "resume queuePaused=" + hVar.f32179f + " inInterruption=" + hVar.f32178e, null);
        if (hVar.f32179f) {
            hVar.f32179f = false;
            hVar.c();
        }
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void start() {
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, c[0]).f4320a, 3, o.t(new StringBuilder("startInterruptions() ("), this.f32174b, ')'), null);
        h hVar = this.f32173a;
        p031c5.e.t(hVar.a().f4320a, 3, "Starting Interruption Repository", null);
        hVar.f32180g.a(null);
        Hb.a aVar = hVar.f32175a;
        hVar.f32180g = new i0((InterfaceC2117g0) aVar.c.get(C2134x.f35418b));
        C2068b c2068b = hVar.f32176b.f32188b;
        io.mimi.sdk.testflow.shared.interruption.monitor.f fVar = hVar.c;
        D.A(aVar, hVar.f32180g, null, new InterruptionRepository$start$1(p.t0(new InterfaceC2082i[]{c2068b, fVar != null ? fVar.f32194d : null}), hVar, null), 2);
    }

    @Override // io.mimi.sdk.testflow.shared.interruption.f
    public final void stop() {
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, c[0]).f4320a, 3, o.t(new StringBuilder("stopInterruptions() ("), this.f32174b, ')'), null);
        h hVar = this.f32173a;
        p031c5.e.t(hVar.a().f4320a, 3, "Stopping Interruption Repository", null);
        p031c5.e.t(hVar.a().f4320a, 2, "stop queuePaused=" + hVar.f32179f + " inInterruption=" + hVar.f32178e, null);
        hVar.f32180g.a(null);
        hVar.f32179f = false;
        hVar.f32178e = false;
        hVar.f32177d.clear();
    }
}
