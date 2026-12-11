package androidx.compose.runtime.snapshots;

import B4.C0165e;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0689m;
import androidx.compose.runtime.L0;
import androidx.compose.runtime.T;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10957b;
    public androidx.collection.r c;
    public int j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10958d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0165e f10959e = new C0165e(20);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.collection.t f10960f = new androidx.collection.t();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.collection.w f10961g = new androidx.collection.w();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f10962h = new androidx.compose.runtime.collection.d(new androidx.compose.runtime.D[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0689m f10963i = new C0689m(this, 1);
    public final C0165e k = new C0165e(20);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f10964l = new HashMap();

    public t(Function1 function1) {
        this.f10956a = function1;
    }

    public final void a(Object obj, Function1 function1, p051dc.a aVar) {
        boolean z10;
        int i3;
        int i10;
        Object obj2 = this.f10957b;
        androidx.collection.r rVar = this.c;
        int i11 = this.f10958d;
        this.f10957b = obj;
        this.c = (androidx.collection.r) this.f10960f.b(obj);
        if (this.f10958d == -1) {
            this.f10958d = l.k().d();
        }
        C0689m c0689m = this.f10963i;
        androidx.compose.runtime.collection.d dVarY = C0663c.y();
        boolean z11 = true;
        try {
            dVarY.b(c0689m);
            q.c(aVar, function1);
            dVarY.m(dVarY.c - 1);
            Object obj3 = this.f10957b;
            kotlin.jvm.internal.h.d(obj3);
            int i12 = this.f10958d;
            androidx.collection.r rVar2 = this.c;
            if (rVar2 != null) {
                long[] jArr = rVar2.f8081a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j = jArr[i13];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            z10 = z11;
                            int i16 = 0;
                            while (i16 < i15) {
                                if ((j & 255) < 128) {
                                    int i17 = (i13 << 3) + i16;
                                    i10 = i14;
                                    Object obj4 = rVar2.f8082b[i17];
                                    i3 = i16;
                                    boolean z12 = rVar2.c[i17] != i12 ? z10 : false;
                                    if (z12) {
                                        d(obj3, obj4);
                                    }
                                    if (z12) {
                                        rVar2.e(i17);
                                    }
                                } else {
                                    i3 = i16;
                                    i10 = i14;
                                }
                                j >>= i10;
                                i16 = i3 + 1;
                                i14 = i10;
                            }
                            if (i15 != i14) {
                                break;
                            }
                        } else {
                            z10 = z11;
                        }
                        if (i13 == length) {
                            break;
                        }
                        i13++;
                        z11 = z10;
                    }
                }
            }
            this.f10957b = obj2;
            this.c = rVar;
            this.f10958d = i11;
        } catch (Throwable th) {
            dVarY.m(dVarY.c - 1);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0288 A[DONT_INVERT, PHI: r13
  0x0288: PHI (r13v32 boolean) = (r13v31 boolean), (r13v33 boolean) binds: [B:107:0x0260, B:115:0x0286] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x028a A[LOOP:6: B:106:0x0256->B:117:0x028a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x04c1 A[DONT_INVERT, PHI: r13
  0x04c1: PHI (r13v11 boolean) = (r13v10 boolean), (r13v12 boolean) binds: [B:208:0x0499, B:216:0x04bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x04c3 A[LOOP:20: B:207:0x048f->B:218:0x04c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:239:0x0524 A[DONT_INVERT, PHI: r13
  0x0524: PHI (r13v5 boolean) = (r13v4 boolean), (r13v6 boolean) binds: [B:230:0x04fc, B:238:0x0522] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:240:0x0526 A[LOOP:18: B:229:0x04f2->B:240:0x0526, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:297:0x0169 A[EDGE_INSN: B:297:0x0169->B:62:0x0169 BREAK  A[LOOP:4: B:46:0x0108->B:58:0x0144], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0291 A[EDGE_INSN: B:302:0x0291->B:119:0x0291 BREAK  A[LOOP:6: B:106:0x0256->B:117:0x028a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0237 A[EDGE_INSN: B:307:0x0237->B:99:0x0237 BREAK  A[LOOP:8: B:84:0x01ed->B:95:0x0221], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x052d A[EDGE_INSN: B:321:0x052d->B:242:0x052d BREAK  A[LOOP:18: B:229:0x04f2->B:240:0x0526], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x04d5 A[EDGE_INSN: B:332:0x04d5->B:222:0x04d5 BREAK  A[LOOP:20: B:207:0x048f->B:218:0x04c3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0142 A[DONT_INVERT, PHI: r33
  0x0142: PHI (r33v17 boolean) = (r33v16 boolean), (r33v18 boolean) binds: [B:47:0x0116, B:56:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0144 A[LOOP:4: B:46:0x0108->B:58:0x0144, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:94:0x021f A[DONT_INVERT, PHI: r13
  0x021f: PHI (r13v41 boolean) = (r13v40 boolean), (r13v42 boolean) binds: [B:85:0x01f7, B:93:0x021d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0221 A[LOOP:8: B:84:0x01ed->B:95:0x0221, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x022d  */
    public final boolean b(Set set) {
        char c;
        long j;
        boolean z10;
        Iterator it;
        String str;
        C0165e c0165e;
        Object objB;
        Object[] objArr;
        Iterator it2;
        int i3;
        String str2;
        C0165e c0165e2;
        long j2;
        long[] jArr;
        androidx.compose.runtime.collection.d dVar;
        Object[] objArr2;
        int i10;
        androidx.collection.r rVar;
        long[] jArr2;
        T t3;
        Object[] objArr3;
        long[] jArr3;
        T t8;
        Object[] objArr4;
        int i11;
        int i12;
        int i13;
        long j3;
        Object obj;
        Object objB2;
        Object obj2;
        int i14;
        int i15;
        long j9;
        int i16;
        T t10 = T.f10671f;
        boolean z11 = set instanceof androidx.compose.runtime.collection.e;
        String str3 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
        androidx.compose.runtime.collection.d dVar2 = this.f10962h;
        C0165e c0165e3 = this.k;
        HashMap map = this.f10964l;
        C0165e c0165e4 = this.f10959e;
        androidx.collection.w wVar = this.f10961g;
        if (z11) {
            androidx.collection.B b10 = ((androidx.compose.runtime.collection.e) set).f10721a;
            Object[] objArr5 = b10.f8028b;
            long[] jArr4 = b10.f8027a;
            c = 7;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i17 = 0;
                z10 = false;
                j = -9187201950435737472L;
                while (true) {
                    int i18 = 8;
                    long j10 = jArr4[i17];
                    int i19 = i17;
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i19 - length)) >>> 31);
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j10 & 255) < 128) {
                                jArr3 = jArr4;
                                Object obj3 = objArr5[(i19 << 3) + i21];
                                t8 = t10;
                                if (obj3 instanceof z) {
                                    objArr4 = objArr5;
                                    if (!((z) obj3).i(2)) {
                                    }
                                    i21 = i13 + 1;
                                    i18 = 8;
                                    t10 = t8;
                                    objArr5 = objArr4;
                                    length = i11;
                                    i20 = i12;
                                    j10 = j3 >> 8;
                                    jArr4 = jArr3;
                                } else {
                                    objArr4 = objArr5;
                                }
                                if (!((androidx.collection.t) c0165e3.f234b).a(obj3) || (objB2 = ((androidx.collection.t) c0165e3.f234b).b(obj3)) == null) {
                                    obj = obj3;
                                    i11 = length;
                                    i12 = i20;
                                    i13 = i21;
                                    j3 = j10;
                                } else if (objB2 instanceof androidx.collection.w) {
                                    androidx.collection.w wVar2 = (androidx.collection.w) objB2;
                                    Object[] objArr6 = wVar2.f8028b;
                                    long[] jArr5 = wVar2.f8027a;
                                    int length2 = jArr5.length - 2;
                                    if (length2 >= 0) {
                                        i13 = i21;
                                        boolean z12 = z10;
                                        int i22 = 0;
                                        while (true) {
                                            long j11 = jArr5[i22];
                                            j3 = j10;
                                            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i23 = 8 - ((~(i22 - length2)) >>> 31);
                                                int i24 = 0;
                                                while (i24 < i23) {
                                                    if ((j11 & 255) < 128) {
                                                        j9 = j11;
                                                        androidx.compose.runtime.D d10 = (androidx.compose.runtime.D) objArr6[(i22 << 3) + i24];
                                                        kotlin.jvm.internal.h.e(d10, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                        Object obj4 = map.get(d10);
                                                        i16 = i24;
                                                        L0 l3 = d10.c;
                                                        if (l3 == null) {
                                                            l3 = t8;
                                                        }
                                                        if (l3.a(d10.l().f10627f, obj4)) {
                                                            obj2 = obj3;
                                                            i14 = length;
                                                            i15 = i20;
                                                            dVar2.b(d10);
                                                        } else {
                                                            Object objB3 = ((androidx.collection.t) c0165e4.f234b).b(d10);
                                                            if (objB3 == null) {
                                                                obj2 = obj3;
                                                                i14 = length;
                                                                i15 = i20;
                                                            } else if (objB3 instanceof androidx.collection.w) {
                                                                androidx.collection.w wVar3 = (androidx.collection.w) objB3;
                                                                Object[] objArr7 = wVar3.f8028b;
                                                                long[] jArr6 = wVar3.f8027a;
                                                                int length3 = jArr6.length - 2;
                                                                if (length3 >= 0) {
                                                                    i14 = length;
                                                                    i15 = i20;
                                                                    int i25 = 0;
                                                                    while (true) {
                                                                        long j12 = jArr6[i25];
                                                                        long[] jArr7 = jArr6;
                                                                        obj2 = obj3;
                                                                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                            if (i25 != length3) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            i25++;
                                                                            obj3 = obj2;
                                                                            jArr6 = jArr7;
                                                                            i18 = 8;
                                                                        } else {
                                                                            int i26 = 8 - ((~(i25 - length3)) >>> 31);
                                                                            for (int i27 = 0; i27 < i26; i27++) {
                                                                                if ((j12 & 255) < 128) {
                                                                                    wVar.d(objArr7[(i25 << 3) + i27]);
                                                                                    z12 = true;
                                                                                }
                                                                                j12 >>= i18;
                                                                            }
                                                                            if (i26 != i18) {
                                                                                break;
                                                                            }
                                                                            if (i25 != length3) {
                                                                                break;
                                                                            }
                                                                            i25++;
                                                                            obj3 = obj2;
                                                                            jArr6 = jArr7;
                                                                            i18 = 8;
                                                                        }
                                                                    }
                                                                } else {
                                                                    obj2 = obj3;
                                                                    i14 = length;
                                                                    i15 = i20;
                                                                }
                                                            } else {
                                                                obj2 = obj3;
                                                                i14 = length;
                                                                i15 = i20;
                                                                wVar.d(objB3);
                                                                z12 = true;
                                                            }
                                                        }
                                                    } else {
                                                        obj2 = obj3;
                                                        i14 = length;
                                                        i15 = i20;
                                                        j9 = j11;
                                                        i16 = i24;
                                                    }
                                                    j11 = j9 >> 8;
                                                    i24 = i16 + 1;
                                                    i18 = 8;
                                                    length = i14;
                                                    i20 = i15;
                                                    obj3 = obj2;
                                                }
                                                obj = obj3;
                                                i11 = length;
                                                i12 = i20;
                                                if (i23 != i18) {
                                                    break;
                                                }
                                            } else {
                                                obj = obj3;
                                                i11 = length;
                                                i12 = i20;
                                            }
                                            if (i22 == length2) {
                                                break;
                                            }
                                            i22++;
                                            i18 = 8;
                                            j10 = j3;
                                            length = i11;
                                            i20 = i12;
                                            obj3 = obj;
                                        }
                                        z10 = z12;
                                    } else {
                                        obj = obj3;
                                        i11 = length;
                                        i12 = i20;
                                        i13 = i21;
                                        j3 = j10;
                                    }
                                } else {
                                    obj = obj3;
                                    i11 = length;
                                    i12 = i20;
                                    i13 = i21;
                                    j3 = j10;
                                    androidx.compose.runtime.D d11 = (androidx.compose.runtime.D) objB2;
                                    Object obj5 = map.get(d11);
                                    L0 l10 = d11.c;
                                    if (l10 == null) {
                                        l10 = t8;
                                    }
                                    if (l10.a(d11.l().f10627f, obj5)) {
                                        dVar2.b(d11);
                                    } else {
                                        Object objB4 = ((androidx.collection.t) c0165e4.f234b).b(d11);
                                        if (objB4 != null) {
                                            if (objB4 instanceof androidx.collection.w) {
                                                androidx.collection.w wVar4 = (androidx.collection.w) objB4;
                                                Object[] objArr8 = wVar4.f8028b;
                                                long[] jArr8 = wVar4.f8027a;
                                                int length4 = jArr8.length - 2;
                                                if (length4 >= 0) {
                                                    int i28 = 0;
                                                    while (true) {
                                                        long j13 = jArr8[i28];
                                                        if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                            if (i28 != length4) {
                                                                break;
                                                                break;
                                                            }
                                                            i28++;
                                                        } else {
                                                            int i29 = 8 - ((~(i28 - length4)) >>> 31);
                                                            for (int i30 = 0; i30 < i29; i30++) {
                                                                if ((j13 & 255) < 128) {
                                                                    wVar.d(objArr8[(i28 << 3) + i30]);
                                                                    z10 = true;
                                                                }
                                                                j13 >>= 8;
                                                            }
                                                            if (i29 != 8) {
                                                                break;
                                                            }
                                                            if (i28 != length4) {
                                                                break;
                                                            }
                                                            i28++;
                                                        }
                                                    }
                                                }
                                            } else {
                                                wVar.d(objB4);
                                                z10 = true;
                                            }
                                        }
                                    }
                                }
                                Object objB5 = ((androidx.collection.t) c0165e4.f234b).b(obj);
                                if (objB5 != null) {
                                    if (objB5 instanceof androidx.collection.w) {
                                        androidx.collection.w wVar5 = (androidx.collection.w) objB5;
                                        Object[] objArr9 = wVar5.f8028b;
                                        long[] jArr9 = wVar5.f8027a;
                                        int length5 = jArr9.length - 2;
                                        if (length5 >= 0) {
                                            int i31 = 0;
                                            while (true) {
                                                long j14 = jArr9[i31];
                                                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i31 != length5) {
                                                        break;
                                                        break;
                                                    }
                                                    i31++;
                                                } else {
                                                    int i32 = 8 - ((~(i31 - length5)) >>> 31);
                                                    for (int i33 = 0; i33 < i32; i33++) {
                                                        if ((j14 & 255) < 128) {
                                                            wVar.d(objArr9[(i31 << 3) + i33]);
                                                            z10 = true;
                                                        }
                                                        j14 >>= 8;
                                                    }
                                                    if (i32 != 8) {
                                                        break;
                                                    }
                                                    if (i31 != length5) {
                                                        break;
                                                    }
                                                    i31++;
                                                }
                                            }
                                        }
                                    } else {
                                        wVar.d(objB5);
                                        z10 = true;
                                    }
                                }
                                i21 = i13 + 1;
                                i18 = 8;
                                t10 = t8;
                                objArr5 = objArr4;
                                length = i11;
                                i20 = i12;
                                j10 = j3 >> 8;
                                jArr4 = jArr3;
                            } else {
                                jArr3 = jArr4;
                                t8 = t10;
                                objArr4 = objArr5;
                            }
                            i11 = length;
                            i12 = i20;
                            i13 = i21;
                            j3 = j10;
                            i21 = i13 + 1;
                            i18 = 8;
                            t10 = t8;
                            objArr5 = objArr4;
                            length = i11;
                            i20 = i12;
                            j10 = j3 >> 8;
                            jArr4 = jArr3;
                        }
                        jArr2 = jArr4;
                        t3 = t10;
                        objArr3 = objArr5;
                        int i34 = length;
                        if (i20 != i18) {
                            break;
                        }
                        length = i34;
                    } else {
                        jArr2 = jArr4;
                        t3 = t10;
                        objArr3 = objArr5;
                    }
                    if (i19 == length) {
                        break;
                    }
                    i17 = i19 + 1;
                    t10 = t3;
                    jArr4 = jArr2;
                    objArr5 = objArr3;
                }
            } else {
                j = -9187201950435737472L;
                z10 = false;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            Iterator it3 = set.iterator();
            z10 = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof z) || ((z) next).i(2)) {
                    if (!((androidx.collection.t) c0165e3.f234b).a(next) || (objB = ((androidx.collection.t) c0165e3.f234b).b(next)) == null) {
                        it = it3;
                        str = str3;
                        c0165e = c0165e3;
                    } else if (objB instanceof androidx.collection.w) {
                        androidx.collection.w wVar6 = (androidx.collection.w) objB;
                        Object[] objArr10 = wVar6.f8028b;
                        long[] jArr10 = wVar6.f8027a;
                        int length6 = jArr10.length - 2;
                        if (length6 >= 0) {
                            int i35 = 0;
                            while (true) {
                                long j15 = jArr10[i35];
                                long[] jArr11 = jArr10;
                                Object[] objArr11 = objArr10;
                                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i36 = 8 - ((~(i35 - length6)) >>> 31);
                                    int i37 = 0;
                                    while (i37 < i36) {
                                        if ((j15 & 255) < 128) {
                                            it2 = it3;
                                            androidx.compose.runtime.D d12 = (androidx.compose.runtime.D) objArr11[(i35 << 3) + i37];
                                            kotlin.jvm.internal.h.e(d12, str3);
                                            i3 = i37;
                                            Object obj6 = map.get(d12);
                                            str2 = str3;
                                            L0 l11 = d12.c;
                                            if (l11 == null) {
                                                l11 = t10;
                                            }
                                            c0165e2 = c0165e3;
                                            if (l11.a(d12.l().f10627f, obj6)) {
                                                j2 = j15;
                                                dVar2.b(d12);
                                            } else {
                                                Object objB6 = ((androidx.collection.t) c0165e4.f234b).b(d12);
                                                if (objB6 != null) {
                                                    if (objB6 instanceof androidx.collection.w) {
                                                        androidx.collection.w wVar7 = (androidx.collection.w) objB6;
                                                        Object[] objArr12 = wVar7.f8028b;
                                                        long[] jArr12 = wVar7.f8027a;
                                                        int length7 = jArr12.length - 2;
                                                        if (length7 >= 0) {
                                                            boolean z13 = z10;
                                                            int i38 = 0;
                                                            while (true) {
                                                                long j16 = jArr12[i38];
                                                                j2 = j15;
                                                                if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i39 = 8 - ((~(i38 - length7)) >>> 31);
                                                                    int i40 = 0;
                                                                    while (i40 < i39) {
                                                                        if ((j16 & 255) < 128) {
                                                                            wVar.d(objArr12[(i38 << 3) + i40]);
                                                                            z13 = true;
                                                                        }
                                                                        j16 >>= 8;
                                                                        i40++;
                                                                        jArr12 = jArr12;
                                                                    }
                                                                    jArr = jArr12;
                                                                    if (i39 != 8) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jArr = jArr12;
                                                                }
                                                                if (i38 == length7) {
                                                                    break;
                                                                }
                                                                i38++;
                                                                j15 = j2;
                                                                jArr12 = jArr;
                                                            }
                                                            z10 = z13;
                                                        }
                                                    } else {
                                                        j2 = j15;
                                                        wVar.d(objB6);
                                                        z10 = true;
                                                    }
                                                }
                                            }
                                            j15 = j2 >> 8;
                                            str3 = str2;
                                            c0165e3 = c0165e2;
                                            objArr11 = objArr11;
                                            i37 = i3 + 1;
                                            it3 = it2;
                                        } else {
                                            it2 = it3;
                                            i3 = i37;
                                            str2 = str3;
                                            c0165e2 = c0165e3;
                                        }
                                        j2 = j15;
                                        j15 = j2 >> 8;
                                        str3 = str2;
                                        c0165e3 = c0165e2;
                                        objArr11 = objArr11;
                                        i37 = i3 + 1;
                                        it3 = it2;
                                    }
                                    it = it3;
                                    str = str3;
                                    c0165e = c0165e3;
                                    objArr = objArr11;
                                    if (i36 != 8) {
                                        break;
                                    }
                                } else {
                                    it = it3;
                                    str = str3;
                                    c0165e = c0165e3;
                                    objArr = objArr11;
                                }
                                if (i35 == length6) {
                                    break;
                                }
                                i35++;
                                it3 = it;
                                jArr10 = jArr11;
                                str3 = str;
                                c0165e3 = c0165e;
                                objArr10 = objArr;
                            }
                        } else {
                            it = it3;
                            str = str3;
                            c0165e = c0165e3;
                        }
                    } else {
                        it = it3;
                        str = str3;
                        c0165e = c0165e3;
                        androidx.compose.runtime.D d13 = (androidx.compose.runtime.D) objB;
                        Object obj7 = map.get(d13);
                        L0 l12 = d13.c;
                        if (l12 == null) {
                            l12 = t10;
                        }
                        if (l12.a(d13.l().f10627f, obj7)) {
                            dVar2.b(d13);
                        } else {
                            Object objB7 = ((androidx.collection.t) c0165e4.f234b).b(d13);
                            if (objB7 != null) {
                                if (objB7 instanceof androidx.collection.w) {
                                    androidx.collection.w wVar8 = (androidx.collection.w) objB7;
                                    Object[] objArr13 = wVar8.f8028b;
                                    long[] jArr13 = wVar8.f8027a;
                                    int length8 = jArr13.length - 2;
                                    if (length8 >= 0) {
                                        int i41 = 0;
                                        while (true) {
                                            long j17 = jArr13[i41];
                                            if ((((~j17) << 7) & j17 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                if (i41 != length8) {
                                                    break;
                                                    break;
                                                }
                                                i41++;
                                            } else {
                                                int i42 = 8 - ((~(i41 - length8)) >>> 31);
                                                for (int i43 = 0; i43 < i42; i43++) {
                                                    if ((j17 & 255) < 128) {
                                                        wVar.d(objArr13[(i41 << 3) + i43]);
                                                        z10 = true;
                                                    }
                                                    j17 >>= 8;
                                                }
                                                if (i42 != 8) {
                                                    break;
                                                }
                                                if (i41 != length8) {
                                                    break;
                                                }
                                                i41++;
                                            }
                                        }
                                    }
                                } else {
                                    wVar.d(objB7);
                                    z10 = true;
                                }
                            }
                        }
                    }
                    Object objB8 = ((androidx.collection.t) c0165e4.f234b).b(next);
                    if (objB8 != null) {
                        if (objB8 instanceof androidx.collection.w) {
                            androidx.collection.w wVar9 = (androidx.collection.w) objB8;
                            Object[] objArr14 = wVar9.f8028b;
                            long[] jArr14 = wVar9.f8027a;
                            int length9 = jArr14.length - 2;
                            if (length9 >= 0) {
                                int i44 = 0;
                                while (true) {
                                    long j18 = jArr14[i44];
                                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i44 != length9) {
                                            break;
                                            break;
                                        }
                                        i44++;
                                    } else {
                                        int i45 = 8 - ((~(i44 - length9)) >>> 31);
                                        for (int i46 = 0; i46 < i45; i46++) {
                                            if ((j18 & 255) < 128) {
                                                wVar.d(objArr14[(i44 << 3) + i46]);
                                                z10 = true;
                                            }
                                            j18 >>= 8;
                                        }
                                        if (i45 != 8) {
                                            break;
                                        }
                                        if (i44 != length9) {
                                            break;
                                        }
                                        i44++;
                                    }
                                }
                            }
                        } else {
                            wVar.d(objB8);
                            z10 = true;
                        }
                    }
                } else {
                    it = it3;
                    str = str3;
                    c0165e = c0165e3;
                }
                it3 = it;
                str3 = str;
                c0165e3 = c0165e;
            }
        }
        if (!dVar2.k()) {
            return z10;
        }
        int i47 = dVar2.c;
        if (i47 > 0) {
            Object[] objArr15 = dVar2.f10719a;
            int i48 = 0;
            while (true) {
                androidx.compose.runtime.D d14 = (androidx.compose.runtime.D) objArr15[i48];
                int iD = l.k().d();
                Object objB9 = ((androidx.collection.t) c0165e4.f234b).b(d14);
                if (objB9 != null) {
                    boolean z14 = objB9 instanceof androidx.collection.w;
                    androidx.collection.t tVar = this.f10960f;
                    if (z14) {
                        androidx.collection.w wVar10 = (androidx.collection.w) objB9;
                        Object[] objArr16 = wVar10.f8028b;
                        long[] jArr15 = wVar10.f8027a;
                        int length10 = jArr15.length - 2;
                        if (length10 >= 0) {
                            int i49 = 0;
                            while (true) {
                                long j19 = jArr15[i49];
                                objArr2 = objArr15;
                                i10 = i48;
                                if ((((~j19) << c) & j19 & j) != j) {
                                    int i50 = 8 - ((~(i49 - length10)) >>> 31);
                                    int i51 = 0;
                                    while (i51 < i50) {
                                        if ((j19 & 255) < 128) {
                                            Object obj8 = objArr16[(i49 << 3) + i51];
                                            androidx.collection.r rVar2 = (androidx.collection.r) tVar.b(obj8);
                                            if (rVar2 == null) {
                                                rVar = new androidx.collection.r();
                                                tVar.j(obj8, rVar);
                                            } else {
                                                rVar = rVar2;
                                            }
                                            c(d14, iD, obj8, rVar);
                                        }
                                        j19 >>= 8;
                                        i51++;
                                        dVar2 = dVar2;
                                    }
                                    dVar = dVar2;
                                    if (i50 != 8) {
                                        break;
                                    }
                                } else {
                                    dVar = dVar2;
                                }
                                if (i49 == length10) {
                                    break;
                                }
                                i49++;
                                i48 = i10;
                                objArr15 = objArr2;
                                dVar2 = dVar;
                            }
                        } else {
                            objArr2 = objArr15;
                            i10 = i48;
                            dVar = dVar2;
                        }
                    } else {
                        objArr2 = objArr15;
                        i10 = i48;
                        dVar = dVar2;
                        androidx.collection.r rVar3 = (androidx.collection.r) tVar.b(objB9);
                        if (rVar3 == null) {
                            rVar3 = new androidx.collection.r();
                            tVar.j(objB9, rVar3);
                        }
                        c(d14, iD, objB9, rVar3);
                    }
                } else {
                    objArr2 = objArr15;
                    i10 = i48;
                    dVar = dVar2;
                }
                int i52 = i10 + 1;
                if (i52 >= i47) {
                    break;
                }
                i48 = i52;
                objArr15 = objArr2;
                dVar2 = dVar;
            }
        } else {
            dVar = dVar2;
        }
        dVar.f();
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
    public final void c(Object obj, int i3, Object obj2, androidx.collection.r rVar) {
        int i10;
        if (this.j > 0) {
            return;
        }
        int iB = rVar.b(obj);
        if (iB < 0) {
            iB = ~iB;
            i10 = -1;
        } else {
            i10 = rVar.c[iB];
        }
        rVar.f8082b[iB] = obj;
        rVar.c[iB] = i3;
        if ((obj instanceof androidx.compose.runtime.D) && i10 != i3) {
            androidx.compose.runtime.C cL = ((androidx.compose.runtime.D) obj).l();
            this.f10964l.put(obj, cL.f10627f);
            androidx.collection.r rVar2 = cL.f10626e;
            C0165e c0165e = this.k;
            c0165e.Q(obj);
            Object[] objArr = rVar2.f8082b;
            long[] jArr = rVar2.f8081a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j = jArr[i11];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i11 != length) {
                            break;
                            break;
                        }
                        i11++;
                    } else {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((j & 255) < 128) {
                                y yVar = (y) objArr[(i11 << 3) + i13];
                                if (yVar instanceof z) {
                                    ((z) yVar).j(2);
                                }
                                c0165e.I(yVar, obj);
                            }
                            j >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        } else if (i11 != length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
        }
        if (i10 == -1) {
            if (obj instanceof z) {
                ((z) obj).j(2);
            }
            this.f10959e.I(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        C0165e c0165e = this.f10959e;
        c0165e.P(obj2, obj);
        if (!(obj2 instanceof androidx.compose.runtime.D) || ((androidx.collection.t) c0165e.f234b).a(obj2)) {
            return;
        }
        this.k.Q(obj2);
        this.f10964l.remove(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
    public final void e(Function1 function1) {
        long[] jArr;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i3;
        androidx.collection.t tVar = this.f10960f;
        long[] jArr3 = tVar.f8093a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j3 = jArr3[i10];
            char c10 = 7;
            long j9 = -9187201950435737472L;
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8;
                int i12 = 8 - ((~(i10 - length)) >>> 31);
                int i13 = 0;
                while (i13 < i12) {
                    if ((j3 & 255) < 128) {
                        int i14 = (i10 << 3) + i13;
                        c = c10;
                        Object obj = tVar.f8094b[i14];
                        j2 = j9;
                        androidx.collection.r rVar = (androidx.collection.r) tVar.c[i14];
                        Boolean bool = (Boolean) function1.invoke(obj);
                        if (bool.booleanValue()) {
                            Object[] objArr = rVar.f8082b;
                            int[] iArr = rVar.c;
                            long[] jArr4 = rVar.f8081a;
                            int i15 = i11;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j = j3;
                                int i16 = 0;
                                while (true) {
                                    long j10 = jArr4[i16];
                                    long[] jArr5 = jArr4;
                                    if ((((~j10) << c) & j10 & j2) != j2) {
                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            if ((j10 & 255) < 128) {
                                                int i19 = (i16 << 3) + i18;
                                                Object obj2 = objArr[i19];
                                                int i20 = iArr[i19];
                                                d(obj, obj2);
                                            }
                                            j10 >>= i15;
                                        }
                                        if (i17 != i15) {
                                            break;
                                        }
                                        if (i16 != length2) {
                                            break;
                                        }
                                        i16++;
                                        jArr4 = jArr5;
                                        i15 = 8;
                                    } else if (i16 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i16++;
                                        jArr4 = jArr5;
                                        i15 = 8;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                j = j3;
                            }
                        } else {
                            jArr2 = jArr3;
                            j = j3;
                        }
                        if (bool.booleanValue()) {
                            tVar.h(i14);
                        }
                        i3 = 8;
                    } else {
                        jArr2 = jArr3;
                        j = j3;
                        c = c10;
                        j2 = j9;
                        i3 = i11;
                    }
                    i13++;
                    i11 = i3;
                    j3 = j >> i3;
                    c10 = c;
                    j9 = j2;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i12 != i11) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i10 == length) {
                return;
            }
            i10++;
            jArr3 = jArr;
        }
    }
}
