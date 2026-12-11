package io.mimi.sdk.testflow.shared.interruption;

import androidx.p011lifecycle.C0963v;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f32165e = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(a.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0963v f32166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io.mimi.sdk.testflow.shared.e f32167b;
    public final Lambda c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x0 f32168d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(C0963v c0963v, io.mimi.sdk.testflow.shared.e eVar, Function1 function1) {
        this.f32166a = c0963v;
        this.f32167b = eVar;
        this.c = (Lambda) function1;
        p031c5.e eVar2 = Qa.b.f4319b;
    }

    public final void a(final k interruption) {
        kotlin.jvm.internal.h.g(interruption, "interruption");
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, f32165e[0]).f4320a, 2, "handleInterruption " + interruption, null);
        boolean zEquals = interruption.equals(i.f32183a);
        io.mimi.sdk.testflow.shared.e eVar2 = this.f32167b;
        if (zEquals) {
            eVar2.i();
        } else if (interruption instanceof j) {
            eVar2.e(new p051dc.a() { // from class: io.mimi.sdk.testflow.shared.interruption.InterruptionDialogPresenter$handleInterruption$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m644invoke();
                    return m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m644invoke() {
                    this.this$0.c.invoke(interruption);
                }
            });
        }
    }

    public final void b() {
        x0 x0Var = this.f32168d;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f32168d = D.A(this.f32166a, null, null, new InterruptionDialogPresenter$handleInterruptionEnded$1(this, null), 3);
    }
}
