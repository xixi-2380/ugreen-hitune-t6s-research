package io.mimi.sdk.profile.processing;

import io.mimi.sdk.core.model.personalization.updown.Default;
import io.mimi.sdk.core.model.personalization.updown.Down;
import io.mimi.sdk.core.model.personalization.updown.Presets;
import io.mimi.sdk.core.model.personalization.updown.Up;
import io.mimi.sdk.core.model.personalization.updown.UpDownPreset;
import io.mimi.sdk.processing.model.Personalization;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C2080h;
import kotlinx.coroutines.flow.C2106u0;
import kotlinx.coroutines.flow.C2114y0;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.X;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f31892d = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(o.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f31893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function2 f31894b;
    public final C2114y0 c;

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    public o(p051dc.a aVar) {
        InterfaceC2082i gVar;
        p118ib.a aVar2;
        io.mimi.sdk.processing.internal.b bVar;
        io.mimi.sdk.core.internal.processing.datasource.a aVar3;
        io.mimi.sdk.common.observable.c cVar;
        this.f31893a = aVar;
        p031c5.e eVar = Qa.b.f4319b;
        this.f31894b = new Function2() { // from class: io.mimi.sdk.profile.processing.FineTuningPresetRepositoryImpl$reducer$1
            {
                super(2);
            }

            /* JADX WARN: Code duplicated, block: B:24:0x0069  */
            @Override // kotlin.jvm.functions.Function2
            public final p invoke(k event, p state) {
                io.mimi.sdk.core.internal.processing.datasource.a aVar4;
                io.mimi.sdk.common.observable.c cVar2;
                Oa.a aVar5;
                p118ib.a aVar6;
                p118ib.a aVar7;
                io.mimi.sdk.processing.internal.b bVar2;
                Personalization.PersonalizationPreset personalizationPreset;
                kotlin.jvm.internal.h.g(event, "event");
                kotlin.jvm.internal.h.g(state, "state");
                UpDownPreset upDownPreset = null;
                payload = null;
                payload = null;
                payload = null;
                String payload = null;
                upDownPreset = null;
                upDownPreset = null;
                if (event instanceof j) {
                    o oVar = this.this$0;
                    UpDownPreset upDownPreset2 = ((j) event).f31888a;
                    y[] yVarArr = o.f31892d;
                    oVar.getClass();
                    io.mimi.sdk.processing.o oVarA = oVar.a();
                    if (oVarA != null && (aVar7 = (p118ib.a) oVarA.f31688a.f30783b) != null && (bVar2 = aVar7.f31141d) != null && (personalizationPreset = (Personalization.PersonalizationPreset) bVar2.getValue()) != null) {
                        payload = personalizationPreset.getPayload();
                    }
                    PresetType presetTypeE = o.e(upDownPreset2, payload);
                    r rVarB = o.b(upDownPreset2);
                    p pVar = p.c;
                    return new p(rVarB, presetTypeE);
                }
                if (!(event instanceof i)) {
                    throw new NoWhenBranchMatchedException();
                }
                o oVar2 = this.this$0;
                i iVar = (i) event;
                y[] yVarArr2 = o.f31892d;
                io.mimi.sdk.processing.o oVarA2 = oVar2.a();
                if (oVarA2 == null || (aVar6 = (p118ib.a) oVarA2.f31688a.f30783b) == null) {
                    aVar4 = null;
                } else {
                    io.mimi.sdk.processing.d dVar = aVar6.f31142e;
                    if (dVar instanceof io.mimi.sdk.core.internal.processing.datasource.a) {
                        aVar4 = (io.mimi.sdk.core.internal.processing.datasource.a) dVar;
                    } else {
                        aVar4 = null;
                    }
                }
                if (aVar4 != null && (cVar2 = aVar4.c) != null && (aVar5 = (Oa.a) cVar2.f31322a.getValue()) != null) {
                    upDownPreset = (UpDownPreset) aVar5.f3916a;
                }
                PresetType presetTypeE2 = o.e(upDownPreset, iVar.f31887a);
                r availability = state.f31896b;
                kotlin.jvm.internal.h.g(availability, "availability");
                return new p(availability, presetTypeE2);
            }
        };
        io.mimi.sdk.processing.o oVarA = a();
        int i3 = 5;
        InterfaceC2082i gVar2 = C2080h.f35222a;
        if (oVarA == null) {
            p031c5.e.t(d().f4320a, 5, "upDownPresetFlow - no Processing Session", null);
            gVar = gVar2;
        } else {
            p118ib.a aVar4 = (p118ib.a) oVarA.f31688a.f30783b;
            if (aVar4 != null) {
                io.mimi.sdk.processing.d dVar = aVar4.f31142e;
                if (dVar instanceof io.mimi.sdk.core.internal.processing.datasource.a) {
                    aVar3 = (io.mimi.sdk.core.internal.processing.datasource.a) dVar;
                } else {
                    aVar3 = null;
                }
            } else {
                aVar3 = null;
            }
            if (aVar3 == null || (cVar = aVar3.c) == null) {
                p031c5.e.t(d().f4320a, 5, "upDownPresetFlow - no Processing Session", null);
                gVar = gVar2;
            } else {
                gVar = new io.mimi.sdk.profile.onboarding.g(io.mimi.sdk.common.observable.e.a(cVar), 6);
            }
        }
        io.mimi.sdk.processing.o oVarA2 = a();
        if (oVarA2 == null || (aVar2 = (p118ib.a) oVarA2.f31688a.f30783b) == null || (bVar = aVar2.f31141d) == null) {
            p031c5.e.t(d().f4320a, 5, "presetPayloadFlow - no Processing Session", null);
        } else {
            gVar2 = new io.mimi.sdk.profile.onboarding.g(t.a(bVar), i3);
        }
        int i10 = X.f35200a;
        this.c = new C2114y0(new C2106u0(p.c, new kotlinx.coroutines.flow.internal.j(kotlin.collections.p.Z(new InterfaceC2082i[]{gVar, gVar2}), EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), new FineTuningPresetRepositoryImpl$_fineTuningSettings$1(this, null)), new FineTuningPresetRepositoryImpl$_fineTuningSettings$2(this, null));
    }

    public static r b(UpDownPreset upDownPreset) {
        Presets presets;
        Presets presets2;
        Presets presets3;
        Up up = null;
        boolean z10 = ((upDownPreset == null || (presets3 = upDownPreset.getPresets()) == null) ? null : presets3.getDown()) != null;
        boolean z11 = ((upDownPreset == null || (presets2 = upDownPreset.getPresets()) == null) ? null : presets2.getDefault()) != null;
        if (upDownPreset != null && (presets = upDownPreset.getPresets()) != null) {
            up = presets.getUp();
        }
        return new r(z10, z11, up != null);
    }

    public static PresetType e(UpDownPreset upDownPreset, String str) {
        if (upDownPreset != null && str != null) {
            Presets presets = upDownPreset.getPresets();
            Default r3 = presets.getDefault();
            if (kotlin.jvm.internal.h.b(r3 != null ? r3.getPayload() : null, str)) {
                return PresetType.RECOMMENDED;
            }
            Up up = presets.getUp();
            if (kotlin.jvm.internal.h.b(up != null ? up.getPayload() : null, str)) {
                return PresetType.RICHER;
            }
            Down down = presets.getDown();
            if (kotlin.jvm.internal.h.b(down != null ? down.getPayload() : null, str)) {
                return PresetType.SOFTER;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    public static Object f(p118ib.a aVar, PresetType presetType, Continuation continuation) {
        Presets presets;
        Down down;
        String payload;
        Presets presets2;
        Default r5;
        Presets presets3;
        Up up;
        io.mimi.sdk.common.observable.c cVar;
        Oa.a aVar2;
        io.mimi.sdk.processing.d dVar = aVar.f31142e;
        io.mimi.sdk.core.internal.processing.datasource.a aVar3 = dVar instanceof io.mimi.sdk.core.internal.processing.datasource.a ? (io.mimi.sdk.core.internal.processing.datasource.a) dVar : null;
        UpDownPreset upDownPreset = (aVar3 == null || (cVar = aVar3.c) == null || (aVar2 = (Oa.a) cVar.f31322a.getValue()) == null) ? null : (UpDownPreset) aVar2.f3916a;
        int i3 = l.f31889a[presetType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (upDownPreset == null || (presets3 = upDownPreset.getPresets()) == null || (up = presets3.getUp()) == null) {
                    payload = null;
                } else {
                    payload = up.getPayload();
                }
            } else if (upDownPreset == null || (presets2 = upDownPreset.getPresets()) == null || (r5 = presets2.getDefault()) == null) {
                payload = null;
            } else {
                payload = r5.getPayload();
            }
        } else if (upDownPreset == null || (presets = upDownPreset.getPresets()) == null || (down = presets.getDown()) == null) {
            payload = null;
        } else {
            payload = down.getPayload();
        }
        Object objE = aVar.f31141d.e(payload != null ? new Personalization.PersonalizationPreset(payload) : null, (ContinuationImpl) continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : kotlin.m.f33901a;
    }

    public final io.mimi.sdk.processing.o a() {
        return (io.mimi.sdk.processing.o) this.f31893a.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        FineTuningPresetRepositoryImpl$fetchPresets$1 fineTuningPresetRepositoryImpl$fetchPresets$1;
        p118ib.a aVar;
        o oVar;
        p118ib.a aVar2;
        io.mimi.sdk.common.observable.c cVar;
        Oa.a aVar3;
        if (continuationImpl instanceof FineTuningPresetRepositoryImpl$fetchPresets$1) {
            fineTuningPresetRepositoryImpl$fetchPresets$1 = (FineTuningPresetRepositoryImpl$fetchPresets$1) continuationImpl;
            int i3 = fineTuningPresetRepositoryImpl$fetchPresets$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fineTuningPresetRepositoryImpl$fetchPresets$1.label = i3 - Integer.MIN_VALUE;
            } else {
                fineTuningPresetRepositoryImpl$fetchPresets$1 = new FineTuningPresetRepositoryImpl$fetchPresets$1(this, continuationImpl);
            }
        } else {
            fineTuningPresetRepositoryImpl$fetchPresets$1 = new FineTuningPresetRepositoryImpl$fetchPresets$1(this, continuationImpl);
        }
        Object obj = fineTuningPresetRepositoryImpl$fetchPresets$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = fineTuningPresetRepositoryImpl$fetchPresets$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            p031c5.e.t(d().f4320a, 4, "Executing request to fetchPresets", null);
            io.mimi.sdk.processing.o oVarA = a();
            if (oVarA == null || (aVar = (p118ib.a) oVarA.f31688a.f30783b) == null) {
                return new r(false, false, false);
            }
            p031c5.e.t(d().f4320a, 4, "fetchPresets - using " + aVar.f31142e, null);
            io.mimi.sdk.processing.internal.b bVar = aVar.f31141d;
            fineTuningPresetRepositoryImpl$fetchPresets$1.L$0 = this;
            fineTuningPresetRepositoryImpl$fetchPresets$1.L$1 = aVar;
            fineTuningPresetRepositoryImpl$fetchPresets$1.label = 1;
            if (bVar.c(fineTuningPresetRepositoryImpl$fetchPresets$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oVar = this;
            aVar2 = aVar;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar2 = (p118ib.a) fineTuningPresetRepositoryImpl$fetchPresets$1.L$1;
            oVar = (o) fineTuningPresetRepositoryImpl$fetchPresets$1.L$0;
            kotlin.f.b(obj);
        }
        oVar.getClass();
        io.mimi.sdk.processing.d dVar = aVar2.f31142e;
        io.mimi.sdk.core.internal.processing.datasource.a aVar4 = dVar instanceof io.mimi.sdk.core.internal.processing.datasource.a ? (io.mimi.sdk.core.internal.processing.datasource.a) dVar : null;
        r rVarB = b((aVar4 == null || (cVar = aVar4.c) == null || (aVar3 = (Oa.a) cVar.f31322a.getValue()) == null) ? null : (UpDownPreset) aVar3.f3916a);
        p031c5.e.t(oVar.d().f4320a, 4, "fetchPresets - returning back availability: " + rVarB, null);
        return rVarB;
    }

    public final Qa.b d() {
        p031c5.e eVar = Qa.b.f4319b;
        return p031c5.e.y(this, f31892d[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        if (f(r2, r8, r0) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(io.mimi.sdk.profile.processing.PresetType r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.mimi.sdk.profile.processing.FineTuningPresetRepositoryImpl$selectPresetType$1
            if (r0 == 0) goto L13
            r0 = r9
            io.mimi.sdk.profile.processing.FineTuningPresetRepositoryImpl$selectPresetType$1 r0 = (io.mimi.sdk.profile.processing.FineTuningPresetRepositoryImpl$selectPresetType$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.mimi.sdk.profile.processing.FineTuningPresetRepositoryImpl$selectPresetType$1 r0 = new io.mimi.sdk.profile.processing.FineTuningPresetRepositoryImpl$selectPresetType$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L53
            if (r2 == r3) goto L43
            if (r2 == r4) goto L36
            r8 = 3
            if (r2 != r8) goto L2e
        L29:
            kotlin.f.b(r9)
            goto Laf
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r0.L$2
            io.mimi.sdk.processing.o r8 = (io.mimi.sdk.processing.o) r8
            java.lang.Object r8 = r0.L$1
            io.mimi.sdk.profile.processing.PresetType r8 = (io.mimi.sdk.profile.processing.PresetType) r8
            java.lang.Object r8 = r0.L$0
            io.mimi.sdk.profile.processing.o r8 = (io.mimi.sdk.profile.processing.o) r8
            goto L29
        L43:
            java.lang.Object r8 = r0.L$2
            io.mimi.sdk.processing.o r8 = (io.mimi.sdk.processing.o) r8
            java.lang.Object r2 = r0.L$1
            io.mimi.sdk.profile.processing.PresetType r2 = (io.mimi.sdk.profile.processing.PresetType) r2
            java.lang.Object r3 = r0.L$0
            io.mimi.sdk.profile.processing.o r3 = (io.mimi.sdk.profile.processing.o) r3
            kotlin.f.b(r9)
            goto L8f
        L53:
            kotlin.f.b(r9)
            Qa.b r9 = r7.d()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "Executing request to selectPreset: "
            r2.<init>(r5)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            java.lang.String r9 = r9.f4320a
            r5 = 4
            r6 = 0
            p031c5.e.t(r9, r5, r2, r6)
            io.mimi.sdk.processing.o r9 = r7.a()
            if (r9 == 0) goto L92
            h3.c r2 = r9.f31688a
            java.lang.Object r2 = r2.f30783b
            ib.a r2 = (p118ib.a) r2
            if (r2 == 0) goto L92
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r2 = f(r2, r8, r0)
            if (r2 != r1) goto L8c
            goto Lae
        L8c:
            r3 = r7
            r2 = r8
            r8 = r9
        L8f:
            r9 = r8
            r8 = r2
            goto L93
        L92:
            r3 = r7
        L93:
            if (r9 == 0) goto Laf
            h3.c r2 = r9.f31688a
            java.lang.Object r2 = r2.c
            ib.a r2 = (p118ib.a) r2
            if (r2 == 0) goto Laf
            r0.L$0 = r3
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            r3.getClass()
            java.lang.Object r8 = f(r2, r8, r0)
            if (r8 != r1) goto Laf
        Lae:
            return r1
        Laf:
            kotlin.m r8 = kotlin.m.f33901a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.profile.processing.o.g(io.mimi.sdk.profile.processing.PresetType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
