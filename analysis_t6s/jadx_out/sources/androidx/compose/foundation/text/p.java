package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.InterfaceC0761s;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC0761s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f9357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9358b;
    public final androidx.compose.ui.text.input.E c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p051dc.a f9359d;

    public p(G g3, int i3, androidx.compose.ui.text.input.E e10, p051dc.a aVar) {
        this.f9357a = g3;
        this.f9358b = i3;
        this.c = e10;
        this.f9359d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.h.b(this.f9357a, pVar.f9357a) && this.f9358b == pVar.f9358b && kotlin.jvm.internal.h.b(this.c, pVar.c) && kotlin.jvm.internal.h.b(this.f9359d, pVar.f9359d);
    }

    public final int hashCode() {
        return this.f9359d.hashCode() + ((this.c.hashCode() + o.c(this.f9358b, this.f9357a.hashCode() * 31, 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final androidx.compose.ui.layout.I t(final androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        long j3;
        if (g3.B(T.a.h(j2)) < T.a.i(j2)) {
            j3 = j2;
        } else {
            j3 = j2;
            j2 = T.a.b(0, j3, Integer.MAX_VALUE, 0, 0, 13);
        }
        final V vC = g3.C(j2);
        final int iMin = Math.min(vC.f11483a, T.a.i(j3));
        return j.S(iMin, vC.f11484b, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.text.HorizontalScrollLayoutModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                androidx.compose.ui.layout.J j9 = j;
                p pVar = this;
                int i3 = pVar.f9358b;
                androidx.compose.ui.text.input.E e10 = pVar.c;
                J j10 = (J) pVar.f9359d.invoke();
                this.f9357a.a(Orientation.Horizontal, AbstractC0498e.k(j9, i3, e10, j10 != null ? j10.f9217a : null, j.getLayoutDirection() == LayoutDirection.Rtl, vC.f11483a), iMin, vC.f11483a);
                U.g(u3, vC, p078fc.b.X(-this.f9357a.f9189a.k()), 0);
            }
        });
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f9357a + ", cursorOffset=" + this.f9358b + ", transformedText=" + this.c + ", textLayoutResultProvider=" + this.f9359d + ')';
    }
}
