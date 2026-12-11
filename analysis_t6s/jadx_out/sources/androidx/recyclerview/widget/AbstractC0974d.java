package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0974d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ExecutorService f13457b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f13456a = new Object();
    public static final C1000q c = new C1000q(0);

    public static C1003s e(AbstractC0974d abstractC0974d) {
        int i3;
        C1009v c1009v;
        int i10;
        C1007u c1007u;
        r rVar;
        int i11;
        int i12;
        C1009v c1009v2;
        C1009v c1009v3;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iK = abstractC0974d.k();
        int iJ = abstractC0974d.j();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C1007u c1007u2 = new C1007u();
        int i20 = 0;
        c1007u2.f13539a = 0;
        c1007u2.f13540b = iK;
        c1007u2.c = 0;
        c1007u2.f13541d = iJ;
        arrayList2.add(c1007u2);
        int i21 = iK + iJ;
        int i22 = 1;
        int i23 = (((i21 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i23];
        int i24 = i23 / 2;
        int[] iArr2 = new int[i23];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C1007u c1007u3 = (C1007u) arrayList2.remove(arrayList2.size() - i22);
            if (c1007u3.b() >= i22 && c1007u3.a() >= i22) {
                int iA = ((c1007u3.a() + c1007u3.b()) + i22) / 2;
                int i25 = i22 + i24;
                iArr[i25] = c1007u3.f13539a;
                iArr2[i25] = c1007u3.f13540b;
                int i26 = i20;
                while (true) {
                    if (i26 >= iA) {
                        i3 = i24;
                        c1009v = null;
                        break;
                    }
                    int i27 = Math.abs(c1007u3.b() - c1007u3.a()) % 2 == i22 ? i22 : i20;
                    int iB = c1007u3.b() - c1007u3.a();
                    int i28 = -i26;
                    int i29 = i28;
                    while (true) {
                        if (i29 > i26) {
                            i11 = i20;
                            i3 = i24;
                            i12 = iA;
                            c1009v2 = null;
                            break;
                        }
                        if (i29 == i28 || (i29 != i26 && iArr[i29 + 1 + i24] > iArr[(i29 - 1) + i24])) {
                            i17 = iArr[i29 + 1 + i24];
                            i18 = i17;
                        } else {
                            i17 = iArr[(i29 - 1) + i24];
                            i18 = i17 + 1;
                        }
                        i3 = i24;
                        int i30 = ((i18 - c1007u3.f13539a) + c1007u3.c) - i29;
                        int i31 = (i26 == 0 || i18 != i17) ? i30 : i30 - 1;
                        int i32 = i29;
                        int i33 = i30;
                        int i34 = i18;
                        i12 = iA;
                        while (i34 < c1007u3.f13540b && i33 < c1007u3.f13541d && abstractC0974d.c(i34, i33)) {
                            i34++;
                            i33++;
                        }
                        iArr[i32 + i3] = i34;
                        if (i27 != 0) {
                            int i35 = iB - i32;
                            i19 = i27;
                            if (i35 >= i28 + 1 && i35 <= i26 - 1 && iArr2[i35 + i3] <= i34) {
                                c1009v2 = new C1009v();
                                c1009v2.f13542a = i17;
                                c1009v2.f13543b = i31;
                                c1009v2.c = i34;
                                c1009v2.f13544d = i33;
                                i11 = 0;
                                c1009v2.f13545e = false;
                                break;
                            }
                        } else {
                            i19 = i27;
                        }
                        i29 = i32 + 2;
                        i20 = 0;
                        i24 = i3;
                        iA = i12;
                        i27 = i19;
                    }
                    if (c1009v2 != null) {
                        c1009v = c1009v2;
                        break;
                    }
                    int i36 = (c1007u3.b() - c1007u3.a()) % 2 == 0 ? 1 : i11;
                    int iB2 = c1007u3.b() - c1007u3.a();
                    int i37 = i28;
                    while (true) {
                        if (i37 > i26) {
                            c1009v3 = null;
                            break;
                        }
                        if (i37 == i28 || (i37 != i26 && iArr2[i37 + 1 + i3] < iArr2[(i37 - 1) + i3])) {
                            i13 = iArr2[i37 + 1 + i3];
                            i14 = i13;
                        } else {
                            i13 = iArr2[(i37 - 1) + i3];
                            i14 = i13 - 1;
                        }
                        int i38 = c1007u3.f13541d - ((c1007u3.f13540b - i14) - i37);
                        int i39 = (i26 == 0 || i14 != i13) ? i38 : i38 + 1;
                        int i40 = i36;
                        while (true) {
                            if (i14 > c1007u3.f13539a && i38 > c1007u3.c) {
                                i15 = iB2;
                                if (!abstractC0974d.c(i14 - 1, i38 - 1)) {
                                    break;
                                }
                                i14--;
                                i38--;
                                iB2 = i15;
                            } else {
                                i15 = iB2;
                                break;
                            }
                        }
                        iArr2[i37 + i3] = i14;
                        if (i40 != 0 && (i16 = i15 - i37) >= i28 && i16 <= i26 && iArr[i16 + i3] >= i14) {
                            c1009v3 = new C1009v();
                            c1009v3.f13542a = i14;
                            c1009v3.f13543b = i38;
                            c1009v3.c = i13;
                            c1009v3.f13544d = i39;
                            c1009v3.f13545e = true;
                            break;
                        }
                        i37 += 2;
                        i36 = i40;
                        iB2 = i15;
                    }
                    if (c1009v3 != null) {
                        c1009v = c1009v3;
                        break;
                    }
                    i26++;
                    i24 = i3;
                    iA = i12;
                    i22 = 1;
                    i20 = 0;
                }
            } else {
                i3 = i24;
                c1009v = null;
                break;
            }
            if (c1009v != null) {
                if (c1009v.a() > 0) {
                    int i41 = c1009v.f13544d;
                    int i42 = c1009v.f13543b;
                    int i43 = i41 - i42;
                    int i44 = c1009v.c;
                    int i45 = c1009v.f13542a;
                    int i46 = i44 - i45;
                    if (i43 == i46) {
                        rVar = new r(i45, i42, i46);
                    } else if (c1009v.f13545e) {
                        rVar = new r(i45, i42, c1009v.a());
                    } else {
                        rVar = i43 > i46 ? new r(i45, i42 + 1, c1009v.a()) : new r(i45 + 1, i42, c1009v.a());
                    }
                    arrayList.add(rVar);
                }
                if (arrayList3.isEmpty()) {
                    c1007u = new C1007u();
                    i10 = 1;
                } else {
                    i10 = 1;
                    c1007u = (C1007u) arrayList3.remove(arrayList3.size() - 1);
                }
                c1007u.f13539a = c1007u3.f13539a;
                c1007u.c = c1007u3.c;
                c1007u.f13540b = c1009v.f13542a;
                c1007u.f13541d = c1009v.f13543b;
                arrayList2.add(c1007u);
                c1007u3.f13540b = c1007u3.f13540b;
                c1007u3.f13541d = c1007u3.f13541d;
                c1007u3.f13539a = c1009v.c;
                c1007u3.c = c1009v.f13544d;
                arrayList2.add(c1007u3);
            } else {
                i10 = 1;
                arrayList3.add(c1007u3);
            }
            i24 = i3;
            i22 = i10;
            i20 = 0;
        }
        Collections.sort(arrayList, c);
        return new C1003s(abstractC0974d, arrayList, iArr, iArr2);
    }

    public static int f(I0 i3, AbstractC0969a0 abstractC0969a0, View view, View view2, AbstractC1004s0 abstractC1004s0, boolean z10) {
        if (abstractC1004s0.getChildCount() == 0 || i3.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(abstractC1004s0.getPosition(view) - abstractC1004s0.getPosition(view2)) + 1;
        }
        return Math.min(abstractC0969a0.l(), abstractC0969a0.b(view2) - abstractC0969a0.e(view));
    }

    public static int g(I0 i3, AbstractC0969a0 abstractC0969a0, View view, View view2, AbstractC1004s0 abstractC1004s0, boolean z10, boolean z11) {
        if (abstractC1004s0.getChildCount() == 0 || i3.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (i3.b() - Math.max(abstractC1004s0.getPosition(view), abstractC1004s0.getPosition(view2))) - 1) : Math.max(0, Math.min(abstractC1004s0.getPosition(view), abstractC1004s0.getPosition(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(abstractC0969a0.b(view2) - abstractC0969a0.e(view)) / (Math.abs(abstractC1004s0.getPosition(view) - abstractC1004s0.getPosition(view2)) + 1))) + (abstractC0969a0.k() - abstractC0969a0.e(view)));
        }
        return iMax;
    }

    public static int h(I0 i3, AbstractC0969a0 abstractC0969a0, View view, View view2, AbstractC1004s0 abstractC1004s0, boolean z10) {
        if (abstractC1004s0.getChildCount() == 0 || i3.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return i3.b();
        }
        return (int) (((abstractC0969a0.b(view2) - abstractC0969a0.e(view)) / (Math.abs(abstractC1004s0.getPosition(view) - abstractC1004s0.getPosition(view2)) + 1)) * i3.b());
    }

    public abstract boolean a(int i3, int i10);

    public abstract boolean b(Object obj, Object obj2);

    public abstract boolean c(int i3, int i10);

    public abstract boolean d(Object obj, Object obj2);

    public abstract int j();

    public abstract int k();

    public void i(int i3, int i10) {
    }
}
