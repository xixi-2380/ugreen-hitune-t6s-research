package androidx.compose.foundation.relocation;

import T.k;
import androidx.compose.foundation.gestures.C0434o;
import androidx.compose.ui.layout.InterfaceC0759p;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.m;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends a implements c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0434o f9163p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.compose.ui.modifier.i f9164q = ve.a.M(new Pair(b.f9160a, this));

    public h(C0434o c0434o) {
        this.f9163p = c0434o;
    }

    public static final F.d M0(h hVar, InterfaceC0759p interfaceC0759p, p051dc.a aVar) {
        F.d dVar;
        InterfaceC0759p interfaceC0759p2 = hVar.f9159o;
        if (interfaceC0759p2 == null || !interfaceC0759p2.j()) {
            interfaceC0759p2 = null;
        }
        if (interfaceC0759p2 != null) {
            if (!interfaceC0759p.j()) {
                interfaceC0759p = null;
            }
            if (interfaceC0759p != null && (dVar = (F.d) aVar.invoke()) != null) {
                return dVar.k(interfaceC0759p2.y(interfaceC0759p, false).f());
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.modifier.e
    public final p195p6.a C() {
        return this.f9164q;
    }

    @Override // androidx.compose.foundation.relocation.c
    public final Object N(final InterfaceC0759p interfaceC0759p, final p051dc.a aVar, ContinuationImpl continuationImpl) {
        Object objL = D.l(new BringIntoViewResponderNode$bringChildIntoView$2(this, interfaceC0759p, aVar, new p051dc.a() { // from class: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$parentRect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final F.d invoke() {
                F.d dVarM0 = h.M0(this.this$0, interfaceC0759p, aVar);
                if (dVarM0 == null) {
                    return null;
                }
                C0434o c0434o = this.this$0.f9163p;
                if (k.a(c0434o.w, 0L)) {
                    throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                long jS0 = c0434o.S0(c0434o.w, dVarM0);
                return dVarM0.k(p000a.a.b(-F.c.d(jS0), -F.c.e(jS0)));
            }
        }, null), continuationImpl);
        return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : m.f33901a;
    }
}
