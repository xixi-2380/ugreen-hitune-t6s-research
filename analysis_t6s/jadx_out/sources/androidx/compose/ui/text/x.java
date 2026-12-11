package androidx.compose.ui.text;

import B4.C0165e;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.unit.LayoutDirection;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static C0846b a(String str, B b10, long j, T.b bVar, androidx.compose.ui.text.font.j jVar, EmptyList emptyList, int i3, int i10) {
        if ((i10 & 32) != 0) {
            emptyList = EmptyList.INSTANCE;
        }
        return new C0846b(new androidx.compose.ui.text.platform.c(str, b10, emptyList, EmptyList.INSTANCE, jVar, bVar), i3, false, j);
    }

    public static final long b(int i3, int i10) {
        if (i3 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i3 + ", end: " + i10 + ']').toString());
        }
        if (i10 >= 0) {
            long j = (((long) i10) & 4294967295L) | (((long) i3) << 32);
            int i11 = A.c;
            return j;
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i3 + ", end: " + i10 + ']').toString());
    }

    public static final String c(String str, S.a aVar) {
        C0165e c0165e = aVar.f4607a;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb2.append((Object) (Character.isLowerCase(cCharAt) ? F0.a.f0(cCharAt, (Locale) c0165e.f234b) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        kotlin.jvm.internal.h.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public static final long d(int i3, long j) {
        int i10 = A.c;
        int i11 = (int) (j >> 32);
        int iP = p000a.a.p(i11, 0, i3);
        int i12 = (int) (4294967295L & j);
        int iP2 = p000a.a.p(i12, 0, i3);
        return (iP == i11 && iP2 == i12) ? j : b(iP, iP2);
    }

    public static final String e(String str, S.a aVar) {
        C0165e c0165e = aVar.f4607a;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = str.charAt(0);
        Locale locale = (Locale) c0165e.f234b;
        kotlin.jvm.internal.h.g(locale, "locale");
        String strValueOf = String.valueOf(cCharAt);
        kotlin.jvm.internal.h.e(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String lowerCase = strValueOf.toLowerCase(locale);
        kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
        sb2.append((Object) lowerCase);
        String strSubstring = str.substring(1);
        kotlin.jvm.internal.h.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public static final int f(int i3, List list) {
        byte b10;
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            k kVar = (k) list.get(i11);
            if (kVar.f12355b > i3) {
                b10 = 1;
            } else {
                b10 = kVar.c <= i3 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int g(int i3, List list) {
        byte b10;
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            k kVar = (k) list.get(i11);
            if (kVar.f12356d > i3) {
                b10 = 1;
            } else {
                b10 = kVar.f12357e <= i3 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int h(ArrayList arrayList, float f10) {
        byte b10;
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i10 = (i3 + size) >>> 1;
            k kVar = (k) arrayList.get(i10);
            if (kVar.f12358f > f10) {
                b10 = 1;
            } else {
                b10 = kVar.f12359g <= f10 ? (byte) -1 : (byte) 0;
            }
            if (b10 < 0) {
                i3 = i10 + 1;
            } else {
                if (b10 <= 0) {
                    return i10;
                }
                size = i10 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final void i(ArrayList arrayList, long j, Function1 function1) {
        int size = arrayList.size();
        for (int iF = f(A.f(j), arrayList); iF < size; iF++) {
            k kVar = (k) arrayList.get(iF);
            if (kVar.f12355b >= A.e(j)) {
                return;
            }
            if (kVar.f12355b != kVar.c) {
                function1.invoke(kVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[SYNTHETIC] */
    public static void j(InterfaceC0735s interfaceC0735s, z zVar) throws Throwable {
        InterfaceC0735s interfaceC0735s2;
        Throwable th;
        boolean zD = zVar.d();
        i iVar = zVar.f12469b;
        y yVar = zVar.f12468a;
        boolean z10 = zD && yVar.f12464f != 3;
        if (z10) {
            long j = zVar.c;
            F.d dVarC = p000a.b.c(F.c.f1550b, com.bumptech.glide.d.a((int) (j >> 32), (int) (j & 4294967295L)));
            interfaceC0735s.m();
            InterfaceC0735s.d(interfaceC0735s, dVarC);
        }
        v vVar = yVar.f12461b.f12170a;
        androidx.compose.ui.text.style.i iVar2 = vVar.f12452m;
        androidx.compose.ui.text.style.m mVar = vVar.f12443a;
        if (iVar2 == null) {
            iVar2 = androidx.compose.ui.text.style.i.f12414b;
        }
        androidx.compose.ui.text.style.i iVar3 = iVar2;
        V v3 = vVar.f12453n;
        if (v3 == null) {
            v3 = V.f11146d;
        }
        V v8 = v3;
        G.f fVar = vVar.f12455p;
        if (fVar == null) {
            fVar = G.h.f2096a;
        }
        G.f fVar2 = fVar;
        try {
            AbstractC0734q abstractC0734qD = mVar.d();
            androidx.compose.ui.text.style.l lVar = androidx.compose.ui.text.style.l.f12418a;
            try {
                if (abstractC0734qD == null) {
                    long jB = mVar != lVar ? mVar.b() : C0737u.f11260b;
                    interfaceC0735s2 = interfaceC0735s;
                    try {
                        i.c(iVar, interfaceC0735s2, jB, v8, iVar3, fVar2);
                        if (z10) {
                            interfaceC0735s2.h();
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        if (!z10) {
                            throw th;
                        }
                        interfaceC0735s2.h();
                        throw th;
                    }
                }
                float fA = mVar != lVar ? mVar.a() : 1.0f;
                interfaceC0735s2 = interfaceC0735s;
                try {
                    i.d(iVar, interfaceC0735s2, abstractC0734qD, fA, v8, iVar3, fVar2);
                    interfaceC0735s2 = interfaceC0735s2;
                    if (z10) {
                        interfaceC0735s2.h();
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z10) {
                        throw th;
                    }
                    interfaceC0735s2.h();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                interfaceC0735s2 = interfaceC0735s;
            }
        } catch (Throwable th5) {
            th = th5;
            interfaceC0735s2 = interfaceC0735s;
        }
        if (!z10) {
            throw th;
        }
        interfaceC0735s2.h();
        throw th;
    }

    public static final B k(B b10, LayoutDirection layoutDirection) {
        v vVar = b10.f12170a;
        int i3 = w.f12459e;
        androidx.compose.ui.text.style.m mVar = vVar.f12443a;
        long j = vVar.f12449h;
        SpanStyleKt$resolveSpanStyleDefaults$1 spanStyleKt$resolveSpanStyleDefaults$1 = new p051dc.a() { // from class: androidx.compose.ui.text.SpanStyleKt$resolveSpanStyleDefaults$1
            @Override // p051dc.a
            public final androidx.compose.ui.text.style.m invoke() {
                long j2 = w.f12458d;
                return j2 != C0737u.f11263f ? new androidx.compose.ui.text.style.c(j2) : androidx.compose.ui.text.style.l.f12418a;
            }
        };
        if (mVar.equals(androidx.compose.ui.text.style.l.f12418a)) {
            mVar = (androidx.compose.ui.text.style.m) spanStyleKt$resolveSpanStyleDefaults$1.invoke();
        }
        androidx.compose.ui.text.style.m mVar2 = mVar;
        long j2 = vVar.f12444b;
        if (G2.a.B(j2)) {
            j2 = w.f12456a;
        }
        androidx.compose.ui.text.font.s sVar = vVar.c;
        if (sVar == null) {
            sVar = androidx.compose.ui.text.font.s.c;
        }
        androidx.compose.ui.text.font.s sVar2 = sVar;
        androidx.compose.ui.text.font.p pVar = vVar.f12445d;
        androidx.compose.ui.text.font.p pVar2 = new androidx.compose.ui.text.font.p(pVar != null ? pVar.f12263a : 0);
        androidx.compose.ui.text.font.q qVar = vVar.f12446e;
        androidx.compose.ui.text.font.q qVar2 = new androidx.compose.ui.text.font.q(qVar != null ? qVar.f12264a : 1);
        androidx.compose.ui.text.font.k kVar = vVar.f12447f;
        if (kVar == null) {
            kVar = androidx.compose.ui.text.font.k.f12252a;
        }
        androidx.compose.ui.text.font.k kVar2 = kVar;
        String str = vVar.f12448g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (G2.a.B(j)) {
            j = w.f12457b;
        }
        long j3 = j;
        androidx.compose.ui.text.style.a aVar = vVar.f12450i;
        androidx.compose.ui.text.style.a aVar2 = new androidx.compose.ui.text.style.a(aVar != null ? aVar.f12402a : CropImageView.DEFAULT_ASPECT_RATIO);
        androidx.compose.ui.text.style.n nVar = vVar.j;
        if (nVar == null) {
            nVar = androidx.compose.ui.text.style.n.c;
        }
        androidx.compose.ui.text.style.n nVar2 = nVar;
        S.b bVarR = vVar.k;
        if (bVarR == null) {
            bVarR = S.c.f4610a.r();
        }
        S.b bVar = bVarR;
        long j9 = vVar.f12451l;
        if (j9 == C0737u.f11263f) {
            j9 = w.c;
        }
        long j10 = j9;
        androidx.compose.ui.text.style.i iVar = vVar.f12452m;
        if (iVar == null) {
            iVar = androidx.compose.ui.text.style.i.f12414b;
        }
        androidx.compose.ui.text.style.i iVar2 = iVar;
        V v3 = vVar.f12453n;
        if (v3 == null) {
            v3 = V.f11146d;
        }
        V v8 = v3;
        q qVar3 = vVar.f12454o;
        G.f fVar = vVar.f12455p;
        if (fVar == null) {
            fVar = G.h.f2096a;
        }
        v vVar2 = new v(mVar2, j2, sVar2, pVar2, qVar2, kVar2, str2, j3, aVar2, nVar2, bVar, j10, iVar2, v8, qVar3, fVar);
        n nVar3 = b10.f12171b;
        int i10 = o.f12371b;
        int i11 = nVar3.f12362a;
        long j11 = nVar3.c;
        int i12 = 5;
        if (i11 == Integer.MIN_VALUE) {
            i11 = 5;
        }
        int i13 = nVar3.f12363b;
        if (i13 == 3) {
            int i14 = C.f12172a[layoutDirection.ordinal()];
            if (i14 == 1) {
                i12 = 4;
            } else if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (i13 == Integer.MIN_VALUE) {
            int i15 = C.f12172a[layoutDirection.ordinal()];
            if (i15 == 1) {
                i12 = 1;
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i12 = 2;
            }
        } else {
            i12 = i13;
        }
        if (G2.a.B(j11)) {
            j11 = o.f12370a;
        }
        androidx.compose.ui.text.style.o oVar = nVar3.f12364d;
        if (oVar == null) {
            oVar = androidx.compose.ui.text.style.o.c;
        }
        androidx.compose.ui.text.style.o oVar2 = oVar;
        p pVar3 = nVar3.f12365e;
        androidx.compose.ui.text.style.g gVar = nVar3.f12366f;
        int i16 = nVar3.f12367g;
        if (i16 == 0) {
            i16 = androidx.compose.ui.text.style.e.f12407b;
        }
        int i17 = i16;
        int i18 = nVar3.f12368h;
        int i19 = i18 == Integer.MIN_VALUE ? 1 : i18;
        androidx.compose.ui.text.style.p pVar4 = nVar3.f12369i;
        if (pVar4 == null) {
            pVar4 = androidx.compose.ui.text.style.p.c;
        }
        return new B(vVar2, new n(i11, i12, j11, oVar2, pVar3, gVar, i17, i19, pVar4), b10.c);
    }
}
