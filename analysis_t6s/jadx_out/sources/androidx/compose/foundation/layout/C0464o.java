package androidx.compose.foundation.layout;

import androidx.appcompat.widget.d1;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0464o implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.e f8744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8745b;

    public C0464o(androidx.compose.ui.e eVar, boolean z10) {
        this.f8744a = eVar;
        this.f8745b = z10;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, final List list, long j2) {
        int iK;
        int iJ;
        androidx.compose.ui.layout.V vC;
        if (list.isEmpty()) {
            return j.S(T.a.k(j2), T.a.j(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$1
                public final void invoke(androidx.compose.ui.layout.U u3) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.layout.U) obj);
                    return kotlin.m.f33901a;
                }
            });
        }
        long jB = this.f8745b ? j2 : T.a.b(0, j2, 0, 0, 0, 10);
        if (list.size() == 1) {
            final androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) list.get(0);
            Object objQ = g3.q();
            C0461l c0461l = objQ instanceof C0461l ? (C0461l) objQ : null;
            if (c0461l != null ? c0461l.f8735o : false) {
                iK = T.a.k(j2);
                iJ = T.a.j(j2);
                vC = g3.C(p192p2.d.c(T.a.k(j2), T.a.j(j2)));
            } else {
                vC = g3.C(jB);
                iK = Math.max(T.a.k(j2), vC.f11483a);
                iJ = Math.max(T.a.j(j2), vC.f11484b);
            }
            final int i3 = iJ;
            final int i10 = iK;
            final androidx.compose.ui.layout.V v3 = vC;
            return j.S(i10, i3, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((androidx.compose.ui.layout.U) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(androidx.compose.ui.layout.U u3) {
                    AbstractC0463n.b(u3, v3, g3, j.getLayoutDirection(), i10, i3, this.f8744a);
                }
            });
        }
        final androidx.compose.ui.layout.V[] vArr = new androidx.compose.ui.layout.V[list.size()];
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = T.a.k(j2);
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = T.a.j(j2);
        int size = list.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) list.get(i11);
            Object objQ2 = g10.q();
            C0461l c0461l2 = objQ2 instanceof C0461l ? (C0461l) objQ2 : null;
            if (c0461l2 != null ? c0461l2.f8735o : false) {
                z10 = true;
            } else {
                androidx.compose.ui.layout.V vC2 = g10.C(jB);
                vArr[i11] = vC2;
                ref$IntRef.element = Math.max(ref$IntRef.element, vC2.f11483a);
                ref$IntRef2.element = Math.max(ref$IntRef2.element, vC2.f11484b);
            }
        }
        if (z10) {
            int i12 = ref$IntRef.element;
            int i13 = i12 != Integer.MAX_VALUE ? i12 : 0;
            int i14 = ref$IntRef2.element;
            long jA = kotlin.reflect.full.a.a(i13, i12, i14 != Integer.MAX_VALUE ? i14 : 0, i14);
            int size2 = list.size();
            for (int i15 = 0; i15 < size2; i15++) {
                androidx.compose.ui.layout.G g11 = (androidx.compose.ui.layout.G) list.get(i15);
                Object objQ3 = g11.q();
                C0461l c0461l3 = objQ3 instanceof C0461l ? (C0461l) objQ3 : null;
                if (c0461l3 != null ? c0461l3.f8735o : false) {
                    vArr[i15] = g11.C(jA);
                }
            }
        }
        return j.S(ref$IntRef.element, ref$IntRef2.element, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.U) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(androidx.compose.ui.layout.U u3) {
                androidx.compose.ui.layout.V[] vArr2 = vArr;
                List<androidx.compose.ui.layout.G> list2 = list;
                androidx.compose.ui.layout.J j3 = j;
                Ref$IntRef ref$IntRef3 = ref$IntRef;
                Ref$IntRef ref$IntRef4 = ref$IntRef2;
                C0464o c0464o = this;
                int length = vArr2.length;
                int i16 = 0;
                int i17 = 0;
                while (i16 < length) {
                    androidx.compose.ui.layout.V v8 = vArr2[i16];
                    kotlin.jvm.internal.h.e(v8, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    AbstractC0463n.b(u3, v8, list2.get(i17), j3.getLayoutDirection(), ref$IntRef3.element, ref$IntRef4.element, c0464o.f8744a);
                    i16++;
                    i17++;
                }
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0464o)) {
            return false;
        }
        C0464o c0464o = (C0464o) obj;
        return kotlin.jvm.internal.h.b(this.f8744a, c0464o.f8744a) && this.f8745b == c0464o.f8745b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8745b) + (this.f8744a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb2.append(this.f8744a);
        sb2.append(", propagateMinConstraints=");
        return d1.u(sb2, this.f8745b, ')');
    }
}
