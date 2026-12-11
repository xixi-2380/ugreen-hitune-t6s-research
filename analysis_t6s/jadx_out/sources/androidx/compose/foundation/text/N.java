package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.InterfaceC0761s;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N implements InterfaceC0761s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f9225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9226b;
    public final androidx.compose.ui.text.input.E c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p051dc.a f9227d;

    public N(G g3, int i3, androidx.compose.ui.text.input.E e10, p051dc.a aVar) {
        this.f9225a = g3;
        this.f9226b = i3;
        this.c = e10;
        this.f9227d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n6 = (N) obj;
        return kotlin.jvm.internal.h.b(this.f9225a, n6.f9225a) && this.f9226b == n6.f9226b && kotlin.jvm.internal.h.b(this.c, n6.c) && kotlin.jvm.internal.h.b(this.f9227d, n6.f9227d);
    }

    public final int hashCode() {
        return this.f9227d.hashCode() + ((this.c.hashCode() + o.c(this.f9226b, this.f9225a.hashCode() * 31, 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.InterfaceC0761s
    public final androidx.compose.ui.layout.I t(final androidx.compose.ui.layout.J j, androidx.compose.ui.layout.G g3, long j2) {
        final V vC = g3.C(T.a.b(0, j2, 0, 0, Integer.MAX_VALUE, 7));
        final int iMin = Math.min(vC.f11484b, T.a.h(j2));
        return j.S(vC.f11483a, iMin, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.text.VerticalScrollLayoutModifier$measure$1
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
                androidx.compose.ui.layout.J j3 = j;
                N n6 = this;
                int i3 = n6.f9226b;
                androidx.compose.ui.text.input.E e10 = n6.c;
                J j9 = (J) n6.f9227d.invoke();
                this.f9225a.a(Orientation.Vertical, AbstractC0498e.k(j3, i3, e10, j9 != null ? j9.f9217a : null, false, vC.f11483a), iMin, vC.f11484b);
                U.g(u3, vC, 0, p078fc.b.X(-this.f9225a.f9189a.k()));
            }
        });
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f9225a + ", cursorOffset=" + this.f9226b + ", transformedText=" + this.c + ", textLayoutResultProvider=" + this.f9227d + ')';
    }
}
