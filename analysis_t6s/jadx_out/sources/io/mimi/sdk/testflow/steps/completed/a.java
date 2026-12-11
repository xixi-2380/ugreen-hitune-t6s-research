package io.mimi.sdk.testflow.steps.completed;

import Ib.b;
import androidx.fragment.app.M;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.shared.InterruptionDialogManager;
import io.mimi.sdk.testflow.shared.e;
import io.mimi.sdk.testflow.shared.i;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import io.mimi.sdk.ux.flow.view.StepFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends Hb.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Ib.a f32232l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f32233m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f32234n;

    public a(Hb.b bVar, Ib.a aVar, b bVar2, b bVar3) {
        super(bVar);
        this.f32232l = aVar;
        this.f32233m = bVar2;
        this.f32234n = bVar3;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [io.mimi.sdk.testflow.steps.completed.CompletedStep$onFragmentCreated$bottomDialogManager$1$1, kotlin.jvm.internal.Lambda] */
    @Override // io.mimi.sdk.ux.flow.p
    public final void k(StepFragment stepFragment) {
        M mRequireActivity = stepFragment.requireActivity();
        h.f(mRequireActivity, "fragment.requireActivity()");
        e eVar = new e(mRequireActivity);
        eVar.f32133i = new Function1() { // from class: io.mimi.sdk.testflow.steps.completed.CompletedStep$onFragmentCreated$bottomDialogManager$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return m.f33901a;
            }

            public final void invoke(Reason it) {
                h.g(it, "it");
                this.this$0.f32232l.c(it);
            }
        };
        new InterruptionDialogManager(stepFragment, eVar, new i(), new MutableInterruptionData(null, 0, 3, null), null, this.f32233m, this.f32234n);
    }
}
