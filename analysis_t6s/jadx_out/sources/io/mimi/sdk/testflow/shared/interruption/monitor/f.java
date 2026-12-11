package io.mimi.sdk.testflow.shared.interruption.monitor;

import io.mimi.sdk.testflow.shared.interruption.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.F0;
import kotlinx.coroutines.flow.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f32191e = {k.f33897a.h(new PropertyReference1Impl(f.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.testflow.util.k f32193b;
    public final L0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F0 f32194d;

    public f(int i3, io.mimi.sdk.testflow.util.k kVar) {
        this.f32192a = i3;
        this.f32193b = kVar;
        p031c5.e eVar = Qa.b.f4319b;
        L0 l0A = AbstractC2086k.a(0, 1, BufferOverflow.DROP_OLDEST);
        this.c = l0A;
        this.f32194d = new F0(l0A);
    }

    public final void a() {
        Function2 function2 = new Function2() { // from class: io.mimi.sdk.testflow.shared.interruption.monitor.PhoneVolumeChangeMonitor$start$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
                return m.f33901a;
            }

            public final void invoke(int i3, int i10) {
                f fVar = this.this$0;
                y[] yVarArr = f.f32191e;
                fVar.getClass();
                p031c5.e eVar = Qa.b.f4319b;
                y[] yVarArr2 = f.f32191e;
                Qa.b bVarY = p031c5.e.y(fVar, yVarArr2[0]);
                StringBuilder sbP = D0.c.p(i3, "Volume event: currentVolume: ", ", desiredVolume: ");
                sbP.append(this.this$0.f32192a);
                p031c5.e.t(bVarY.f4320a, 3, sbP.toString(), null);
                f fVar2 = this.this$0;
                int i11 = fVar2.f32192a;
                L0 l3 = fVar2.c;
                if (i3 == i11) {
                    l3.a(new c(j.class));
                    return;
                }
                boolean zA = l3.a(new d(new j(i11, i3)));
                f fVar3 = this.this$0;
                fVar3.getClass();
                p031c5.e.t(p031c5.e.y(fVar3, yVarArr2[0]).f4320a, 3, "Try emit: " + zA, null);
            }
        };
        io.mimi.sdk.testflow.util.k kVar = this.f32193b;
        kVar.b(function2);
        kVar.a();
    }
}
