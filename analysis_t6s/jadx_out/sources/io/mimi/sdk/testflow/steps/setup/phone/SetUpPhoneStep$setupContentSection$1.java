package io.mimi.sdk.testflow.steps.setup.phone;

import Db.D;
import Db.l0;
import androidx.fragment.app.AbstractC0924k0;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SetUpPhoneStep$setupContentSection$1 extends FunctionReferenceImpl implements p051dc.a {
    public SetUpPhoneStep$setupContentSection$1(Object obj) {
        super(0, obj, d.class, "openDoNotDisturbExplanationDialog", "openDoNotDisturbExplanationDialog()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m684invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m684invoke() {
        d dVar = (d) this.receiver;
        int i3 = d.f32436v;
        dVar.getClass();
        c cVar = new c();
        AbstractC0924k0 abstractC0924k0 = dVar.f32446u;
        if (abstractC0924k0 == null) {
            h.n("parentFragmentManager");
            throw null;
        }
        cVar.show(abstractC0924k0, k.f33897a.b(c.class).w());
        Ib.a aVar = dVar.f32438m;
        aVar.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) aVar.f2765b).a(new D(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), aVar.f2764a)), null);
    }
}
