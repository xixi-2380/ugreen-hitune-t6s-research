package io.mimi.sdk.testflow.steps.setup.absvol.greylist;

import Db.Y;
import Db.l0;
import Ib.c;
import androidx.fragment.app.H;
import io.mimi.sdk.core.internal.analytics.d;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.collections.E;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class PhoneGreyListedAbsVolStep$setupContentViews$1 extends FunctionReferenceImpl implements p051dc.a {
    public PhoneGreyListedAbsVolStep$setupContentViews$1(Object obj) {
        super(0, obj, b.class, "openExplainerDialog", "openExplainerDialog()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m668invoke();
        return m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m668invoke() {
        b bVar = (b) this.receiver;
        WeakReference weakReference = bVar.f32345o;
        if (weakReference == null) {
            h.n("fragment");
            throw null;
        }
        H h10 = (H) weakReference.get();
        if (h10 != null) {
            a aVar = new a();
            aVar.show(h10.getChildFragmentManager(), aVar.getTag());
            c cVar = bVar.f32343m;
            cVar.getClass();
            ((d) cVar.c).a(new Y(l0.e(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J()), cVar.f2770b)), null);
        }
    }
}
