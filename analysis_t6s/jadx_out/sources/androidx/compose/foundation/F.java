package androidx.compose.foundation;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.InterfaceC0782n;
import androidx.compose.ui.node.InterfaceC0787t;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F extends AbstractC0779k implements androidx.compose.ui.focus.d, InterfaceC0787t, androidx.compose.ui.node.l0, InterfaceC0782n {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.compose.ui.focus.t f8341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final H f8342q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final D f8343r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final G f8344s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final J f8345t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final androidx.compose.foundation.relocation.e f8346u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final androidx.compose.foundation.relocation.g f8347v;

    public F(androidx.compose.foundation.interaction.m mVar) {
        H h10 = new H();
        new LinkedHashMap();
        M0(h10);
        this.f8342q = h10;
        D d10 = new D();
        d10.f8338n = mVar;
        M0(d10);
        this.f8343r = d10;
        G g3 = new G();
        M0(g3);
        this.f8344s = g3;
        J j = new J();
        M0(j);
        this.f8345t = j;
        androidx.compose.foundation.relocation.e eVar = new androidx.compose.foundation.relocation.e();
        this.f8346u = eVar;
        androidx.compose.foundation.relocation.g gVar = new androidx.compose.foundation.relocation.g(eVar);
        M0(gVar);
        this.f8347v = gVar;
    }

    @Override // androidx.compose.ui.focus.d
    public final void H(FocusStateImpl focusStateImpl) {
        if (kotlin.jvm.internal.h.b(this.f8341p, focusStateImpl)) {
            return;
        }
        boolean zIsFocused = focusStateImpl.isFocused();
        androidx.compose.foundation.lazy.layout.A a2 = null;
        if (zIsFocused) {
            kotlinx.coroutines.D.A(B0(), null, null, new FocusableNode$onFocusEvent$1(this, null), 3);
        }
        if (this.f11766m) {
            androidx.compose.ui.node.E.u(this);
        }
        D d10 = this.f8343r;
        androidx.compose.foundation.interaction.m mVar = d10.f8338n;
        if (mVar != null) {
            if (zIsFocused) {
                androidx.compose.foundation.interaction.f fVar = d10.f8339o;
                if (fVar != null) {
                    d10.M0(mVar, new androidx.compose.foundation.interaction.g(fVar));
                    d10.f8339o = null;
                }
                androidx.compose.foundation.interaction.f fVar2 = new androidx.compose.foundation.interaction.f();
                d10.M0(mVar, fVar2);
                d10.f8339o = fVar2;
            } else {
                androidx.compose.foundation.interaction.f fVar3 = d10.f8339o;
                if (fVar3 != null) {
                    d10.M0(mVar, new androidx.compose.foundation.interaction.g(fVar3));
                    d10.f8339o = null;
                }
            }
        }
        J j = this.f8345t;
        if (zIsFocused != j.f8354n) {
            if (zIsFocused) {
                androidx.compose.ui.node.Y y6 = j.f8355o;
                if (y6 != null && y6.O0().f11766m) {
                    Function1 function1 = j.f11766m ? (Function1) j.a(I.f8353a) : null;
                    if (function1 != null) {
                        function1.invoke(j.f8355o);
                    }
                }
            } else {
                Function1 function2 = j.f11766m ? (Function1) j.a(I.f8353a) : null;
                if (function2 != null) {
                    function2.invoke(null);
                }
            }
            j.f8354n = zIsFocused;
        }
        G g3 = this.f8344s;
        if (zIsFocused) {
            g3.getClass();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            androidx.compose.ui.node.E.x(g3, new FocusablePinnableContainerNode$retrievePinnableContainer$1(ref$ObjectRef, g3));
            androidx.compose.ui.layout.S s10 = (androidx.compose.ui.layout.S) ref$ObjectRef.element;
            if (s10 != null) {
                a2 = (androidx.compose.foundation.lazy.layout.A) s10;
                a2.a();
            }
            g3.f8349n = a2;
        } else {
            androidx.compose.foundation.lazy.layout.A a10 = g3.f8349n;
            if (a10 != null) {
                a10.b();
            }
            g3.f8349n = null;
        }
        g3.f8350o = zIsFocused;
        this.f8342q.f8351n = zIsFocused;
        this.f8341p = focusStateImpl;
    }

    @Override // androidx.compose.ui.node.InterfaceC0787t
    public final void q(InterfaceC0759p interfaceC0759p) {
        this.f8347v.f9159o = interfaceC0759p;
    }

    @Override // androidx.compose.ui.node.InterfaceC0782n
    public final void u(androidx.compose.ui.node.Y y6) {
        this.f8345t.u(y6);
    }

    @Override // androidx.compose.ui.node.l0
    public final void w0(androidx.compose.ui.semantics.v vVar) {
        this.f8342q.w0(vVar);
    }
}
