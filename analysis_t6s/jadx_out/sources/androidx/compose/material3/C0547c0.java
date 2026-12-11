package androidx.compose.material3;

import androidx.compose.ui.layout.AbstractC0745b;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.C0753j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: renamed from: androidx.compose.material3.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0547c0 implements androidx.compose.ui.layout.H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0547c0 f10119b = new C0547c0(0);
    public static final C0547c0 c = new C0547c0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0547c0 f10120d = new C0547c0(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10121a;

    public /* synthetic */ C0547c0(int i3) {
        this.f10121a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x025e A[PHI: r2 r5
  0x025e: PHI (r2v16 int) = (r2v15 int), (r2v19 int), (r2v19 int) binds: [B:101:0x0279, B:94:0x0253, B:96:0x0259] A[DONT_GENERATE, DONT_INLINE]
  0x025e: PHI (r5v12 int) = (r5v11 int), (r5v18 int), (r5v18 int) binds: [B:101:0x0279, B:94:0x0253, B:96:0x0259] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.ui.layout.H
    public final androidx.compose.ui.layout.I a(androidx.compose.ui.layout.J j, List list, long j2) {
        Object obj;
        Object obj2;
        long j3;
        Object obj3;
        Object obj4;
        int iL;
        int iMax;
        int i3;
        int iP;
        androidx.compose.ui.layout.V vC = null;
        int i10 = 2;
        switch (this.f10121a) {
            case 0:
                int size = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 < size) {
                        obj = list.get(i11);
                        if (!kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj), "leadingIcon")) {
                            i11++;
                        }
                    } else {
                        obj = null;
                    }
                }
                androidx.compose.ui.layout.G g3 = (androidx.compose.ui.layout.G) obj;
                androidx.compose.ui.layout.V vC2 = g3 != null ? g3.C(T.a.b(0, j2, 0, 0, 0, 10)) : null;
                float f10 = u3.f10515b;
                final int i12 = vC2 != null ? vC2.f11483a : 0;
                int i13 = vC2 != null ? vC2.f11484b : 0;
                int size2 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 < size2) {
                        obj2 = list.get(i14);
                        if (!kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj2), "trailingIcon")) {
                            i14++;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                androidx.compose.ui.layout.G g10 = (androidx.compose.ui.layout.G) obj2;
                if (g10 != null) {
                    j3 = j2;
                    vC = g10.C(T.a.b(0, j3, 0, 0, 0, 10));
                } else {
                    j3 = j2;
                }
                int i15 = vC != null ? vC.f11483a : 0;
                int i16 = vC != null ? vC.f11484b : 0;
                int size3 = list.size();
                for (int i17 = 0; i17 < size3; i17++) {
                    androidx.compose.ui.layout.G g11 = (androidx.compose.ui.layout.G) list.get(i17);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g11), AnnotatedPrivateKey.LABEL)) {
                        final androidx.compose.ui.layout.V vC3 = g11.C(kotlin.reflect.full.a.N(-(i12 + i15), 0, 2, j3));
                        int i18 = i12 + vC3.f11483a + i15;
                        final int iMax2 = Math.max(i13, Math.max(vC3.f11484b, i16));
                        final androidx.compose.ui.layout.V v3 = vC2;
                        final int i19 = i16;
                        final androidx.compose.ui.layout.V v8 = vC;
                        final int i20 = i13;
                        return j.S(i18, iMax2, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.ChipKt$ChipContent$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                                invoke((androidx.compose.ui.layout.U) obj5);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u3) {
                                androidx.compose.ui.layout.V v10 = v3;
                                if (v10 != null) {
                                    androidx.compose.ui.layout.U.g(u3, v10, 0, androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (iMax2 - i20) / 2.0f));
                                }
                                androidx.compose.ui.layout.U.g(u3, vC3, i12, 0);
                                androidx.compose.ui.layout.V v11 = v8;
                                if (v11 != null) {
                                    androidx.compose.ui.layout.U.g(u3, v11, i12 + vC3.f11483a, androidx.compose.foundation.text.o.b(1, CropImageView.DEFAULT_ASPECT_RATIO, (iMax2 - i19) / 2.0f));
                                }
                            }
                        });
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 1:
                int iMin = Math.min(T.a.i(j2), j.L(Y2.f10071a));
                int size4 = list.size();
                int i21 = 0;
                while (true) {
                    if (i21 < size4) {
                        obj3 = list.get(i21);
                        if (!kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj3), "action")) {
                            i21++;
                        }
                    } else {
                        obj3 = null;
                    }
                }
                androidx.compose.ui.layout.G g12 = (androidx.compose.ui.layout.G) obj3;
                androidx.compose.ui.layout.V vC4 = g12 != null ? g12.C(j2) : null;
                int size5 = list.size();
                int i22 = 0;
                while (true) {
                    if (i22 < size5) {
                        obj4 = list.get(i22);
                        if (!kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj4), "dismissAction")) {
                            i22++;
                        }
                    } else {
                        obj4 = null;
                    }
                }
                androidx.compose.ui.layout.G g13 = (androidx.compose.ui.layout.G) obj4;
                vC = g13 != null ? g13.C(j2) : null;
                int i23 = vC4 != null ? vC4.f11483a : 0;
                int i24 = vC4 != null ? vC4.f11484b : 0;
                int i25 = vC != null ? vC.f11483a : 0;
                int i26 = vC != null ? vC.f11484b : 0;
                int iL2 = ((iMin - i23) - i25) - (i25 == 0 ? j.L(Y2.f10076g) : 0);
                int iK = T.a.k(j2);
                if (iL2 < iK) {
                    iL2 = iK;
                }
                int size6 = list.size();
                for (int i27 = 0; i27 < size6; i27++) {
                    int i28 = i10;
                    androidx.compose.ui.layout.G g14 = (androidx.compose.ui.layout.G) list.get(i27);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g14), "text")) {
                        int i29 = i24;
                        int i30 = i26;
                        final androidx.compose.ui.layout.V vC5 = g14.C(T.a.b(0, j2, iL2, 0, 0, 9));
                        C0753j c0753j = AbstractC0745b.f11493a;
                        int iP2 = vC5.P(c0753j);
                        if (iP2 == Integer.MIN_VALUE) {
                            throw new IllegalArgumentException("No baselines for text");
                        }
                        int iP3 = vC5.P(AbstractC0745b.f11494b);
                        if (iP3 == Integer.MIN_VALUE) {
                            throw new IllegalArgumentException("No baselines for text");
                        }
                        final int i31 = iMin - i25;
                        final int i32 = i31 - i23;
                        if (iP2 == iP3) {
                            iMax = Math.max(j.L(p285y.Y.f38693i), Math.max(i29, i30));
                            iL = (iMax - vC5.f11484b) / i28;
                            if (vC4 == null || (iP = vC4.P(c0753j)) == Integer.MIN_VALUE) {
                                i3 = 0;
                            } else {
                                i3 = (iP2 + iL) - iP;
                            }
                        } else {
                            iL = j.L(Y2.f10072b) - iP2;
                            iMax = Math.max(j.L(p285y.Y.j), vC5.f11484b + iL);
                            if (vC4 != null) {
                                i3 = (iMax - vC4.f11484b) / i28;
                            } else {
                                i3 = 0;
                            }
                        }
                        final int i33 = i3;
                        final int i34 = iL;
                        final int i35 = vC != null ? (iMax - vC.f11484b) / 2 : 0;
                        final androidx.compose.ui.layout.V v10 = vC4;
                        final androidx.compose.ui.layout.V v11 = vC;
                        return j.S(iMin, iMax, kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                                invoke((androidx.compose.ui.layout.U) obj5);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u3) {
                                androidx.compose.ui.layout.U.g(u3, vC5, 0, i34);
                                androidx.compose.ui.layout.V v12 = v11;
                                if (v12 != null) {
                                    androidx.compose.ui.layout.U.g(u3, v12, i31, i35);
                                }
                                androidx.compose.ui.layout.V v13 = v10;
                                if (v13 != null) {
                                    androidx.compose.ui.layout.U.g(u3, v13, i32, i33);
                                }
                            }
                        });
                    }
                    i10 = i28;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 2:
                int size7 = list.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    androidx.compose.ui.layout.G g15 = (androidx.compose.ui.layout.G) list.get(i36);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g15), "Spacer")) {
                        final androidx.compose.ui.layout.V vC6 = g15.C(T.a.b(0, j2, j.L(p285y.d0.f38781o), 0, 0, 12));
                        ArrayList arrayList = new ArrayList(list.size());
                        int size8 = list.size();
                        for (int i37 = 0; i37 < size8; i37++) {
                            Object obj5 = list.get(i37);
                            if (!kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj5), "Spacer")) {
                                arrayList.add(obj5);
                            }
                        }
                        final ArrayList arrayList2 = new ArrayList(arrayList.size());
                        int size9 = arrayList.size();
                        int iF = 0;
                        while (iF < size9) {
                            iF = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) arrayList.get(iF), T.a.b(0, j2, T.a.i(j2) / 2, 0, 0, 12), arrayList2, iF, 1);
                        }
                        return j.S(T.a.i(j2), T.a.h(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                                invoke((androidx.compose.ui.layout.U) obj6);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u3) {
                                androidx.compose.ui.layout.U.d(u3, arrayList2.get(0), 0, 0);
                                androidx.compose.ui.layout.U.c(arrayList2.get(1), arrayList2.get(0).f11483a, 0, CropImageView.DEFAULT_ASPECT_RATIO);
                                androidx.compose.ui.layout.U.c(vC6, arrayList2.get(0).f11483a - (vC6.f11483a / 2), 0, CropImageView.DEFAULT_ASPECT_RATIO);
                            }
                        });
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            default:
                int size10 = list.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    androidx.compose.ui.layout.G g16 = (androidx.compose.ui.layout.G) list.get(i38);
                    if (kotlin.jvm.internal.h.b(AbstractC0760q.h(g16), "Spacer")) {
                        final androidx.compose.ui.layout.V vC7 = g16.C(T.a.b(0, j2, 0, 0, j.L(p285y.d0.f38781o), 3));
                        ArrayList arrayList3 = new ArrayList(list.size());
                        int size11 = list.size();
                        for (int i39 = 0; i39 < size11; i39++) {
                            Object obj6 = list.get(i39);
                            if (!kotlin.jvm.internal.h.b(AbstractC0760q.h((androidx.compose.ui.layout.G) obj6), "Spacer")) {
                                arrayList3.add(obj6);
                            }
                        }
                        final ArrayList arrayList4 = new ArrayList(arrayList3.size());
                        int size12 = arrayList3.size();
                        int iF2 = 0;
                        while (iF2 < size12) {
                            iF2 = androidx.appcompat.widget.d1.f((androidx.compose.ui.layout.G) arrayList3.get(iF2), T.a.b(0, j2, 0, 0, T.a.h(j2) / 2, 3), arrayList4, iF2, 1);
                        }
                        return j.S(T.a.i(j2), T.a.h(j2), kotlin.collections.E.J(), new Function1() { // from class: androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj7) {
                                invoke((androidx.compose.ui.layout.U) obj7);
                                return kotlin.m.f33901a;
                            }

                            public final void invoke(androidx.compose.ui.layout.U u3) {
                                androidx.compose.ui.layout.U.d(u3, arrayList4.get(0), 0, 0);
                                androidx.compose.ui.layout.U.c(arrayList4.get(1), 0, arrayList4.get(0).f11484b, CropImageView.DEFAULT_ASPECT_RATIO);
                                androidx.compose.ui.layout.U.c(vC7, 0, arrayList4.get(0).f11484b - (vC7.f11484b / 2), CropImageView.DEFAULT_ASPECT_RATIO);
                            }
                        });
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
