package io.mimi.sdk.testflow.steps.completed.practicecompleted;

import Db.C0183k;
import Db.l0;
import com.facebook.imagepipeline.nativecode.b;
import io.mimi.sdk.core.internal.analytics.d;
import io.mimi.sdk.ux.flow.h;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class PracticeCompleteStep$onCreate$1 extends FunctionReferenceImpl implements p051dc.a {
    public PracticeCompleteStep$onCreate$1(Object obj) {
        super(0, obj, a.class, "restartPracticeClicked", "restartPracticeClicked()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m648invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m648invoke() {
        a aVar = (a) this.receiver;
        Ib.a aVar2 = aVar.f32237o;
        aVar2.getClass();
        ((d) aVar2.f2765b).a(new C0183k(b.q0("io.mimi.sdk.testflow", l0.e(E.J(), aVar2.f2764a))), null);
        aVar.d().j(h.c);
    }
}
