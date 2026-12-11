package androidx.compose.animation;

import androidx.appcompat.widget.d1;
import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.InterfaceC0756m;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.animation.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0406l implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0409o f8287a;

    public C0406l(C0409o c0409o) {
        this.f8287a = c0409o;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        int i3;
        Object obj;
        final ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iF = 0;
        while (true) {
            i3 = 1;
            if (iF >= size) {
                break;
            }
            iF = d1.f((androidx.compose.ui.layout.G) list.get(iF), j2, arrayList, iF, 1);
        }
        Object obj2 = null;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i10 = ((V) obj).f11483a;
            int iA0 = kotlin.collections.t.a0(arrayList);
            if (1 <= iA0) {
                int i11 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i11);
                    int i12 = ((V) obj3).f11483a;
                    if (i10 < i12) {
                        obj = obj3;
                        i10 = i12;
                    }
                    if (i11 == iA0) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            obj = null;
        }
        V v3 = (V) obj;
        int i13 = v3 != null ? v3.f11483a : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i14 = ((V) obj2).f11484b;
            int iA1 = kotlin.collections.t.a0(arrayList);
            if (1 <= iA1) {
                while (true) {
                    Object obj4 = arrayList.get(i3);
                    int i15 = ((V) obj4).f11484b;
                    if (i14 < i15) {
                        obj2 = obj4;
                        i14 = i15;
                    }
                    if (i3 == iA1) {
                        break;
                    }
                    i3++;
                }
            }
        }
        V v8 = (V) obj2;
        int i16 = v8 != null ? v8.f11484b : 0;
        this.f8287a.f8291b.setValue(new T.k(F0.a.a(i13, i16)));
        return j.S(i13, i16, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.animation.AnimatedEnterExitMeasurePolicy$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                invoke((U) obj5);
                return kotlin.m.f33901a;
            }

            public final void invoke(U u3) {
                List<V> list2 = arrayList;
                int size2 = list2.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    U.d(u3, list2.get(i17), 0, 0);
                }
            }
        });
    }

    @Override // androidx.compose.ui.layout.H
    public final int b(InterfaceC0756m interfaceC0756m, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((InterfaceC0755l) list.get(0)).B(i3));
            int iA0 = kotlin.collections.t.a0(list);
            int i10 = 1;
            if (1 <= iA0) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((InterfaceC0755l) list.get(i10)).B(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i10 == iA0) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.H
    public final int c(InterfaceC0756m interfaceC0756m, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((InterfaceC0755l) list.get(0)).t(i3));
            int iA0 = kotlin.collections.t.a0(list);
            int i10 = 1;
            if (1 <= iA0) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((InterfaceC0755l) list.get(i10)).t(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i10 == iA0) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.H
    public final int d(InterfaceC0756m interfaceC0756m, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((InterfaceC0755l) list.get(0)).A(i3));
            int iA0 = kotlin.collections.t.a0(list);
            int i10 = 1;
            if (1 <= iA0) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((InterfaceC0755l) list.get(i10)).A(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i10 == iA0) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.H
    public final int e(InterfaceC0756m interfaceC0756m, List list, int i3) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(((InterfaceC0755l) list.get(0)).d(i3));
            int iA0 = kotlin.collections.t.a0(list);
            int i10 = 1;
            if (1 <= iA0) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(((InterfaceC0755l) list.get(i10)).d(i3));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i10 == iA0) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
