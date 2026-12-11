package androidx.compose.ui.text.platform.extensions;

import F.c;
import G.f;
import Q.e;
import Q.j;
import T.m;
import T.n;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0737u;
import androidx.compose.ui.graphics.U;
import androidx.compose.ui.graphics.V;
import androidx.compose.ui.graphics.Y;
import androidx.compose.ui.text.B;
import androidx.compose.ui.text.C0849e;
import androidx.compose.ui.text.font.k;
import androidx.compose.ui.text.font.q;
import androidx.compose.ui.text.font.s;
import androidx.compose.ui.text.g;
import androidx.compose.ui.text.style.i;
import androidx.compose.ui.text.v;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p051dc.o;
import p051dc.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final float a(long j, float f10, T.b bVar) {
        float fC;
        long jB = m.b(j);
        if (n.a(jB, 4294967296L)) {
            if (bVar.i0() <= 1.05d) {
                return bVar.O(j);
            }
            fC = m.c(j) / m.c(bVar.z(f10));
        } else {
            if (!n.a(jB, 8589934592L)) {
                return Float.NaN;
            }
            fC = m.c(j);
        }
        return fC * f10;
    }

    public static final void b(Spannable spannable, long j, int i3, int i10) {
        if (j != C0737u.f11263f) {
            spannable.setSpan(new ForegroundColorSpan(C.s(j)), i3, i10, 33);
        }
    }

    public static final void c(Spannable spannable, long j, T.b bVar, int i3, int i10) {
        long jB = m.b(j);
        if (n.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(p078fc.b.X(bVar.O(j)), false), i3, i10, 33);
        } else if (n.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(m.c(j)), i3, i10, 33);
        }
    }

    public static final void d(final Spannable spannable, B b10, List list, T.b bVar, final p pVar) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        int i3 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            Object obj2 = ((C0849e) obj).f12234a;
            v vVar = (v) obj2;
            if (vVar.f12447f != null || vVar.f12445d != null || vVar.c != null || ((v) obj2).f12446e != null) {
                arrayList2.add(obj);
            }
        }
        v vVar2 = b10.f12170a;
        k kVar = vVar2.f12447f;
        v vVar3 = (kVar == null && vVar2.f12445d == null && vVar2.c == null && vVar2.f12446e == null) ? null : new v(0L, 0L, vVar2.c, vVar2.f12445d, vVar2.f12446e, kVar, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.n) null, (S.b) null, 0L, (i) null, (V) null, 65475);
        o oVar = new o() { // from class: androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt$setFontAttributes$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // p051dc.o
            public /* bridge */ /* synthetic */ Object invoke(Object obj3, Object obj4, Object obj5) {
                invoke((v) obj3, ((Number) obj4).intValue(), ((Number) obj5).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(v vVar4, int i11, int i12) {
                Spannable spannable2 = spannable;
                p pVar2 = pVar;
                k kVar2 = vVar4.f12447f;
                s sVar = vVar4.c;
                if (sVar == null) {
                    sVar = s.c;
                }
                androidx.compose.ui.text.font.p pVar3 = vVar4.f12445d;
                androidx.compose.ui.text.font.p pVar4 = new androidx.compose.ui.text.font.p(pVar3 != null ? pVar3.f12263a : 0);
                q qVar = vVar4.f12446e;
                spannable2.setSpan(new Q.b((Typeface) pVar2.invoke(kVar2, sVar, pVar4, new q(qVar != null ? qVar.f12264a : 1)), 1), i11, i12, 33);
            }
        };
        if (arrayList2.size() > 1) {
            int size2 = arrayList2.size();
            int i11 = size2 * 2;
            Integer[] numArr = new Integer[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                numArr[i12] = 0;
            }
            int size3 = arrayList2.size();
            for (int i13 = 0; i13 < size3; i13++) {
                C0849e c0849e = (C0849e) arrayList2.get(i13);
                numArr[i13] = Integer.valueOf(c0849e.f12235b);
                numArr[i13 + size2] = Integer.valueOf(c0849e.c);
            }
            Integer[] numArr2 = numArr;
            if (numArr2.length > 1) {
                Arrays.sort(numArr2);
            }
            int iIntValue = ((Number) kotlin.collections.p.u0(numArr)).intValue();
            int i14 = 0;
            while (i14 < i11) {
                Integer num = numArr[i14];
                int iIntValue2 = num.intValue();
                if (iIntValue2 == iIntValue) {
                    arrayList = arrayList2;
                } else {
                    int size4 = arrayList2.size();
                    int i15 = i3;
                    v vVar4 = vVar3;
                    while (i15 < size4) {
                        C0849e c0849e2 = (C0849e) arrayList2.get(i15);
                        int i16 = c0849e2.f12235b;
                        ArrayList arrayList3 = arrayList2;
                        int i17 = c0849e2.c;
                        if (i16 != i17 && g.c(iIntValue, iIntValue2, i16, i17)) {
                            v vVarC = (v) c0849e2.f12234a;
                            if (vVar4 != null) {
                                vVarC = vVar4.c(vVarC);
                            }
                            vVar4 = vVarC;
                        }
                        i15++;
                        arrayList2 = arrayList3;
                    }
                    arrayList = arrayList2;
                    if (vVar4 != null) {
                        oVar.invoke(vVar4, Integer.valueOf(iIntValue), num);
                    }
                    iIntValue = iIntValue2;
                }
                i14++;
                arrayList2 = arrayList;
                i3 = 0;
            }
        } else if (!arrayList2.isEmpty()) {
            v vVarC2 = (v) ((C0849e) arrayList2.get(0)).f12234a;
            if (vVar3 != null) {
                vVarC2 = vVar3.c(vVarC2);
            }
            oVar.invoke(vVarC2, Integer.valueOf(((C0849e) arrayList2.get(0)).f12235b), Integer.valueOf(((C0849e) arrayList2.get(0)).c));
        }
        int size5 = list.size();
        boolean z10 = false;
        for (int i18 = 0; i18 < size5; i18++) {
            C0849e c0849e3 = (C0849e) list.get(i18);
            int i19 = c0849e3.f12235b;
            Object obj3 = c0849e3.f12234a;
            int i20 = c0849e3.c;
            if (i19 >= 0 && i19 < spannable.length() && i20 > i19 && i20 <= spannable.length()) {
                int i21 = c0849e3.f12235b;
                int i22 = c0849e3.c;
                v vVar5 = (v) obj3;
                androidx.compose.ui.text.style.a aVar = vVar5.f12450i;
                androidx.compose.ui.text.style.m mVar = vVar5.f12443a;
                if (aVar != null) {
                    spannable.setSpan(new Q.a(aVar.f12402a, 0), i21, i22, 33);
                }
                b(spannable, mVar.b(), i21, i22);
                AbstractC0734q abstractC0734qD = mVar.d();
                float fA = mVar.a();
                if (abstractC0734qD != null) {
                    if (abstractC0734qD instanceof Y) {
                        b(spannable, ((Y) abstractC0734qD).f11159a, i21, i22);
                    } else {
                        spannable.setSpan(new androidx.compose.ui.text.platform.style.b((U) abstractC0734qD, fA), i21, i22, 33);
                    }
                }
                i iVar = vVar5.f12452m;
                if (iVar != null) {
                    int i23 = iVar.f12416a;
                    spannable.setSpan(new Q.k((i23 | 1) == i23, (i23 | 2) == i23), i21, i22, 33);
                }
                c(spannable, vVar5.f12444b, bVar, i21, i22);
                String str = vVar5.f12448g;
                if (str != null) {
                    spannable.setSpan(new Q.b(str, 0), i21, i22, 33);
                }
                androidx.compose.ui.text.style.n nVar = vVar5.j;
                if (nVar != null) {
                    spannable.setSpan(new ScaleXSpan(nVar.f12419a), i21, i22, 33);
                    spannable.setSpan(new Q.a(nVar.f12420b, 1), i21, i22, 33);
                }
                S.b bVar2 = vVar5.k;
                if (bVar2 != null) {
                    spannable.setSpan(a.f12389a.a(bVar2), i21, i22, 33);
                }
                long j = vVar5.f12451l;
                if (j != C0737u.f11263f) {
                    spannable.setSpan(new BackgroundColorSpan(C.s(j)), i21, i22, 33);
                }
                V v3 = vVar5.f12453n;
                if (v3 != null) {
                    long j2 = v3.f11148b;
                    int iS = C.s(v3.f11147a);
                    float fD = c.d(j2);
                    float fE = c.e(j2);
                    float f10 = v3.c;
                    if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
                        f10 = Float.MIN_VALUE;
                    }
                    spannable.setSpan(new j(fD, fE, f10, iS), i21, i22, 33);
                }
                f fVar = vVar5.f12455p;
                if (fVar != null) {
                    spannable.setSpan(new androidx.compose.ui.text.platform.style.a(fVar), i21, i22, 33);
                }
                if (n.a(m.b(vVar5.f12449h), 4294967296L) || n.a(m.b(vVar5.f12449h), 8589934592L)) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            int size6 = list.size();
            for (int i24 = 0; i24 < size6; i24++) {
                C0849e c0849e4 = (C0849e) list.get(i24);
                int i25 = c0849e4.f12235b;
                int i26 = c0849e4.c;
                v vVar6 = (v) c0849e4.f12234a;
                if (i25 >= 0 && i25 < spannable.length() && i26 > i25 && i26 <= spannable.length()) {
                    long j3 = vVar6.f12449h;
                    long jB = m.b(j3);
                    Object fVar2 = n.a(jB, 4294967296L) ? new Q.f(bVar.O(j3)) : n.a(jB, 8589934592L) ? new e(m.c(j3)) : null;
                    if (fVar2 != null) {
                        spannable.setSpan(fVar2, i25, i26, 33);
                    }
                }
            }
        }
    }
}
