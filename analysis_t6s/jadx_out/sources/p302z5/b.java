package p302z5;

import C4.u;
import G1.d;
import androidx.recyclerview.widget.V0;
import com.bumptech.glide.load.resource.bitmap.y;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.a;
import com.google.zxing.e;
import com.google.zxing.f;
import com.google.zxing.g;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p208q5.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f[] f39588a = new f[0];

    public static int b(g gVar, g gVar2) {
        if (gVar == null || gVar2 == null) {
            return 0;
        }
        return (int) Math.abs(gVar.f22156a - gVar2.f22156a);
    }

    public static int c(g gVar, g gVar2) {
        if (gVar == null || gVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(gVar.f22156a - gVar2.f22156a);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x02e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:141:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:142:0x0300  */
    /* JADX WARN: Code duplicated, block: B:147:0x030e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0310  */
    /* JADX WARN: Code duplicated, block: B:149:0x0313  */
    /* JADX WARN: Code duplicated, block: B:150:0x0316  */
    /* JADX WARN: Code duplicated, block: B:169:0x035c A[EDGE_INSN: B:169:0x035c->B:171:0x0369 BREAK  A[LOOP:7: B:151:0x031a->B:166:0x0351]] */
    /* JADX WARN: Code duplicated, block: B:170:0x0363 A[EDGE_INSN: B:170:0x0363->B:171:0x0369 BREAK  A[LOOP:7: B:151:0x031a->B:166:0x0351]] */
    /* JADX WARN: Code duplicated, block: B:172:0x036b  */
    /* JADX WARN: Code duplicated, block: B:174:0x036f  */
    /* JADX WARN: Code duplicated, block: B:177:0x0378  */
    /* JADX WARN: Code duplicated, block: B:178:0x038a  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f8  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.zxing.e
    public final f a(a aVar, Map map) throws NotFoundException, ChecksumException {
        char c;
        char c10;
        char c11;
        char c12;
        B5.b bVar;
        f fVar;
        int i3;
        int i10;
        int i11;
        int i12;
        com.google.zxing.pdf417.decoder.b bVar2;
        p208q5.b bVar3;
        com.google.zxing.pdf417.decoder.e eVar;
        V0 v0G;
        byte[] bArr;
        u uVar;
        V0 v0G2;
        int i13;
        y[] yVarArr;
        int i14;
        int i15;
        V0[] v0Arr;
        int i16;
        int i17;
        V0[] v0Arr2;
        c cVarB;
        int i18;
        y yVar;
        V0 v1;
        int i19;
        int i20;
        y[] yVarArr2;
        int i21;
        com.google.zxing.pdf417.decoder.b bVar4;
        int i22;
        V0 v3;
        V0 v0U;
        int i23;
        int i24;
        int i25;
        int i26;
        int iA;
        byte b10;
        int i27;
        p208q5.b bVar5;
        int i28;
        y[] yVarArr3;
        com.google.zxing.pdf417.decoder.b bVar6;
        int i29;
        V0 v0C;
        V0 v8;
        p208q5.b bVar7;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        p208q5.b bVarA = aVar.a();
        int i30 = 0;
        int i31 = 0;
        while (true) {
            c = 4;
            if (i31 >= 4) {
                c10 = '\b';
                c11 = 3;
                c12 = 5;
                bVar = new B5.b(0, bVarA, new ArrayList());
                break;
            }
            int i32 = B5.a.f318e[i31];
            int i33 = i32 % 360;
            if (i33 == 0) {
                bVar7 = bVarA;
            } else {
                int i34 = bVarA.f37401a;
                int i35 = bVarA.f37402b;
                int i36 = bVarA.c;
                int[] iArr = (int[]) bVarA.f37403d.clone();
                p208q5.b bVar8 = new p208q5.b();
                bVar8.f37401a = i34;
                bVar8.f37402b = i35;
                bVar8.c = i36;
                bVar8.f37403d = iArr;
                if (i33 != 0) {
                    if (i33 == 90) {
                        bVar8.h();
                    } else if (i33 == 180) {
                        bVar8.g();
                    } else {
                        if (i33 != 270) {
                            throw new IllegalArgumentException("degrees must be a multiple of 0, 90, 180, or 270");
                        }
                        bVar8.h();
                        bVar8.g();
                    }
                }
                bVar7 = bVar8;
            }
            ArrayList arrayList3 = new ArrayList();
            int i37 = bVar7.f37402b;
            if (i37 > 0) {
                int i38 = bVar7.f37401a;
                g[] gVarArr = new g[8];
                int i39 = 0;
                int i40 = 0;
                int iMax = 10;
                c10 = '\b';
                arrayList = arrayList3;
                c11 = 3;
                g[] gVarArrB = B5.a.b(bVar7, i37, i38, 0, 0, 10, B5.a.c);
                c12 = 5;
                for (int i41 = 0; i41 < 4; i41++) {
                    gVarArr[B5.a.f315a[i41]] = gVarArrB[i41];
                }
                g gVar = gVarArr[4];
                if (gVar != null) {
                    i40 = (int) gVar.f22156a;
                    i39 = (int) gVar.f22157b;
                    g gVar2 = gVarArr[5];
                    if (gVar2 != null) {
                        iMax = (int) Math.max((((int) gVar2.f22157b) - i39) * 0.5f, 10.0f);
                    }
                }
                g[] gVarArrB2 = B5.a.b(bVar7, i37, i38, i39, i40, iMax, B5.a.f317d);
                for (int i42 = 0; i42 < 4; i42++) {
                    gVarArr[B5.a.f316b[i42]] = gVarArrB2[i42];
                }
                if (gVarArr[0] != null || gVarArr[3] != null) {
                    arrayList.add(gVarArr);
                }
            } else {
                c10 = '\b';
                arrayList = arrayList3;
                c11 = 3;
                c12 = 5;
            }
            if (!arrayList.isEmpty()) {
                bVar = new B5.b(i32, bVar7, arrayList);
                break;
            }
            i31++;
        }
        Iterator it = ((ArrayList) bVar.c).iterator();
        while (it.hasNext()) {
            g[] gVarArr2 = (g[]) it.next();
            p208q5.b bVar9 = (p208q5.b) bVar.f320b;
            g gVar3 = gVarArr2[c];
            g gVar4 = gVarArr2[c12];
            g gVar5 = gVarArr2[6];
            g gVar6 = gVarArr2[7];
            int i43 = i30;
            int iMin = Math.min(Math.min(c(gVarArr2[i30], gVar3), (c(gVarArr2[6], gVarArr2[2]) * 17) / 18), Math.min(c(gVarArr2[1], gVarArr2[c12]), (c(gVarArr2[7], gVarArr2[c11]) * 17) / 18));
            char c13 = c;
            int iMax2 = Math.max(Math.max(b(gVarArr2[i43], gVarArr2[c]), (b(gVarArr2[6], gVarArr2[2]) * 17) / 18), Math.max(b(gVarArr2[1], gVarArr2[c12]), (b(gVarArr2[7], gVarArr2[c11]) * 17) / 18));
            d dVar = com.google.zxing.pdf417.decoder.g.f22224a;
            p208q5.b bVar10 = bVar9;
            com.google.zxing.pdf417.decoder.b bVar11 = new com.google.zxing.pdf417.decoder.b(bVar10, gVar3, gVar4, gVar5, gVar6);
            int i44 = 1;
            com.google.zxing.pdf417.decoder.e eVarD = null;
            com.google.zxing.pdf417.decoder.e eVarD2 = null;
            while (true) {
                int i45 = bVar11.f22218i;
                i3 = bVar11.f22217h;
                if (gVar3 != null) {
                    i10 = iMin;
                    i11 = iMax2;
                    i12 = i45;
                    p208q5.b bVar12 = bVar10;
                    bVar2 = bVar11;
                    bVar3 = bVar12;
                    eVarD = com.google.zxing.pdf417.decoder.g.d(bVar3, bVar2, gVar3, true, i10, i11);
                } else {
                    i10 = iMin;
                    i11 = iMax2;
                    i12 = i45;
                    p208q5.b bVar13 = bVar10;
                    bVar2 = bVar11;
                    bVar3 = bVar13;
                }
                g gVar7 = gVar3;
                eVar = eVarD;
                if (gVar5 != null) {
                    eVarD2 = com.google.zxing.pdf417.decoder.g.d(bVar3, bVar2, gVar5, false, i10, i11);
                }
                if (eVar == null && eVarD2 == null) {
                    it = it;
                    uVar = null;
                    bArr = null;
                } else {
                    if (eVar == null || (v0G = eVar.G()) == null) {
                        if (eVarD2 == null) {
                            v0G = null;
                        } else {
                            v0G = eVarD2.G();
                        }
                    } else if (eVarD2 != null && (v0G2 = eVarD2.G()) != null && v0G.f13429b != v0G2.f13429b && v0G.c != v0G2.c && v0G.f13432f != v0G2.f13432f) {
                        v0G = null;
                    }
                    if (v0G == null) {
                        it = it;
                        uVar = null;
                        bArr = null;
                    } else {
                        com.google.zxing.pdf417.decoder.b bVarA2 = com.google.zxing.pdf417.decoder.g.a(eVar);
                        com.google.zxing.pdf417.decoder.b bVarA3 = com.google.zxing.pdf417.decoder.g.a(eVarD2);
                        if (bVarA2 == null) {
                            bVarA2 = bVarA3;
                        } else {
                            if (bVarA3 != null) {
                                bArr = null;
                                it = it;
                                bVarA2 = new com.google.zxing.pdf417.decoder.b(bVarA2.f22211a, bVarA2.f22212b, bVarA2.c, bVarA3.f22213d, bVarA3.f22214e);
                            }
                            uVar = new u(v0G, bVarA2);
                        }
                        bArr = null;
                        uVar = new u(v0G, bVarA2);
                    }
                }
                if (uVar == null) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i13 = uVar.c;
                yVarArr = (y[]) uVar.f640e;
                com.google.zxing.pdf417.decoder.b bVar14 = (com.google.zxing.pdf417.decoder.b) uVar.f639d;
                if (i44 == 0 || bVar14 == null || (bVar14.f22217h >= i3 && bVar14.f22218i <= i12)) {
                    break;
                }
                bVar10 = bVar3;
                bVar11 = bVar14;
                iMin = i10;
                iMax2 = i11;
                i44 = i43;
                gVar3 = gVar7;
                eVarD = eVar;
                it = it;
            }
            uVar.f639d = bVar2;
            int i46 = i13 + 1;
            yVarArr[i43] = eVar;
            yVarArr[i46] = eVarD2;
            int i47 = eVar != null ? 1 : i43;
            int i48 = 1;
            while (i48 <= i46) {
                int i49 = i47 != 0 ? i48 : i46 - i48;
                if (yVarArr[i49] != null) {
                    i3 = i3;
                    i19 = i48;
                    i20 = i12;
                    bVar4 = bVar2;
                    yVarArr2 = yVarArr;
                    i21 = i47;
                } else {
                    y eVar2 = (i49 == 0 || i49 == i46) ? new com.google.zxing.pdf417.decoder.e(bVar2, i49 == 0 ? 1 : i43) : new y(bVar2);
                    yVarArr[i49] = eVar2;
                    int i50 = i49;
                    int i51 = -1;
                    int i52 = i11;
                    int i53 = i3;
                    while (i53 <= i12) {
                        int i54 = i47 != 0 ? 1 : -1;
                        int i55 = i50 - i54;
                        if (i55 >= 0) {
                            i22 = i12;
                            if (i55 <= i13 + 1) {
                                y yVar2 = yVarArr[i55];
                                v8 = ((V0[]) yVar2.c)[yVar2.x(i53)];
                            }
                            if (v3 != 0) {
                                v0U = yVarArr[i50].u(i53);
                                if (v0U != null) {
                                    if (i55 >= 0 && i55 <= i13 + 1) {
                                        v0U = yVarArr[i55].u(i53);
                                    }
                                    if (v0U != null) {
                                        i23 = i43;
                                        i24 = i50;
                                        while (true) {
                                            i25 = i24 - i54;
                                            if (i25 >= 0 || i25 > i13 + 1) {
                                                i26 = i47;
                                                if (i26 != 0) {
                                                    iA = ((com.google.zxing.pdf417.decoder.b) uVar.f639d).f22216g;
                                                    break;
                                                }
                                                iA = ((com.google.zxing.pdf417.decoder.b) uVar.f639d).f22215f;
                                                break;
                                            }
                                            V0[] v0Arr3 = (V0[]) yVarArr[i25].c;
                                            int length = v0Arr3.length;
                                            int i56 = i23;
                                            int i57 = i43;
                                            while (i57 < length) {
                                                int i58 = length;
                                                V0 v10 = v0Arr3[i57];
                                                if (v10 != null) {
                                                    int i59 = v10.f13429b;
                                                    int i60 = v10.c;
                                                    i26 = i47;
                                                    iA = AbstractC1141j.a(i60, i59, i54 * i56, i47 != 0 ? i60 : i59);
                                                    break;
                                                }
                                                i57++;
                                                length = i58;
                                            }
                                            i23 = i56 + 1;
                                            i24 = i25;
                                        }
                                    } else if (i47 != 0) {
                                        iA = v0U.c;
                                    } else {
                                        iA = v0U.f13429b;
                                    }
                                    if (iA >= 0 || iA > bVar2.f22216g) {
                                        b10 = -1;
                                        if (i51 == -1) {
                                            bVar5 = bVar3;
                                            i28 = i50;
                                            yVarArr3 = yVarArr;
                                            bVar6 = bVar2;
                                            i29 = i48;
                                            i10 = i10;
                                        } else {
                                            i27 = i51;
                                        }
                                        i10 = i10;
                                        i51 = i51;
                                        i53++;
                                        yVarArr = yVarArr3;
                                        bVar2 = bVar6;
                                        i48 = i29;
                                        i50 = i28;
                                        i12 = i22;
                                        i47 = i26;
                                        bVar3 = bVar5;
                                    } else {
                                        i27 = iA;
                                        b10 = -1;
                                    }
                                    i28 = i50;
                                    yVarArr3 = yVarArr;
                                    i29 = i48;
                                    bVar5 = bVar3;
                                    bVar6 = bVar2;
                                    v0C = com.google.zxing.pdf417.decoder.g.c(bVar5, bVar2.f22215f, bVar2.f22216g, i26, i27, i53, i10, i52);
                                    if (v0C != null) {
                                        int i61 = v0C.f13429b;
                                        int i62 = v0C.c;
                                        ((V0[]) eVar2.c)[eVar2.x(i53)] = v0C;
                                        int iMin2 = Math.min(i10, i62 - i61);
                                        int iMax3 = Math.max(i52, i62 - i61);
                                        int i63 = i27;
                                        i10 = iMin2;
                                        i51 = i63;
                                        i52 = iMax3;
                                    } else {
                                        i10 = i10;
                                        i51 = i51;
                                    }
                                    i53++;
                                    yVarArr = yVarArr3;
                                    bVar2 = bVar6;
                                    i48 = i29;
                                    i50 = i28;
                                    i12 = i22;
                                    i47 = i26;
                                    bVar3 = bVar5;
                                } else if (i47 != 0) {
                                    iA = v0U.f13429b;
                                } else {
                                    iA = v0U.c;
                                }
                            } else if (i47 != 0) {
                                iA = v3.c;
                            } else {
                                iA = v3.f13429b;
                            }
                            i26 = i47;
                            if (iA >= 0) {
                                b10 = -1;
                                if (i51 == -1) {
                                    bVar5 = bVar3;
                                    i28 = i50;
                                    yVarArr3 = yVarArr;
                                    bVar6 = bVar2;
                                    i29 = i48;
                                    i10 = i10;
                                } else {
                                    i27 = i51;
                                    i28 = i50;
                                    yVarArr3 = yVarArr;
                                    i29 = i48;
                                    bVar5 = bVar3;
                                    bVar6 = bVar2;
                                    v0C = com.google.zxing.pdf417.decoder.g.c(bVar5, bVar2.f22215f, bVar2.f22216g, i26, i27, i53, i10, i52);
                                    if (v0C != null) {
                                        int i64 = v0C.f13429b;
                                        int i65 = v0C.c;
                                        ((V0[]) eVar2.c)[eVar2.x(i53)] = v0C;
                                        int iMin3 = Math.min(i10, i65 - i64);
                                        int iMax4 = Math.max(i52, i65 - i64);
                                        int i66 = i27;
                                        i10 = iMin3;
                                        i51 = i66;
                                        i52 = iMax4;
                                    }
                                    i53++;
                                    yVarArr = yVarArr3;
                                    bVar2 = bVar6;
                                    i48 = i29;
                                    i50 = i28;
                                    i12 = i22;
                                    i47 = i26;
                                    bVar3 = bVar5;
                                }
                            } else {
                                b10 = -1;
                                if (i51 == -1) {
                                    bVar5 = bVar3;
                                    i28 = i50;
                                    yVarArr3 = yVarArr;
                                    bVar6 = bVar2;
                                    i29 = i48;
                                    i10 = i10;
                                } else {
                                    i27 = i51;
                                    i28 = i50;
                                    yVarArr3 = yVarArr;
                                    i29 = i48;
                                    bVar5 = bVar3;
                                    bVar6 = bVar2;
                                    v0C = com.google.zxing.pdf417.decoder.g.c(bVar5, bVar2.f22215f, bVar2.f22216g, i26, i27, i53, i10, i52);
                                    if (v0C != null) {
                                        int i67 = v0C.f13429b;
                                        int i68 = v0C.c;
                                        ((V0[]) eVar2.c)[eVar2.x(i53)] = v0C;
                                        int iMin4 = Math.min(i10, i68 - i67);
                                        int iMax5 = Math.max(i52, i68 - i67);
                                        int i69 = i27;
                                        i10 = iMin4;
                                        i51 = i69;
                                        i52 = iMax5;
                                    }
                                    i53++;
                                    yVarArr = yVarArr3;
                                    bVar2 = bVar6;
                                    i48 = i29;
                                    i50 = i28;
                                    i12 = i22;
                                    i47 = i26;
                                    bVar3 = bVar5;
                                }
                            }
                            i10 = i10;
                            i51 = i51;
                            i53++;
                            yVarArr = yVarArr3;
                            bVar2 = bVar6;
                            i48 = i29;
                            i50 = i28;
                            i12 = i22;
                            i47 = i26;
                            bVar3 = bVar5;
                        } else {
                            i22 = i12;
                        }
                        v3 = bArr;
                        if (v3 != 0) {
                            v0U = yVarArr[i50].u(i53);
                            if (v0U != null) {
                                if (i55 >= 0) {
                                    v0U = yVarArr[i55].u(i53);
                                }
                                if (v0U != null) {
                                    i23 = i43;
                                    i24 = i50;
                                    while (true) {
                                        i25 = i24 - i54;
                                        if (i25 >= 0) {
                                        }
                                        i26 = i47;
                                        if (i26 != 0) {
                                            iA = ((com.google.zxing.pdf417.decoder.b) uVar.f639d).f22216g;
                                            break;
                                        }
                                        iA = ((com.google.zxing.pdf417.decoder.b) uVar.f639d).f22215f;
                                        break;
                                        i23 = i56 + 1;
                                        i24 = i25;
                                    }
                                } else if (i47 != 0) {
                                    iA = v0U.c;
                                } else {
                                    iA = v0U.f13429b;
                                }
                                if (iA >= 0) {
                                    b10 = -1;
                                    if (i51 == -1) {
                                        bVar5 = bVar3;
                                        i28 = i50;
                                        yVarArr3 = yVarArr;
                                        bVar6 = bVar2;
                                        i29 = i48;
                                        i10 = i10;
                                    } else {
                                        i27 = i51;
                                        i28 = i50;
                                        yVarArr3 = yVarArr;
                                        i29 = i48;
                                        bVar5 = bVar3;
                                        bVar6 = bVar2;
                                        v0C = com.google.zxing.pdf417.decoder.g.c(bVar5, bVar2.f22215f, bVar2.f22216g, i26, i27, i53, i10, i52);
                                        if (v0C != null) {
                                            int i610 = v0C.f13429b;
                                            int i611 = v0C.c;
                                            ((V0[]) eVar2.c)[eVar2.x(i53)] = v0C;
                                            int iMin5 = Math.min(i10, i611 - i610);
                                            int iMax6 = Math.max(i52, i611 - i610);
                                            int i612 = i27;
                                            i10 = iMin5;
                                            i51 = i612;
                                            i52 = iMax6;
                                        }
                                        i53++;
                                        yVarArr = yVarArr3;
                                        bVar2 = bVar6;
                                        i48 = i29;
                                        i50 = i28;
                                        i12 = i22;
                                        i47 = i26;
                                        bVar3 = bVar5;
                                    }
                                } else {
                                    b10 = -1;
                                    if (i51 == -1) {
                                        bVar5 = bVar3;
                                        i28 = i50;
                                        yVarArr3 = yVarArr;
                                        bVar6 = bVar2;
                                        i29 = i48;
                                        i10 = i10;
                                    } else {
                                        i27 = i51;
                                        i28 = i50;
                                        yVarArr3 = yVarArr;
                                        i29 = i48;
                                        bVar5 = bVar3;
                                        bVar6 = bVar2;
                                        v0C = com.google.zxing.pdf417.decoder.g.c(bVar5, bVar2.f22215f, bVar2.f22216g, i26, i27, i53, i10, i52);
                                        if (v0C != null) {
                                            int i613 = v0C.f13429b;
                                            int i614 = v0C.c;
                                            ((V0[]) eVar2.c)[eVar2.x(i53)] = v0C;
                                            int iMin6 = Math.min(i10, i614 - i613);
                                            int iMax7 = Math.max(i52, i614 - i613);
                                            int i615 = i27;
                                            i10 = iMin6;
                                            i51 = i615;
                                            i52 = iMax7;
                                        }
                                        i53++;
                                        yVarArr = yVarArr3;
                                        bVar2 = bVar6;
                                        i48 = i29;
                                        i50 = i28;
                                        i12 = i22;
                                        i47 = i26;
                                        bVar3 = bVar5;
                                    }
                                }
                                i10 = i10;
                                i51 = i51;
                                i53++;
                                yVarArr = yVarArr3;
                                bVar2 = bVar6;
                                i48 = i29;
                                i50 = i28;
                                i12 = i22;
                                i47 = i26;
                                bVar3 = bVar5;
                            } else if (i47 != 0) {
                                iA = v0U.f13429b;
                            } else {
                                iA = v0U.c;
                            }
                        } else if (i47 != 0) {
                            iA = v3.c;
                        } else {
                            iA = v3.f13429b;
                        }
                        i26 = i47;
                        if (iA >= 0) {
                            b10 = -1;
                            if (i51 == -1) {
                                bVar5 = bVar3;
                                i28 = i50;
                                yVarArr3 = yVarArr;
                                bVar6 = bVar2;
                                i29 = i48;
                                i10 = i10;
                            } else {
                                i27 = i51;
                                i28 = i50;
                                yVarArr3 = yVarArr;
                                i29 = i48;
                                bVar5 = bVar3;
                                bVar6 = bVar2;
                                v0C = com.google.zxing.pdf417.decoder.g.c(bVar5, bVar2.f22215f, bVar2.f22216g, i26, i27, i53, i10, i52);
                                if (v0C != null) {
                                    int i616 = v0C.f13429b;
                                    int i617 = v0C.c;
                                    ((V0[]) eVar2.c)[eVar2.x(i53)] = v0C;
                                    int iMin7 = Math.min(i10, i617 - i616);
                                    int iMax8 = Math.max(i52, i617 - i616);
                                    int i618 = i27;
                                    i10 = iMin7;
                                    i51 = i618;
                                    i52 = iMax8;
                                }
                                i53++;
                                yVarArr = yVarArr3;
                                bVar2 = bVar6;
                                i48 = i29;
                                i50 = i28;
                                i12 = i22;
                                i47 = i26;
                                bVar3 = bVar5;
                            }
                        } else {
                            b10 = -1;
                            if (i51 == -1) {
                                bVar5 = bVar3;
                                i28 = i50;
                                yVarArr3 = yVarArr;
                                bVar6 = bVar2;
                                i29 = i48;
                                i10 = i10;
                            } else {
                                i27 = i51;
                                i28 = i50;
                                yVarArr3 = yVarArr;
                                i29 = i48;
                                bVar5 = bVar3;
                                bVar6 = bVar2;
                                v0C = com.google.zxing.pdf417.decoder.g.c(bVar5, bVar2.f22215f, bVar2.f22216g, i26, i27, i53, i10, i52);
                                if (v0C != null) {
                                    int i619 = v0C.f13429b;
                                    int i6110 = v0C.c;
                                    ((V0[]) eVar2.c)[eVar2.x(i53)] = v0C;
                                    int iMin8 = Math.min(i10, i6110 - i619);
                                    int iMax9 = Math.max(i52, i6110 - i619);
                                    int i6111 = i27;
                                    i10 = iMin8;
                                    i51 = i6111;
                                    i52 = iMax9;
                                }
                                i53++;
                                yVarArr = yVarArr3;
                                bVar2 = bVar6;
                                i48 = i29;
                                i50 = i28;
                                i12 = i22;
                                i47 = i26;
                                bVar3 = bVar5;
                            }
                        }
                        i10 = i10;
                        i51 = i51;
                        i53++;
                        yVarArr = yVarArr3;
                        bVar2 = bVar6;
                        i48 = i29;
                        i50 = i28;
                        i12 = i22;
                        i47 = i26;
                        bVar3 = bVar5;
                    }
                    i19 = i48;
                    bVar3 = bVar3;
                    i11 = i52;
                    i20 = i12;
                    yVarArr2 = yVarArr;
                    i21 = i47;
                    bVar4 = bVar2;
                }
                i48 = i19 + 1;
                yVarArr = yVarArr2;
                i3 = i3;
                bVar2 = bVar4;
                arrayList2 = arrayList2;
                i12 = i20;
                i47 = i21;
            }
            ArrayList arrayList4 = arrayList2;
            y[] yVarArr4 = yVarArr;
            int i70 = 1;
            V0 v11 = (V0) uVar.f638b;
            int i71 = v11.f13432f;
            int[] iArr2 = new int[2];
            iArr2[1] = i13 + 2;
            iArr2[i43] = i71;
            com.google.zxing.pdf417.decoder.a[][] aVarArr = (com.google.zxing.pdf417.decoder.a[][]) Array.newInstance((Class<?>) com.google.zxing.pdf417.decoder.a.class, iArr2);
            for (int i72 = i43; i72 < aVarArr.length; i72++) {
                int i73 = i43;
                while (true) {
                    com.google.zxing.pdf417.decoder.a[] aVarArr2 = aVarArr[i72];
                    if (i73 < aVarArr2.length) {
                        aVarArr2[i73] = new com.google.zxing.pdf417.decoder.a();
                        i73++;
                    }
                }
            }
            uVar.d(yVarArr4[i43]);
            uVar.d(yVarArr4[i46]);
            int i74 = 928;
            while (true) {
                y yVar3 = yVarArr4[i43];
                if (yVar3 != null && (yVar = yVarArr4[i46]) != null) {
                    V0[] v0Arr4 = (V0[]) yVar3.c;
                    V0[] v0Arr5 = (V0[]) yVar.c;
                    for (int i75 = i43; i75 < v0Arr4.length; i75++) {
                        V0 v12 = v0Arr4[i75];
                        if (v12 != null && (v1 = v0Arr5[i75]) != null && v12.f13432f == v1.f13432f) {
                            for (int i76 = i70; i76 <= i13; i76++) {
                                V0 v13 = ((V0[]) yVarArr4[i76].c)[i75];
                                if (v13 != null) {
                                    int i77 = v0Arr4[i75].f13432f;
                                    v13.f13432f = i77;
                                    if (!v13.c(i77)) {
                                        ((V0[]) yVarArr4[i76].c)[i75] = bArr;
                                    }
                                }
                            }
                        }
                    }
                }
                y yVar4 = yVarArr4[i43];
                if (yVar4 == null) {
                    i14 = i43;
                } else {
                    V0[] v0Arr6 = (V0[]) yVar4.c;
                    int i78 = i43;
                    i14 = i78;
                    while (i78 < v0Arr6.length) {
                        V0 v14 = v0Arr6[i78];
                        if (v14 != null) {
                            int i79 = v14.f13432f;
                            int i80 = i43;
                            int i81 = i70;
                            while (i81 < i46 && i80 < 2) {
                                V0 v15 = ((V0[]) yVarArr4[i81].c)[i78];
                                V0[] v0Arr7 = v0Arr6;
                                if (v15 != null) {
                                    if (!v15.c(v15.f13432f)) {
                                        if (v15.c(i79)) {
                                            v15.f13432f = i79;
                                            i80 = i43;
                                        } else {
                                            i80++;
                                        }
                                    }
                                    if (!v15.c(v15.f13432f)) {
                                        i14++;
                                    }
                                }
                                i81++;
                                v0Arr6 = v0Arr7;
                            }
                        }
                        i78++;
                        v0Arr6 = v0Arr6;
                    }
                }
                y yVar5 = yVarArr4[i46];
                if (yVar5 == null) {
                    i15 = i43;
                } else {
                    V0[] v0Arr8 = (V0[]) yVar5.c;
                    int i82 = i43;
                    i15 = i82;
                    while (i82 < v0Arr8.length) {
                        V0 v16 = v0Arr8[i82];
                        if (v16 == null) {
                            v0Arr = v0Arr8;
                            break;
                        }
                        int i83 = v16.f13432f;
                        int i84 = i46;
                        int i85 = i43;
                        while (true) {
                            if (i84 <= 0) {
                                v0Arr = v0Arr8;
                                break;
                            }
                            v0Arr = v0Arr8;
                            if (i85 >= 2) {
                                break;
                            }
                            V0 v17 = ((V0[]) yVarArr4[i84].c)[i82];
                            int i86 = i82;
                            if (v17 != null) {
                                if (!v17.c(v17.f13432f)) {
                                    if (v17.c(i83)) {
                                        v17.f13432f = i83;
                                        i85 = i43;
                                    } else {
                                        i85++;
                                    }
                                }
                                if (!v17.c(v17.f13432f)) {
                                    i15++;
                                }
                            }
                            i84--;
                            v0Arr8 = v0Arr;
                            i82 = i86;
                        }
                        i82++;
                        v0Arr8 = v0Arr;
                    }
                }
                int i87 = i14 + i15;
                if (i87 == 0) {
                    i87 = i43;
                } else {
                    int i88 = i70;
                    while (i88 < i46) {
                        V0[] v0Arr9 = (V0[]) yVarArr4[i88].c;
                        int i89 = i43;
                        while (i89 < v0Arr9.length) {
                            V0 v18 = v0Arr9[i89];
                            if (v18 == null || v18.c(v18.f13432f)) {
                                v0Arr2 = v0Arr9;
                                i16 = i46;
                                i17 = i87;
                            } else {
                                V0 v19 = v0Arr9[i89];
                                V0[] v0Arr10 = (V0[]) yVarArr4[i88 - 1].c;
                                y yVar6 = yVarArr4[i88 + 1];
                                V0[] v0Arr11 = yVar6 != null ? (V0[]) yVar6.c : v0Arr10;
                                i16 = i46;
                                i17 = i87;
                                V0[] v0Arr12 = new V0[14];
                                v0Arr12[2] = v0Arr10[i89];
                                v0Arr12[c11] = v0Arr11[i89];
                                if (i89 > 0) {
                                    int i90 = i89 - 1;
                                    v0Arr12[i43] = v0Arr9[i90];
                                    v0Arr12[c13] = v0Arr10[i90];
                                    v0Arr12[c12] = v0Arr11[i90];
                                }
                                if (i89 > i70) {
                                    int i91 = i89 - 2;
                                    v0Arr12[c10] = v0Arr9[i91];
                                    v0Arr12[10] = v0Arr10[i91];
                                    v0Arr12[11] = v0Arr11[i91];
                                }
                                if (i89 < v0Arr9.length - 1) {
                                    int i92 = i89 + 1;
                                    v0Arr12[1] = v0Arr9[i92];
                                    v0Arr12[6] = v0Arr10[i92];
                                    v0Arr12[7] = v0Arr11[i92];
                                }
                                if (i89 < v0Arr9.length - 2) {
                                    int i93 = i89 + 2;
                                    v0Arr12[9] = v0Arr9[i93];
                                    v0Arr12[12] = v0Arr10[i93];
                                    v0Arr12[13] = v0Arr11[i93];
                                }
                                int i94 = i43;
                                while (true) {
                                    if (i94 >= 14) {
                                        v0Arr2 = v0Arr9;
                                        break;
                                    }
                                    V0 v20 = v0Arr12[i94];
                                    if (v20 != null && v20.c(v20.f13432f)) {
                                        v0Arr2 = v0Arr9;
                                        if (v20.f13430d == v19.f13430d) {
                                            v19.f13432f = v20.f13432f;
                                            break;
                                        }
                                    } else {
                                        v0Arr2 = v0Arr9;
                                    }
                                    i94++;
                                    v0Arr9 = v0Arr2;
                                }
                            }
                            i89++;
                            i46 = i16;
                            i87 = i17;
                            v0Arr9 = v0Arr2;
                            i70 = 1;
                        }
                        i88++;
                        i70 = 1;
                    }
                }
                int i95 = i46;
                if (i87 <= 0 || i87 >= i74) {
                    break;
                }
                i74 = i87;
                i46 = i95;
                i70 = 1;
            }
            int length2 = yVarArr4.length;
            int i96 = i43;
            int i97 = i96;
            while (i96 < length2) {
                y yVar7 = yVarArr4[i96];
                if (yVar7 != null) {
                    V0[] v0Arr13 = (V0[]) yVar7.c;
                    int length3 = v0Arr13.length;
                    for (int i98 = i43; i98 < length3; i98++) {
                        V0 v21 = v0Arr13[i98];
                        if (v21 != null && (i18 = v21.f13432f) >= 0 && i18 < aVarArr.length) {
                            aVarArr[i18][i97].b(v21.f13431e);
                        }
                    }
                }
                i97++;
                i96++;
            }
            com.google.zxing.pdf417.decoder.a aVar2 = aVarArr[i43][1];
            int[] iArrA = aVar2.a();
            int i99 = v11.c;
            int i100 = i13 * i71;
            int i101 = i100 - (2 << i99);
            if (iArrA.length == 0) {
                if (i101 < 1 || i101 > 928) {
                    throw NotFoundException.getNotFoundInstance();
                }
                aVar2.b(i101);
            } else if (iArrA[i43] != i101 && i101 >= 1 && i101 <= 928) {
                aVar2.b(i101);
            }
            ArrayList arrayList5 = new ArrayList();
            int[] iArr3 = new int[i100];
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (int i102 = i43; i102 < i71; i102++) {
                int i103 = i43;
                while (i103 < i13) {
                    int i104 = i103 + 1;
                    int[] iArrA2 = aVarArr[i102][i104].a();
                    int i105 = (i102 * i13) + i103;
                    if (iArrA2.length == 0) {
                        arrayList5.add(Integer.valueOf(i105));
                    } else if (iArrA2.length == 1) {
                        iArr3[i105] = iArrA2[i43];
                    } else {
                        arrayList7.add(Integer.valueOf(i105));
                        arrayList6.add(iArrA2);
                    }
                    i103 = i104;
                }
            }
            int size = arrayList6.size();
            int[][] iArr4 = new int[size][];
            for (int i106 = i43; i106 < size; i106++) {
                iArr4[i106] = (int[]) arrayList6.get(i106);
            }
            int[] iArrA3 = a.a(arrayList5);
            int[] iArrA4 = a.a(arrayList7);
            int length4 = iArrA4.length;
            int[] iArr5 = new int[length4];
            int i107 = 100;
            while (true) {
                int i108 = i107 - 1;
                if (i107 <= 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                for (int i109 = i43; i109 < length4; i109++) {
                    iArr3[iArrA4[i109]] = iArr4[i109][iArr5[i109]];
                }
                try {
                    cVarB = com.google.zxing.pdf417.decoder.g.b(i99, iArr3, iArrA3);
                } catch (ChecksumException unused) {
                    ArrayList arrayList8 = arrayList4;
                    byte[] bArr2 = bArr;
                    if (length4 == 0) {
                        throw ChecksumException.getChecksumInstance();
                    }
                    for (int i110 = i43; i110 < length4; i110++) {
                        int i111 = iArr5[i110];
                        if (i111 < iArr4[i110].length - 1) {
                            iArr5[i110] = i111 + 1;
                            break;
                        }
                        iArr5[i110] = i43;
                        if (i110 == length4 - 1) {
                            throw ChecksumException.getChecksumInstance();
                        }
                    }
                    bArr = bArr2;
                    i107 = i108;
                    arrayList4 = arrayList8;
                }
            }
            f fVar2 = new f(cVarB.f37405b, bArr, gVarArr2, BarcodeFormat.PDF_417);
            fVar2.b(ResultMetadataType.ERROR_CORRECTION_LEVEL, cVarB.f37406d);
            fVar2.b(ResultMetadataType.ERRORS_CORRECTED, cVarB.f37407e);
            fVar2.b(ResultMetadataType.ERASURES_CORRECTED, cVarB.f37408f);
            c cVar = (c) cVarB.f37409g;
            if (cVar != null) {
                fVar2.b(ResultMetadataType.PDF417_EXTRA_METADATA, cVar);
            }
            fVar2.b(ResultMetadataType.ORIENTATION, Integer.valueOf(bVar.f319a));
            fVar2.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]L0");
            ArrayList arrayList9 = arrayList4;
            arrayList9.add(fVar2);
            arrayList2 = arrayList9;
            i30 = i43;
            c = c13;
            it = it;
        }
        int i112 = i30;
        f[] fVarArr = (f[]) arrayList2.toArray(f39588a);
        if (fVarArr.length == 0 || (fVar = fVarArr[i112]) == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        return fVar;
    }

    @Override // com.google.zxing.e
    public final void reset() {
    }
}
