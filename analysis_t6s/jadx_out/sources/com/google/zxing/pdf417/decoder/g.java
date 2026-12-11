package com.google.zxing.pdf417.decoder;

import androidx.recyclerview.widget.V0;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G1.d f22224a = new G1.d(1);

    public static b a(e eVar) {
        int[] iArr;
        int i3;
        com.google.zxing.g gVar;
        com.google.zxing.g gVar2;
        com.google.zxing.g gVar3;
        com.google.zxing.g gVar4;
        if (eVar == null) {
            return null;
        }
        boolean z10 = eVar.f22222d;
        b bVar = (b) eVar.f19568b;
        V0[] v0Arr = (V0[]) eVar.c;
        V0 v0G = eVar.G();
        int iMax = -1;
        if (v0G == null) {
            iArr = null;
        } else {
            int i10 = v0G.f13432f;
            int iX = eVar.x((int) (z10 ? bVar.c : bVar.f22214e).f22157b);
            int i11 = -1;
            int iMax2 = 1;
            int i12 = 0;
            for (int iX2 = eVar.x((int) (z10 ? bVar.f22212b : bVar.f22213d).f22157b); iX2 < iX; iX2++) {
                V0 v1 = v0Arr[iX2];
                if (v1 != null) {
                    v1.d();
                    int i13 = v1.f13432f;
                    int i14 = i13 - i11;
                    if (i14 == 0) {
                        i12++;
                    } else if (i14 == 1) {
                        iMax2 = Math.max(iMax2, i12);
                        i11 = v1.f13432f;
                        i12 = 1;
                    } else if (i13 >= i10) {
                        v0Arr[iX2] = null;
                    } else {
                        i12 = 1;
                        i11 = i13;
                    }
                }
            }
            iArr = new int[i10];
            for (V0 v3 : v0Arr) {
                if (v3 != null && (i3 = v3.f13432f) < i10) {
                    iArr[i3] = iArr[i3] + 1;
                }
            }
        }
        if (iArr == null) {
            return null;
        }
        for (int i15 : iArr) {
            iMax = Math.max(iMax, i15);
        }
        int i16 = 0;
        for (int i17 : iArr) {
            i16 += iMax - i17;
            if (i17 > 0) {
                break;
            }
        }
        for (int i18 = 0; i16 > 0 && v0Arr[i18] == null; i18++) {
            i16--;
        }
        int i19 = 0;
        for (int length = iArr.length - 1; length >= 0; length--) {
            int i20 = iArr[length];
            i19 += iMax - i20;
            if (i20 > 0) {
                break;
            }
        }
        for (int length2 = v0Arr.length - 1; i19 > 0 && v0Arr[length2] == null; length2--) {
            i19--;
        }
        com.google.zxing.g gVar5 = bVar.f22212b;
        com.google.zxing.g gVar6 = bVar.c;
        com.google.zxing.g gVar7 = bVar.f22213d;
        com.google.zxing.g gVar8 = bVar.f22214e;
        if (i16 > 0) {
            com.google.zxing.g gVar9 = z10 ? gVar5 : gVar7;
            int i21 = ((int) gVar9.f22157b) - i16;
            com.google.zxing.g gVar10 = new com.google.zxing.g(gVar9.f22156a, i21 >= 0 ? i21 : 0);
            if (z10) {
                gVar2 = gVar7;
                gVar = gVar10;
            } else {
                gVar = gVar5;
                gVar2 = gVar10;
            }
        } else {
            gVar = gVar5;
            gVar2 = gVar7;
        }
        if (i19 > 0) {
            com.google.zxing.g gVar11 = z10 ? gVar6 : gVar8;
            int i22 = ((int) gVar11.f22157b) + i19;
            int i23 = bVar.f22211a.f37402b;
            if (i22 >= i23) {
                i22 = i23 - 1;
            }
            com.google.zxing.g gVar12 = new com.google.zxing.g(gVar11.f22156a, i22);
            if (z10) {
                gVar3 = gVar12;
            } else {
                gVar3 = gVar6;
                gVar4 = gVar12;
            }
            return new b(bVar.f22211a, gVar, gVar3, gVar2, gVar4);
        }
        gVar3 = gVar6;
        gVar4 = gVar8;
        return new b(bVar.f22211a, gVar, gVar3, gVar2, gVar4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:246:0x0463  */
    /* JADX WARN: Code duplicated, block: B:258:0x048a  */
    public static p208q5.c b(int i3, int[] iArr, int[] iArr2) {
        int[] iArr3;
        int[] iArr4;
        int i10;
        int i11;
        A3.a aVar;
        A3.a aVar2;
        StringBuilder sb2;
        boolean z10;
        int i12;
        char c;
        int i13;
        char c10;
        int i14;
        int iA;
        int i15;
        if (iArr.length == 0) {
            throw FormatException.getFormatInstance();
        }
        int i16 = 1;
        int i17 = 1 << (i3 + 1);
        if (iArr2.length > (i17 / 2) + 3 || i17 < 0 || i17 > 512) {
            throw ChecksumException.getChecksumInstance();
        }
        A5.a aVar3 = (A5.a) f22224a.f2105b;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        int i18 = 0;
        if (length <= 1 || iArr[0] != 0) {
            iArr3 = iArr;
        } else {
            int i19 = 1;
            while (i19 < length && iArr[i19] == 0) {
                i19++;
            }
            if (i19 == length) {
                iArr3 = new int[]{0};
            } else {
                int i20 = length - i19;
                int[] iArr5 = new int[i20];
                System.arraycopy(iArr, i19, iArr5, 0, i20);
                iArr3 = iArr5;
            }
        }
        int[] iArr6 = new int[i17];
        boolean z11 = false;
        for (int i21 = i17; i21 > 0; i21--) {
            int i22 = aVar3.f118a[i21];
            if (i22 == 0) {
                i15 = iArr3[iArr3.length - 1];
            } else {
                if (i22 == 1) {
                    iA = 0;
                    for (int i23 : iArr3) {
                        iA = aVar3.a(iA, i23);
                    }
                } else {
                    iA = iArr3[0];
                    int length2 = iArr3.length;
                    for (int i24 = 1; i24 < length2; i24++) {
                        iA = aVar3.a(aVar3.c(i22, iA), iArr3[i24]);
                    }
                }
                i15 = iA;
            }
            iArr6[i17 - i21] = i15;
            if (i15 != 0) {
                z11 = true;
            }
        }
        if (z11) {
            A3.a aVarL0 = aVar3.f120d;
            A3.a aVar4 = aVar3.c;
            for (int i25 : iArr2) {
                aVarL0 = aVarL0.L0(new A3.a(aVar3, new int[]{(929 - aVar3.f118a[(iArr.length - 1) - i25]) % 929, 1}));
            }
            A3.a aVar5 = new A3.a(aVar3, iArr6);
            if (i17 < 0) {
                throw new IllegalArgumentException();
            }
            int[] iArr7 = new int[i17 + 1];
            iArr7[0] = 1;
            A3.a aVar6 = new A3.a(aVar3, iArr7);
            if (aVar6.D0() >= aVar5.D0()) {
                aVar6 = aVar5;
                aVar5 = aVar6;
            }
            A3.a aVarR0 = aVar5;
            A3.a aVar7 = aVar6;
            A3.a aVar8 = aVar3.f120d;
            A3.a aVar9 = aVar4;
            while (aVar7.D0() >= i17 / 2) {
                if (aVar7.J0()) {
                    throw ChecksumException.getChecksumInstance();
                }
                int iB = aVar3.b(aVar7.C0(aVar7.D0()));
                A3.a aVarX0 = aVar4;
                while (aVarR0.D0() >= aVar7.D0() && !aVarR0.J0()) {
                    int iD0 = aVarR0.D0() - aVar7.D0();
                    int iC = aVar3.c(aVarR0.C0(aVarR0.D0()), iB);
                    if (iD0 < 0) {
                        throw new IllegalArgumentException();
                    }
                    if (iC == 0) {
                        aVar = aVar4;
                    } else {
                        int[] iArr8 = new int[iD0 + 1];
                        iArr8[i18] = iC;
                        aVar = new A3.a(aVar3, iArr8);
                    }
                    aVarX0 = aVarX0.x0(aVar);
                    int[] iArr9 = (int[]) aVar7.c;
                    A5.a aVar10 = (A5.a) aVar7.f49b;
                    if (iD0 < 0) {
                        throw new IllegalArgumentException();
                    }
                    if (iC == 0) {
                        aVar2 = aVar10.c;
                    } else {
                        int length3 = iArr9.length;
                        int[] iArr10 = new int[iD0 + length3];
                        int i26 = 0;
                        while (i26 < length3) {
                            int i27 = i26;
                            iArr10[i27] = aVar10.c(iArr9[i27], iC);
                            i26 = i27 + 1;
                        }
                        aVar2 = new A3.a(aVar10, iArr10);
                    }
                    aVarR0 = aVarR0.R0(aVar2);
                    i16 = i16;
                    i18 = 0;
                }
                int i28 = i16;
                A3.a aVarR1 = aVarX0.L0(aVar8).R0(aVar9);
                A5.a aVar11 = (A5.a) aVarR1.f49b;
                int[] iArr11 = (int[]) aVarR1.c;
                int length4 = iArr11.length;
                int[] iArr12 = new int[length4];
                for (int i29 = 0; i29 < length4; i29++) {
                    int i30 = iArr11[i29];
                    aVar11.getClass();
                    iArr12[i29] = (929 - i30) % 929;
                }
                A3.a aVar12 = new A3.a(aVar11, iArr12);
                A3.a aVar13 = aVarR0;
                aVarR0 = aVar7;
                aVar7 = aVar13;
                aVar9 = aVar8;
                i18 = 0;
                aVar8 = aVar12;
                i16 = i28;
            }
            int i31 = i16;
            int i32 = i18;
            int iC0 = aVar8.C0(i32);
            if (iC0 == 0) {
                throw ChecksumException.getChecksumInstance();
            }
            int iB2 = aVar3.b(iC0);
            A3.a[] aVarArr = {aVar8.K0(iB2), aVar7.K0(iB2)};
            A3.a aVar14 = aVarArr[i32];
            A3.a aVar15 = aVarArr[i31];
            int iD1 = aVar14.D0();
            int[] iArr13 = new int[iD1];
            int i33 = 0;
            for (int i34 = i31; i34 < 929 && i33 < iD1; i34++) {
                if (aVar14.z0(i34) == 0) {
                    iArr13[i33] = aVar3.b(i34);
                    i33++;
                }
            }
            if (i33 != iD1) {
                throw ChecksumException.getChecksumInstance();
            }
            int iD2 = aVar14.D0();
            if (iD2 < i31) {
                iArr4 = new int[0];
            } else {
                int[] iArr14 = new int[iD2];
                for (int i35 = 1; i35 <= iD2; i35++) {
                    iArr14[iD2 - i35] = aVar3.c(i35, aVar14.C0(i35));
                }
                if (iD2 == 0) {
                    throw new IllegalArgumentException();
                }
                if (iD2 > 1 && iArr14[0] == 0) {
                    int i36 = 1;
                    while (i36 < iD2 && iArr14[i36] == 0) {
                        i36++;
                    }
                    if (i36 == iD2) {
                        iArr14 = new int[]{0};
                    } else {
                        int i37 = iD2 - i36;
                        int[] iArr15 = new int[i37];
                        System.arraycopy(iArr14, i36, iArr15, 0, i37);
                        iArr14 = iArr15;
                    }
                }
                int[] iArr16 = new int[iD1];
                for (int i38 = 0; i38 < iD1; i38++) {
                    int iB3 = aVar3.b(iArr13[i38]);
                    int iZ0 = (929 - aVar15.z0(iB3)) % 929;
                    if (iB3 == 0) {
                        i10 = iArr14[iArr14.length - 1];
                    } else if (iB3 == 1) {
                        int iA2 = 0;
                        for (int i39 : iArr14) {
                            iA2 = aVar3.a(iA2, i39);
                        }
                        i10 = iA2;
                    } else {
                        int iA3 = iArr14[0];
                        int length5 = iArr14.length;
                        for (int i40 = 1; i40 < length5; i40++) {
                            iA3 = aVar3.a(aVar3.c(iB3, iA3), iArr14[i40]);
                        }
                        i10 = iA3;
                    }
                    iArr16[i38] = aVar3.c(iZ0, aVar3.b(i10));
                }
                iArr4 = iArr16;
            }
            for (int i41 = 0; i41 < iD1; i41++) {
                int length6 = iArr.length - 1;
                int i42 = iArr13[i41];
                if (i42 == 0) {
                    throw new IllegalArgumentException();
                }
                int i43 = length6 - aVar3.f119b[i42];
                if (i43 < 0) {
                    throw ChecksumException.getChecksumInstance();
                }
                iArr[i43] = ((929 + iArr[i43]) - iArr4[i41]) % 929;
            }
            i11 = iD1;
        } else {
            i11 = 0;
        }
        if (iArr.length < 4) {
            throw FormatException.getFormatInstance();
        }
        int i44 = iArr[0];
        if (i44 > iArr.length) {
            throw FormatException.getFormatInstance();
        }
        if (i44 == 0) {
            if (i17 >= iArr.length) {
                throw FormatException.getFormatInstance();
            }
            iArr[0] = iArr.length - i17;
        }
        String strValueOf = String.valueOf(i3);
        char[] cArr = d.f22220a;
        int i45 = 2;
        J j = new J(iArr.length * 2);
        int iD = d.d(iArr, 1, j);
        p302z5.c cVar = new p302z5.c();
        char c11 = 0;
        while (true) {
            int i46 = iArr[c11];
            if (iD >= i46) {
                if (((StringBuilder) j.f30880b).length() == 0 && (((sb2 = (StringBuilder) j.c) == null || sb2.length() == 0) && cVar.f39589a == null)) {
                    throw FormatException.getFormatInstance();
                }
                p208q5.c cVar2 = new p208q5.c(j.toString(), strValueOf, null);
                cVar2.f37409g = cVar;
                cVar2.f37407e = Integer.valueOf(i11);
                cVar2.f37408f = Integer.valueOf(iArr2.length);
                return cVar2;
            }
            int iC2 = iD + 1;
            int i47 = iArr[iD];
            if (i47 != 913) {
                char c12 = '\b';
                switch (i47) {
                    case EDITION_LEGACY_VALUE:
                        c11 = 0;
                        iD = d.d(iArr, iC2, j);
                        break;
                    case 901:
                        z10 = false;
                        c11 = 0;
                        while (iC2 < iArr[c11] && !z10) {
                            while (true) {
                                i12 = iArr[c11];
                                if (iC2 >= i12 && iArr[iC2] == 927) {
                                    j.h(iArr[iC2 + 1]);
                                    iC2 += 2;
                                    c11 = 0;
                                }
                            }
                            if (iC2 < i12 || iArr[iC2] >= 900) {
                                c = c12;
                                c11 = 0;
                                z10 = true;
                            } else {
                                long j2 = 0;
                                int i48 = 0;
                                while (true) {
                                    i13 = iC2 + 1;
                                    c = c12;
                                    j2 = (j2 * 900) + ((long) iArr[iC2]);
                                    i48++;
                                    if (i48 < 5 && i13 < iArr[0] && iArr[i13] < 900) {
                                        iC2 = i13;
                                        c12 = c;
                                    }
                                }
                                if (i48 != 5 || (i47 != 924 && (i13 >= iArr[0] || iArr[i13] >= 900))) {
                                    i13 -= i48;
                                    boolean z12 = z10;
                                    c11 = 0;
                                    while (i13 < iArr[0] && !z12) {
                                        int i49 = i13 + 1;
                                        int i50 = iArr[i13];
                                        if (i50 < 900) {
                                            ((StringBuilder) j.f30880b).append((char) (((byte) i50) & 255));
                                            i13 = i49;
                                        } else if (i50 == 927) {
                                            i13 += 2;
                                            j.h(iArr[i49]);
                                        } else {
                                            z12 = true;
                                        }
                                    }
                                    z10 = z12;
                                } else {
                                    for (int i51 = 0; i51 < 6; i51++) {
                                        ((StringBuilder) j.f30880b).append((char) (((byte) (j2 >> ((5 - i51) * 8))) & 255));
                                    }
                                    c11 = 0;
                                }
                                iC2 = i13;
                            }
                            c12 = c;
                        }
                        iD = iC2;
                        continue;
                    case 902:
                        iD = d.c(iArr, iC2, j);
                        c11 = 0;
                        break;
                    default:
                        switch (i47) {
                            case 922:
                            case 923:
                                throw FormatException.getFormatInstance();
                            case 924:
                                z10 = false;
                                c11 = 0;
                                while (iC2 < iArr[c11]) {
                                    while (true) {
                                        i12 = iArr[c11];
                                        if (iC2 >= i12) {
                                        }
                                        if (iC2 < i12) {
                                            c = c12;
                                            c11 = 0;
                                            z10 = true;
                                        } else {
                                            c = c12;
                                            c11 = 0;
                                            z10 = true;
                                        }
                                        c12 = c;
                                        j.h(iArr[iC2 + 1]);
                                        iC2 += 2;
                                        c11 = 0;
                                    }
                                }
                                iD = iC2;
                                continue;
                            case 925:
                                iD += 2;
                                break;
                            case 926:
                                iD += 3;
                                break;
                            case 927:
                                iD += 2;
                                j.h(iArr[iC2]);
                                break;
                            case 928:
                                if (iD + 3 > i46) {
                                    throw FormatException.getFormatInstance();
                                }
                                int[] iArr17 = new int[i45];
                                int i52 = 0;
                                while (i52 < i45) {
                                    iArr17[i52] = iArr[iC2];
                                    i52++;
                                    iC2++;
                                }
                                String strA = d.a(i45, iArr17);
                                if (!strA.isEmpty()) {
                                    try {
                                        Integer.parseInt(strA);
                                    } catch (NumberFormatException unused) {
                                        throw FormatException.getFormatInstance();
                                    }
                                }
                                StringBuilder sb3 = new StringBuilder();
                                while (iC2 < iArr[0] && iC2 < iArr.length && (i14 = iArr[iC2]) != 922 && i14 != 923) {
                                    sb3.append(String.format("%03d", Integer.valueOf(i14)));
                                    iC2++;
                                }
                                if (sb3.length() == 0) {
                                    throw FormatException.getFormatInstance();
                                }
                                cVar.f39589a = sb3.toString();
                                int i53 = iArr[iC2] == 923 ? iC2 + 1 : -1;
                                while (true) {
                                    char c13 = 0;
                                    while (true) {
                                        if (iC2 >= iArr[c13]) {
                                            if (i53 != -1) {
                                                int i54 = iC2 - i53;
                                                if (cVar.f39590b) {
                                                    i54--;
                                                }
                                                if (i54 > 0) {
                                                    Arrays.copyOfRange(iArr, i53, i54 + i53);
                                                }
                                            }
                                            iD = iC2;
                                            break;
                                        } else {
                                            int i55 = iArr[iC2];
                                            if (i55 == 922) {
                                                iC2++;
                                                cVar.f39590b = true;
                                            } else {
                                                if (i55 != 923) {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                switch (iArr[iC2 + 1]) {
                                                    case 0:
                                                        J j3 = new J(8, (byte) 0);
                                                        iC2 = d.d(iArr, iC2 + 2, j3);
                                                        j3.toString();
                                                        break;
                                                    case 1:
                                                        J j9 = new J(8, (byte) 0);
                                                        iC2 = d.c(iArr, iC2 + 2, j9);
                                                        try {
                                                            Integer.parseInt(j9.toString());
                                                        } catch (NumberFormatException unused2) {
                                                            throw FormatException.getFormatInstance();
                                                        }
                                                        break;
                                                    case 2:
                                                        J j10 = new J(8, (byte) 0);
                                                        iC2 = d.c(iArr, iC2 + 2, j10);
                                                        try {
                                                            Long.parseLong(j10.toString());
                                                        } catch (NumberFormatException unused3) {
                                                            throw FormatException.getFormatInstance();
                                                        }
                                                        break;
                                                    case 3:
                                                        c10 = 0;
                                                        J j11 = new J(8, (byte) 0);
                                                        iC2 = d.d(iArr, iC2 + 2, j11);
                                                        j11.toString();
                                                        c13 = c10;
                                                        break;
                                                    case 4:
                                                        c10 = 0;
                                                        J j12 = new J(8, (byte) 0);
                                                        iC2 = d.d(iArr, iC2 + 2, j12);
                                                        j12.toString();
                                                        c13 = c10;
                                                        break;
                                                    case 5:
                                                        J j13 = new J(8, (byte) 0);
                                                        iC2 = d.c(iArr, iC2 + 2, j13);
                                                        try {
                                                            Long.parseLong(j13.toString());
                                                        } catch (NumberFormatException unused4) {
                                                            throw FormatException.getFormatInstance();
                                                        }
                                                        break;
                                                    case 6:
                                                        J j14 = new J(8, (byte) 0);
                                                        iC2 = d.c(iArr, iC2 + 2, j14);
                                                        try {
                                                            Integer.parseInt(j14.toString());
                                                        } catch (NumberFormatException unused5) {
                                                            throw FormatException.getFormatInstance();
                                                        }
                                                        break;
                                                    default:
                                                        throw FormatException.getFormatInstance();
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                                break;
                            default:
                                iD = d.d(iArr, iD, j);
                                break;
                        }
                        c11 = 0;
                        break;
                }
            } else {
                c11 = 0;
                iD += 2;
                j.g((char) iArr[iC2]);
            }
            i45 = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x002d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x0032 A[EDGE_INSN: B:120:0x0032->B:19:0x0032 BREAK  A[LOOP:1: B:9:0x0018->B:18:0x0030], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0060 A[EDGE_INSN: B:123:0x0060->B:34:0x0060 BREAK  A[LOOP:2: B:25:0x0045->B:126:0x0045], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:18:0x0030 A[LOOP:1: B:9:0x0018->B:18:0x0030, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    public static V0 c(p208q5.b bVar, int i3, int i10, boolean z10, int i11, int i12, int i13, int i14) {
        int i15;
        int i16 = i3;
        int i17 = z10 ? -1 : 1;
        boolean z11 = z10;
        int i18 = i11;
        loop0: for (int i19 = 0; i19 < 2; i19++) {
            while (true) {
                if (!z11) {
                    if (i18 >= i10) {
                        break;
                    }
                    if (z11 == bVar.c(i18, i12)) {
                        break;
                        break;
                    }
                    if (Math.abs(i11 - i18) > 2) {
                        i18 = i11;
                        break loop0;
                    }
                    i18 += i17;
                } else {
                    if (i18 < i16) {
                        break;
                    }
                    if (z11 == bVar.c(i18, i12)) {
                        break;
                    }
                    if (Math.abs(i11 - i18) > 2) {
                        i18 = i11;
                        break loop0;
                    }
                    i18 += i17;
                }
            }
            i17 = -i17;
            z11 = !z11;
        }
        int[] iArr = new int[8];
        int i20 = z10 ? 1 : -1;
        boolean z12 = z10;
        int i21 = 0;
        int i22 = i18;
        while (true) {
            if (!z10) {
                if (i22 < i16) {
                    break;
                }
                if (i21 < 8) {
                    break;
                    break;
                }
                if (bVar.c(i22, i12) == z12) {
                    iArr[i21] = iArr[i21] + 1;
                    i22 += i20;
                } else {
                    i21++;
                    z12 = !z12;
                }
            } else {
                if (i22 >= i10) {
                    break;
                }
                if (i21 < 8) {
                    break;
                }
                if (bVar.c(i22, i12) == z12) {
                    iArr[i21] = iArr[i21] + 1;
                    i22 += i20;
                } else {
                    i21++;
                    z12 = !z12;
                }
            }
        }
        if (i21 != 8) {
            if (z10) {
                i16 = i10;
            }
            if (i22 != i16 || i21 != 7) {
                iArr = null;
            }
        }
        if (iArr != null) {
            int iU = ve.a.U(iArr);
            if (z10) {
                i15 = i18 + iU;
            } else {
                for (int i23 = 0; i23 < iArr.length / 2; i23++) {
                    int i24 = iArr[i23];
                    iArr[i23] = iArr[(iArr.length - 1) - i23];
                    iArr[(iArr.length - 1) - i23] = i24;
                }
                int i25 = i18;
                i18 -= iU;
                i15 = i25;
            }
            if (i13 - 2 <= iU && iU <= i14 + 2) {
                float[][] fArr = f.f22223a;
                float fU = ve.a.U(iArr);
                int[] iArr2 = new int[8];
                int i26 = 0;
                int i27 = 0;
                for (int i28 = 0; i28 < 17; i28++) {
                    float f10 = ((i28 * fU) / 17.0f) + (fU / 34.0f);
                    int i29 = iArr[i27] + i26;
                    if (i29 <= f10) {
                        i27++;
                        i26 = i29;
                    }
                    iArr2[i27] = iArr2[i27] + 1;
                }
                long j = 0;
                for (int i30 = 0; i30 < 8; i30++) {
                    for (int i31 = 0; i31 < iArr2[i30]; i31++) {
                        j = (j << 1) | ((long) (i30 % 2 == 0 ? 1 : 0));
                    }
                }
                int i32 = (int) j;
                int i33 = 262143;
                int[] iArr3 = p302z5.a.f39587b;
                int iBinarySearch = Arrays.binarySearch(iArr3, i32 & 262143);
                int[] iArr4 = p302z5.a.c;
                if ((iBinarySearch < 0 ? -1 : (iArr4[iBinarySearch] - 1) % 929) == -1) {
                    i32 = -1;
                }
                if (i32 == -1) {
                    int iU2 = ve.a.U(iArr);
                    float[] fArr2 = new float[8];
                    if (iU2 > 1) {
                        for (int i34 = 0; i34 < 8; i34++) {
                            fArr2[i34] = iArr[i34] / iU2;
                        }
                    }
                    float f11 = Float.MAX_VALUE;
                    i32 = -1;
                    int i35 = 0;
                    while (true) {
                        float[][] fArr3 = f.f22223a;
                        if (i35 >= fArr3.length) {
                            break;
                        }
                        float[] fArr4 = fArr3[i35];
                        float f12 = CropImageView.DEFAULT_ASPECT_RATIO;
                        int i36 = i33;
                        for (int i37 = 0; i37 < 8; i37++) {
                            float f13 = fArr4[i37] - fArr2[i37];
                            f12 = (f13 * f13) + f12;
                            if (f12 >= f11) {
                                break;
                            }
                        }
                        if (f12 < f11) {
                            i32 = iArr3[i35];
                            f11 = f12;
                        }
                        i35++;
                        i33 = i36;
                    }
                }
                int iBinarySearch2 = Arrays.binarySearch(iArr3, i32 & i33);
                int i38 = iBinarySearch2 < 0 ? -1 : (iArr4[iBinarySearch2] - 1) % 929;
                if (i38 == -1) {
                    return null;
                }
                int[] iArr5 = new int[8];
                int i39 = 0;
                int i40 = 7;
                while (true) {
                    int i41 = i32 & 1;
                    if (i41 != i39) {
                        i40--;
                        if (i40 < 0) {
                            return new V0(i18, i15, ((((iArr5[0] - iArr5[2]) + iArr5[4]) - iArr5[6]) + 9) % 9, i38, 2, (byte) 0);
                        }
                        i39 = i41;
                    }
                    iArr5[i40] = iArr5[i40] + 1;
                    i32 >>= 1;
                    V0 v1 = v1;
                    i38 = i38;
                }
            }
        }
        return null;
    }

    public static e d(p208q5.b bVar, b bVar2, com.google.zxing.g gVar, boolean z10, int i3, int i10) {
        e eVar = new e(bVar2, z10);
        int i11 = 0;
        while (i11 < 2) {
            int i12 = i11 == 0 ? 1 : -1;
            int i13 = (int) gVar.f22156a;
            int i14 = (int) gVar.f22157b;
            while (i14 <= bVar2.f22218i && i14 >= bVar2.f22217h) {
                V0 v0C = c(bVar, 0, bVar.f37401a, z10, i13, i14, i3, i10);
                if (v0C != null) {
                    ((V0[]) eVar.c)[eVar.x(i14)] = v0C;
                    i13 = z10 ? v0C.f13429b : v0C.c;
                }
                i14 += i12;
                z10 = z10;
            }
            i11++;
        }
        return eVar;
    }
}
