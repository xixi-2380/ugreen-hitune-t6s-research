package io.mimi.sdk.testflow.shared;

import android.content.Context;
import androidx.p011lifecycle.C;
import io.mimi.sdk.testflow.flowfactory.MutableInterruptionData;
import io.mimi.sdk.testflow.steps.analytics.Reason;
import io.mimi.sdk.ux.flow.view.StepFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/testflow/shared/InterruptionDialogManager;", "", "Lio/mimi/sdk/testflow/shared/l;", "lifecycleAwareInterruptionObserver", "Lio/mimi/sdk/testflow/shared/l;", "getLifecycleAwareInterruptionObserver$annotations", "()V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InterruptionDialogManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ib.b f32118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ib.b f32119b;

    @p080g.a
    private final l lifecycleAwareInterruptionObserver;

    /* JADX WARN: Type inference failed for: r13v1, types: [io.mimi.sdk.testflow.shared.InterruptionDialogManager$1$1, kotlin.jvm.internal.Lambda] */
    /* JADX WARN: Type inference failed for: r13v2, types: [io.mimi.sdk.testflow.shared.InterruptionDialogManager$1$2, kotlin.jvm.internal.Lambda] */
    public InterruptionDialogManager(StepFragment stepFragment, e eVar, i iVar, MutableInterruptionData mutableInterruptionData, n nVar, Ib.b trackTestInterruptionStartUseCase, Ib.b trackTestInterruptionFinishUseCase) {
        kotlin.jvm.internal.h.g(trackTestInterruptionStartUseCase, "trackTestInterruptionStartUseCase");
        kotlin.jvm.internal.h.g(trackTestInterruptionFinishUseCase, "trackTestInterruptionFinishUseCase");
        this.f32118a = trackTestInterruptionStartUseCase;
        this.f32119b = trackTestInterruptionFinishUseCase;
        eVar.j = new Function1() { // from class: io.mimi.sdk.testflow.shared.InterruptionDialogManager$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(Reason it) {
                kotlin.jvm.internal.h.g(it, "it");
                this.this$0.f32118a.a(it);
            }
        };
        eVar.k = new Function1() { // from class: io.mimi.sdk.testflow.shared.InterruptionDialogManager$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Reason) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(Reason it) {
                kotlin.jvm.internal.h.g(it, "it");
                this.this$0.f32119b.a(it);
            }
        };
        Context contextRequireContext = stepFragment.requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "fragment.requireContext()");
        C viewLifecycleOwner = stepFragment.getViewLifecycleOwner();
        kotlin.jvm.internal.h.f(viewLifecycleOwner, "fragment.viewLifecycleOwner");
        this.lifecycleAwareInterruptionObserver = new l(contextRequireContext, viewLifecycleOwner, eVar, iVar, mutableInterruptionData, nVar);
    }
}
