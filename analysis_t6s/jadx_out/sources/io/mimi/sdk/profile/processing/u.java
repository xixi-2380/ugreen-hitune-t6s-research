package io.mimi.sdk.profile.processing;

import Db.h0;
import Db.j0;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.i0;
import com.ugreen.iot.ui.dev.J;
import com.ugreen.uikit.dialog.C1708g;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C2080h;
import kotlinx.coroutines.flow.C2106u0;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.X;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends i0 {
    public static final /* synthetic */ y[] k = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(u.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.profile.processing.usecase.l f31903b;
    public final io.mimi.sdk.profile.processing.usecase.m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.mimi.sdk.profile.processing.usecase.k f31904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.mimi.sdk.profile.processing.usecase.a f31905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final G0 f31906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function2 f31907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f31908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f31909i;
    public final h j;

    /* JADX WARN: Code duplicated, block: B:12:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ea  */
    public u() {
        InterfaceC2082i c1708g;
        InterfaceC2082i c1708g2;
        io.mimi.sdk.processing.internal.b bVar;
        io.mimi.sdk.processing.internal.b bVar2;
        io.mimi.sdk.processing.internal.suspension.c cVar;
        io.mimi.sdk.core.d dVar = io.mimi.sdk.core.d.f31337b;
        final Sa.c processingController = dVar.c();
        o oVar = new o(new p051dc.a() { // from class: io.mimi.sdk.profile.processing.ProcessingViewModel$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.processing.o invoke() {
                return (io.mimi.sdk.processing.o) ((Oa.a) ((io.mimi.sdk.core.internal.processing.a) processingController).f31440b.f31322a.getValue()).f3916a;
            }
        });
        kotlin.jvm.internal.h.g(processingController, "processingController");
        io.mimi.sdk.common.observable.c cVar2 = ((io.mimi.sdk.core.internal.processing.a) processingController).f31440b;
        io.mimi.sdk.processing.o oVar2 = (io.mimi.sdk.processing.o) ((Oa.a) cVar2.f31322a.getValue()).f3916a;
        io.mimi.sdk.processing.o oVar3 = (io.mimi.sdk.processing.o) ((Oa.a) cVar2.f31322a.getValue()).f3916a;
        io.mimi.sdk.processing.o oVar4 = (io.mimi.sdk.processing.o) ((Oa.a) cVar2.f31322a.getValue()).f3916a;
        int i3 = 9;
        io.mimi.sdk.profile.processing.usecase.l lVar = new io.mimi.sdk.profile.processing.usecase.l(new p051dc.a() { // from class: io.mimi.sdk.profile.processing.ProcessingViewModel$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.processing.o invoke() {
                return (io.mimi.sdk.processing.o) ((Oa.a) ((io.mimi.sdk.core.internal.processing.a) processingController).f31440b.f31322a.getValue()).f3916a;
            }
        }, new Na.c(9));
        int i10 = 10;
        io.mimi.sdk.profile.processing.usecase.m mVar = new io.mimi.sdk.profile.processing.usecase.m(new p051dc.a() { // from class: io.mimi.sdk.profile.processing.ProcessingViewModel$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final io.mimi.sdk.processing.o invoke() {
                return (io.mimi.sdk.processing.o) ((Oa.a) ((io.mimi.sdk.core.internal.processing.a) processingController).f31440b.f31322a.getValue()).f3916a;
            }
        }, new h0(10));
        io.mimi.sdk.profile.processing.usecase.k kVar = new io.mimi.sdk.profile.processing.usecase.k(oVar, new Db.i0(11));
        io.mimi.sdk.profile.processing.usecase.a aVar = new io.mimi.sdk.profile.processing.usecase.a(oVar, new j0(10));
        io.mimi.sdk.core.g personalizationConfiguration = dVar.b().f31336b;
        kotlin.jvm.internal.h.g(personalizationConfiguration, "personalizationConfiguration");
        io.mimi.sdk.core.b bVar3 = personalizationConfiguration.f31341a;
        this.f31903b = lVar;
        this.c = mVar;
        this.f31904d = kVar;
        this.f31905e = aVar;
        p031c5.e eVar = Qa.b.f4319b;
        C1708g c1708g3 = new C1708g(new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(cVar2), 7), 2);
        InterfaceC2082i interfaceC2082i = C2080h.f35222a;
        if (oVar2 != null) {
            p118ib.a aVar2 = (p118ib.a) oVar2.f31688a.f30783b;
            c1708g = (aVar2 == null || (cVar = aVar2.f31140b) == null) ? null : new C1708g(new io.mimi.sdk.profile.onboarding.g(t.a(cVar), i3), 4);
            c1708g = c1708g == null ? interfaceC2082i : c1708g;
        }
        if (oVar3 != null) {
            p118ib.a aVar3 = (p118ib.a) oVar3.f31688a.f30783b;
            c1708g2 = (aVar3 == null || (bVar2 = aVar3.c) == null) ? null : new C1708g(new io.mimi.sdk.profile.onboarding.g(t.a(bVar2), 8), 3);
            c1708g2 = c1708g2 == null ? interfaceC2082i : c1708g2;
        }
        if (oVar4 != null) {
            p118ib.a aVar4 = (p118ib.a) oVar4.f31688a.f30783b;
            C1708g c1708g4 = (aVar4 == null || (bVar = aVar4.f31141d) == null) ? null : new C1708g(new io.mimi.sdk.profile.onboarding.g(t.a(bVar), i10), 5);
            if (c1708g4 != null) {
                interfaceC2082i = c1708g4;
            }
        }
        InterfaceC2082i[] interfaceC2082iArr = {c1708g3, c1708g, c1708g2, interfaceC2082i, new J(oVar.c, 2)};
        int i11 = X.f35200a;
        C2114y0 c2114y0 = new C2114y0(new kotlinx.coroutines.flow.internal.j(kotlin.collections.p.Z(interfaceC2082iArr), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), new ProcessingViewModel$dataEvents$1(this, null));
        w wVar = x.f31931a;
        this.f31906f = io.mimi.sdk.profile.o.a(new C2106u0(wVar, c2114y0, new ProcessingViewModel$uiState$1(this, null)), A.j(this), wVar, p031c5.e.y(this, k[0]));
        this.f31907g = new Function2() { // from class: io.mimi.sdk.profile.processing.ProcessingViewModel$reducer$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final x invoke(g event, x state) {
                kotlin.jvm.internal.h.g(event, "event");
                kotlin.jvm.internal.h.g(state, "state");
                if (event instanceof b) {
                    u uVar = this.this$0;
                    y[] yVarArr = u.k;
                    uVar.getClass();
                    io.mimi.sdk.processing.j jVar = ((b) event).f31880a;
                    io.mimi.sdk.processing.n nVar = jVar.f31681b;
                    io.mimi.sdk.processing.m mVar2 = nVar instanceof io.mimi.sdk.processing.m ? (io.mimi.sdk.processing.m) nVar : null;
                    Exception exc = mVar2 != null ? mVar2.f31686b : null;
                    int iDoubleValue = (int) (((Number) jVar.f31680a).doubleValue() * ((double) 100));
                    if (state instanceof w) {
                        return state;
                    }
                    if (!(state instanceof v)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v vVar = (v) state;
                    return v.b(vVar, false, iDoubleValue, s.a(vVar.f31928d, null, exc, null, 5), null, 9);
                }
                if (event instanceof c) {
                    u uVar2 = this.this$0;
                    y[] yVarArr2 = u.k;
                    uVar2.getClass();
                    io.mimi.sdk.processing.j jVar2 = ((c) event).f31881a;
                    io.mimi.sdk.processing.n nVar2 = jVar2.f31681b;
                    io.mimi.sdk.processing.m mVar3 = nVar2 instanceof io.mimi.sdk.processing.m ? (io.mimi.sdk.processing.m) nVar2 : null;
                    Exception exc2 = mVar3 != null ? mVar3.f31686b : null;
                    boolean zBooleanValue = ((Boolean) jVar2.f31680a).booleanValue();
                    if (state instanceof w) {
                        return state;
                    }
                    if (!(state instanceof v)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v vVar2 = (v) state;
                    return v.b(vVar2, zBooleanValue, 0, s.a(vVar2.f31928d, exc2, null, null, 6), null, 10);
                }
                if (event instanceof d) {
                    u uVar3 = this.this$0;
                    y[] yVarArr3 = u.k;
                    uVar3.getClass();
                    io.mimi.sdk.processing.n nVar3 = ((d) event).f31882a.f31681b;
                    io.mimi.sdk.processing.m mVar4 = nVar3 instanceof io.mimi.sdk.processing.m ? (io.mimi.sdk.processing.m) nVar3 : null;
                    Exception exc3 = mVar4 != null ? mVar4.f31686b : null;
                    if (state instanceof w) {
                        return state;
                    }
                    if (!(state instanceof v)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v vVar3 = (v) state;
                    return v.b(vVar3, false, 0, s.a(vVar3.f31928d, null, null, exc3, 3), null, 11);
                }
                if (event instanceof e) {
                    u uVar4 = this.this$0;
                    e eVar2 = (e) event;
                    y[] yVarArr4 = u.k;
                    uVar4.getClass();
                    if (state instanceof w) {
                        p118ib.a aVar5 = (p118ib.a) eVar2.f31883a.f31688a.f30783b;
                        return aVar5 != null ? new v(((Boolean) aVar5.f31140b.f31677a.getValue()).booleanValue(), (int) (((Number) aVar5.c.getValue()).doubleValue() * ((double) 100)), new s(null, null, null), ((w) state).f31930b) : state;
                    }
                    if (state instanceof v) {
                        return state;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (!(event instanceof a)) {
                    if (event.equals(f.f31884a)) {
                        return x.f31931a;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                u uVar5 = this.this$0;
                a aVar6 = (a) event;
                r presetAvailability = aVar6.f31878a;
                PresetType presetSelection = aVar6.f31879b;
                y[] yVarArr5 = u.k;
                uVar5.getClass();
                if (state instanceof w) {
                    ((w) state).f31930b.getClass();
                    kotlin.jvm.internal.h.g(presetSelection, "presetSelection");
                    kotlin.jvm.internal.h.g(presetAvailability, "presetAvailability");
                    return new w(new q(presetAvailability, presetSelection));
                }
                if (!(state instanceof v)) {
                    throw new NoWhenBranchMatchedException();
                }
                v vVar4 = (v) state;
                vVar4.f31929e.getClass();
                kotlin.jvm.internal.h.g(presetSelection, "presetSelection");
                kotlin.jvm.internal.h.g(presetAvailability, "presetAvailability");
                return v.b(vVar4, false, 0, null, new q(presetAvailability, presetSelection), 7);
            }
        };
        this.f31908h = new h(A.j(this), m(bVar3));
        this.f31909i = new h(A.j(this), m(bVar3));
        this.j = new h(A.j(this), m(bVar3));
    }

    public static long m(io.mimi.sdk.core.b bVar) {
        if (bVar instanceof io.mimi.sdk.core.i) {
            int i3 = kotlin.time.a.c;
            return 0L;
        }
        if (bVar instanceof io.mimi.sdk.core.h) {
            return ((io.mimi.sdk.core.h) bVar).f31342a;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void i() {
        io.mimi.sdk.core.b.a(A.j(this), new ProcessingViewModel$fetchUpDownPresets$1(this, null));
    }

    public final void j(PresetType presetType) {
        kotlin.jvm.internal.h.g(presetType, "presetType");
        this.j.a(new ProcessingViewModel$selectUpDownPreset$1(this, presetType, null));
    }

    public final void k(boolean z10) {
        this.f31908h.a(new ProcessingViewModel$setProcessingEnabled$1(this, z10, null));
    }

    public final void l(int i3) {
        this.f31909i.a(new ProcessingViewModel$setProcessingIntensity$1(this, i3, null));
    }
}
