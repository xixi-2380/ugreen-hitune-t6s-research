package androidx.compose.animation;

import androidx.compose.ui.layout.InterfaceC0755l;
import androidx.compose.ui.layout.InterfaceC0756m;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.V;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.animation.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0399e implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0405k f8278a;

    public C0399e(C0405k c0405k) {
        this.f8278a = c0405k;
    }

    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        V v3;
        V v8;
        int i3;
        int size = list.size();
        final V[] vArr = new V[size];
        int size2 = list.size();
        int i10 = 0;
        while (true) {
            v3 = null;
            if (i10 >= size2) {
                break;
            }
            androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) list.get(i10);
            Object objQ = g3.q();
            C0403i c0403i = objQ instanceof C0403i ? (C0403i) objQ : null;
            if (c0403i != null && c0403i.f8280a) {
                vArr[i10] = g3.C(j2);
            }
            i10++;
        }
        int size3 = list.size();
        for (int i11 = 0; i11 < size3; i11++) {
            androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) list.get(i11);
            if (vArr[i11] == null) {
                vArr[i11] = g10.C(j2);
            }
        }
        if (size == 0) {
            v8 = null;
        } else {
            v8 = vArr[0];
            int i12 = size - 1;
            if (i12 != 0) {
                int i13 = v8 != null ? v8.f11483a : 0;
                p119ic.i iVar = new p119ic.i(1, i12, 1);
                int i14 = iVar.f31154b;
                int i15 = iVar.c;
                boolean z10 = i15 <= 0 ? 1 >= i14 : 1 <= i14;
                int i16 = z10 ? 1 : i14;
                while (z10) {
                    if (i16 != i14) {
                        i16 += i15;
                        z10 = z10;
                    } else {
                        if (!z10) {
                            throw new NoSuchElementException();
                        }
                        z10 = false;
                        i16 = i16;
                    }
                    V v10 = vArr[i16];
                    int i17 = v10 != null ? v10.f11483a : 0;
                    if (i13 < i17) {
                        v8 = v10;
                        i13 = i17;
                    }
                }
            }
        }
        final int i18 = v8 != null ? v8.f11483a : 0;
        if (size != 0) {
            v3 = vArr[0];
            int i19 = size - 1;
            if (i19 != 0) {
                int i20 = v3 != null ? v3.f11484b : 0;
                p119ic.i iVar2 = new p119ic.i(1, i19, 1);
                int i21 = iVar2.f31154b;
                int i22 = iVar2.c;
                boolean z11 = i22 <= 0 ? 1 >= i21 : 1 <= i21;
                int i23 = z11 ? 1 : i21;
                while (z11) {
                    if (i23 != i21) {
                        i3 = i23 + i22;
                        z11 = z11;
                    } else {
                        if (!z11) {
                            throw new NoSuchElementException();
                        }
                        z11 = false;
                        i3 = i23;
                    }
                    V v11 = vArr[i23];
                    int i24 = v11 != null ? v11.f11484b : 0;
                    if (i20 < i24) {
                        v3 = v11;
                        i20 = i24;
                    }
                    i23 = i3;
                }
            }
        }
        final int i25 = v3 != null ? v3.f11484b : 0;
        this.f8278a.c.setValue(new T.k(F0.a.a(i18, i25)));
        return j.S(i18, i25, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3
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
                V[] vArr2 = vArr;
                C0399e c0399e = this;
                int i26 = i18;
                int i27 = i25;
                for (V v12 : vArr2) {
                    if (v12 != null) {
                        long jA = ((androidx.compose.ui.i) c0399e.f8278a.f8284b).a(F0.a.a(v12.f11483a, v12.f11484b), F0.a.a(i26, i27), LayoutDirection.Ltr);
                        int i28 = T.i.c;
                        U.d(u3, v12, (int) (jA >> 32), (int) (jA & 4294967295L));
                    }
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
