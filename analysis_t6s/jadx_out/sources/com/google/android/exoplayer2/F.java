package com.google.android.exoplayer2;

import C4.AbstractC0166a;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.baidu.location.LocationClientOption;
import com.google.common.collect.AbstractC1187a2;
import com.google.common.collect.AbstractC1253n3;
import com.google.common.collect.AbstractC1265q0;
import com.google.common.collect.C1196c1;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.V2;
import com.google.common.collect.W2;
import com.google.common.collect.Y1;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import p146l4.C2139c;
import p146l4.C2145i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f20626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20627b;
    public final p146l4.H[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public G f20630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f20632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC1135d[] f20633i;
    public final Ac.c j;
    public final M k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public F f20634l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p146l4.L f20635m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p301z4.o f20636n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f20637o;

    public F(AbstractC1135d[] abstractC1135dArr, long j, Ac.c cVar, B4.n nVar, M m2, G g3, p301z4.o oVar) {
        this.f20633i = abstractC1135dArr;
        this.f20637o = j;
        this.j = cVar;
        this.k = m2;
        p146l4.q qVar = g3.f20638a;
        this.f20627b = qVar.f35603a;
        this.f20630f = g3;
        this.f20635m = p146l4.L.f35556d;
        this.f20636n = oVar;
        this.c = new p146l4.H[abstractC1135dArr.length];
        this.f20632h = new boolean[abstractC1135dArr.length];
        long j2 = g3.f20639b;
        long j3 = g3.f20640d;
        m2.getClass();
        Pair pair = (Pair) qVar.f35603a;
        Object obj = pair.first;
        p146l4.q qVarB = qVar.b(pair.second);
        L l3 = (L) ((HashMap) m2.f20666d).get(obj);
        l3.getClass();
        ((HashSet) m2.f20671i).add(l3);
        K k = (K) ((HashMap) m2.f20667e).get(l3);
        if (k != null) {
            k.f20658a.d(k.f20659b);
        }
        l3.c.add(qVarB);
        C2145i c2145iA = l3.f20660a.a(qVarB, nVar, j2);
        ((IdentityHashMap) m2.c).put(c2145iA, l3);
        m2.e();
        this.f20626a = j3 != -9223372036854775807L ? new C2139c(c2145iA, j3) : c2145iA;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, l4.o] */
    public final long a(p301z4.o oVar, long j, boolean z10, boolean[] zArr) {
        AbstractC1135d[] abstractC1135dArr;
        p146l4.H[] hArr;
        int i3 = 0;
        while (true) {
            boolean z11 = true;
            if (i3 >= oVar.f39583a) {
                break;
            }
            if (z10 || !oVar.a(this.f20636n, i3)) {
                z11 = false;
            }
            this.f20632h[i3] = z11;
            i3++;
        }
        int i10 = 0;
        while (true) {
            abstractC1135dArr = this.f20633i;
            int length = abstractC1135dArr.length;
            hArr = this.c;
            if (i10 >= length) {
                break;
            }
            if (abstractC1135dArr[i10].f20746a == 7) {
                hArr[i10] = null;
            }
            i10++;
        }
        b();
        this.f20636n = oVar;
        c();
        long j2 = this.f20626a.j(oVar.c, this.f20632h, this.c, zArr, j);
        for (int i11 = 0; i11 < abstractC1135dArr.length; i11++) {
            if (abstractC1135dArr[i11].f20746a == 7 && this.f20636n.b(i11)) {
                hArr[i11] = new p031c5.e();
            }
        }
        this.f20629e = false;
        for (int i12 = 0; i12 < hArr.length; i12++) {
            if (hArr[i12] != null) {
                AbstractC0166a.i(oVar.b(i12));
                if (abstractC1135dArr[i12].f20746a != 7) {
                    this.f20629e = true;
                }
            } else {
                AbstractC0166a.i(oVar.c[i12] == null);
            }
        }
        return j2;
    }

    public final void b() {
        if (this.f20634l != null) {
            return;
        }
        int i3 = 0;
        while (true) {
            p301z4.o oVar = this.f20636n;
            if (i3 >= oVar.f39583a) {
                return;
            }
            oVar.b(i3);
            p301z4.b bVar = this.f20636n.c[i3];
            i3++;
        }
    }

    public final void c() {
        if (this.f20634l != null) {
            return;
        }
        int i3 = 0;
        while (true) {
            p301z4.o oVar = this.f20636n;
            if (i3 >= oVar.f39583a) {
                return;
            }
            oVar.b(i3);
            p301z4.b bVar = this.f20636n.c[i3];
            i3++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, l4.o] */
    public final long d() {
        if (!this.f20628d) {
            return this.f20630f.f20639b;
        }
        long jO = this.f20629e ? this.f20626a.o() : Long.MIN_VALUE;
        return jO == Long.MIN_VALUE ? this.f20630f.f20641e : jO;
    }

    public final long e() {
        return this.f20630f.f20639b + this.f20637o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, l4.o] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f() {
        b();
        ?? r3 = this.f20626a;
        try {
            boolean z10 = r3 instanceof C2139c;
            M m2 = this.k;
            if (z10) {
                m2.h(((C2139c) r3).f35566a);
            } else {
                m2.h(r3);
            }
        } catch (RuntimeException e10) {
            AbstractC0166a.l("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0264 A[LOOP:8: B:66:0x0176->B:107:0x0264, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x0280  */
    /* JADX WARN: Code duplicated, block: B:115:0x028a  */
    /* JADX WARN: Code duplicated, block: B:118:0x029d  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:138:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:139:0x0301  */
    /* JADX WARN: Code duplicated, block: B:142:0x0306  */
    /* JADX WARN: Code duplicated, block: B:143:0x0309  */
    /* JADX WARN: Code duplicated, block: B:226:0x0461  */
    /* JADX WARN: Code duplicated, block: B:426:0x0839  */
    /* JADX WARN: Code duplicated, block: B:485:0x025d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final p301z4.o g(float f10, i0 i0Var) {
        int i3;
        int i10;
        boolean z10;
        int i11;
        p301z4.b bVar;
        int i12;
        int i13;
        int i14;
        int i15;
        Pair pairCreate;
        int i16;
        int i17;
        int i18;
        int i19;
        p301z4.l lVar;
        boolean z11;
        p146l4.K[] kArr;
        int i20;
        int i21;
        p301z4.k kVar;
        Pair pairCreate2;
        int i22;
        int i23;
        int i24;
        int i25;
        String str;
        int i26;
        p146l4.K k;
        int[] iArr;
        int i27;
        int[][][] iArr2;
        int[] iArr3;
        p301z4.k kVar2;
        p301z4.k kVar3;
        int i28;
        p146l4.K k2;
        p301z4.i iVar;
        int i29;
        int i30;
        p146l4.K k10;
        ArrayList arrayListF1;
        int[] iArr4;
        int i31;
        C1155y c1155y;
        int i32;
        p146l4.K k11;
        p301z4.i iVar2;
        p146l4.L l3;
        String str2;
        int[] iArr5;
        int[] iArr6;
        p146l4.L l10 = this.f20635m;
        Ac.c cVar = this.j;
        cVar.getClass();
        AbstractC1135d[] abstractC1135dArr = this.f20633i;
        int i33 = 1;
        int[] iArr7 = new int[abstractC1135dArr.length + 1];
        int length = abstractC1135dArr.length + 1;
        p146l4.K[][] kArr2 = new p146l4.K[length][];
        int[][][] iArr8 = new int[abstractC1135dArr.length + 1][][];
        int i34 = 0;
        for (int i35 = 0; i35 < length; i35++) {
            int i36 = l10.f35557a;
            kArr2[i35] = new p146l4.K[i36];
            iArr8[i35] = new int[i36][];
        }
        int length2 = abstractC1135dArr.length;
        int[] iArr9 = new int[length2];
        for (int i37 = 0; i37 < length2; i37++) {
            iArr9[i37] = abstractC1135dArr[i37].x();
        }
        int i38 = 0;
        while (i38 < l10.f35557a) {
            p146l4.K k12 = l10.f35558b[i38];
            C1155y[] c1155yArr = k12.f35555b;
            int i39 = k12.f35554a;
            int i40 = C4.q.e(c1155yArr[i34].f20969l) == 5 ? i33 : i34;
            int length3 = abstractC1135dArr.length;
            int i41 = i33;
            int i42 = i41;
            int i43 = i34;
            while (i43 < abstractC1135dArr.length) {
                AbstractC1135d abstractC1135d = abstractC1135dArr[i43];
                p146l4.L l11 = l10;
                Ac.c cVar2 = cVar;
                int i44 = 0;
                int iMax = 0;
                while (i44 < i39) {
                    int i45 = i44;
                    iMax = Math.max(iMax, abstractC1135d.w(c1155yArr[i45]) & 7);
                    i44 = i45 + 1;
                }
                int i46 = iArr7[i43] == 0 ? i41 : 0;
                if (iMax > i34 || (iMax == i34 && i40 != 0 && i42 == 0 && i46 != 0)) {
                    i42 = i46;
                    i34 = iMax;
                    length3 = i43;
                }
                i43++;
                l10 = l11;
                cVar = cVar2;
            }
            p146l4.L l12 = l10;
            Ac.c cVar3 = cVar;
            if (length3 == abstractC1135dArr.length) {
                iArr6 = new int[i39];
            } else {
                AbstractC1135d abstractC1135d2 = abstractC1135dArr[length3];
                int[] iArr10 = new int[i39];
                for (int i47 = 0; i47 < i39; i47++) {
                    iArr10[i47] = abstractC1135d2.w(c1155yArr[i47]);
                }
                iArr6 = iArr10;
            }
            int i48 = iArr7[length3];
            kArr2[length3][i48] = k12;
            iArr8[length3][i48] = iArr6;
            iArr7[length3] = i48 + 1;
            i38++;
            i33 = i41;
            l10 = l12;
            cVar = cVar3;
            i34 = 0;
        }
        Ac.c cVar4 = cVar;
        int i49 = i33;
        int i50 = 7;
        p146l4.L[] lArr = new p146l4.L[abstractC1135dArr.length];
        String[] strArr = new String[abstractC1135dArr.length];
        int[] iArr11 = new int[abstractC1135dArr.length];
        for (int i51 = 0; i51 < abstractC1135dArr.length; i51++) {
            int i52 = iArr7[i51];
            lArr[i51] = new p146l4.L((p146l4.K[]) C4.G.s(kArr2[i51], i52));
            iArr8[i51] = (int[][]) C4.G.s(iArr8[i51], i52);
            strArr[i51] = abstractC1135dArr[i51].g();
            iArr11[i51] = abstractC1135dArr[i51].f20746a;
        }
        new p146l4.L((p146l4.K[]) C4.G.s(kArr2[abstractC1135dArr.length], iArr7[abstractC1135dArr.length]));
        p301z4.l lVar2 = new p301z4.l(iArr11, lArr, iArr9, iArr8);
        p301z4.j jVar = (p301z4.j) cVar4;
        p301z4.e eVar = (p301z4.e) jVar.f39558d.get();
        int i53 = lVar2.f39561a;
        p301z4.k[] kVarArr = new p301z4.k[i53];
        int i54 = 0;
        int i55 = 0;
        int i56 = 0;
        while (i54 < i53) {
            if (2 == iArr11[i54]) {
                if (i55 == 0) {
                    p146l4.L l13 = lArr[i54];
                    int[][] iArr12 = iArr8[i54];
                    int i57 = iArr9[i54];
                    boolean z12 = eVar.f39582v;
                    boolean z13 = eVar.k;
                    int i58 = eVar.j;
                    int i59 = eVar.f39571i;
                    if (z12 || eVar.f39581u) {
                        iArr = iArr11;
                        i27 = i54;
                    } else {
                        int i60 = eVar.f39520z ? 24 : 16;
                        int i61 = (!eVar.f39519y || (i57 & i60) == 0) ? 0 : i49;
                        iArr = iArr11;
                        i27 = i54;
                        int i62 = 0;
                        while (true) {
                            if (i62 < l13.f35557a) {
                                p146l4.K k13 = l13.f35558b[i62];
                                int[] iArr13 = iArr12[i62];
                                int i63 = i62;
                                int i64 = eVar.f39564a;
                                int i65 = eVar.f39565b;
                                int i66 = eVar.c;
                                int i67 = eVar.f39566d;
                                int i68 = eVar.f39567e;
                                int i69 = eVar.f39568f;
                                int i70 = eVar.f39569g;
                                int i71 = eVar.f39570h;
                                int[] iArrI = p301z4.j.f39555e;
                                int i72 = k13.f35554a;
                                iArr2 = iArr8;
                                C1155y[] c1155yArr2 = k13.f35555b;
                                if (i72 < 2) {
                                    iArr3 = iArr9;
                                } else {
                                    ArrayList arrayListF2 = p301z4.j.F1(k13, i59, i58, z13);
                                    iArr3 = iArr9;
                                    if (arrayListF2.size() >= 2) {
                                        if (i61 == 0) {
                                            HashSet hashSet = new HashSet();
                                            String str3 = null;
                                            int i73 = 0;
                                            int i74 = 0;
                                            while (i73 < arrayListF2.size()) {
                                                String str4 = c1155yArr2[((Integer) arrayListF2.get(i73)).intValue()].f20969l;
                                                HashSet hashSet2 = hashSet;
                                                int i75 = i73;
                                                if (hashSet.add(str4)) {
                                                    int i76 = 0;
                                                    for (int i77 = 0; i77 < arrayListF2.size(); i77++) {
                                                        int iIntValue = ((Integer) arrayListF2.get(i77)).intValue();
                                                        if (p301z4.j.H1(c1155yArr2[iIntValue], str4, iArr13[iIntValue], i60, i64, i65, i66, i67, i68, i69, i70, i71)) {
                                                            i76++;
                                                        }
                                                    }
                                                    if (i76 > i74) {
                                                        i74 = i76;
                                                        str3 = str4;
                                                    }
                                                }
                                                i73 = i75 + 1;
                                                hashSet = hashSet2;
                                            }
                                            str2 = str3;
                                        } else {
                                            str2 = null;
                                        }
                                        for (int size = arrayListF2.size() - 1; size >= 0; size--) {
                                            int iIntValue2 = ((Integer) arrayListF2.get(size)).intValue();
                                            if (!p301z4.j.H1(c1155yArr2[iIntValue2], str2, iArr13[iIntValue2], i60, i64, i65, i66, i67, i68, i69, i70, i71)) {
                                                arrayListF2.remove(size);
                                            }
                                        }
                                        if (arrayListF2.size() >= 2) {
                                            iArrI = com.google.common.primitives.h.i(arrayListF2);
                                        }
                                    }
                                    iArr5 = iArrI;
                                    if (iArr5.length > 0) {
                                        kVar2 = new p301z4.k(k13, iArr5, 0);
                                    } else {
                                        i62 = i63 + 1;
                                        iArr8 = iArr2;
                                        iArr9 = iArr3;
                                        i56 = i56;
                                        i61 = i61;
                                    }
                                }
                                i56 = i56;
                                i61 = i61;
                                iArr5 = iArrI;
                                if (iArr5.length > 0) {
                                    kVar2 = new p301z4.k(k13, iArr5, 0);
                                } else {
                                    i62 = i63 + 1;
                                    iArr8 = iArr2;
                                    iArr9 = iArr3;
                                    i56 = i56;
                                    i61 = i61;
                                }
                            }
                            if (kVar2 == null) {
                                k2 = null;
                                iVar = null;
                                i29 = 0;
                                i30 = -1;
                                while (i29 < l13.f35557a) {
                                    k10 = l13.f35558b[i29];
                                    arrayListF1 = p301z4.j.F1(k10, i59, i58, z13);
                                    iArr4 = iArr12[i29];
                                    int i78 = i59;
                                    int i79 = i29;
                                    i31 = 0;
                                    while (i31 < k10.f35554a) {
                                        c1155y = k10.f35555b[i31];
                                        i32 = i31;
                                        if ((c1155y.f20964e & 16384) != 0) {
                                            k11 = k2;
                                        } else {
                                            k11 = k2;
                                            if (p301z4.j.G1(iArr4[i32], eVar.f39514E)) {
                                                l3 = l13;
                                                iVar2 = new p301z4.i(c1155y, eVar, iArr4[i32], arrayListF1.contains(Integer.valueOf(i32)));
                                                if ((iVar2.f39549a || eVar.x) && (iVar == null || iVar2.compareTo(iVar) > 0)) {
                                                    iVar = iVar2;
                                                    k2 = k10;
                                                    i30 = i32;
                                                }
                                                i31 = i32 + 1;
                                                l13 = l3;
                                            }
                                            k2 = k11;
                                            i31 = i32 + 1;
                                            l13 = l3;
                                        }
                                        l3 = l13;
                                        k2 = k11;
                                        i31 = i32 + 1;
                                        l13 = l3;
                                    }
                                    i29 = i79 + 1;
                                    i59 = i78;
                                }
                                if (k2 == null) {
                                    kVar3 = null;
                                } else {
                                    kVar3 = new p301z4.k(k2, new int[]{i30}, 0);
                                }
                            } else {
                                kVar3 = kVar2;
                            }
                            kVarArr[i27] = kVar3;
                            if (kVar3 != null) {
                                i28 = i49;
                            } else {
                                i28 = 0;
                            }
                            i55 = i28;
                        }
                    }
                    iArr2 = iArr8;
                    iArr3 = iArr9;
                    i56 = i56;
                    kVar2 = null;
                    if (kVar2 == null) {
                        k2 = null;
                        iVar = null;
                        i29 = 0;
                        i30 = -1;
                        while (i29 < l13.f35557a) {
                            k10 = l13.f35558b[i29];
                            arrayListF1 = p301z4.j.F1(k10, i59, i58, z13);
                            iArr4 = iArr12[i29];
                            int i710 = i59;
                            int i711 = i29;
                            i31 = 0;
                            while (i31 < k10.f35554a) {
                                c1155y = k10.f35555b[i31];
                                i32 = i31;
                                if ((c1155y.f20964e & 16384) != 0) {
                                    k11 = k2;
                                } else {
                                    k11 = k2;
                                    if (p301z4.j.G1(iArr4[i32], eVar.f39514E)) {
                                        l3 = l13;
                                        iVar2 = new p301z4.i(c1155y, eVar, iArr4[i32], arrayListF1.contains(Integer.valueOf(i32)));
                                        if (iVar2.f39549a) {
                                            iVar = iVar2;
                                            k2 = k10;
                                            i30 = i32;
                                        } else {
                                            iVar = iVar2;
                                            k2 = k10;
                                            i30 = i32;
                                        }
                                        i31 = i32 + 1;
                                        l13 = l3;
                                    }
                                    k2 = k11;
                                    i31 = i32 + 1;
                                    l13 = l3;
                                }
                                l3 = l13;
                                k2 = k11;
                                i31 = i32 + 1;
                                l13 = l3;
                            }
                            i29 = i711 + 1;
                            i59 = i710;
                        }
                        if (k2 == null) {
                            kVar3 = null;
                        } else {
                            kVar3 = new p301z4.k(k2, new int[]{i30}, 0);
                        }
                    } else {
                        kVar3 = kVar2;
                    }
                    kVarArr[i27] = kVar3;
                    if (kVar3 != null) {
                        i28 = i49;
                    } else {
                        i28 = 0;
                    }
                    i55 = i28;
                } else {
                    iArr = iArr11;
                    i27 = i54;
                    iArr2 = iArr8;
                    iArr3 = iArr9;
                    i56 = i56;
                }
                i56 |= lArr[i27].f35557a > 0 ? i49 : 0;
            } else {
                lArr = lArr;
                iArr = iArr11;
                i27 = i54;
                iArr2 = iArr8;
                iArr3 = iArr9;
            }
            i54 = i27 + 1;
            iArr11 = iArr;
            lArr = lArr;
            iArr8 = iArr2;
            iArr9 = iArr3;
        }
        p146l4.L[] lArr2 = lArr;
        int[] iArr14 = iArr11;
        int[][][] iArr15 = iArr8;
        int[] iArr16 = iArr9;
        int i80 = i56;
        String str5 = null;
        p301z4.c cVar5 = null;
        int i81 = 0;
        int i82 = -1;
        while (i81 < i53) {
            if (i49 == iArr14[i81]) {
                boolean z14 = eVar.f39516G || i80 == 0;
                p146l4.L l14 = lArr2[i81];
                int[][] iArr17 = iArr15[i81];
                int i83 = iArr16[i81];
                i19 = i81;
                p301z4.c cVar6 = null;
                int i84 = 0;
                int i85 = -1;
                int i86 = -1;
                while (true) {
                    int i87 = l14.f35557a;
                    z11 = z14;
                    kArr = l14.f35558b;
                    if (i84 >= i87) {
                        break;
                    }
                    p146l4.K k14 = kArr[i84];
                    int[] iArr18 = iArr17[i84];
                    p146l4.L l15 = l14;
                    int i88 = 0;
                    while (i88 < k14.f35554a) {
                        int i89 = i88;
                        if (p301z4.j.G1(iArr18[i88], eVar.f39514E)) {
                            k = k14;
                            p301z4.c cVar7 = new p301z4.c(k14.f35555b[i89], eVar, iArr18[i89]);
                            if ((cVar7.f39497a || eVar.f39510A) && (cVar6 == null || cVar7.compareTo(cVar6) > 0)) {
                                cVar6 = cVar7;
                                i85 = i84;
                                i86 = i89;
                            }
                        } else {
                            k = k14;
                        }
                        i88 = i89 + 1;
                        k14 = k;
                    }
                    i84++;
                    z14 = z11;
                    l14 = l15;
                }
                if (i85 == -1) {
                    lVar = lVar2;
                    pairCreate2 = null;
                } else {
                    p146l4.K k15 = kArr[i85];
                    if (eVar.f39582v || eVar.f39581u || !z11) {
                        lVar = lVar2;
                        i20 = i86;
                    } else {
                        int[] iArr19 = iArr17[i85];
                        int i90 = eVar.f39576p;
                        boolean z15 = eVar.f39511B;
                        boolean z16 = eVar.f39512C;
                        boolean z17 = eVar.f39513D;
                        C1155y c1155y2 = k15.f35555b[i86];
                        int i91 = k15.f35554a;
                        int[] iArr20 = new int[i91];
                        lVar = lVar2;
                        int i92 = 0;
                        int i93 = 0;
                        while (i93 < i91) {
                            int i94 = i91;
                            if (i93 != i86) {
                                C1155y c1155y3 = k15.f35555b[i93];
                                i22 = i93;
                                i23 = i86;
                                if (!p301z4.j.G1(iArr19[i22], false) || (i24 = c1155y3.f20967h) == -1 || i24 > i90 || ((!z17 && ((i26 = c1155y3.f20980y) == -1 || i26 != c1155y2.f20980y)) || ((!z15 && ((str = c1155y3.f20969l) == null || !TextUtils.equals(str, c1155y2.f20969l))) || (!z16 && ((i25 = c1155y3.f20981z) == -1 || i25 != c1155y2.f20981z))))) {
                                }
                                i93 = i22 + 1;
                                i91 = i94;
                                i86 = i23;
                            } else {
                                i22 = i93;
                                i23 = i86;
                            }
                            iArr20[i92] = i22;
                            i92++;
                            i93 = i22 + 1;
                            i91 = i94;
                            i86 = i23;
                        }
                        i20 = i86;
                        int[] iArrCopyOf = Arrays.copyOf(iArr20, i92);
                        if (iArrCopyOf.length > 1) {
                            i21 = 0;
                            kVar = new p301z4.k(k15, iArrCopyOf, 0);
                        }
                        if (kVar == null) {
                            kVar = new p301z4.k(k15, new int[]{i20}, i21);
                        }
                        cVar6.getClass();
                        pairCreate2 = Pair.create(kVar, cVar6);
                    }
                    i21 = 0;
                    kVar = null;
                    if (kVar == null) {
                        kVar = new p301z4.k(k15, new int[]{i20}, i21);
                    }
                    cVar6.getClass();
                    pairCreate2 = Pair.create(kVar, cVar6);
                }
                if (pairCreate2 != null && (cVar5 == null || ((p301z4.c) pairCreate2.second).compareTo(cVar5) > 0)) {
                    if (i82 != -1) {
                        kVarArr[i82] = null;
                    }
                    p301z4.k kVar4 = (p301z4.k) pairCreate2.first;
                    kVarArr[i19] = kVar4;
                    str5 = kVar4.f39559a.f35555b[kVar4.f39560b[0]].c;
                    cVar5 = (p301z4.c) pairCreate2.second;
                    i82 = i19;
                }
            } else {
                i19 = i81;
                lVar = lVar2;
            }
            i81 = i19 + 1;
            lVar2 = lVar;
            i49 = 1;
        }
        p301z4.l lVar3 = lVar2;
        p301z4.h hVar = null;
        int i95 = -1;
        int i96 = 0;
        while (i96 < i53) {
            int i97 = iArr14[i96];
            if (i97 == 1 || i97 == 2) {
                i15 = i96;
            } else {
                if (i97 != 3) {
                    p146l4.L l16 = lArr2[i96];
                    int[][] iArr21 = iArr15[i96];
                    p146l4.K k16 = null;
                    p301z4.d dVar = null;
                    int i98 = 0;
                    int i99 = 0;
                    while (i98 < l16.f35557a) {
                        p146l4.K k17 = l16.f35558b[i98];
                        int[] iArr22 = iArr21[i98];
                        p146l4.L l17 = l16;
                        int[][] iArr23 = iArr21;
                        int i100 = 0;
                        while (i100 < k17.f35554a) {
                            int i101 = i100;
                            if (p301z4.j.G1(iArr22[i100], eVar.f39514E)) {
                                i17 = i98;
                                p301z4.d dVar2 = new p301z4.d(k17.f35555b[i101], iArr22[i101]);
                                if (dVar != null) {
                                    i18 = i96;
                                    if (AbstractC1265q0.f21945a.d(dVar2.f39509b, dVar.f39509b).d(dVar2.f39508a, dVar.f39508a).f() > 0) {
                                    }
                                } else {
                                    i18 = i96;
                                }
                                dVar = dVar2;
                                k16 = k17;
                                i99 = i101;
                            } else {
                                i17 = i98;
                                i18 = i96;
                            }
                            i100 = i101 + 1;
                            i98 = i17;
                            i96 = i18;
                        }
                        i98++;
                        l16 = l17;
                        iArr21 = iArr23;
                    }
                    i15 = i96;
                    kVarArr[i15] = k16 == null ? null : new p301z4.k(k16, new int[]{i99}, 0);
                } else {
                    i15 = i96;
                    p146l4.L l18 = lArr2[i15];
                    int[][] iArr24 = iArr15[i15];
                    p146l4.K k18 = null;
                    p301z4.h hVar2 = null;
                    int i102 = -1;
                    int i103 = 0;
                    while (i103 < l18.f35557a) {
                        p146l4.K k19 = l18.f35558b[i103];
                        int[] iArr25 = iArr24[i103];
                        p146l4.L l19 = l18;
                        p301z4.h hVar3 = hVar2;
                        p146l4.K k20 = k18;
                        int i104 = 0;
                        while (i104 < k19.f35554a) {
                            int[][] iArr26 = iArr24;
                            if (p301z4.j.G1(iArr25[i104], eVar.f39514E)) {
                                i16 = i102;
                                p301z4.h hVar4 = new p301z4.h(k19.f35555b[i104], eVar, iArr25[i104], str5);
                                if (hVar4.f39541a && (hVar3 == null || hVar4.compareTo(hVar3) > 0)) {
                                    hVar3 = hVar4;
                                    i102 = i104;
                                    k20 = k19;
                                }
                                i104++;
                                iArr24 = iArr26;
                            } else {
                                i16 = i102;
                            }
                            i102 = i16;
                            i104++;
                            iArr24 = iArr26;
                        }
                        i103++;
                        k18 = k20;
                        hVar2 = hVar3;
                        l18 = l19;
                    }
                    if (k18 == null) {
                        pairCreate = null;
                    } else {
                        p301z4.k kVar5 = new p301z4.k(k18, new int[]{i102}, 0);
                        hVar2.getClass();
                        pairCreate = Pair.create(kVar5, hVar2);
                    }
                    if (pairCreate != null && (hVar == null || ((p301z4.h) pairCreate.second).compareTo(hVar) > 0)) {
                        if (i95 != -1) {
                            kVarArr[i95] = null;
                        }
                        kVarArr[i15] = (p301z4.k) pairCreate.first;
                        hVar = (p301z4.h) pairCreate.second;
                        i95 = i15;
                    }
                }
                i96 = i15 + 1;
            }
            i96 = i15 + 1;
        }
        for (int i105 = 0; i105 < i53; i105++) {
            SparseBooleanArray sparseBooleanArray = eVar.f39518I;
            SparseArray sparseArray = eVar.f39517H;
            if (sparseBooleanArray.get(i105)) {
                kVarArr[i105] = null;
            } else {
                p146l4.L l20 = lArr2[i105];
                Map map = (Map) sparseArray.get(i105);
                if (map != null && map.containsKey(l20)) {
                    Map map2 = (Map) sparseArray.get(i105);
                    p301z4.g gVar = map2 != null ? (p301z4.g) map2.get(l20) : null;
                    kVarArr[i105] = gVar == null ? null : new p301z4.k(l20.f35558b[gVar.f39539a], gVar.f39540b, gVar.c);
                }
            }
        }
        b3.s sVar = jVar.c;
        ((B4.f) jVar.f158b).getClass();
        sVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i106 = 0;
        int i107 = 0;
        while (true) {
            i3 = 1;
            if (i107 >= kVarArr.length) {
                break;
            }
            p301z4.k kVar6 = kVarArr[i107];
            if (kVar6 == null || kVar6.f39560b.length <= 1) {
                arrayList.add(null);
            } else {
                C1196c1 c1196c1Builder = ImmutableList.builder();
                c1196c1Builder.d(new p301z4.a(0L, 0L));
                arrayList.add(c1196c1Builder);
            }
            i107++;
        }
        int length4 = kVarArr.length;
        long[][] jArr = new long[length4][];
        int i108 = 0;
        while (i108 < kVarArr.length) {
            p301z4.k kVar7 = kVarArr[i108];
            if (kVar7 == null) {
                jArr[i108] = new long[i106];
                i14 = i106;
            } else {
                int[] iArr27 = kVar7.f39560b;
                jArr[i108] = new long[iArr27.length];
                int i109 = i106;
                while (i109 < iArr27.length) {
                    jArr[i108][i109] = kVar7.f39559a.f35555b[iArr27[i109]].f20967h;
                    i109++;
                    i106 = i106;
                }
                i14 = i106;
                Arrays.sort(jArr[i108]);
            }
            i108++;
            i106 = i14;
        }
        int i110 = i106;
        int[] iArr28 = new int[length4];
        long[] jArr2 = new long[length4];
        for (int i111 = i110; i111 < length4; i111++) {
            long[] jArr3 = jArr[i111];
            jArr2[i111] = jArr3.length == 0 ? 0L : jArr3[i110];
        }
        p301z4.b.a(arrayList, jArr2);
        AbstractC1253n3 abstractC1253n3Natural = AbstractC1253n3.natural();
        abstractC1253n3Natural.getClass();
        V2 v3 = new V2(abstractC1253n3Natural);
        AbstractC1187a2.o(2, "expectedValuesPerKey");
        Y1 y1Q0 = new W2(v3).q0();
        int i112 = i110;
        while (i112 < length4) {
            long[] jArr4 = jArr[i112];
            if (jArr4.length <= i3) {
                i12 = i3;
                i13 = i112;
            } else {
                int length5 = jArr4.length;
                double[] dArr = new double[length5];
                int i113 = i110;
                while (true) {
                    long[] jArr5 = jArr[i112];
                    i12 = i3;
                    double dLog = 0.0d;
                    if (i113 >= jArr5.length) {
                        break;
                    }
                    int i114 = i112;
                    long j = jArr5[i113];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i113] = dLog;
                    i113++;
                    i3 = i12;
                    i112 = i114;
                }
                i13 = i112;
                int i115 = length5 - 1;
                double d10 = dArr[i115] - dArr[i110];
                int i116 = i110;
                while (i116 < i115) {
                    double d11 = dArr[i116];
                    i116++;
                    y1Q0.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i116]) * 0.5d) - dArr[i110]) / d10), Integer.valueOf(i13));
                }
            }
            i112 = i13 + 1;
            i3 = i12;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(y1Q0.values());
        for (int i117 = i110; i117 < immutableListCopyOf.size(); i117++) {
            int iIntValue3 = ((Integer) immutableListCopyOf.get(i117)).intValue();
            int i118 = iArr28[iIntValue3] + 1;
            iArr28[iIntValue3] = i118;
            jArr2[iIntValue3] = jArr[iIntValue3][i118];
            p301z4.b.a(arrayList, jArr2);
        }
        for (int i119 = i110; i119 < kVarArr.length; i119++) {
            if (arrayList.get(i119) != null) {
                jArr2[i119] = jArr2[i119] * 2;
            }
        }
        p301z4.b.a(arrayList, jArr2);
        C1196c1 c1196c1Builder2 = ImmutableList.builder();
        for (int i120 = i110; i120 < arrayList.size(); i120++) {
            C1196c1 c1196c1 = (C1196c1) arrayList.get(i120);
            c1196c1Builder2.d(c1196c1 == null ? ImmutableList.of() : c1196c1.b());
        }
        ImmutableList immutableListB = c1196c1Builder2.b();
        p301z4.b[] bVarArr = new p301z4.b[kVarArr.length];
        for (int i121 = 0; i121 < kVarArr.length; i121++) {
            p301z4.k kVar8 = kVarArr[i121];
            if (kVar8 != null) {
                p146l4.K k21 = kVar8.f39559a;
                int[] iArr29 = kVar8.f39560b;
                if (iArr29.length != 0) {
                    if (iArr29.length == 1) {
                        bVar = new p301z4.b(k21, new int[]{iArr29[0]});
                    } else {
                        ImmutableList immutableList = (ImmutableList) immutableListB.get(i121);
                        long j2 = LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL;
                        long j3 = ErrorCode.ERROR_IVW_ENGINE_UNINI;
                        p301z4.b bVar2 = new p301z4.b(k21, iArr29);
                        if (j3 < j2) {
                            Log.w("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
                        }
                        ImmutableList.copyOf((Collection) immutableList);
                        bVar = bVar2;
                    }
                    bVarArr[i121] = bVar;
                }
            }
        }
        Y[] yArr = new Y[i53];
        int i122 = 0;
        while (i122 < i53) {
            if (eVar.f39518I.get(i122)) {
                i11 = i50;
            } else {
                i11 = i50;
                Y y6 = (iArr14[i122] == i11 || bVarArr[i122] != null) ? Y.f20717b : null;
                yArr[i122] = y6;
                i122++;
                i50 = i11;
            }
            yArr[i122] = y6;
            i122++;
            i50 = i11;
        }
        if (eVar.f39515F) {
            int i123 = -1;
            int i124 = -1;
            int i125 = 0;
            while (true) {
                if (i125 >= i53) {
                    i10 = -1;
                    z10 = true;
                    break;
                }
                int i126 = iArr14[i125];
                p301z4.b bVar3 = bVarArr[i125];
                if (i126 != 1 && i126 != 2) {
                    break;
                    break;
                }
                if (bVar3 == null) {
                    break;
                    break;
                }
                int[][] iArr30 = iArr15[i125];
                p146l4.L l21 = lArr2[i125];
                p146l4.K k22 = bVar3.f39493a;
                int i127 = 0;
                while (true) {
                    if (i127 >= l21.f35557a) {
                        i127 = -1;
                        break;
                    }
                    if (l21.f35558b[i127] == k22) {
                        break;
                    }
                    i127++;
                }
                int i128 = 0;
                while (true) {
                    int[] iArr31 = bVar3.c;
                    if (i128 >= iArr31.length) {
                        if (i126 != 1) {
                            i10 = -1;
                            if (i123 == -1) {
                                i123 = i125;
                                break;
                            }
                            z10 = false;
                            break;
                        }
                        i10 = -1;
                        if (i124 == -1) {
                            i124 = i125;
                            break;
                        }
                        z10 = false;
                        break;
                    }
                    if ((iArr30[i127][iArr31[i128]] & 32) != 32) {
                        break;
                    }
                    i128++;
                }
                i125++;
            }
            if (((i124 == i10 || i123 == i10) ? false : true) & z10) {
                Y y10 = new Y(true);
                yArr[i124] = y10;
                yArr[i123] = y10;
            }
        }
        Pair pairCreate3 = Pair.create(yArr, bVarArr);
        p301z4.o oVar = new p301z4.o((Y[]) pairCreate3.first, (p301z4.b[]) pairCreate3.second, lVar3);
        for (p301z4.b bVar4 : oVar.c) {
        }
        return oVar;
    }

    public final void h() {
        Object obj = this.f20626a;
        if (obj instanceof C2139c) {
            long j = this.f20630f.f20640d;
            if (j == -9223372036854775807L) {
                j = Long.MIN_VALUE;
            }
            ((C2139c) obj).f35569e = j;
        }
    }
}
