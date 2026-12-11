package androidx.compose.material3;

import androidx.compose.foundation.layout.AbstractC0460k;
import androidx.compose.foundation.layout.C0456g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: renamed from: androidx.compose.material3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0546c implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f10118b;

    public C0546c(float f10, float f11) {
        this.f10117a = f10;
        this.f10118b = f11;
    }

    public static final void f(ArrayList arrayList, Ref$IntRef ref$IntRef, androidx.compose.ui.layout.J j, float f10, ArrayList arrayList2, ArrayList arrayList3, Ref$IntRef ref$IntRef2, ArrayList arrayList4, Ref$IntRef ref$IntRef3, Ref$IntRef ref$IntRef4) {
        if (!arrayList.isEmpty()) {
            ref$IntRef.element = j.L(f10) + ref$IntRef.element;
        }
        arrayList.add(0, kotlin.collections.s.e1(arrayList2));
        arrayList3.add(Integer.valueOf(ref$IntRef2.element));
        arrayList4.add(Integer.valueOf(ref$IntRef.element));
        ref$IntRef.element += ref$IntRef2.element;
        ref$IntRef3.element = Math.max(ref$IntRef3.element, ref$IntRef4.element);
        arrayList2.clear();
        ref$IntRef4.element = 0;
        ref$IntRef2.element = 0;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(final androidx.compose.ui.layout.J j, List list, long j2) {
        androidx.compose.ui.layout.V v3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ArrayList arrayList4 = new ArrayList();
        Ref$IntRef ref$IntRef3 = new Ref$IntRef();
        Ref$IntRef ref$IntRef4 = new Ref$IntRef();
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            androidx.compose.ui.layout.V vC = ((androidx.compose.ui.layout.G) list.get(i3)).C(j2);
            boolean zIsEmpty = arrayList4.isEmpty();
            int i10 = size;
            float f10 = this.f10117a;
            if (zIsEmpty) {
                v3 = vC;
            } else {
                ArrayList arrayList5 = arrayList;
                Ref$IntRef ref$IntRef5 = ref$IntRef2;
                if (j.L(f10) + ref$IntRef3.element + vC.f11483a <= T.a.i(j2)) {
                    arrayList = arrayList5;
                    ref$IntRef2 = ref$IntRef5;
                    v3 = vC;
                } else {
                    ref$IntRef2 = ref$IntRef5;
                    v3 = vC;
                    arrayList = arrayList5;
                    f(arrayList, ref$IntRef2, j, this.f10118b, arrayList4, arrayList2, ref$IntRef4, arrayList3, ref$IntRef, ref$IntRef3);
                }
            }
            if (!arrayList4.isEmpty()) {
                ref$IntRef3.element = j.L(f10) + ref$IntRef3.element;
            }
            arrayList4.add(v3);
            ref$IntRef3.element += v3.f11483a;
            ref$IntRef4.element = Math.max(ref$IntRef4.element, v3.f11484b);
            i3++;
            size = i10;
        }
        if (!arrayList4.isEmpty()) {
            f(arrayList, ref$IntRef2, j, this.f10118b, arrayList4, arrayList2, ref$IntRef4, arrayList3, ref$IntRef, ref$IntRef3);
        }
        final int iMax = Math.max(ref$IntRef.element, T.a.k(j2));
        int iMax2 = Math.max(ref$IntRef2.element, T.a.j(j2));
        final ArrayList arrayList6 = arrayList;
        final float f11 = this.f10117a;
        return j.S(iMax, iMax2, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1$2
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
                List<List<androidx.compose.ui.layout.V>> list2 = arrayList6;
                androidx.compose.ui.layout.J j3 = j;
                float f12 = f11;
                int i11 = iMax;
                List<Integer> list3 = arrayList3;
                int size2 = list2.size();
                int i12 = 0;
                int i13 = 0;
                while (i13 < size2) {
                    List<androidx.compose.ui.layout.V> list4 = list2.get(i13);
                    int size3 = list4.size();
                    int[] iArr = new int[size3];
                    int i14 = i12;
                    while (i14 < size3) {
                        iArr[i14] = list4.get(i14).f11483a + (i14 < kotlin.collections.t.a0(list4) ? j3.L(f12) : i12);
                        i14++;
                    }
                    C0456g c0456g = AbstractC0460k.f8724b;
                    int[] iArr2 = new int[size3];
                    for (int i15 = i12; i15 < size3; i15++) {
                        iArr2[i15] = i12;
                    }
                    c0456g.b(j3, i11, iArr, j3.getLayoutDirection(), iArr2);
                    int size4 = list4.size();
                    for (int i16 = i12; i16 < size4; i16++) {
                        androidx.compose.ui.layout.U.d(u3, list4.get(i16), iArr2[i16], list3.get(i13).intValue());
                    }
                    i13++;
                    i12 = 0;
                }
            }
        });
    }
}
