package io.mimi.sdk.testflow.steps.setup.headphones;

import androidx.p011lifecycle.A;
import io.mimi.sdk.ux.flow.view.StepFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SetUpHeadphonesSelectionStep$headphonesAdapter$1 extends FunctionReferenceImpl implements p051dc.a {
    public SetUpHeadphonesSelectionStep$headphonesAdapter$1(Object obj) {
        super(0, obj, g.class, "reloadHeadphones", "reloadHeadphones()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m677invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m677invoke() {
        g gVar = (g) this.receiver;
        int i3 = g.f32412G;
        StepFragment stepFragment = gVar.f32415C;
        if (stepFragment != null) {
            gVar.f32413A = D.A(A.h(stepFragment), null, null, new SetUpHeadphonesSelectionStep$loadHeadphones$1(gVar, true, null), 3);
        } else {
            h.n("view");
            throw null;
        }
    }
}
