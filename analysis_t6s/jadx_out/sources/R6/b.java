package R6;

import Q3.l;
import Z6.k;
import com.realsil.sdk.dfu.exception.LoadFileException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends X6.a {
    public static Z6.b A(d dVar) throws LoadFileException {
        int i3;
        int i10 = dVar.f4529b;
        k kVar = dVar.f4538n;
        boolean z10 = dVar.f4539o;
        boolean z11 = dVar.f4541q;
        boolean z12 = dVar.f4542r;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Z6.b bVarE = X6.a.e(dVar);
        S6.c cVar = bVarE.f6665q;
        boolean z13 = false;
        if (cVar == null) {
            P6.a aVarJ = X6.a.j(i10, dVar);
            if (aVarJ != null) {
                arrayList2.add(aVarJ);
                bVarE.f6656f = aVarJ.v();
                bVarE.f6657g = aVarJ.f4090l;
                if (!z11 || bVarE.a(i10)) {
                    if (dVar.f4544t && !J6.a.Y(aVarJ.k)) {
                        bVarE.b(4118);
                        return bVarE;
                    }
                    if (z10 && 1 != X6.a.g(aVarJ, kVar)) {
                        z13 = true;
                    } else {
                        if (z12 && 1 != n(aVarJ, kVar)) {
                            bVarE.b(4109);
                            return bVarE;
                        }
                        arrayList3.add(aVarJ);
                    }
                }
            } else {
                bVarE.b(4097);
            }
            bVarE.f6661m = arrayList2;
            bVarE.f6664p = arrayList3;
            bVarE.f6663o = arrayList;
            if (z10) {
                bVarE.b(4104);
            }
        } else if (!z11 || bVarE.a(i10)) {
            S6.a aVarF = cVar.F();
            if (aVarF != null) {
                P6.a aVarD = aVarF.d(dVar);
                if (z12 && aVarD != null) {
                    if (1 != X6.a.a(aVarD, aVarD.k, kVar)) {
                        F6.b.k("ota header section size check failed: ");
                        bVarE.b(4109);
                        return bVarE;
                    }
                    F6.b.d("preVerify OTA_HEADER_FILE ok, no need to check section size");
                    z12 = false;
                }
            }
            for (S6.a aVar : m(cVar, dVar)) {
                a aVarD2 = a.d(bVarE.f6656f, aVar.f4672i);
                if (aVarD2 != null) {
                    F6.b.j(aVarD2.toString(), X6.a.f5744b);
                    i3 = aVarD2.f4499f;
                } else {
                    i3 = 1;
                }
                P6.a aVarD3 = aVar.d(dVar);
                if (aVarD3 == null) {
                    F6.b.j("not find image: " + aVar.j, X6.a.f5743a);
                } else if (z10 && 1 != X6.a.c(aVarD3, kVar, i3)) {
                    z13 = true;
                } else if (!z12 || 1 == X6.a.a(aVarD3, aVarD3.k, kVar)) {
                    arrayList2.add(aVarD3);
                    arrayList3.add(aVarD3);
                    arrayList.add(aVar);
                }
            }
            cVar.r();
            bVarE.f6661m = arrayList2;
            bVarE.f6664p = arrayList3;
            bVarE.f6663o = arrayList;
            if (z10 && z13 && arrayList3.size() < 1) {
                bVarE.b(4104);
            }
        }
        return bVarE;
    }

    public static ArrayList B(d dVar) {
        Z6.b bVarV = v(dVar);
        return bVarV.f6658h == 4096 ? bVarV.f6664p : new ArrayList();
    }

    public static ArrayList k(S6.c cVar, d dVar) {
        k kVar = dVar.f4538n;
        int i3 = dVar.f4545u;
        if (kVar == null) {
            return cVar.v(dVar);
        }
        ArrayList arrayList = cVar.f4686h;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                S6.a aVar = (S6.a) obj;
                if (S6.c.n(aVar, dVar)) {
                    if ((((kVar == null ? 0 : kVar.f6777g) > 7 && aVar.f4672i == 2817) ? kVar.f6758Q.f6651d : i3) != 1) {
                        S6.c.w(aVar, dVar);
                        if (cVar.m(aVar)) {
                            S6.c.w(aVar, dVar);
                            arrayList2.add(aVar);
                        }
                    } else if (cVar.B(aVar)) {
                        S6.c.w(aVar, dVar);
                        arrayList2.add(aVar);
                    } else if (aVar.e(dVar)) {
                        arrayList2.add(aVar);
                    }
                }
            }
            if (dVar.f4536l) {
                Collections.sort(arrayList2, new P0.a(26));
            }
        }
        return arrayList2;
    }

    public static boolean l(int i3) {
        return i3 == 4 || i3 == 6 || i3 == 7 || i3 == 8;
    }

    public static ArrayList m(S6.c cVar, d dVar) {
        k kVar = dVar.f4538n;
        int i3 = dVar.f4545u;
        if (kVar == null) {
            return cVar.v(dVar);
        }
        ArrayList arrayList = cVar.f4686h;
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                S6.a aVar = (S6.a) obj;
                if (S6.c.n(aVar, dVar)) {
                    if ((((kVar == null ? 0 : kVar.f6777g) > 9 && aVar.f4672i == 2817) ? kVar.f6758Q.f6651d : i3) != 1) {
                        S6.c.w(aVar, dVar);
                        if (cVar.m(aVar)) {
                            S6.c.w(aVar, dVar);
                            arrayList2.add(aVar);
                        }
                    } else if (cVar.B(aVar)) {
                        S6.c.w(aVar, dVar);
                        arrayList2.add(aVar);
                    } else if (aVar.e(dVar)) {
                        arrayList2.add(aVar);
                    }
                }
            }
            if (dVar.f4536l) {
                Collections.sort(arrayList2, new k7.a(1));
            }
        }
        return arrayList2;
    }

    public static int n(P6.a aVar, k kVar) {
        a aVarD;
        if (kVar == null || (aVarD = a.d(kVar.f6776f, aVar.f4093o)) == null || !aVarD.f4498e) {
            return 1;
        }
        F6.b.i(aVarD.toString());
        return !I6.e.b(aVar, kVar.i(aVarD.c)) ? 2 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0142 A[EDGE_INSN: B:52:0x0142->B:53:0x0143 BREAK  A[LOOP:1: B:47:0x0130->B:122:?]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0147  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01da  */
    public static Z6.b o(d dVar) throws LoadFileException {
        boolean z10;
        boolean z11;
        int i3;
        boolean z12;
        boolean z13;
        Iterator it;
        boolean z14;
        boolean z15;
        boolean z16;
        a aVarB;
        ArrayList arrayList;
        Z6.j jVar;
        long j;
        S6.a aVarF;
        int i10 = dVar.f4529b;
        k kVar = dVar.f4538n;
        boolean z17 = dVar.f4539o;
        boolean z18 = dVar.f4541q;
        boolean z19 = dVar.f4542r;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Z6.b bVarE = X6.a.e(dVar);
        S6.c cVar = bVarE.f6665q;
        boolean z20 = false;
        if (cVar == null) {
            z10 = z17;
            P6.a aVarJ = X6.a.j(i10, dVar);
            if (aVarJ != null) {
                arrayList3.add(aVarJ);
                bVarE.f6657g = aVarJ.f4090l;
                if (!z18 || bVarE.a(i10)) {
                    if (z10) {
                        i3 = 1;
                        if (1 != X6.a.g(aVarJ, kVar)) {
                            z11 = true;
                        }
                        bVarE.f6661m = arrayList3;
                        bVarE.f6664p = arrayList4;
                        bVarE.f6663o = arrayList2;
                        if (z10) {
                            bVarE.b(4104);
                        }
                    } else {
                        i3 = 1;
                    }
                    if (!z19 || i3 == X6.a.b(aVarJ, kVar)) {
                        arrayList4.add(aVarJ);
                    }
                }
            } else {
                bVarE.b(4097);
            }
            z11 = false;
            bVarE.f6661m = arrayList3;
            bVarE.f6664p = arrayList4;
            bVarE.f6663o = arrayList2;
            if (z10) {
                bVarE.b(4104);
            }
        } else if (!z18 || bVarE.a(i10)) {
            if (!z19 || (aVarF = cVar.F()) == null) {
                z12 = true;
                z13 = false;
            } else {
                P6.a aVarD = aVarF.d(dVar);
                if (aVarD == null || 1 == X6.a.a(aVarD, aVarF.j, kVar)) {
                    z12 = true;
                    z13 = true;
                } else {
                    z13 = true;
                    z12 = false;
                }
            }
            if (z12) {
                Iterator it2 = cVar.v(dVar).iterator();
                while (it2.hasNext()) {
                    S6.a aVar = (S6.a) it2.next();
                    int iF = aVar.f();
                    P6.a aVarD2 = aVar.d(dVar);
                    if (aVarD2 == null) {
                        F6.b.j("invalid stream: ".concat(aVar.toString()), X6.a.f5743a);
                        it = it2;
                        z14 = z17;
                        z15 = z13;
                        z16 = z19;
                    } else if (!z17 || (aVarB = aVar.b()) == null) {
                        it = it2;
                        z14 = z17;
                        z15 = z13;
                        z16 = z19;
                        if (z16) {
                            if (z15) {
                                F6.b.d("preVerify OTA_HEADER_FILE ok, no need to check section size");
                            } else if (1 != X6.a.a(aVarD2, aVar.j, kVar)) {
                                bVarE.b(4109);
                                return bVarE;
                            }
                        }
                        arrayList4.add(aVarD2);
                        arrayList2.add(aVar);
                    } else {
                        z14 = z17;
                        z15 = z13;
                        long j2 = aVarD2.f4090l;
                        it = it2;
                        int i11 = aVarD2.f4089i;
                        Z6.j jVarH = kVar.h(iF);
                        if (jVarH != null) {
                            long j3 = jVarH.f6740d;
                            if (j3 == 4294967295L || j3 == -1) {
                                F6.b.i(String.format("invalid active version:0x%04X, no need to check", Long.valueOf(j2)));
                            } else {
                                if (l.l(kVar.f6776f, aVarD2.f4093o, aVarD2.k, j2, i11, kVar.f6769b, j3, kVar.f6777g, aVarB.f4499f, kVar.f6756O) == -1) {
                                    F6.b.i(String.format(Locale.US, "active image: bitNumber=%d, file(%08X)<device(%08X)", Integer.valueOf(iF), Long.valueOf(j2), Long.valueOf(jVarH.f6740d)));
                                    z16 = z19;
                                } else {
                                    F6.b.i(String.format("version validate ok :0x%04X", Long.valueOf(j2)));
                                }
                                z17 = z14;
                                z13 = z15;
                                it2 = it;
                                z19 = z16;
                                z20 = true;
                            }
                            arrayList = kVar.V;
                            if (arrayList != null && arrayList.size() > 0) {
                                Iterator it3 = kVar.V.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        jVar = null;
                                        break;
                                    }
                                    Z6.j jVar2 = (Z6.j) it3.next();
                                    if (jVar2.f6738a == iF) {
                                        jVar = jVar2;
                                        break;
                                    }
                                }
                            } else {
                                jVar = null;
                                break;
                            }
                            z16 = z19;
                            if (jVar != null) {
                                j = jVar.f6740d;
                                if (j != 4294967295L || j == -1) {
                                    F6.b.i(String.format("invalid inactive version:0x%04X, no need to check", Long.valueOf(j2)));
                                } else if (l.l(kVar.f6776f, aVarD2.f4093o, aVarD2.k, j2, i11, kVar.f6769b, j, kVar.f6777g, aVarB.f4499f, kVar.f6756O) == -1) {
                                    F6.b.i(String.format(Locale.US, "inactive image: bitNumber=%d, file(%08X)<device(%08X)", Integer.valueOf(iF), Long.valueOf(j2), Long.valueOf(jVar.f6740d)));
                                    z17 = z14;
                                    z13 = z15;
                                    it2 = it;
                                    z19 = z16;
                                    z20 = true;
                                } else {
                                    F6.b.i("version validate ok: " + j2);
                                }
                            }
                            if (z16) {
                                if (z15) {
                                    F6.b.d("preVerify OTA_HEADER_FILE ok, no need to check section size");
                                } else if (1 != X6.a.a(aVarD2, aVar.j, kVar)) {
                                    bVarE.b(4109);
                                    return bVarE;
                                }
                            }
                            arrayList4.add(aVarD2);
                            arrayList2.add(aVar);
                        } else {
                            arrayList = kVar.V;
                            if (arrayList != null) {
                                jVar = null;
                                break;
                            }
                            jVar = null;
                            break;
                            z16 = z19;
                            if (jVar != null) {
                                j = jVar.f6740d;
                                if (j != 4294967295L) {
                                }
                                F6.b.i(String.format("invalid inactive version:0x%04X, no need to check", Long.valueOf(j2)));
                            }
                            if (z16) {
                                if (z15) {
                                    F6.b.d("preVerify OTA_HEADER_FILE ok, no need to check section size");
                                } else if (1 != X6.a.a(aVarD2, aVar.j, kVar)) {
                                    bVarE.b(4109);
                                    return bVarE;
                                }
                            }
                            arrayList4.add(aVarD2);
                            arrayList2.add(aVar);
                        }
                    }
                    z17 = z14;
                    z13 = z15;
                    it2 = it;
                    z19 = z16;
                }
                z10 = z17;
            } else {
                z10 = z17;
                F6.b.k("pre verify failed");
            }
            z11 = z20;
            cVar.r();
            bVarE.f6661m = arrayList3;
            bVarE.f6664p = arrayList4;
            bVarE.f6663o = arrayList2;
            if (z10 && z11 && arrayList4.isEmpty()) {
                bVarE.b(4104);
            }
        }
        return bVarE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0133, code lost:
    
        if (r8.f6659i == false) goto L82;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Z6.b p(R6.d r18) throws com.realsil.sdk.dfu.exception.LoadFileException {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.b.p(R6.d):Z6.b");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00dc, code lost:
    
        if (r12.f6659i == false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Z6.b q(R6.d r19) throws com.realsil.sdk.dfu.exception.LoadFileException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.b.q(R6.d):Z6.b");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f6, code lost:
    
        if (r7.f6659i == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Z6.b r(R6.d r21) throws com.realsil.sdk.dfu.exception.LoadFileException {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.b.r(R6.d):Z6.b");
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x013f, code lost:
    
        if (r12.f6659i == false) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Z6.b s(R6.d r19) throws com.realsil.sdk.dfu.exception.LoadFileException {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.b.s(R6.d):Z6.b");
    }

    /* JADX WARN: Code duplicated, block: B:67:0x013d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0171 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a9, code lost:
    
        if (r12.f6659i == false) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Z6.b t(R6.d r20) throws com.realsil.sdk.dfu.exception.LoadFileException {
        /*
            Method dump skipped, instruction units count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.b.t(R6.d):Z6.b");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0104  */
    /* JADX WARN: Code duplicated, block: B:51:0x010b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0118  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012e, code lost:
    
        if (r12.f6659i == false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Z6.b u(R6.d r18) throws com.realsil.sdk.dfu.exception.LoadFileException {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.b.u(R6.d):Z6.b");
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:289:0x0480 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:335:0x0537  */
    /* JADX WARN: Code duplicated, block: B:515:0x07c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:540:0x0823 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:541:0x0825  */
    /* JADX WARN: Code duplicated, block: B:542:0x082d  */
    /* JADX WARN: Code duplicated, block: B:546:0x083c  */
    /* JADX WARN: Code duplicated, block: B:566:0x0896  */
    /* JADX WARN: Code duplicated, block: B:568:0x089c  */
    /* JADX WARN: Code duplicated, block: B:569:0x08a3  */
    /* JADX WARN: Code duplicated, block: B:571:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:580:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:598:0x0916  */
    /* JADX WARN: Code duplicated, block: B:600:0x0919  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:622:0x095f  */
    /* JADX WARN: Code duplicated, block: B:656:0x0a3d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:706:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:714:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:722:0x0b5b  */
    /* JADX WARN: Code duplicated, block: B:724:0x0b8b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:725:0x0b8d  */
    /* JADX WARN: Code duplicated, block: B:727:0x0b91  */
    /* JADX WARN: Code duplicated, block: B:728:0x0b94 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:729:0x0b96  */
    /* JADX WARN: Code duplicated, block: B:731:0x0b9a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:732:0x0b9c  */
    /* JADX WARN: Code duplicated, block: B:734:0x0ba0  */
    /* JADX WARN: Code duplicated, block: B:735:0x0ba2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:736:0x0ba4  */
    /* JADX WARN: Code duplicated, block: B:737:0x0ba7  */
    /* JADX WARN: Code duplicated, block: B:741:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:743:0x0bcb  */
    /* JADX WARN: Code duplicated, block: B:746:0x0bd3  */
    /* JADX WARN: Code duplicated, block: B:748:0x0be5  */
    /* JADX WARN: Code duplicated, block: B:753:0x0bf8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:756:0x0c15  */
    /* JADX WARN: Code duplicated, block: B:875:0x095d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:876:0x08e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:877:0x08dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:879:0x0955 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:880:0x094d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:881:0x0948 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:884:0x08ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:890:0x08b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:892:0x08b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:896:0x0b38 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:897:0x0b26 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:898:0x0b51 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:899:0x0b45 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:904:0x0c0f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:905:0x0bf3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:906:0x0bfa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:907:0x0c15 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:909:0x0be3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:910:0x0be3 A[SYNTHETIC] */
    public static Z6.b v(d dVar) throws LoadFileException {
        Z6.b bVarW;
        int i3;
        int i10;
        int i11;
        int size;
        int i12;
        P6.a aVar;
        int i13;
        int iF;
        a aVarB;
        P6.a aVarD;
        boolean z10;
        S6.a aVar2;
        int i14;
        P6.a aVar3;
        int i15;
        int i16;
        boolean z11;
        S6.a aVar4;
        int i17;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        ArrayList arrayList;
        boolean z16;
        ArrayList arrayListV;
        boolean z17;
        int i18;
        ArrayList arrayList2;
        Iterator it;
        S6.a aVar5;
        P6.a aVarD2;
        int i19;
        int i20;
        int i21;
        int i22;
        S6.a aVarF;
        Z6.b bVarE;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i23;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        ArrayList arrayListV2;
        ArrayList arrayList5;
        boolean z24;
        int i24;
        int i25;
        int i26;
        int i27;
        S6.a aVarF2;
        ArrayList arrayList6;
        ArrayList arrayList7;
        int i28;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        ArrayList arrayListV3;
        boolean z31;
        int i29;
        int i30;
        int i31;
        int i32;
        S6.a aVarF3;
        boolean z32;
        boolean z33;
        Iterator it2;
        int i33;
        boolean z34 = dVar.f4527A;
        boolean z35 = dVar.f4544t;
        int i34 = dVar.f4545u;
        boolean z36 = dVar.f4542r;
        boolean z37 = dVar.f4536l;
        boolean z38 = dVar.f4541q;
        boolean z39 = dVar.f4539o;
        int i35 = dVar.f4529b;
        k kVar = dVar.f4538n;
        F6.b.i(dVar.toString());
        int i36 = dVar.c;
        int i37 = dVar.f4530d;
        boolean z40 = X6.a.f5744b;
        if (i36 == 18) {
            bVarW = X6.a.e(dVar);
            new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            S6.c cVar = bVarW.f6665q;
            if (cVar != null) {
                bVarW.j = 0;
                if (!z38 || bVarW.a(i35)) {
                    Iterator it3 = cVar.v(dVar).iterator();
                    boolean z41 = false;
                    while (it3.hasNext()) {
                        S6.a aVar6 = (S6.a) it3.next();
                        int iF2 = aVar6.f();
                        P6.a aVarD3 = aVar6.d(dVar);
                        if (aVarD3 == null) {
                            F6.b.j("invalid stream: ".concat(aVar6.toString()), z40);
                            z33 = z37;
                            it2 = it3;
                        } else {
                            z33 = z37;
                            int i38 = aVarD3.f4093o;
                            it2 = it3;
                            if (i38 != 513 && i38 != 517 && i38 != 519 && i38 != 768) {
                                switch (i38) {
                                    case 61441:
                                    case 61442:
                                    case 61443:
                                    case 61444:
                                    case 61445:
                                    case 61446:
                                    case 61447:
                                    case 61448:
                                        i33 = 0;
                                        break;
                                    default:
                                        i33 = 1;
                                        break;
                                }
                            } else {
                                i33 = 3;
                            }
                            aVarD3.f4072B = i33;
                            if (z40) {
                                F6.b.i(aVarD3.toString());
                            }
                            arrayList9.add(aVarD3);
                            if (!z39) {
                                arrayList10.add(aVarD3);
                                arrayList8.add(aVar6);
                            } else if (1 == X6.a.f(aVarD3, iF2, kVar)) {
                                arrayList10.add(aVarD3);
                                arrayList8.add(aVar6);
                            } else {
                                it3 = it2;
                                z37 = z33;
                                z41 = true;
                            }
                        }
                        it3 = it2;
                        z37 = z33;
                    }
                    if (!z37) {
                        Collections.sort(arrayList9, new P0.a(3));
                    }
                    cVar.r();
                    z32 = z41;
                    bVarW.f6661m = arrayList9;
                    bVarW.f6664p = arrayList10;
                    bVarW.f6663o = arrayList8;
                    if (z39 && z32 && arrayList10.isEmpty()) {
                        bVarW.b(4104);
                    }
                }
            } else {
                bVarW.j = 0;
                P6.a aVarI = X6.a.i(i35, dVar);
                if (aVarI != null) {
                    arrayList9.add(aVarI);
                    bVarW.f6656f = aVarI.v();
                    bVarW.f6657g = aVarI.f4090l;
                    if (!z38 || bVarW.a(i35)) {
                        if (!z39 || 1 == X6.a.g(aVarI, kVar)) {
                            arrayList10.add(aVarI);
                        } else {
                            z32 = true;
                        }
                        bVarW.f6661m = arrayList9;
                        bVarW.f6664p = arrayList10;
                        bVarW.f6663o = arrayList8;
                        if (z39) {
                            bVarW.b(4104);
                        }
                    }
                } else {
                    bVarW.b(4097);
                }
                z32 = false;
                bVarW.f6661m = arrayList9;
                bVarW.f6664p = arrayList10;
                bVarW.f6663o = arrayList8;
                if (z39) {
                    bVarW.b(4104);
                }
            }
        } else {
            boolean z42 = X6.a.f5743a;
            if (i36 == 20) {
                bVarE = X6.a.e(dVar);
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList<P6.a> arrayList13 = new ArrayList();
                S6.c cVar2 = bVarE.f6665q;
                if (cVar2 != null) {
                    bVarE.j = 0;
                    if (!z38 || bVarE.a(i35)) {
                        if (z36 && I6.e.a(bVarE.f6656f) && (aVarF3 = cVar2.F()) != null) {
                            P6.a aVarD4 = aVarF3.d(dVar);
                            if (aVarD4 == null || 1 == X6.a.a(aVarD4, aVarF3.j, kVar)) {
                                z26 = true;
                            } else {
                                F6.b.k("pre verify failed");
                                z26 = false;
                            }
                            z27 = true;
                        } else {
                            z26 = true;
                            z27 = false;
                        }
                        if (z26) {
                            if (kVar == null) {
                                arrayListV3 = cVar2.v(dVar);
                                z30 = z27;
                            } else {
                                ArrayList arrayList14 = cVar2.f4686h;
                                ArrayList arrayList15 = new ArrayList();
                                if (arrayList14 == null || arrayList14.isEmpty()) {
                                    z30 = z27;
                                } else {
                                    int size2 = arrayList14.size();
                                    int i39 = 0;
                                    while (i39 < size2) {
                                        Object obj = arrayList14.get(i39);
                                        i39++;
                                        S6.a aVar7 = (S6.a) obj;
                                        if (S6.c.n(aVar7, dVar)) {
                                            z31 = z27;
                                            int i40 = 1;
                                            if ((kVar == null ? 0 : kVar.f6777g) <= 1) {
                                                i29 = i34;
                                            } else {
                                                int i41 = cVar2.c.f4679f;
                                                if (i41 == 15) {
                                                    if (aVar7.f4672i == 2817) {
                                                        i29 = kVar.f6758Q.f6651d;
                                                    } else {
                                                        i29 = i34;
                                                    }
                                                } else if ((i41 == 17 || i41 == 19) && aVar7.f4672i == 2561) {
                                                    i29 = kVar.f6758Q.f6651d;
                                                } else {
                                                    i29 = i34;
                                                }
                                                i40 = 1;
                                            }
                                            if (i29 != i40) {
                                                S6.c.w(aVar7, dVar);
                                                if (cVar2.m(aVar7)) {
                                                    S6.c.w(aVar7, dVar);
                                                    arrayList15.add(aVar7);
                                                }
                                            } else if (cVar2.B(aVar7)) {
                                                S6.c.w(aVar7, dVar);
                                                arrayList15.add(aVar7);
                                            }
                                        } else {
                                            arrayList14 = arrayList14;
                                            z31 = z27;
                                        }
                                        arrayList14 = arrayList14;
                                        z27 = z31;
                                    }
                                    z30 = z27;
                                    if (z37) {
                                        Collections.sort(arrayList15, new P0.a(6));
                                    }
                                }
                                arrayListV3 = arrayList15;
                            }
                            Iterator it4 = arrayListV3.iterator();
                            boolean z43 = false;
                            z28 = false;
                            while (true) {
                                if (it4.hasNext()) {
                                    S6.a aVar8 = (S6.a) it4.next();
                                    P6.a aVarD5 = aVar8.d(dVar);
                                    if (aVarD5 == null) {
                                        F6.b.j("invalid stream: ".concat(aVar8.toString()), z42);
                                    } else {
                                        int iD = aVarD5.d(z34);
                                        Iterator it5 = it4;
                                        if (iD != 4096) {
                                            bVarE.b(iD);
                                        } else {
                                            byte b10 = aVarD5.j;
                                            int i42 = aVarD5.f4093o;
                                            boolean z44 = z43;
                                            if (i42 != 513 && i42 != 517 && i42 != 519 && i42 != 768) {
                                                switch (i42) {
                                                    default:
                                                        if ((b10 != 11 && b10 != 17 && b10 != 19) || i42 != 2561) {
                                                            i30 = 1;
                                                            break;
                                                        }
                                                    case 61441:
                                                    case 61442:
                                                    case 61443:
                                                    case 61444:
                                                    case 61445:
                                                    case 61446:
                                                    case 61447:
                                                    case 61448:
                                                        i30 = 0;
                                                        break;
                                                }
                                            } else {
                                                i30 = 3;
                                            }
                                            aVarD5.f4072B = i30;
                                            if (i42 == 517) {
                                                z43 = true;
                                            } else if (i42 != 519) {
                                                z43 = z44;
                                            } else {
                                                z43 = z44;
                                                z28 = true;
                                            }
                                            if (z39 && kVar != null) {
                                                if (aVarD5.f4089i >= 3) {
                                                    i32 = 518;
                                                } else {
                                                    a aVarB2 = aVar8.b();
                                                    i32 = aVarB2 != null ? aVarB2.f4499f : 1;
                                                }
                                                l.j(aVarD5, i32, kVar);
                                            }
                                            if (z40) {
                                                F6.b.i(aVarD5.toString());
                                            }
                                            arrayList12.add(aVarD5);
                                            if (!z36 || !I6.e.a(bVarE.f6656f)) {
                                                i31 = 1;
                                            } else if (z30) {
                                                F6.b.d("preVerify OTA_HEADER_FILE ok, no need to check section size");
                                                i31 = 1;
                                            } else {
                                                i31 = 1;
                                                if (1 != X6.a.a(aVarD5, aVar8.j, kVar)) {
                                                    bVarE.b(4109);
                                                }
                                            }
                                            if (!z39 || aVarD5.x == i31) {
                                                arrayList13.add(aVarD5);
                                                arrayList11.add(aVar8);
                                            }
                                            it4 = it5;
                                        }
                                    }
                                } else {
                                    z29 = z43;
                                }
                            }
                        } else {
                            z28 = false;
                            z29 = false;
                        }
                        if (!z37) {
                            Collections.sort(arrayList12, new P0.a(7));
                            if (z39 && (z29 | z28)) {
                                ArrayList arrayList16 = new ArrayList();
                                ArrayList arrayList17 = new ArrayList();
                                ArrayList arrayList18 = new ArrayList();
                                if (!arrayList13.isEmpty()) {
                                    for (P6.a aVar9 : arrayList13) {
                                        int i43 = aVar9.f4093o;
                                        if (i43 != 513) {
                                            if (i43 != 517) {
                                                if (i43 != 519 && i43 != 768) {
                                                    arrayList18.add(aVar9);
                                                } else if (z28) {
                                                    arrayList17.add(aVar9);
                                                } else {
                                                    arrayList18.add(aVar9);
                                                }
                                            } else if (z29) {
                                                arrayList16.add(aVar9);
                                            } else {
                                                arrayList18.add(aVar9);
                                            }
                                        } else if (z29) {
                                            arrayList16.add(aVar9);
                                        } else if (z28) {
                                            arrayList17.add(aVar9);
                                        } else {
                                            arrayList18.add(aVar9);
                                        }
                                    }
                                }
                                arrayList13 = new ArrayList();
                                if (arrayList16.size() == 2) {
                                    arrayList13.addAll(arrayList16);
                                }
                                if (arrayList17.size() == 3) {
                                    arrayList13.addAll(arrayList17);
                                }
                                if (!arrayList18.isEmpty()) {
                                    arrayList13.addAll(arrayList18);
                                }
                            }
                        }
                        cVar2.r();
                        arrayList6 = arrayList11;
                        arrayList7 = arrayList12;
                        bVarE.f6661m = arrayList7;
                        bVarE.f6664p = arrayList13;
                        bVarE.f6663o = arrayList6;
                        if (z39 && z25 && arrayList13.size() <= 0) {
                            bVarE.b(4104);
                        }
                    }
                } else {
                    P6.a aVarI2 = X6.a.i(bVarE.f6656f, dVar);
                    if (aVarI2 != null) {
                        arrayList12.add(aVarI2);
                        bVarE.f6656f = aVarI2.v();
                        arrayList6 = arrayList11;
                        arrayList7 = arrayList12;
                        bVarE.f6657g = aVarI2.f4090l;
                        if (!dVar.b(aVarI2.f4093o)) {
                            throw new LoadFileException(String.format(Locale.US, "image 0x%04X not support single", Integer.valueOf(aVarI2.f4093o)), 4117);
                        }
                        int iD2 = aVarI2.d(z34);
                        if (iD2 != 4096) {
                            bVarE.b(iD2);
                        } else {
                            if (kVar != null && kVar.f6755N == 3) {
                                int i44 = aVarI2.f4093o;
                                if (i44 == 517) {
                                    throw new LoadFileException("PRE_SYSTEM not support single", 4117);
                                }
                                if (i44 == 519) {
                                    throw new LoadFileException("PRE_UPPER_STACK not support single", 4117);
                                }
                                switch (i44) {
                                    case 61441:
                                    case 61442:
                                    case 61443:
                                    case 61444:
                                    case 61445:
                                    case 61446:
                                    case 61447:
                                    case 61448:
                                        if (aVarI2.f4089i == 255) {
                                            throw new LoadFileException(String.format("USER_DATA(0x%04X) not support RTK OTA policy", Integer.valueOf(aVarI2.f4093o)), 4117);
                                        }
                                    default:
                                        aVarI2.f4072B = 0;
                                        break;
                                }
                            }
                            if (!z38 || bVarE.a(i35)) {
                                if (z39) {
                                    i28 = 1;
                                    z25 = 1 != X6.a.g(aVarI2, kVar);
                                    bVarE.f6661m = arrayList7;
                                    bVarE.f6664p = arrayList13;
                                    bVarE.f6663o = arrayList6;
                                    if (z39) {
                                        bVarE.b(4104);
                                    }
                                } else {
                                    i28 = 1;
                                }
                                if (!z36 || !I6.e.a(bVarE.f6656f) || i28 == X6.a.b(aVarI2, kVar)) {
                                    arrayList13.add(aVarI2);
                                }
                            }
                        }
                    } else {
                        arrayList6 = arrayList11;
                        arrayList7 = arrayList12;
                        bVarE.b(4097);
                    }
                    bVarE.f6661m = arrayList7;
                    bVarE.f6664p = arrayList13;
                    bVarE.f6663o = arrayList6;
                    if (z39) {
                        bVarE.b(4104);
                    }
                }
            } else {
                boolean z45 = z39;
                if (i36 == 22) {
                    bVarE = X6.a.e(dVar);
                    ArrayList arrayList19 = new ArrayList();
                    ArrayList arrayList20 = new ArrayList();
                    ArrayList<P6.a> arrayList21 = new ArrayList();
                    S6.c cVar3 = bVarE.f6665q;
                    if (cVar3 != null) {
                        bVarE.j = 0;
                        if (!z38 || bVarE.a(i35)) {
                            if (z36 && I6.e.a(bVarE.f6656f) && (aVarF2 = cVar3.F()) != null) {
                                P6.a aVarD6 = aVarF2.d(dVar);
                                if (aVarD6 == null || 1 == X6.a.a(aVarD6, aVarF2.j, kVar)) {
                                    z19 = true;
                                } else {
                                    F6.b.k("pre verify failed");
                                    z19 = false;
                                }
                                z20 = true;
                            } else {
                                z19 = true;
                                z20 = false;
                            }
                            if (z19) {
                                if (kVar == null) {
                                    arrayListV2 = cVar3.v(dVar);
                                    z23 = z20;
                                } else {
                                    ArrayList arrayList22 = cVar3.f4686h;
                                    ArrayList arrayList23 = new ArrayList();
                                    if (arrayList22 == null || arrayList22.isEmpty()) {
                                        z23 = z20;
                                    } else {
                                        int size3 = arrayList22.size();
                                        int i45 = 0;
                                        while (i45 < size3) {
                                            Object obj2 = arrayList22.get(i45);
                                            i45++;
                                            S6.a aVar10 = (S6.a) obj2;
                                            if (S6.c.n(aVar10, dVar)) {
                                                arrayList5 = arrayList22;
                                                int i46 = cVar3.c.f4679f;
                                                z24 = z20;
                                                if (i46 == 15) {
                                                    if (aVar10.f4672i == 2817) {
                                                        i24 = kVar.f6758Q.f6651d;
                                                    } else {
                                                        i24 = i34;
                                                    }
                                                } else if ((i46 == 17 || i46 == 19) && aVar10.f4672i == 2561) {
                                                    i24 = kVar.f6758Q.f6651d;
                                                } else {
                                                    i24 = i34;
                                                }
                                                if (i24 != 1) {
                                                    S6.c.w(aVar10, dVar);
                                                    if (cVar3.m(aVar10)) {
                                                        S6.c.w(aVar10, dVar);
                                                        arrayList23.add(aVar10);
                                                    }
                                                } else if (cVar3.B(aVar10)) {
                                                    S6.c.w(aVar10, dVar);
                                                    arrayList23.add(aVar10);
                                                }
                                            } else {
                                                arrayList5 = arrayList22;
                                                z24 = z20;
                                            }
                                            arrayList22 = arrayList5;
                                            z20 = z24;
                                        }
                                        z23 = z20;
                                        if (z37) {
                                            Collections.sort(arrayList23, new P0.a(29));
                                        }
                                    }
                                    arrayListV2 = arrayList23;
                                }
                                Iterator it6 = arrayListV2.iterator();
                                boolean z46 = false;
                                z21 = false;
                                while (true) {
                                    if (it6.hasNext()) {
                                        S6.a aVar11 = (S6.a) it6.next();
                                        P6.a aVarD7 = aVar11.d(dVar);
                                        if (aVarD7 == null) {
                                            F6.b.j("invalid stream: ".concat(aVar11.toString()), z42);
                                        } else {
                                            int iD3 = aVarD7.d(z34);
                                            Iterator it7 = it6;
                                            if (iD3 != 4096) {
                                                bVarE.b(iD3);
                                            } else {
                                                byte b11 = aVarD7.j;
                                                int i47 = aVarD7.f4093o;
                                                boolean z47 = z46;
                                                if (i47 != 513 && i47 != 517 && i47 != 519 && i47 != 768) {
                                                    switch (i47) {
                                                        case 61441:
                                                        case 61442:
                                                        case 61443:
                                                        case 61444:
                                                        case 61445:
                                                        case 61446:
                                                        case 61447:
                                                        case 61448:
                                                            break;
                                                        default:
                                                            i25 = ((b11 != 11 && b11 != 17 && b11 != 19) || i47 != 2561) ? 1 : 0;
                                                            break;
                                                    }
                                                } else {
                                                    i25 = 3;
                                                }
                                                aVarD7.f4072B = i25;
                                                if (i47 == 517) {
                                                    z47 = true;
                                                } else if (i47 == 519) {
                                                    z21 = true;
                                                }
                                                if (z45 && kVar != null) {
                                                    if (aVarD7.f4089i >= 3) {
                                                        i27 = 518;
                                                    } else {
                                                        a aVarB3 = aVar11.b();
                                                        i27 = aVarB3 != null ? aVarB3.f4499f : 1;
                                                    }
                                                    l.j(aVarD7, i27, kVar);
                                                }
                                                if (z42) {
                                                    F6.b.i(aVarD7.toString());
                                                }
                                                arrayList20.add(aVarD7);
                                                if (!z36 || !I6.e.a(bVarE.f6656f)) {
                                                    i26 = 1;
                                                } else if (z23) {
                                                    F6.b.d("preVerify OTA_HEADER_FILE ok, no need to check section size");
                                                    i26 = 1;
                                                } else {
                                                    i26 = 1;
                                                    if (1 != X6.a.a(aVarD7, aVar11.j, kVar)) {
                                                        bVarE.b(4109);
                                                    }
                                                }
                                                if (!z45 || aVarD7.x == i26) {
                                                    arrayList21.add(aVarD7);
                                                    arrayList19.add(aVar11);
                                                }
                                                it6 = it7;
                                                z46 = z47;
                                            }
                                        }
                                    } else {
                                        z22 = z46;
                                    }
                                }
                            } else {
                                z21 = false;
                                z22 = false;
                            }
                            if (!z37) {
                                Collections.sort(arrayList20, new k7.a(0));
                                if (z45 && (z22 | z21)) {
                                    ArrayList arrayList24 = new ArrayList();
                                    ArrayList arrayList25 = new ArrayList();
                                    ArrayList arrayList26 = new ArrayList();
                                    if (!arrayList21.isEmpty()) {
                                        for (P6.a aVar12 : arrayList21) {
                                            int i48 = aVar12.f4093o;
                                            if (i48 != 513) {
                                                if (i48 != 517) {
                                                    if (i48 != 519 && i48 != 768) {
                                                        arrayList26.add(aVar12);
                                                    } else if (z21) {
                                                        arrayList25.add(aVar12);
                                                    } else {
                                                        arrayList26.add(aVar12);
                                                    }
                                                } else if (z22) {
                                                    arrayList24.add(aVar12);
                                                } else {
                                                    arrayList26.add(aVar12);
                                                }
                                            } else if (z22) {
                                                arrayList24.add(aVar12);
                                            } else if (z21) {
                                                arrayList25.add(aVar12);
                                            } else {
                                                arrayList26.add(aVar12);
                                            }
                                        }
                                    }
                                    arrayList21 = new ArrayList();
                                    if (arrayList24.size() == 2) {
                                        arrayList21.addAll(arrayList24);
                                    }
                                    if (arrayList25.size() == 3) {
                                        arrayList21.addAll(arrayList25);
                                    }
                                    if (arrayList26.size() > 0) {
                                        arrayList21.addAll(arrayList26);
                                    }
                                }
                            }
                            cVar3.r();
                            arrayList3 = arrayList19;
                            arrayList4 = arrayList20;
                            bVarE.f6661m = arrayList4;
                            bVarE.f6664p = arrayList21;
                            bVarE.f6663o = arrayList3;
                            if (z45 && z18 && arrayList21.size() <= 0) {
                                bVarE.b(4104);
                            }
                        }
                    } else {
                        P6.a aVarI3 = X6.a.i(bVarE.f6656f, dVar);
                        if (aVarI3 != null) {
                            arrayList20.add(aVarI3);
                            bVarE.f6656f = aVarI3.v();
                            arrayList3 = arrayList19;
                            arrayList4 = arrayList20;
                            bVarE.f6657g = aVarI3.f4090l;
                            if (!dVar.b(aVarI3.f4093o)) {
                                throw new LoadFileException(String.format(Locale.US, "image 0x%04X not support single", Integer.valueOf(aVarI3.f4093o)), 4117);
                            }
                            int iD4 = aVarI3.d(z34);
                            if (iD4 != 4096) {
                                bVarE.b(iD4);
                            } else {
                                if (kVar != null && kVar.f6755N == 3) {
                                    int i49 = aVarI3.f4093o;
                                    if (i49 == 517) {
                                        throw new LoadFileException("PRE_SYSTEM not support single", 4117);
                                    }
                                    if (i49 == 519) {
                                        throw new LoadFileException("PRE_UPPER_STACK not support single", 4117);
                                    }
                                    switch (i49) {
                                        case 61441:
                                        case 61442:
                                        case 61443:
                                        case 61444:
                                        case 61445:
                                        case 61446:
                                        case 61447:
                                        case 61448:
                                            if (aVarI3.f4089i == 255) {
                                                throw new LoadFileException(String.format("USER_DATA(0x%04X) not support RTK OTA policy", Integer.valueOf(aVarI3.f4093o)), 4117);
                                            }
                                        default:
                                            aVarI3.f4072B = 0;
                                            break;
                                    }
                                }
                                if (!z38 || bVarE.a(i35)) {
                                    if (z45) {
                                        i23 = 1;
                                        z18 = 1 != X6.a.g(aVarI3, kVar);
                                        bVarE.f6661m = arrayList4;
                                        bVarE.f6664p = arrayList21;
                                        bVarE.f6663o = arrayList3;
                                        if (z45) {
                                            bVarE.b(4104);
                                        }
                                    } else {
                                        i23 = 1;
                                    }
                                    if (!z36 || !I6.e.a(bVarE.f6656f) || i23 == X6.a.b(aVarI3, kVar)) {
                                        arrayList21.add(aVarI3);
                                    }
                                }
                            }
                        } else {
                            arrayList3 = arrayList19;
                            arrayList4 = arrayList20;
                            bVarE.b(4097);
                        }
                        bVarE.f6661m = arrayList4;
                        bVarE.f6664p = arrayList21;
                        bVarE.f6663o = arrayList3;
                        if (z45) {
                            bVarE.b(4104);
                        }
                    }
                } else if (i36 == 21) {
                    bVarW = X6.a.e(dVar);
                    ArrayList arrayList27 = new ArrayList();
                    ArrayList arrayList28 = new ArrayList();
                    ArrayList arrayList29 = new ArrayList();
                    S6.c cVar4 = bVarW.f6665q;
                    if (cVar4 != null) {
                        bVarW.j = 0;
                        if (!z38 || bVarW.a(i35)) {
                            if (!z36 || (aVarF = cVar4.F()) == null) {
                                z14 = false;
                            } else {
                                P6.a aVarD8 = aVarF.d(dVar);
                                if (aVarD8 == null || 1 == X6.a.a(aVarD8, aVarF.j, kVar)) {
                                    z14 = true;
                                } else {
                                    F6.b.k("pre verify failed");
                                    z14 = true;
                                    z15 = false;
                                }
                                if (z15) {
                                    if (kVar == null) {
                                        arrayListV = cVar4.v(dVar);
                                        z16 = z14;
                                    } else {
                                        arrayList = cVar4.f4686h;
                                        ArrayList arrayList30 = new ArrayList();
                                        if (arrayList != null || arrayList.isEmpty()) {
                                            z16 = z14;
                                        } else {
                                            int size4 = arrayList.size();
                                            int i50 = 0;
                                            while (i50 < size4) {
                                                Object obj3 = arrayList.get(i50);
                                                i50++;
                                                S6.a aVar13 = (S6.a) obj3;
                                                if (S6.c.n(aVar13, dVar)) {
                                                    if ((kVar == null ? 0 : kVar.f6777g) <= 0) {
                                                        z17 = z14;
                                                    } else {
                                                        int i51 = aVar13.f4672i;
                                                        z17 = z14;
                                                        if (i51 == 2817) {
                                                            i18 = kVar.f6758Q.f6651d;
                                                        } else if (i51 == 769) {
                                                            i18 = kVar.f6759R.f6651d;
                                                        }
                                                        arrayList2 = arrayList;
                                                        F6.b.i("BankBlockSize=" + (cVar4.f4683e * 4));
                                                        if (i18 == 1) {
                                                            S6.c.w(aVar13, dVar);
                                                            if (cVar4.m(aVar13)) {
                                                                S6.c.w(aVar13, dVar);
                                                                arrayList30.add(aVar13);
                                                            }
                                                        } else if (cVar4.B(aVar13)) {
                                                            S6.c.w(aVar13, dVar);
                                                            arrayList30.add(aVar13);
                                                        }
                                                    }
                                                    i18 = i34;
                                                    arrayList2 = arrayList;
                                                    F6.b.i("BankBlockSize=" + (cVar4.f4683e * 4));
                                                    if (i18 == 1) {
                                                        S6.c.w(aVar13, dVar);
                                                        if (cVar4.m(aVar13)) {
                                                            S6.c.w(aVar13, dVar);
                                                            arrayList30.add(aVar13);
                                                        }
                                                    } else if (cVar4.B(aVar13)) {
                                                        S6.c.w(aVar13, dVar);
                                                        arrayList30.add(aVar13);
                                                    }
                                                } else {
                                                    z17 = z14;
                                                    arrayList2 = arrayList;
                                                }
                                                z14 = z17;
                                                arrayList = arrayList2;
                                            }
                                            z16 = z14;
                                            if (z37) {
                                                Collections.sort(arrayList30, new P0.a(24));
                                            }
                                        }
                                        arrayListV = arrayList30;
                                    }
                                    it = arrayListV.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            aVar5 = (S6.a) it.next();
                                            aVarD2 = aVar5.d(dVar);
                                            if (aVarD2 == null) {
                                                F6.b.j("invalid stream: ".concat(aVar5.toString()), z42);
                                            } else if (z36 || z16 || 1 == X6.a.a(aVarD2, aVar5.j, kVar)) {
                                                if (z45 || kVar == null) {
                                                    i19 = 3;
                                                } else {
                                                    i19 = 3;
                                                    if (aVarD2.f4089i >= 3) {
                                                        i22 = 518;
                                                    } else {
                                                        a aVarB4 = aVar5.b();
                                                        i22 = aVarB4 != null ? aVarB4.f4499f : 1;
                                                    }
                                                    l.j(aVarD2, i22, kVar);
                                                }
                                                if (z40) {
                                                    F6.b.i(aVarD2.toString());
                                                }
                                                i20 = aVarD2.f4093o;
                                                if (i20 == 513 && i20 != 517 && i20 != 519) {
                                                    if (i20 != 768) {
                                                        switch (i20) {
                                                            case 61441:
                                                            case 61442:
                                                            case 61443:
                                                            case 61444:
                                                            case 61445:
                                                            case 61446:
                                                            case 61447:
                                                            case 61448:
                                                                i21 = 0;
                                                                break;
                                                            default:
                                                                i21 = 1;
                                                                break;
                                                        }
                                                    }
                                                    aVarD2.f4072B = i21;
                                                    arrayList28.add(aVarD2);
                                                    if (!z45) {
                                                        arrayList29.add(aVarD2);
                                                        arrayList27.add(aVar5);
                                                    } else if (aVarD2.x == 1) {
                                                        arrayList29.add(aVarD2);
                                                        arrayList27.add(aVar5);
                                                    }
                                                }
                                                i21 = i19;
                                                aVarD2.f4072B = i21;
                                                arrayList28.add(aVarD2);
                                                if (!z45) {
                                                    arrayList29.add(aVarD2);
                                                    arrayList27.add(aVar5);
                                                } else if (aVarD2.x == 1) {
                                                    arrayList29.add(aVarD2);
                                                    arrayList27.add(aVar5);
                                                }
                                            } else {
                                                bVarW.b(4109);
                                            }
                                        }
                                    }
                                }
                                if (!z37) {
                                    Collections.sort(arrayList28, new P0.a(25));
                                }
                                cVar4.r();
                                z12 = false;
                                z13 = z12;
                                bVarW.f6661m = arrayList28;
                                bVarW.f6664p = arrayList29;
                                bVarW.f6663o = arrayList27;
                                if (z45 && z13 && arrayList29.size() <= 0) {
                                    bVarW.b(4104);
                                }
                            }
                            z15 = true;
                            if (z15) {
                                if (kVar == null) {
                                    arrayListV = cVar4.v(dVar);
                                    z16 = z14;
                                } else {
                                    arrayList = cVar4.f4686h;
                                    ArrayList arrayList31 = new ArrayList();
                                    if (arrayList != null) {
                                        z16 = z14;
                                    } else {
                                        z16 = z14;
                                    }
                                    arrayListV = arrayList31;
                                }
                                it = arrayListV.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        aVar5 = (S6.a) it.next();
                                        aVarD2 = aVar5.d(dVar);
                                        if (aVarD2 == null) {
                                            F6.b.j("invalid stream: ".concat(aVar5.toString()), z42);
                                        } else {
                                            if (z36) {
                                            }
                                            if (z45) {
                                                i19 = 3;
                                            } else {
                                                i19 = 3;
                                            }
                                            if (z40) {
                                                F6.b.i(aVarD2.toString());
                                            }
                                            i20 = aVarD2.f4093o;
                                            if (i20 == 513) {
                                            }
                                            i21 = i19;
                                            aVarD2.f4072B = i21;
                                            arrayList28.add(aVarD2);
                                            if (!z45) {
                                                arrayList29.add(aVarD2);
                                                arrayList27.add(aVar5);
                                            } else if (aVarD2.x == 1) {
                                                arrayList29.add(aVarD2);
                                                arrayList27.add(aVar5);
                                            }
                                        }
                                    }
                                }
                            }
                            if (!z37) {
                                Collections.sort(arrayList28, new P0.a(25));
                            }
                            cVar4.r();
                            z12 = false;
                            z13 = z12;
                            bVarW.f6661m = arrayList28;
                            bVarW.f6664p = arrayList29;
                            bVarW.f6663o = arrayList27;
                            if (z45) {
                                bVarW.b(4104);
                            }
                        }
                    } else {
                        P6.a aVarI4 = X6.a.i(bVarW.f6656f, dVar);
                        if (aVarI4 != null) {
                            arrayList28.add(aVarI4);
                            bVarW.f6656f = aVarI4.v();
                            bVarW.f6657g = aVarI4.f4090l;
                            if (!dVar.b(aVarI4.f4093o)) {
                                throw new LoadFileException(String.format(Locale.US, "image 0x%04X not support single", Integer.valueOf(aVarI4.f4093o)), 4117);
                            }
                            if (!z38 || bVarW.a(i35)) {
                                z12 = false;
                                a aVarC = a.c(bVarW.f6656f, aVarI4.k, 0);
                                if (z45 && aVarC != null && kVar != null) {
                                    F6.b.d(aVarC.toString());
                                    Z6.j jVarI = kVar.i(aVarI4.k);
                                    if (jVarI != null) {
                                        long j = aVarI4.f4090l;
                                        int i52 = aVarC.f4499f;
                                        if (l.k(j, jVarI.f6740d, i52, kVar.f6777g, i52) <= 0) {
                                            F6.b.k(String.format(Locale.US, "image: bitNumber=%d, file(%08X)<device(%08X)", Integer.valueOf(aVarC.f4495a), Long.valueOf(aVarI4.f4090l), Long.valueOf(jVarI.f6740d)));
                                            z13 = true;
                                        } else {
                                            F6.b.i("version validate ok: " + aVarI4.f4090l);
                                        }
                                        bVarW.f6661m = arrayList28;
                                        bVarW.f6664p = arrayList29;
                                        bVarW.f6663o = arrayList27;
                                        if (z45) {
                                            bVarW.b(4104);
                                        }
                                    }
                                }
                                if (!z36 || 1 == X6.a.b(aVarI4, kVar)) {
                                    arrayList29.add(aVarI4);
                                }
                            }
                        } else {
                            z12 = false;
                            bVarW.b(4097);
                        }
                        z13 = z12;
                        bVarW.f6661m = arrayList28;
                        bVarW.f6664p = arrayList29;
                        bVarW.f6663o = arrayList27;
                        if (z45) {
                            bVarW.b(4104);
                        }
                    }
                } else if (i36 == 16) {
                    if (i37 < 5) {
                        bVarW = x(dVar);
                    } else if (z35) {
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList33 = new ArrayList();
                        ArrayList arrayList34 = new ArrayList();
                        Z6.b bVarE2 = X6.a.e(dVar);
                        S6.c cVar5 = bVarE2.f6665q;
                        if (cVar5 == null) {
                            P6.a aVarJ = X6.a.j(i35, dVar);
                            if (aVarJ != null) {
                                arrayList33.add(aVarJ);
                                bVarE2.f6656f = aVarJ.v();
                                bVarE2.f6657g = aVarJ.f4090l;
                                if (!z38 || bVarE2.a(i35)) {
                                    if (z45) {
                                        i17 = 1;
                                        if (1 != X6.a.g(aVarJ, kVar)) {
                                        }
                                    } else {
                                        i17 = 1;
                                    }
                                    if (!z36 || i17 == X6.a.b(aVarJ, kVar)) {
                                        arrayList34.add(aVarJ);
                                    } else {
                                        bVarE2.b(4109);
                                    }
                                }
                            } else {
                                bVarE2.b(4097);
                            }
                            bVarE2.f6661m = arrayList33;
                            bVarE2.f6664p = arrayList34;
                            bVarE2.f6663o = arrayList32;
                        } else if (!z38 || bVarE2.a(i35)) {
                            ArrayList<S6.a> arrayListK = k(cVar5, dVar);
                            if (cVar5.l(bVarE2.k)) {
                                i3 = 0;
                                i10 = 0;
                                for (S6.a aVar14 : arrayListK) {
                                    iF = aVar14.f();
                                    aVarB = aVar14.b();
                                    if (aVarB == null) {
                                        F6.b.i("undefined image, bitNumber=" + iF);
                                    } else {
                                        F6.b.j(aVarB.toString(), z42);
                                        aVarD = aVar14.d(dVar);
                                        if (aVarD == null) {
                                            F6.b.j("invalid stream: ".concat(aVar14.toString()), z42);
                                        } else {
                                            aVarD.f4102z = com.bumptech.glide.d.b(aVarD.k);
                                            if (kVar != null) {
                                                Z6.j jVarI2 = kVar.i(aVarD.k);
                                                int i53 = i10;
                                                boolean z48 = dVar.f4544t;
                                                int i54 = bVarE2.f6656f;
                                                int i55 = aVarB.f4499f;
                                                z10 = z42;
                                                i14 = i53;
                                                aVar2 = aVar14;
                                                aVar3 = aVarD;
                                                aVar3.x = l.i(kVar, jVarI2, z48, i54, aVar3, i55);
                                                if (J6.a.X(aVar2.f())) {
                                                    if (i3 > 0) {
                                                        i16 = aVar3.x;
                                                        if (i16 < 0) {
                                                            i10 = i14;
                                                            i3 = i16;
                                                        }
                                                    } else if (i3 == 0) {
                                                        i3 = aVar3.x;
                                                    }
                                                } else if (i14 > 0) {
                                                    i15 = aVar3.x;
                                                    if (i15 < 0) {
                                                        i10 = i15;
                                                    }
                                                } else if (i14 == 0) {
                                                    i14 = aVar3.x;
                                                }
                                                arrayList33.add(aVar3);
                                                arrayList34.add(aVar3);
                                                arrayList32.add(aVar2);
                                                z42 = z10;
                                            } else {
                                                z10 = z42;
                                                aVar2 = aVar14;
                                                i14 = i10;
                                                aVar3 = aVarD;
                                            }
                                            i10 = i14;
                                            arrayList33.add(aVar3);
                                            arrayList34.add(aVar3);
                                            arrayList32.add(aVar2);
                                            z42 = z10;
                                        }
                                    }
                                }
                                i11 = i10;
                                cVar5.r();
                                if (!z45) {
                                    bVarE2.f6661m = arrayList33;
                                    bVarE2.f6664p = arrayList34;
                                    bVarE2.f6663o = arrayList32;
                                } else if (dVar.f4540p == 0) {
                                    bVarE2.c(i3, i11);
                                    if (bVarE2.f6659i) {
                                        bVarE2.f6661m = arrayList33;
                                        bVarE2.f6664p = arrayList34;
                                        bVarE2.f6663o = arrayList32;
                                    }
                                } else {
                                    Collections.sort(arrayList33, new P0.a(27));
                                    size = arrayList33.size();
                                    i12 = 0;
                                    while (true) {
                                        if (i12 < size) {
                                            Object obj4 = arrayList33.get(i12);
                                            i12++;
                                            aVar = (P6.a) obj4;
                                            if (aVar.f4102z == 254) {
                                                i13 = aVar.x;
                                                if (i13 > 0) {
                                                    bVarE2.f6661m = arrayList33;
                                                    bVarE2.f6664p = arrayList34;
                                                    bVarE2.f6663o = arrayList32;
                                                } else if (i13 < 0) {
                                                    F6.b.d(String.format(Locale.US, "low version image: 0x%04X", Integer.valueOf(aVar.k)));
                                                }
                                            }
                                        }
                                        bVarE2.b(4114);
                                    }
                                }
                            } else {
                                F6.b.k("OtaHeader Miss");
                                if (dVar.f4547y) {
                                    ArrayList arrayList35 = cVar5.f4686h;
                                    if (arrayList35 == null || arrayList35.size() != 1) {
                                        z11 = false;
                                    } else {
                                        ArrayList arrayList36 = cVar5.f4686h;
                                        int size5 = arrayList36.size();
                                        int i56 = 0;
                                        do {
                                            if (i56 >= size5) {
                                                aVar4 = null;
                                                break;
                                            }
                                            Object obj5 = arrayList36.get(i56);
                                            i56++;
                                            aVar4 = (S6.a) obj5;
                                        } while (aVar4.f4672i != 520);
                                        if (aVar4 != null) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                    }
                                    if (z11) {
                                        z45 = false;
                                        i3 = 0;
                                        i10 = 0;
                                        while (r7.hasNext()) {
                                            iF = aVar14.f();
                                            aVarB = aVar14.b();
                                            if (aVarB == null) {
                                                F6.b.i("undefined image, bitNumber=" + iF);
                                            } else {
                                                F6.b.j(aVarB.toString(), z42);
                                                aVarD = aVar14.d(dVar);
                                                if (aVarD == null) {
                                                    F6.b.j("invalid stream: ".concat(aVar14.toString()), z42);
                                                } else {
                                                    aVarD.f4102z = com.bumptech.glide.d.b(aVarD.k);
                                                    if (kVar != null) {
                                                        Z6.j jVarI3 = kVar.i(aVarD.k);
                                                        int i57 = i10;
                                                        boolean z49 = dVar.f4544t;
                                                        int i58 = bVarE2.f6656f;
                                                        int i59 = aVarB.f4499f;
                                                        z10 = z42;
                                                        i14 = i57;
                                                        aVar2 = aVar14;
                                                        aVar3 = aVarD;
                                                        aVar3.x = l.i(kVar, jVarI3, z49, i58, aVar3, i59);
                                                        if (J6.a.X(aVar2.f())) {
                                                            if (i3 > 0) {
                                                                i16 = aVar3.x;
                                                                if (i16 < 0) {
                                                                    i10 = i14;
                                                                    i3 = i16;
                                                                }
                                                            } else if (i3 == 0) {
                                                                i3 = aVar3.x;
                                                            }
                                                        } else if (i14 > 0) {
                                                            i15 = aVar3.x;
                                                            if (i15 < 0) {
                                                                i10 = i15;
                                                            }
                                                        } else if (i14 == 0) {
                                                            i14 = aVar3.x;
                                                        }
                                                        arrayList33.add(aVar3);
                                                        arrayList34.add(aVar3);
                                                        arrayList32.add(aVar2);
                                                        z42 = z10;
                                                    } else {
                                                        z10 = z42;
                                                        aVar2 = aVar14;
                                                        i14 = i10;
                                                        aVar3 = aVarD;
                                                    }
                                                    i10 = i14;
                                                    arrayList33.add(aVar3);
                                                    arrayList34.add(aVar3);
                                                    arrayList32.add(aVar2);
                                                    z42 = z10;
                                                }
                                            }
                                        }
                                        i11 = i10;
                                        cVar5.r();
                                        if (!z45) {
                                            bVarE2.f6661m = arrayList33;
                                            bVarE2.f6664p = arrayList34;
                                            bVarE2.f6663o = arrayList32;
                                        } else if (dVar.f4540p == 0) {
                                            bVarE2.c(i3, i11);
                                            if (bVarE2.f6659i) {
                                                bVarE2.f6661m = arrayList33;
                                                bVarE2.f6664p = arrayList34;
                                                bVarE2.f6663o = arrayList32;
                                            }
                                        } else {
                                            Collections.sort(arrayList33, new P0.a(27));
                                            size = arrayList33.size();
                                            i12 = 0;
                                            while (true) {
                                                if (i12 < size) {
                                                    Object obj6 = arrayList33.get(i12);
                                                    i12++;
                                                    aVar = (P6.a) obj6;
                                                    if (aVar.f4102z == 254) {
                                                        i13 = aVar.x;
                                                        if (i13 > 0) {
                                                            bVarE2.f6661m = arrayList33;
                                                            bVarE2.f6664p = arrayList34;
                                                            bVarE2.f6663o = arrayList32;
                                                        } else if (i13 < 0) {
                                                            F6.b.d(String.format(Locale.US, "low version image: 0x%04X", Integer.valueOf(aVar.k)));
                                                        }
                                                    }
                                                }
                                                bVarE2.b(4114);
                                            }
                                        }
                                    }
                                }
                                bVarE2.b(4115);
                            }
                        }
                        bVarW = bVarE2;
                    } else {
                        bVarW = y(dVar);
                    }
                } else if (i36 != 17) {
                    bVarW = w(dVar);
                } else if (i37 >= 6) {
                    if (z35) {
                        int i60 = dVar.f4543s;
                        if (i60 == 19) {
                            bVarW = u(dVar);
                        } else if (i60 == 23) {
                            bVarW = r(dVar);
                        } else {
                            bVarW = i60 == 24 ? t(dVar) : p(dVar);
                        }
                    } else {
                        bVarW = A(dVar);
                    }
                } else if (i37 != 5) {
                    bVarW = z(dVar);
                } else if (z35) {
                    bVarW = dVar.f4543s == 19 ? s(dVar) : q(dVar);
                } else {
                    bVarW = o(dVar);
                }
            }
            bVarW = bVarE;
        }
        if (bVarW.f6658h == 4096) {
            bVarW.f6658h = p058e3.a.a(kVar, bVarW);
        }
        return bVarW;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0279 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cd  */
    public static Z6.b w(d dVar) throws LoadFileException {
        int iG;
        int i3;
        int i10 = dVar.f4529b;
        k kVar = dVar.f4538n;
        boolean z10 = dVar.f4539o;
        boolean z11 = dVar.f4541q;
        Z6.b bVarE = X6.a.e(dVar);
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        S6.c cVar = bVarE.f6665q;
        int i11 = 3;
        boolean z12 = true;
        boolean z13 = false;
        if (cVar != null) {
            bVarE.j = 0;
            if (!z11 || bVarE.a(i10)) {
                int i12 = dVar.f4530d;
                int i13 = 16;
                if (i12 == 0) {
                    for (S6.a aVar : cVar.v(dVar)) {
                        int iF = aVar.f();
                        if (aVar.f4667d < i13) {
                            bVarE.j |= 1;
                        } else {
                            bVarE.j |= 2;
                        }
                        P6.a aVarD = aVar.d(dVar);
                        if (aVarD != null) {
                            arrayList2.add(aVarD);
                            if (bVarE.f6656f > i11) {
                                if (z10) {
                                    arrayList3.add(aVarD);
                                    arrayList.add(aVar);
                                } else if (1 == X6.a.f(aVarD, iF, kVar)) {
                                    arrayList3.add(aVarD);
                                    arrayList.add(aVar);
                                } else {
                                    z13 = true;
                                }
                            } else if (dVar.f4544t) {
                                if (iF == 1) {
                                    if (kVar != null && kVar.f6779i != 0) {
                                        F6.b.d("ignore sub-file, appFreeBank=" + kVar.f6779i);
                                    } else if (z10) {
                                        arrayList3.add(aVarD);
                                        arrayList.add(aVar);
                                    } else if (1 == X6.a.f(aVarD, iF, kVar)) {
                                        arrayList3.add(aVarD);
                                        arrayList.add(aVar);
                                    } else {
                                        z13 = true;
                                    }
                                } else if (iF == 2 && kVar != null && kVar.f6779i != 1) {
                                    F6.b.d("ignore sub-file, appFreeBank=" + kVar.f6779i);
                                } else if (z10) {
                                    arrayList3.add(aVarD);
                                    arrayList.add(aVar);
                                } else if (1 == X6.a.f(aVarD, iF, kVar)) {
                                    arrayList3.add(aVarD);
                                    arrayList.add(aVar);
                                } else {
                                    z13 = true;
                                }
                            } else if (iF == 2) {
                                F6.b.d("ignore app ban1 image, non-dual-bank only alllow update app bank0 image");
                            } else if (z10) {
                                arrayList3.add(aVarD);
                                arrayList.add(aVar);
                            } else if (1 == X6.a.f(aVarD, iF, kVar)) {
                                arrayList3.add(aVarD);
                                arrayList.add(aVar);
                            } else {
                                z13 = true;
                            }
                        }
                        i13 = 16;
                        i11 = 3;
                    }
                } else if (i12 == 1) {
                    for (S6.a aVar2 : cVar.v(dVar)) {
                        int iF2 = aVar2.f();
                        P6.a aVarD2 = aVar2.d(dVar);
                        if (aVarD2 != null) {
                            arrayList2.add(aVarD2);
                            if (!z10) {
                                arrayList3.add(aVarD2);
                                arrayList.add(aVar2);
                            } else if (1 == X6.a.f(aVarD2, iF2, kVar)) {
                                arrayList3.add(aVarD2);
                                arrayList.add(aVar2);
                            } else {
                                z13 = true;
                            }
                        }
                    }
                } else if (i12 == 2) {
                    for (S6.a aVar3 : cVar.v(dVar)) {
                        int iF3 = aVar3.f();
                        if (aVar3.f4667d < 16) {
                            bVarE.j |= 1;
                        } else {
                            bVarE.j |= 2;
                        }
                        P6.a aVarD3 = aVar3.d(dVar);
                        if (aVarD3 != null) {
                            arrayList2.add(aVarD3);
                            if (!z10) {
                                arrayList3.add(aVarD3);
                                arrayList.add(aVar3);
                            } else if (1 == X6.a.f(aVarD3, iF3, kVar)) {
                                arrayList3.add(aVarD3);
                                arrayList.add(aVar3);
                            } else {
                                z13 = true;
                            }
                        }
                    }
                }
                z12 = z13;
                cVar.r();
                bVarE.f6661m = arrayList2;
                bVarE.f6664p = arrayList3;
                bVarE.f6663o = arrayList;
                if (z10 && z12 && arrayList3.isEmpty()) {
                    bVarE.b(4104);
                }
            }
        } else {
            bVarE.j = 0;
            P6.a aVarI = X6.a.i(i10, dVar);
            if (aVarI != null) {
                arrayList2.add(aVarI);
                bVarE.f6656f = aVarI.v();
                bVarE.f6657g = aVarI.f4090l;
                if (!z11 || bVarE.a(i10)) {
                    if (z10) {
                        if (kVar == null) {
                            i3 = 1;
                        } else {
                            int i14 = aVarI.f4093o;
                            long j = aVarI.f4090l;
                            if (kVar.f6777g == 0) {
                                int i15 = kVar.f6776f;
                                if (i15 <= 3) {
                                    F6.b.i("not support version check for bee1 when otaVersion=0");
                                } else {
                                    iG = -1;
                                    if (i15 == 4 || i15 == 6 || i15 == 7 || i15 == 8) {
                                        if (i14 != 512) {
                                            if (i14 == 768 && j < kVar.j()) {
                                                F6.b.k(String.format(Locale.US, "app image: file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                                            }
                                        } else if (j < kVar.l()) {
                                            F6.b.k(String.format(Locale.US, "patch image : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                                        }
                                    } else if (i15 == 5 || i15 == 9 || i15 == 12) {
                                        if (i14 != 512) {
                                            if (i14 == 768 && j < kVar.j()) {
                                                F6.b.k(String.format(Locale.US, "app image : file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.j())));
                                            }
                                        } else if (j < kVar.l()) {
                                            F6.b.k(String.format(Locale.US, "patch image: file(%08X)<device(%08X)", Long.valueOf(j), Long.valueOf(kVar.l())));
                                        }
                                    }
                                }
                                i3 = 1;
                            } else {
                                iG = X6.a.g(aVarI, kVar);
                            }
                            i3 = iG;
                        }
                        if (1 != i3) {
                            bVarE.f6661m = arrayList2;
                            bVarE.f6664p = arrayList3;
                            bVarE.f6663o = arrayList;
                            if (z10) {
                                bVarE.b(4104);
                            }
                        }
                    }
                    arrayList3.add(aVarI);
                }
            } else {
                bVarE.b(4097);
            }
            z12 = false;
            bVarE.f6661m = arrayList2;
            bVarE.f6664p = arrayList3;
            bVarE.f6663o = arrayList;
            if (z10) {
                bVarE.b(4104);
            }
        }
        return bVarE;
    }

    public static Z6.b x(d dVar) throws LoadFileException {
        boolean z10;
        int i3;
        boolean z11;
        boolean z12;
        Iterator it;
        boolean z13;
        S6.a aVarF;
        int i10 = dVar.f4529b;
        String str = dVar.f4534h;
        k kVar = dVar.f4538n;
        boolean z14 = dVar.f4539o;
        boolean z15 = dVar.f4541q;
        boolean z16 = dVar.f4542r;
        Z6.b bVarE = X6.a.e(dVar);
        Locale locale = Locale.US;
        StringBuilder sbP = androidx.media3.common.d.p("filePath=", str, ", versionCheckEnabled=", z14, ", sectionSizeCheckEnabled=");
        sbP.append(z16);
        F6.b.i(sbP.toString());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        S6.c cVar = bVarE.f6665q;
        boolean z17 = false;
        if (cVar != null) {
            bVarE.j = 0;
            if (!z15 || bVarE.a(i10)) {
                if (z16 && I6.e.a(bVarE.f6656f) && (aVarF = cVar.F()) != null) {
                    P6.a aVarD = aVarF.d(dVar);
                    if (aVarD == null || 1 == X6.a.a(aVarD, aVarF.j, kVar)) {
                        z11 = true;
                        z12 = true;
                    } else {
                        z12 = true;
                        z11 = false;
                    }
                } else {
                    z11 = true;
                    z12 = false;
                }
                if (z11) {
                    Iterator it2 = cVar.v(dVar).iterator();
                    while (it2.hasNext()) {
                        S6.a aVar = (S6.a) it2.next();
                        int iF = aVar.f();
                        a aVarB = aVar.b();
                        P6.a aVarD2 = aVar.d(dVar);
                        if (aVarD2 == null) {
                            F6.b.j("invalid stream: ".concat(aVar.toString()), X6.a.f5743a);
                            it = it2;
                            z13 = z14;
                        } else {
                            arrayList2.add(aVarD2);
                            if (z14) {
                                int i11 = aVarB != null ? aVarB.f4499f : 1;
                                it = it2;
                                z13 = z14;
                                if (dVar.f4530d >= 5) {
                                    if (1 != X6.a.c(aVarD2, kVar, i11)) {
                                        it2 = it;
                                        z14 = z13;
                                        z17 = true;
                                    }
                                } else if (1 != X6.a.f(aVarD2, iF, kVar)) {
                                    it2 = it;
                                    z14 = z13;
                                    z17 = true;
                                }
                            } else {
                                it = it2;
                                z13 = z14;
                            }
                            if (z16 && I6.e.a(bVarE.f6656f)) {
                                if (z12) {
                                    F6.b.d("preVerify OTA_HEADER_FILE ok, need to check section size");
                                } else if (1 != X6.a.a(aVarD2, aVar.j, kVar)) {
                                    bVarE.b(4109);
                                    return bVarE;
                                }
                            }
                            arrayList3.add(aVarD2);
                            arrayList.add(aVar);
                        }
                        it2 = it;
                        z14 = z13;
                    }
                    z10 = z14;
                } else {
                    z10 = z14;
                    F6.b.k("pre verify failed");
                }
                cVar.r();
                bVarE.f6661m = arrayList2;
                bVarE.f6664p = arrayList3;
                bVarE.f6663o = arrayList;
                if (z10 && z17 && arrayList3.size() < 1) {
                    bVarE.b(4104);
                }
            }
        } else {
            z10 = z14;
            P6.a aVarI = X6.a.i(bVarE.f6656f, dVar);
            if (aVarI != null) {
                arrayList2.add(aVarI);
                bVarE.f6656f = aVarI.v();
                bVarE.f6657g = aVarI.f4090l;
                if (!z15 || bVarE.a(i10)) {
                    if (dVar.f4544t && !J6.a.Y(aVarI.k)) {
                        bVarE.b(4118);
                        return bVarE;
                    }
                    if (z10) {
                        i3 = 1;
                        if (1 != X6.a.g(aVarI, kVar)) {
                            z17 = true;
                        }
                    } else {
                        i3 = 1;
                    }
                    if (!z16 || !I6.e.a(bVarE.f6656f) || i3 == X6.a.b(aVarI, kVar)) {
                        arrayList3.add(aVarI);
                    }
                }
            } else {
                bVarE.b(4097);
            }
            bVarE.f6661m = arrayList2;
            bVarE.f6664p = arrayList3;
            bVarE.f6663o = arrayList;
            if (z10) {
                bVarE.b(4104);
            }
        }
        return bVarE;
    }

    public static Z6.b y(d dVar) throws LoadFileException {
        boolean z10;
        int i3;
        boolean z11;
        boolean z12;
        Iterator it;
        boolean z13;
        S6.a aVarF;
        int i10 = dVar.f4529b;
        k kVar = dVar.f4538n;
        boolean z14 = dVar.f4539o;
        boolean z15 = dVar.f4541q;
        boolean z16 = dVar.f4542r;
        Z6.b bVarE = X6.a.e(dVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        S6.c cVar = bVarE.f6665q;
        boolean z17 = false;
        if (cVar != null) {
            bVarE.j = 0;
            if (!z15 || bVarE.a(i10)) {
                if (z16 && l(bVarE.f6656f) && (aVarF = cVar.F()) != null) {
                    P6.a aVarD = aVarF.d(dVar);
                    if (aVarD == null || 1 == X6.a.a(aVarD, aVarF.j, kVar)) {
                        z11 = true;
                        z12 = true;
                    } else {
                        z12 = true;
                        z11 = false;
                    }
                } else {
                    z11 = true;
                    z12 = false;
                }
                if (z11) {
                    Iterator it2 = k(cVar, dVar).iterator();
                    while (it2.hasNext()) {
                        S6.a aVar = (S6.a) it2.next();
                        P6.a aVarD2 = aVar.d(dVar);
                        if (aVarD2 == null) {
                            F6.b.j("invalid stream: ".concat(aVar.toString()), X6.a.f5743a);
                            it = it2;
                            z13 = z14;
                        } else {
                            arrayList2.add(aVarD2);
                            if (z14) {
                                int iF = aVar.f();
                                a aVarB = aVar.b();
                                int i11 = aVarB != null ? aVarB.f4499f : 1;
                                it = it2;
                                z13 = z14;
                                if (dVar.f4530d >= 5) {
                                    if (1 != X6.a.c(aVarD2, kVar, i11)) {
                                        it2 = it;
                                        z14 = z13;
                                        z17 = true;
                                    }
                                } else if (1 != X6.a.f(aVarD2, iF, kVar)) {
                                    it2 = it;
                                    z14 = z13;
                                    z17 = true;
                                }
                            } else {
                                it = it2;
                                z13 = z14;
                            }
                            if (z16 && l(bVarE.f6656f)) {
                                if (z12) {
                                    F6.b.d("preVerify OTA_HEADER_FILE ok, need to check section size");
                                } else if (1 != X6.a.a(aVarD2, aVar.j, kVar)) {
                                    bVarE.b(4109);
                                    return bVarE;
                                }
                            }
                            arrayList3.add(aVarD2);
                            arrayList.add(aVar);
                        }
                        it2 = it;
                        z14 = z13;
                    }
                    z10 = z14;
                } else {
                    z10 = z14;
                    F6.b.k("pre verify failed");
                }
                cVar.r();
                bVarE.f6661m = arrayList2;
                bVarE.f6664p = arrayList3;
                bVarE.f6663o = arrayList;
                if (z10 && z17 && arrayList3.size() < 1) {
                    bVarE.b(4104);
                }
            }
        } else {
            z10 = z14;
            P6.a aVarJ = X6.a.j(bVarE.f6656f, dVar);
            if (aVarJ != null) {
                arrayList2.add(aVarJ);
                bVarE.f6656f = aVarJ.v();
                bVarE.f6657g = aVarJ.f4090l;
                if (!z15 || bVarE.a(i10)) {
                    if (dVar.f4544t && !J6.a.Y(aVarJ.k)) {
                        bVarE.b(4118);
                        return bVarE;
                    }
                    if (z10) {
                        i3 = 1;
                        if (1 != X6.a.g(aVarJ, kVar)) {
                            z17 = true;
                        }
                    } else {
                        i3 = 1;
                    }
                    if (z16 && l(bVarE.f6656f) && i3 != X6.a.b(aVarJ, kVar)) {
                        bVarE.b(4109);
                        return bVarE;
                    }
                    arrayList3.add(aVarJ);
                }
            } else {
                bVarE.b(4097);
            }
            bVarE.f6661m = arrayList2;
            bVarE.f6664p = arrayList3;
            bVarE.f6663o = arrayList;
            if (z10) {
                bVarE.b(4104);
            }
        }
        return bVarE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    public static Z6.b z(d dVar) throws LoadFileException {
        boolean z10;
        boolean z11;
        int i3 = dVar.f4529b;
        k kVar = dVar.f4538n;
        boolean z12 = dVar.f4539o;
        boolean z13 = dVar.f4541q;
        boolean z14 = dVar.f4542r;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Z6.b bVarE = X6.a.e(dVar);
        S6.c cVar = bVarE.f6665q;
        boolean z15 = false;
        if (cVar == null) {
            P6.a aVarJ = X6.a.j(i3, dVar);
            if (aVarJ != null) {
                arrayList2.add(aVarJ);
                bVarE.f6657g = aVarJ.f4090l;
                if (!z13 || bVarE.a(i3)) {
                    if (z12 && 1 != X6.a.g(aVarJ, kVar)) {
                        z15 = true;
                    } else if (!z14 || !I6.e.a(bVarE.f6656f) || 1 == X6.a.b(aVarJ, kVar)) {
                        arrayList3.add(aVarJ);
                    }
                }
            } else {
                bVarE.b(4097);
            }
            bVarE.f6661m = arrayList2;
            bVarE.f6664p = arrayList3;
            bVarE.f6663o = arrayList;
            if (z12) {
                bVarE.b(4104);
            }
        } else if (!z13 || bVarE.a(i3)) {
            if (z14 && I6.e.a(bVarE.f6656f)) {
                int i10 = kVar.f6754M;
                int i11 = kVar.f6757P;
                int i12 = (i10 >> 4) & 3;
                int i13 = 18;
                if (i12 != 0 ? i12 != 1 : i11 != 2) {
                    i13 = 2;
                }
                S6.a aVarC = cVar.C(i13);
                if (aVarC != null) {
                    P6.a aVarD = aVarC.d(dVar);
                    if (aVarD == null || 1 == X6.a.a(aVarD, aVarC.j, kVar)) {
                        z10 = true;
                        z11 = true;
                    } else {
                        z11 = true;
                        z10 = false;
                    }
                } else {
                    z10 = true;
                    z11 = false;
                }
            } else {
                z10 = true;
                z11 = false;
            }
            if (z10) {
                for (S6.a aVar : cVar.v(dVar)) {
                    int iF = aVar.f();
                    P6.a aVarD2 = aVar.d(dVar);
                    if (aVarD2 != null) {
                        arrayList2.add(aVarD2);
                        if (!z12 || 1 == X6.a.f(aVarD2, iF, kVar)) {
                            if (z14 && I6.e.a(bVarE.f6656f)) {
                                if (z11) {
                                    F6.b.d("preVerify OTA_HEADER_FILE ok, no need to check section size");
                                } else if (1 != X6.a.a(aVarD2, aVar.j, kVar)) {
                                    bVarE.b(4109);
                                    return bVarE;
                                }
                            }
                            arrayList3.add(aVarD2);
                            arrayList.add(aVar);
                        } else {
                            z15 = true;
                        }
                    }
                }
            } else {
                F6.b.k("pre verify failed");
            }
            cVar.r();
            bVarE.f6661m = arrayList2;
            bVarE.f6664p = arrayList3;
            bVarE.f6663o = arrayList;
            if (z12 && z15 && arrayList3.size() < 1) {
                bVarE.b(4104);
            }
        }
        return bVarE;
    }
}
