package com.google.zxing.qrcode.decoder;

import A.n;
import C4.p;
import C4.w;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.utlis.f f22234a = new com.ugreen.unisdk.h6magic.utlis.f(p232s5.a.f37595l, 20);

    /* JADX WARN: Code duplicated, block: B:154:0x0309 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x030b  */
    /* JADX WARN: Code duplicated, block: B:156:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x030f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0311  */
    /* JADX WARN: Code duplicated, block: B:159:0x0313 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x0315  */
    /* JADX WARN: Code duplicated, block: B:161:0x0317 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x0319  */
    /* JADX WARN: Code duplicated, block: B:163:0x031b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0328  */
    /* JADX WARN: Code duplicated, block: B:167:0x032a  */
    /* JADX WARN: Code duplicated, block: B:170:0x033a A[LOOP:19: B:177:0x0209->B:170:0x033a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:212:0x0307 A[SYNTHETIC] */
    public final p208q5.c a(a aVar, Map map) throws ChecksumException, FormatException {
        int i3;
        int i10;
        int i11;
        CharacterSetECI characterSetECI;
        int iD;
        int i12;
        int i13;
        int i14;
        ArrayList arrayList;
        g gVarC = aVar.c();
        ErrorCorrectionLevel errorCorrectionLevel = aVar.b().f22235a;
        e eVarB = aVar.b();
        g gVarC2 = aVar.c();
        DataMask dataMask = DataMask.values()[eVarB.f22236b];
        p208q5.b bVar = aVar.f22229a;
        int i15 = bVar.f37402b;
        dataMask.unmaskBitMatrix(bVar, i15);
        int i16 = gVarC2.f22239a * 4;
        int i17 = i16 + 17;
        int i18 = gVarC2.f22241d;
        p208q5.b bVar2 = new p208q5.b(i17, i17);
        int i19 = 0;
        bVar2.j(0, 0, 9, 9);
        int i20 = i16 + 9;
        bVar2.j(i20, 0, 8, 9);
        bVar2.j(0, i20, 9, 8);
        int[] iArr = gVarC2.f22240b;
        int length = iArr.length;
        int i21 = 0;
        while (i21 < length) {
            int i22 = iArr[i21] - 2;
            for (int i23 = i19; i23 < length; i23++) {
                if ((i21 != 0 || (i23 != 0 && i23 != length - 1)) && (i21 != length - 1 || i23 != 0)) {
                    bVar2.j(iArr[i23] - 2, i22, 5, 5);
                }
            }
            i21++;
            i19 = 0;
        }
        int i24 = 2;
        int i25 = 6;
        bVar2.j(6, 9, 1, i16);
        bVar2.j(9, 6, i16, 1);
        if (gVarC2.f22239a > 6) {
            int i26 = i16 + 6;
            bVar2.j(i26, 0, 3, 6);
            bVar2.j(0, i26, 6, 3);
        }
        byte[] bArr = new byte[i18];
        int i27 = i15 - 1;
        int i28 = i27;
        boolean z10 = true;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        while (i28 > 0) {
            if (i28 == i25) {
                i28--;
            }
            int i32 = 0;
            while (i32 < i15) {
                int i33 = z10 ? i27 - i32 : i32;
                int i34 = 0;
                for (int i35 = i24; i34 < i35; i35 = 2) {
                    int i36 = i28 - i34;
                    if (!bVar2.c(i36, i33)) {
                        i30++;
                        i31 <<= 1;
                        if (bVar.c(i36, i33)) {
                            i31 |= 1;
                        }
                        if (i30 == 8) {
                            bArr[i29] = (byte) i31;
                            i29++;
                            i30 = 0;
                            i31 = 0;
                        }
                    }
                    i34++;
                }
                i32++;
                i24 = 2;
            }
            z10 = !z10;
            i28 -= 2;
            i25 = 6;
            i24 = 2;
        }
        if (i29 != i18) {
            throw FormatException.getFormatInstance();
        }
        if (i18 != gVarC.f22241d) {
            throw new IllegalArgumentException();
        }
        n nVar = gVarC.c[errorCorrectionLevel.ordinal()];
        p[] pVarArr = (p[]) nVar.c;
        int i37 = nVar.f32b;
        int i38 = 0;
        for (p pVar : pVarArr) {
            i38 += pVar.f619b;
        }
        com.google.zxing.datamatrix.decoder.a[] aVarArr = new com.google.zxing.datamatrix.decoder.a[i38];
        int i39 = 0;
        for (p pVar2 : pVarArr) {
            int i40 = 0;
            while (i40 < pVar2.f619b) {
                int i41 = pVar2.c;
                aVarArr[i39] = new com.google.zxing.datamatrix.decoder.a(i41, 1, new byte[i37 + i41]);
                i40++;
                i39++;
                errorCorrectionLevel = errorCorrectionLevel;
            }
        }
        ErrorCorrectionLevel errorCorrectionLevel2 = errorCorrectionLevel;
        int length2 = aVarArr[0].c.length;
        int i42 = i38 - 1;
        while (i42 >= 0 && aVarArr[i42].c.length != length2) {
            i42--;
        }
        int i43 = i42 + 1;
        int i44 = length2 - i37;
        int i45 = 0;
        for (int i46 = 0; i46 < i44; i46++) {
            int i47 = 0;
            while (i47 < i39) {
                aVarArr[i47].c[i46] = bArr[i45];
                i47++;
                i45++;
            }
        }
        int i48 = i43;
        while (i48 < i39) {
            aVarArr[i48].c[i44] = bArr[i45];
            i48++;
            i45++;
        }
        int length3 = aVarArr[0].c.length;
        while (i44 < length3) {
            int i49 = i45;
            int i50 = 0;
            while (i50 < i39) {
                aVarArr[i50].c[i50 < i43 ? i44 : i44 + 1] = bArr[i49];
                i50++;
                i49++;
            }
            i44++;
            i45 = i49;
        }
        int i51 = 0;
        for (int i52 = 0; i52 < i38; i52++) {
            i51 += aVarArr[i52].f22138b;
        }
        byte[] bArr2 = new byte[i51];
        int i53 = 0;
        int i54 = 0;
        for (int i55 = 0; i55 < i38; i55++) {
            com.google.zxing.datamatrix.decoder.a aVar2 = aVarArr[i55];
            byte[] bArr3 = aVar2.c;
            int i56 = aVar2.f22138b;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i57 = 0; i57 < length4; i57++) {
                iArr2[i57] = bArr3[i57] & 255;
            }
            try {
                int iG = this.f22234a.g(bArr3.length - i56, iArr2);
                for (int i58 = 0; i58 < i56; i58++) {
                    bArr3[i58] = (byte) iArr2[i58];
                }
                i53 += iG;
                int i59 = 0;
                while (i59 < i56) {
                    bArr2[i54] = bArr3[i59];
                    i59++;
                    i54++;
                }
            } catch (ReedSolomonException unused) {
                throw ChecksumException.getChecksumInstance();
            }
        }
        char[] cArr = c.f22233a;
        int i60 = 4;
        w wVar = new w(bArr2, 4, (byte) 0);
        StringBuilder sb2 = new StringBuilder(50);
        ArrayList arrayList2 = new ArrayList(1);
        int iD2 = -1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        int iD3 = -1;
        CharacterSetECI characterSetECI2 = null;
        while (true) {
            try {
                Mode modeForBits = wVar.a() < i60 ? Mode.TERMINATOR : Mode.forBits(wVar.d(i60));
                int[] iArr3 = b.f22232a;
                switch (iArr3[modeForBits.ordinal()]) {
                    case 5:
                        i3 = i53;
                        i10 = 4;
                        CharacterSetECI characterSetECI3 = characterSetECI2;
                        i11 = iD2;
                        characterSetECI = characterSetECI3;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECI != null) {
                                if (z11) {
                                    i14 = i10;
                                } else if (z13) {
                                    i14 = 6;
                                } else {
                                    i14 = 2;
                                }
                            } else if (z11) {
                                i14 = 3;
                            } else if (z13) {
                                i14 = 5;
                            } else {
                                i14 = 1;
                            }
                            String string = sb2.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            p208q5.c cVar = new p208q5.c(bArr2, string, arrayList, errorCorrectionLevel2.toString(), i11, iD3, i14);
                            cVar.f37407e = Integer.valueOf(i3);
                            return cVar;
                        }
                        int i61 = i11;
                        characterSetECI2 = characterSetECI;
                        iD2 = i61;
                        i60 = i10;
                        i53 = i3;
                        break;
                        break;
                    case 6:
                        i3 = i53;
                        i10 = 4;
                        CharacterSetECI characterSetECI4 = characterSetECI2;
                        i11 = iD2;
                        characterSetECI = characterSetECI4;
                        z11 = true;
                        z12 = true;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECI != null) {
                                if (z11) {
                                    i14 = i10;
                                } else if (z13) {
                                    i14 = 6;
                                } else {
                                    i14 = 2;
                                }
                            } else if (z11) {
                                i14 = 3;
                            } else if (z13) {
                                i14 = 5;
                            } else {
                                i14 = 1;
                            }
                            String string2 = sb2.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            p208q5.c cVar2 = new p208q5.c(bArr2, string2, arrayList, errorCorrectionLevel2.toString(), i11, iD3, i14);
                            cVar2.f37407e = Integer.valueOf(i3);
                            return cVar2;
                        }
                        int i62 = i11;
                        characterSetECI2 = characterSetECI;
                        iD2 = i62;
                        i60 = i10;
                        i53 = i3;
                        break;
                        break;
                    case 7:
                        i3 = i53;
                        i10 = 4;
                        CharacterSetECI characterSetECI5 = characterSetECI2;
                        i11 = iD2;
                        characterSetECI = characterSetECI5;
                        z12 = true;
                        z13 = true;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECI != null) {
                                if (z11) {
                                    i14 = i10;
                                } else if (z13) {
                                    i14 = 6;
                                } else {
                                    i14 = 2;
                                }
                            } else if (z11) {
                                i14 = 3;
                            } else if (z13) {
                                i14 = 5;
                            } else {
                                i14 = 1;
                            }
                            String string3 = sb2.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            p208q5.c cVar3 = new p208q5.c(bArr2, string3, arrayList, errorCorrectionLevel2.toString(), i11, iD3, i14);
                            cVar3.f37407e = Integer.valueOf(i3);
                            return cVar3;
                        }
                        int i63 = i11;
                        characterSetECI2 = characterSetECI;
                        iD2 = i63;
                        i60 = i10;
                        i53 = i3;
                        break;
                        break;
                    case 8:
                        i3 = i53;
                        i10 = 4;
                        if (wVar.a() < 16) {
                            throw FormatException.getFormatInstance();
                        }
                        iD2 = wVar.d(8);
                        iD3 = wVar.d(8);
                        CharacterSetECI characterSetECI6 = characterSetECI2;
                        i11 = iD2;
                        characterSetECI = characterSetECI6;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECI != null) {
                                if (z11) {
                                    i14 = i10;
                                } else if (z13) {
                                    i14 = 6;
                                } else {
                                    i14 = 2;
                                }
                            } else if (z11) {
                                i14 = 3;
                            } else if (z13) {
                                i14 = 5;
                            } else {
                                i14 = 1;
                            }
                            String string4 = sb2.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            p208q5.c cVar4 = new p208q5.c(bArr2, string4, arrayList, errorCorrectionLevel2.toString(), i11, iD3, i14);
                            cVar4.f37407e = Integer.valueOf(i3);
                            return cVar4;
                        }
                        int i64 = i11;
                        characterSetECI2 = characterSetECI;
                        iD2 = i64;
                        i60 = i10;
                        i53 = i3;
                        break;
                        break;
                    case 9:
                        i3 = i53;
                        i10 = 4;
                        int iD4 = wVar.d(8);
                        if ((iD4 & 128) == 0) {
                            i13 = iD4 & 127;
                        } else {
                            if ((iD4 & 192) == 128) {
                                iD = wVar.d(8);
                                i12 = (iD4 & 63) << 8;
                            } else {
                                if ((iD4 & 224) != 192) {
                                    throw FormatException.getFormatInstance();
                                }
                                iD = wVar.d(16);
                                i12 = (iD4 & 31) << 16;
                            }
                            i13 = i12 | iD;
                        }
                        CharacterSetECI characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i13);
                        if (characterSetECIByValue == null) {
                            throw FormatException.getFormatInstance();
                        }
                        i11 = iD2;
                        characterSetECI = characterSetECIByValue;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECI != null) {
                                if (z11) {
                                    i14 = i10;
                                } else if (z13) {
                                    i14 = 6;
                                } else {
                                    i14 = 2;
                                }
                            } else if (z11) {
                                i14 = 3;
                            } else if (z13) {
                                i14 = 5;
                            } else {
                                i14 = 1;
                            }
                            String string5 = sb2.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            p208q5.c cVar5 = new p208q5.c(bArr2, string5, arrayList, errorCorrectionLevel2.toString(), i11, iD3, i14);
                            cVar5.f37407e = Integer.valueOf(i3);
                            return cVar5;
                        }
                        int i65 = i11;
                        characterSetECI2 = characterSetECI;
                        iD2 = i65;
                        i60 = i10;
                        i53 = i3;
                        break;
                        break;
                    case 10:
                        i3 = i53;
                        i10 = 4;
                        int iD5 = wVar.d(4);
                        int iD6 = wVar.d(modeForBits.getCharacterCountBits(gVarC));
                        if (iD5 == 1) {
                            c.c(wVar, sb2, iD6);
                        }
                        CharacterSetECI characterSetECI7 = characterSetECI2;
                        i11 = iD2;
                        characterSetECI = characterSetECI7;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECI != null) {
                                if (z11) {
                                    i14 = i10;
                                } else if (z13) {
                                    i14 = 6;
                                } else {
                                    i14 = 2;
                                }
                            } else if (z11) {
                                i14 = 3;
                            } else if (z13) {
                                i14 = 5;
                            } else {
                                i14 = 1;
                            }
                            String string6 = sb2.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            p208q5.c cVar6 = new p208q5.c(bArr2, string6, arrayList, errorCorrectionLevel2.toString(), i11, iD3, i14);
                            cVar6.f37407e = Integer.valueOf(i3);
                            return cVar6;
                        }
                        int i66 = i11;
                        characterSetECI2 = characterSetECI;
                        iD2 = i66;
                        i60 = i10;
                        i53 = i3;
                        break;
                        break;
                    default:
                        int iD7 = wVar.d(modeForBits.getCharacterCountBits(gVarC));
                        int i67 = iArr3[modeForBits.ordinal()];
                        if (i67 == 1) {
                            i3 = i53;
                            c.e(wVar, sb2, iD7);
                        } else if (i67 != 2) {
                            i3 = i53;
                            if (i67 == 3) {
                                c.b(wVar, sb2, iD7, characterSetECI2, arrayList2, map);
                            } else {
                                if (i67 != 4) {
                                    throw FormatException.getFormatInstance();
                                }
                                c.d(wVar, sb2, iD7);
                            }
                        } else {
                            i3 = i53;
                            c.a(wVar, sb2, iD7, z12);
                        }
                        i10 = 4;
                        CharacterSetECI characterSetECI8 = characterSetECI2;
                        i11 = iD2;
                        characterSetECI = characterSetECI8;
                        if (modeForBits == Mode.TERMINATOR) {
                            if (characterSetECI != null) {
                                if (z11) {
                                    i14 = i10;
                                } else if (z13) {
                                    i14 = 6;
                                } else {
                                    i14 = 2;
                                }
                            } else if (z11) {
                                i14 = 3;
                            } else if (z13) {
                                i14 = 5;
                            } else {
                                i14 = 1;
                            }
                            String string7 = sb2.toString();
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList2;
                            }
                            p208q5.c cVar7 = new p208q5.c(bArr2, string7, arrayList, errorCorrectionLevel2.toString(), i11, iD3, i14);
                            cVar7.f37407e = Integer.valueOf(i3);
                            return cVar7;
                        }
                        int i68 = i11;
                        characterSetECI2 = characterSetECI;
                        iD2 = i68;
                        i60 = i10;
                        i53 = i3;
                        break;
                        break;
                }
            } catch (IllegalArgumentException unused2) {
                throw FormatException.getFormatInstance();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[Catch: ChecksumException | FormatException -> 0x0050, TryCatch #2 {ChecksumException | FormatException -> 0x0050, blocks: (B:9:0x0011, B:10:0x0024, B:12:0x0028, B:13:0x002b, B:15:0x002f, B:17:0x0039, B:18:0x003f, B:20:0x0044), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x002f A[Catch: ChecksumException | FormatException -> 0x0050, TryCatch #2 {ChecksumException | FormatException -> 0x0050, blocks: (B:9:0x0011, B:10:0x0024, B:12:0x0028, B:13:0x002b, B:15:0x002f, B:17:0x0039, B:18:0x003f, B:20:0x0044), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0039 A[Catch: ChecksumException | FormatException -> 0x0050, TryCatch #2 {ChecksumException | FormatException -> 0x0050, blocks: (B:9:0x0011, B:10:0x0024, B:12:0x0028, B:13:0x002b, B:15:0x002f, B:17:0x0039, B:18:0x003f, B:20:0x0044), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x003f A[SYNTHETIC] */
    public final p208q5.c b(p208q5.b bVar, Map map) {
        ChecksumException checksumException;
        p208q5.b bVar2;
        int i3;
        int i10;
        a aVar = new a(bVar);
        try {
            return a(aVar, map);
        } catch (ChecksumException e10) {
            checksumException = e10;
            e = null;
            try {
                aVar.d();
                aVar.f22230b = null;
                aVar.c = null;
                aVar.f22231d = true;
                aVar.c();
                aVar.b();
                bVar2 = aVar.f22229a;
                i3 = 0;
                while (i3 < bVar2.f37401a) {
                    int i11 = i3 + 1;
                    for (i10 = i11; i10 < bVar2.f37402b; i10++) {
                        if (bVar2.c(i3, i10) != bVar2.c(i10, i3)) {
                            bVar2.b(i10, i3);
                            bVar2.b(i3, i10);
                        }
                    }
                    i3 = i11;
                }
                p208q5.c cVarA = a(aVar, map);
                cVarA.f37409g = new f();
                return cVarA;
            } catch (ChecksumException | FormatException unused) {
                if (e != null) {
                    throw e;
                }
                throw checksumException;
            }
        } catch (FormatException e11) {
            e = e11;
            checksumException = null;
            aVar.d();
            aVar.f22230b = null;
            aVar.c = null;
            aVar.f22231d = true;
            aVar.c();
            aVar.b();
            bVar2 = aVar.f22229a;
            i3 = 0;
            while (i3 < bVar2.f37401a) {
                int i12 = i3 + 1;
                while (i10 < bVar2.f37402b) {
                    if (bVar2.c(i3, i10) != bVar2.c(i10, i3)) {
                        bVar2.b(i10, i3);
                        bVar2.b(i3, i10);
                    }
                }
                i3 = i12;
            }
            p208q5.c cVarA2 = a(aVar, map);
            cVarA2.f37409g = new f();
            return cVarA2;
        }
    }
}
