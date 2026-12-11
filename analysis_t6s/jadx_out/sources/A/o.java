package A;

import androidx.compose.runtime.C0663c;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final o f33e = new o(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35b;
    public final D.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f36d;

    public o(int i3, int i10, Object[] objArr, D.b bVar) {
        this.f34a = i3;
        this.f35b = i10;
        this.c = bVar;
        this.f36d = objArr;
    }

    public static o j(int i3, Object obj, Object obj2, int i10, Object obj3, Object obj4, int i11, D.b bVar) {
        if (i11 > 30) {
            return new o(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iJ = F0.a.J(i3, i11);
        int iJ2 = F0.a.J(i10, i11);
        if (iJ != iJ2) {
            return new o((1 << iJ) | (1 << iJ2), 0, iJ < iJ2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new o(0, 1 << iJ, new Object[]{j(i3, obj, obj2, i10, obj3, obj4, i11 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i3, int i10, int i11, Object obj, Object obj2, int i12, D.b bVar) {
        Object obj3 = this.f36d[i3];
        o oVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i3), i11, obj, obj2, i12 + 5, bVar);
        int iT = t(i10);
        int i13 = iT + 1;
        Object[] objArr = this.f36d;
        Object[] objArr2 = new Object[objArr.length - 1];
        kotlin.collections.p.l0(objArr, 0, objArr2, i3, 6);
        kotlin.collections.p.i0(objArr, i3, objArr2, i3 + 2, i13);
        objArr2[iT - 1] = oVarJ;
        kotlin.collections.p.i0(objArr, iT, objArr2, i13, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.f35b == 0) {
            return this.f36d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f34a);
        int length = this.f36d.length;
        for (int i3 = iBitCount * 2; i3 < length; i3++) {
            iBitCount += s(i3).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        p119ic.g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, this.f36d.length));
        int i3 = gVarV0.f31153a;
        int i10 = gVarV0.f31154b;
        int i11 = gVarV0.c;
        if ((i11 > 0 && i3 <= i10) || (i11 < 0 && i10 <= i3)) {
            while (!kotlin.jvm.internal.h.b(obj, this.f36d[i3])) {
                if (i3 != i10) {
                    i3 += i11;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i3, int i10, Object obj) {
        int iJ = 1 << F0.a.J(i3, i10);
        if (h(iJ)) {
            return kotlin.jvm.internal.h.b(obj, this.f36d[f(iJ)]);
        }
        if (!i(iJ)) {
            return false;
        }
        o oVarS = s(t(iJ));
        return i10 == 30 ? oVarS.c(obj) : oVarS.d(i3, i10 + 5, obj);
    }

    public final boolean e(o oVar) {
        if (this == oVar) {
            return true;
        }
        if (this.f35b == oVar.f35b && this.f34a == oVar.f34a) {
            int length = this.f36d.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (this.f36d[i3] == oVar.f36d[i3]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i3) {
        return Integer.bitCount((i3 - 1) & this.f34a) * 2;
    }

    public final Object g(int i3, int i10, Object obj) {
        int iJ = 1 << F0.a.J(i3, i10);
        if (h(iJ)) {
            int iF = f(iJ);
            if (kotlin.jvm.internal.h.b(obj, this.f36d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iJ)) {
            return null;
        }
        o oVarS = s(t(iJ));
        if (i10 != 30) {
            return oVarS.g(i3, i10 + 5, obj);
        }
        p119ic.g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, oVarS.f36d.length));
        int i11 = gVarV0.f31153a;
        int i12 = gVarV0.f31154b;
        int i13 = gVarV0.c;
        if ((i13 <= 0 || i11 > i12) && (i13 >= 0 || i12 > i11)) {
            return null;
        }
        while (!kotlin.jvm.internal.h.b(obj, oVarS.f36d[i11])) {
            if (i11 == i12) {
                return null;
            }
            i11 += i13;
        }
        return oVarS.x(i11);
    }

    public final boolean h(int i3) {
        return (i3 & this.f34a) != 0;
    }

    public final boolean i(int i3) {
        return (i3 & this.f35b) != 0;
    }

    public final o k(int i3, e eVar) {
        eVar.g(eVar.f17f - 1);
        eVar.f15d = x(i3);
        Object[] objArr = this.f36d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != eVar.f14b) {
            return new o(0, 0, F0.a.e(objArr, i3), eVar.f14b);
        }
        this.f36d = F0.a.e(objArr, i3);
        return this;
    }

    public final o l(int i3, Object obj, Object obj2, int i10, e eVar) {
        e eVar2;
        o oVarL;
        int iJ = 1 << F0.a.J(i3, i10);
        boolean zH = h(iJ);
        D.b bVar = this.c;
        if (zH) {
            int iF = f(iJ);
            if (!kotlin.jvm.internal.h.b(obj, this.f36d[iF])) {
                eVar.g(eVar.f17f + 1);
                D.b bVar2 = eVar.f14b;
                if (bVar != bVar2) {
                    return new o(this.f34a ^ iJ, this.f35b | iJ, a(iF, iJ, i3, obj, obj2, i10, bVar2), bVar2);
                }
                this.f36d = a(iF, iJ, i3, obj, obj2, i10, bVar2);
                this.f34a ^= iJ;
                this.f35b |= iJ;
                return this;
            }
            eVar.f15d = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (bVar == eVar.f14b) {
                this.f36d[iF + 1] = obj2;
                return this;
            }
            eVar.f16e++;
            Object[] objArr = this.f36d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new o(this.f34a, this.f35b, objArrCopyOf, eVar.f14b);
        }
        if (!i(iJ)) {
            eVar.g(eVar.f17f + 1);
            D.b bVar3 = eVar.f14b;
            int iF2 = f(iJ);
            if (bVar != bVar3) {
                return new o(this.f34a | iJ, this.f35b, F0.a.d(this.f36d, iF2, obj, obj2), bVar3);
            }
            this.f36d = F0.a.d(this.f36d, iF2, obj, obj2);
            this.f34a |= iJ;
            return this;
        }
        int iT = t(iJ);
        o oVarS = s(iT);
        if (i10 == 30) {
            p119ic.g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, oVarS.f36d.length));
            int i11 = gVarV0.f31153a;
            int i12 = gVarV0.f31154b;
            int i13 = gVarV0.c;
            if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                while (true) {
                    if (!kotlin.jvm.internal.h.b(obj, oVarS.f36d[i11])) {
                        if (i11 == i12) {
                            eVar.g(eVar.f17f + 1);
                            oVarL = new o(0, 0, F0.a.d(oVarS.f36d, 0, obj, obj2), eVar.f14b);
                            break;
                        }
                        i11 += i13;
                    } else {
                        eVar.f15d = oVarS.x(i11);
                        if (oVarS.c != eVar.f14b) {
                            eVar.f16e++;
                            Object[] objArr2 = oVarS.f36d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            kotlin.jvm.internal.h.f(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i11 + 1] = obj2;
                            oVarL = new o(0, 0, objArrCopyOf2, eVar.f14b);
                            break;
                        }
                        oVarS.f36d[i11 + 1] = obj2;
                        oVarL = oVarS;
                        break;
                    }
                }
            } else {
                eVar.g(eVar.f17f + 1);
                oVarL = new o(0, 0, F0.a.d(oVarS.f36d, 0, obj, obj2), eVar.f14b);
                break;
            }
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            oVarL = oVarS.l(i3, obj, obj2, i10 + 5, eVar2);
        }
        return oVarS == oVarL ? this : r(iT, oVarL, eVar2.f14b);
    }

    public final o m(o oVar, int i3, D.a aVar, e eVar) {
        o oVar2;
        Object[] objArr;
        o oVarJ;
        if (this == oVar) {
            aVar.f788a += b();
            return this;
        }
        int i10 = 0;
        if (i3 > 30) {
            D.b bVar = eVar.f14b;
            int i11 = oVar.f35b;
            Object[] objArr2 = this.f36d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + oVar.f36d.length);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f36d.length;
            p119ic.g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, oVar.f36d.length));
            int i12 = gVarV0.f31153a;
            int i13 = gVarV0.f31154b;
            int i14 = gVarV0.c;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (c(oVar.f36d[i12])) {
                        aVar.f788a++;
                    } else {
                        Object[] objArr3 = oVar.f36d;
                        objArrCopyOf[length] = objArr3[i12];
                        objArrCopyOf[length + 1] = objArr3[i12 + 1];
                        length += 2;
                    }
                    if (i12 == i13) {
                        break;
                    }
                    i12 += i14;
                }
            }
            if (length != this.f36d.length) {
                if (length == oVar.f36d.length) {
                    return oVar;
                }
                if (length == objArrCopyOf.length) {
                    return new o(0, 0, objArrCopyOf, bVar);
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
                kotlin.jvm.internal.h.f(objArrCopyOf2, "copyOf(this, newSize)");
                return new o(0, 0, objArrCopyOf2, bVar);
            }
        } else {
            int i15 = this.f35b | oVar.f35b;
            int i16 = this.f34a;
            int i17 = oVar.f34a;
            int i18 = (i16 ^ i17) & (~i15);
            int i19 = i16 & i17;
            int i20 = i18;
            while (i19 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i19);
                if (kotlin.jvm.internal.h.b(this.f36d[f(iLowestOneBit)], oVar.f36d[oVar.f(iLowestOneBit)])) {
                    i20 |= iLowestOneBit;
                } else {
                    i15 |= iLowestOneBit;
                }
                i19 ^= iLowestOneBit;
            }
            if ((i15 & i20) != 0) {
                C0663c.U("Check failed.");
                throw null;
            }
            if (kotlin.jvm.internal.h.b(this.c, eVar.f14b) && this.f34a == i20 && this.f35b == i15) {
                oVar2 = this;
            } else {
                oVar2 = new o(i20, i15, new Object[Integer.bitCount(i15) + (Integer.bitCount(i20) * 2)], null);
            }
            int i21 = i15;
            int i22 = 0;
            while (i21 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i21);
                Object[] objArr4 = oVar2.f36d;
                int length2 = (objArr4.length - 1) - i22;
                if (i(iLowestOneBit2)) {
                    oVarJ = s(t(iLowestOneBit2));
                    if (oVar.i(iLowestOneBit2)) {
                        oVarJ = oVarJ.m(oVar.s(oVar.t(iLowestOneBit2)), i3 + 5, aVar, eVar);
                        objArr = objArr4;
                    } else if (oVar.h(iLowestOneBit2)) {
                        int iF = oVar.f(iLowestOneBit2);
                        Object obj = oVar.f36d[iF];
                        Object objX = oVar.x(iF);
                        int i23 = eVar.f17f;
                        objArr = objArr4;
                        oVarJ = oVarJ.l(obj != null ? obj.hashCode() : i10, obj, objX, i3 + 5, eVar);
                        if (eVar.f17f == i23) {
                            aVar.f788a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (oVar.i(iLowestOneBit2)) {
                        o oVarS = oVar.s(oVar.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.f36d[iF2];
                            int i24 = i3 + 5;
                            if (oVarS.d(obj2 != null ? obj2.hashCode() : 0, i24, obj2)) {
                                aVar.f788a++;
                                oVarJ = oVarS;
                            } else {
                                oVarJ = oVarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i24, eVar);
                            }
                        } else {
                            oVarJ = oVarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.f36d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = oVar.f(iLowestOneBit2);
                        Object obj4 = oVar.f36d[iF4];
                        oVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, oVar.x(iF4), i3 + 5, eVar.f14b);
                    }
                }
                objArr[length2] = oVarJ;
                i22++;
                i21 ^= iLowestOneBit2;
                i10 = 0;
            }
            int i25 = 0;
            while (i20 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i20);
                int i26 = i25 * 2;
                if (oVar.h(iLowestOneBit3)) {
                    int iF5 = oVar.f(iLowestOneBit3);
                    Object[] objArr5 = oVar2.f36d;
                    objArr5[i26] = oVar.f36d[iF5];
                    objArr5[i26 + 1] = oVar.x(iF5);
                    if (h(iLowestOneBit3)) {
                        aVar.f788a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = oVar2.f36d;
                    objArr6[i26] = this.f36d[iF6];
                    objArr6[i26 + 1] = x(iF6);
                }
                i25++;
                i20 ^= iLowestOneBit3;
            }
            if (!e(oVar2)) {
                return oVar.e(oVar2) ? oVar : oVar2;
            }
        }
        return this;
    }

    public final o n(int i3, Object obj, int i10, e eVar) {
        o oVarN;
        int iJ = 1 << F0.a.J(i3, i10);
        if (h(iJ)) {
            int iF = f(iJ);
            if (kotlin.jvm.internal.h.b(obj, this.f36d[iF])) {
                return p(iF, iJ, eVar);
            }
        } else if (i(iJ)) {
            int iT = t(iJ);
            o oVarS = s(iT);
            if (i10 == 30) {
                p119ic.g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, oVarS.f36d.length));
                int i11 = gVarV0.f31153a;
                int i12 = gVarV0.f31154b;
                int i13 = gVarV0.c;
                if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                    while (true) {
                        if (!kotlin.jvm.internal.h.b(obj, oVarS.f36d[i11])) {
                            if (i11 == i12) {
                                oVarN = oVarS;
                                break;
                            }
                            i11 += i13;
                        } else {
                            oVarN = oVarS.k(i11, eVar);
                            break;
                        }
                    }
                } else {
                    oVarN = oVarS;
                    break;
                }
            } else {
                oVarN = oVarS.n(i3, obj, i10 + 5, eVar);
            }
            return q(oVarS, oVarN, iT, iJ, eVar.f14b);
        }
        return this;
    }

    public final o o(int i3, Object obj, Object obj2, int i10, e eVar) {
        o oVar;
        o oVarO;
        int iJ = 1 << F0.a.J(i3, i10);
        if (h(iJ)) {
            int iF = f(iJ);
            if (kotlin.jvm.internal.h.b(obj, this.f36d[iF]) && kotlin.jvm.internal.h.b(obj2, x(iF))) {
                return p(iF, iJ, eVar);
            }
        } else if (i(iJ)) {
            int iT = t(iJ);
            o oVarS = s(iT);
            if (i10 == 30) {
                p119ic.g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, oVarS.f36d.length));
                int i11 = gVarV0.f31153a;
                int i12 = gVarV0.f31154b;
                int i13 = gVarV0.c;
                if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                    while (true) {
                        if (!kotlin.jvm.internal.h.b(obj, oVarS.f36d[i11]) || !kotlin.jvm.internal.h.b(obj2, oVarS.x(i11))) {
                            if (i11 == i12) {
                                oVarO = oVarS;
                                break;
                            }
                            i11 += i13;
                        } else {
                            oVarO = oVarS.k(i11, eVar);
                            break;
                        }
                    }
                } else {
                    oVarO = oVarS;
                    break;
                }
                oVar = oVarS;
            } else {
                oVar = oVarS;
                oVarO = oVar.o(i3, obj, obj2, i10 + 5, eVar);
            }
            return q(oVar, oVarO, iT, iJ, eVar.f14b);
        }
        return this;
    }

    public final o p(int i3, int i10, e eVar) {
        eVar.g(eVar.f17f - 1);
        eVar.f15d = x(i3);
        Object[] objArr = this.f36d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.c != eVar.f14b) {
            return new o(i10 ^ this.f34a, this.f35b, F0.a.e(objArr, i3), eVar.f14b);
        }
        this.f36d = F0.a.e(objArr, i3);
        this.f34a ^= i10;
        return this;
    }

    public final o q(o oVar, o oVar2, int i3, int i10, D.b bVar) {
        D.b bVar2 = this.c;
        if (oVar2 != null) {
            return (bVar2 == bVar || oVar != oVar2) ? r(i3, oVar2, bVar) : this;
        }
        Object[] objArr = this.f36d;
        if (objArr.length == 1) {
            return null;
        }
        if (bVar2 != bVar) {
            return new o(this.f34a, i10 ^ this.f35b, F0.a.f(objArr, i3), bVar);
        }
        this.f36d = F0.a.f(objArr, i3);
        this.f35b ^= i10;
        return this;
    }

    public final o r(int i3, o oVar, D.b bVar) {
        Object[] objArr = this.f36d;
        if (objArr.length == 1 && oVar.f36d.length == 2 && oVar.f35b == 0) {
            oVar.f34a = this.f35b;
            return oVar;
        }
        if (this.c == bVar) {
            objArr[i3] = oVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i3] = oVar;
        return new o(this.f34a, this.f35b, objArrCopyOf, bVar);
    }

    public final o s(int i3) {
        Object obj = this.f36d[i3];
        kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (o) obj;
    }

    public final int t(int i3) {
        return (this.f36d.length - 1) - Integer.bitCount((i3 - 1) & this.f35b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d5, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00de, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        r14.c = w(r12, r4, (A.o) r14.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00eb, code lost:
    
        return r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final A.n u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A.o.u(int, int, java.lang.Object, java.lang.Object):A.n");
    }

    public final o v(int i3, int i10, Object obj) {
        o oVarV;
        int iJ = 1 << F0.a.J(i3, i10);
        if (h(iJ)) {
            int iF = f(iJ);
            if (kotlin.jvm.internal.h.b(obj, this.f36d[iF])) {
                Object[] objArr = this.f36d;
                if (objArr.length != 2) {
                    return new o(this.f34a ^ iJ, this.f35b, F0.a.e(objArr, iF), null);
                }
                return null;
            }
            return this;
        }
        if (i(iJ)) {
            int iT = t(iJ);
            o oVarS = s(iT);
            if (i10 == 30) {
                p119ic.g gVarV0 = p000a.a.v0(2, p000a.a.D0(0, oVarS.f36d.length));
                int i11 = gVarV0.f31153a;
                int i12 = gVarV0.f31154b;
                int i13 = gVarV0.c;
                if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                    while (true) {
                        if (!kotlin.jvm.internal.h.b(obj, oVarS.f36d[i11])) {
                            if (i11 == i12) {
                                oVarV = oVarS;
                                break;
                            }
                            i11 += i13;
                        } else {
                            Object[] objArr2 = oVarS.f36d;
                            if (objArr2.length != 2) {
                                oVarV = new o(0, 0, F0.a.e(objArr2, i11), null);
                                break;
                            }
                            oVarV = null;
                            break;
                        }
                    }
                } else {
                    oVarV = oVarS;
                    break;
                }
            } else {
                oVarV = oVarS.v(i3, i10 + 5, obj);
            }
            if (oVarV == null) {
                Object[] objArr3 = this.f36d;
                if (objArr3.length != 1) {
                    return new o(this.f34a, iJ ^ this.f35b, F0.a.f(objArr3, iT), null);
                }
                return null;
            }
            if (oVarS != oVarV) {
                return w(iT, iJ, oVarV);
            }
        }
        return this;
    }

    public final o w(int i3, int i10, o oVar) {
        Object[] objArr = oVar.f36d;
        if (objArr.length != 2 || oVar.f35b != 0) {
            Object[] objArr2 = this.f36d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i3] = oVar;
            return new o(this.f34a, this.f35b, objArrCopyOf, null);
        }
        if (this.f36d.length == 1) {
            oVar.f34a = this.f35b;
            return oVar;
        }
        int iF = f(i10);
        Object[] objArr3 = this.f36d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        kotlin.jvm.internal.h.f(objArrCopyOf2, "copyOf(this, newSize)");
        kotlin.collections.p.i0(objArrCopyOf2, i3 + 2, objArrCopyOf2, i3 + 1, objArr3.length);
        kotlin.collections.p.i0(objArrCopyOf2, iF + 2, objArrCopyOf2, iF, i3);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new o(this.f34a ^ i10, i10 ^ this.f35b, objArrCopyOf2, null);
    }

    public final Object x(int i3) {
        return this.f36d[i3 + 1];
    }
}
