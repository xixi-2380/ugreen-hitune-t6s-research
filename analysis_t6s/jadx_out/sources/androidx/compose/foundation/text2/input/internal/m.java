package androidx.compose.foundation.text2.input.internal;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0682i0;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.node.E;
import androidx.compose.ui.node.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends androidx.compose.ui.o implements a0, androidx.compose.ui.focus.d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.compose.foundation.text2.input.o f9608n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function1 f9609o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f9610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.compose.ui.text.input.w f9611q;

    public m(androidx.compose.foundation.text2.input.o oVar, Function1 function1) {
        this.f9608n = oVar;
        this.f9609o = function1;
    }

    @Override // androidx.compose.ui.o
    public final void F0() {
        M0(false);
    }

    @Override // androidx.compose.ui.focus.d
    public final void H(FocusStateImpl focusStateImpl) {
        if (this.f9610p && !focusStateImpl.isFocused()) {
            androidx.compose.ui.text.input.w wVar = this.f9611q;
            if (wVar != null) {
                O0(wVar);
            }
            this.f9611q = null;
        }
        this.f9610p = focusStateImpl.isFocused();
    }

    @Override // androidx.compose.ui.node.a0
    public final void J() {
        M0(true);
    }

    public final void M0(boolean z10) {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        E.x(this, new p051dc.a() { // from class: androidx.compose.foundation.text2.input.internal.StateSyncingModifierNode$observeTextState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m165invoke();
                return kotlin.m.f33901a;
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.foundation.text2.input.i] */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m165invoke() {
                ref$ObjectRef.element = this.f9608n.b();
            }
        });
        if (z10) {
            T t3 = ref$ObjectRef.element;
            if (t3 == 0) {
                kotlin.jvm.internal.h.n("text");
                throw null;
            }
            String string = ((androidx.compose.foundation.text2.input.j) ((androidx.compose.foundation.text2.input.i) t3)).f9708a.toString();
            T t8 = ref$ObjectRef.element;
            if (t8 == 0) {
                kotlin.jvm.internal.h.n("text");
                throw null;
            }
            androidx.compose.foundation.text2.input.j jVar = (androidx.compose.foundation.text2.input.j) ((androidx.compose.foundation.text2.input.i) t8);
            this.f9609o.invoke(new androidx.compose.ui.text.input.w(string, jVar.f9709b, jVar.c));
        }
    }

    public final void O0(androidx.compose.ui.text.input.w wVar) {
        int i3;
        int i10;
        int i11;
        int i12;
        androidx.compose.foundation.text2.input.o oVar = this.f9608n;
        androidx.compose.foundation.text2.input.h hVar = new androidx.compose.foundation.text2.input.h(oVar.b(), null);
        String str = wVar.f12344a.f12237a;
        l lVar = hVar.f9548a;
        int length = lVar.length();
        int length2 = str.length();
        if (lVar.length() <= 0 || str.length() <= 0) {
            i3 = 0;
            i10 = 0;
            i11 = length;
            i12 = length2;
        } else {
            boolean z10 = false;
            int i13 = 0;
            i10 = 0;
            boolean z11 = false;
            while (true) {
                if (!z10) {
                    if (lVar.charAt(i13) == str.charAt(i10)) {
                        i13++;
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                if (!z11) {
                    if (lVar.charAt(length - 1) == str.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z11 = true;
                    }
                }
                if (i13 >= length || i10 >= length2 || (z10 && z11)) {
                    break;
                }
            }
            i3 = i13;
            i12 = length2;
            i11 = length;
        }
        if (i3 < i11 || i10 < i12) {
            if (i3 > i11) {
                throw new IllegalArgumentException(d1.k(i3, i11, "Expected start=", " <= end=").toString());
            }
            if (i10 > i12) {
                throw new IllegalArgumentException(d1.k(i10, i12, "Expected textStart=", " <= textEnd=").toString());
            }
            hVar.b(i3, i11, i12 - i10);
            lVar.a(i3, i11, str, i10, i12);
        }
        boolean z12 = hVar.a().g() > 0;
        boolean zB = androidx.compose.ui.text.A.b(hVar.c, oVar.f9713b.e());
        if (z12 || !zB) {
            oVar.e(new androidx.compose.foundation.text2.input.j(lVar.toString(), hVar.c, null));
        }
        X1.b bVar = oVar.f9712a;
        ((C0682i0) bVar.c).setValue(null);
        B5.b bVar2 = (B5.b) bVar.f5600b;
        ((androidx.compose.runtime.snapshots.p) bVar2.f320b).clear();
        ((androidx.compose.runtime.snapshots.p) bVar2.c).clear();
    }
}
