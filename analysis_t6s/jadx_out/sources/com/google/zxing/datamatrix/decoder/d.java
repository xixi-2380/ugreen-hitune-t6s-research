package com.google.zxing.datamatrix.decoder;

import A.n;
import C4.p;
import C4.w;
import com.google.common.reflect.x;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.jieli.jl_rcsp.constant.Command;
import com.ugreen.unisdk.h6magic.utlis.f;
import io.netty.util.internal.StringUtil;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f22144a = new f(p232s5.a.f37596m, 20);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:244:0x0432 A[LOOP:15: B:203:0x0373->B:244:0x0432, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:272:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:274:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:276:0x04ca A[LOOP:16: B:273:0x04c0->B:276:0x04ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:532:0x04f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:533:0x04e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:552:0x042f A[SYNTHETIC] */
    public final p208q5.c a(p208q5.b bVar) {
        byte[] bArr;
        int i3;
        int iD;
        char c;
        char c10;
        int iD2;
        int i10;
        int iD3;
        int i11;
        int i12;
        byte[] bArr2;
        int i13;
        int i14;
        int i15;
        int i16;
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode;
        x xVar = new x(bVar);
        e eVar = (e) xVar.f22066d;
        p208q5.b bVar2 = (p208q5.b) xVar.c;
        int i17 = eVar.f22151g;
        byte[] bArr3 = new byte[i17];
        p208q5.b bVar3 = (p208q5.b) xVar.f22065b;
        int i18 = bVar3.f37402b;
        int i19 = bVar3.f37401a;
        int i20 = 0;
        int i21 = 0;
        boolean z10 = false;
        int i22 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        int i23 = 4;
        while (true) {
            if (i23 == i18 && i21 == 0 && !z10) {
                int i24 = i22 + 1;
                int i25 = i18 - 1;
                int i26 = (xVar.A(i25, i20, i18, i19) ? 1 : 0) << 1;
                if (xVar.A(i25, 1, i18, i19)) {
                    i26 |= 1;
                }
                int i27 = i26 << 1;
                if (xVar.A(i25, 2, i18, i19)) {
                    i27 |= 1;
                }
                int i28 = i27 << 1;
                bArr = bArr3;
                if (xVar.A(0, i19 - 2, i18, i19)) {
                    i28 |= 1;
                }
                int i29 = i28 << 1;
                int i30 = i19 - 1;
                if (xVar.A(0, i30, i18, i19)) {
                    i29 |= 1;
                }
                int i31 = i29 << 1;
                if (xVar.A(1, i30, i18, i19)) {
                    i31 |= 1;
                }
                int i32 = i31 << 1;
                if (xVar.A(2, i30, i18, i19)) {
                    i32 |= 1;
                }
                int i33 = i32 << 1;
                if (xVar.A(3, i30, i18, i19)) {
                    i33 |= 1;
                }
                bArr[i22] = (byte) i33;
                i23 -= 2;
                i21 += 2;
                i22 = i24;
                z10 = true;
            } else {
                bArr = bArr3;
                int i34 = i18 - 2;
                if (i23 == i34 && i21 == 0 && (i19 & 3) != 0 && !z11) {
                    int i35 = i22 + 1;
                    int i36 = (xVar.A(i18 + (-3), 0, i18, i19) ? 1 : 0) << 1;
                    if (xVar.A(i34, 0, i18, i19)) {
                        i36 |= 1;
                    }
                    int i37 = i36 << 1;
                    if (xVar.A(i18 - 1, 0, i18, i19)) {
                        i37 |= 1;
                    }
                    int i38 = i37 << 1;
                    if (xVar.A(0, i19 - 4, i18, i19)) {
                        i38 |= 1;
                    }
                    int i39 = i38 << 1;
                    if (xVar.A(0, i19 - 3, i18, i19)) {
                        i39 |= 1;
                    }
                    int i40 = i39 << 1;
                    if (xVar.A(0, i19 - 2, i18, i19)) {
                        i40 |= 1;
                    }
                    int i41 = i40 << 1;
                    int i42 = i19 - 1;
                    if (xVar.A(0, i42, i18, i19)) {
                        i41 |= 1;
                    }
                    int i43 = i41 << 1;
                    if (xVar.A(1, i42, i18, i19)) {
                        i43 |= 1;
                    }
                    bArr[i22] = (byte) i43;
                    i23 -= 2;
                    i21 += 2;
                    i22 = i35;
                    z11 = true;
                } else if (i23 == i18 + 4 && i21 == 2 && (i19 & 7) == 0 && !z12) {
                    int i44 = i22 + 1;
                    int i45 = i18 - 1;
                    int i46 = (xVar.A(i45, 0, i18, i19) ? 1 : 0) << 1;
                    int i47 = i19 - 1;
                    if (xVar.A(i45, i47, i18, i19)) {
                        i46 |= 1;
                    }
                    int i48 = i46 << 1;
                    int i49 = i19 - 3;
                    if (xVar.A(0, i49, i18, i19)) {
                        i48 |= 1;
                    }
                    int i50 = i48 << 1;
                    int i51 = i19 - 2;
                    if (xVar.A(0, i51, i18, i19)) {
                        i50 |= 1;
                    }
                    int i52 = i50 << 1;
                    if (xVar.A(0, i47, i18, i19)) {
                        i52 |= 1;
                    }
                    int i53 = i52 << 1;
                    int i54 = (xVar.A(1, i49, i18, i19) ? i53 | 1 : i53) << 1;
                    if (xVar.A(1, i51, i18, i19)) {
                        i54 |= 1;
                    }
                    int i55 = i54 << 1;
                    if (xVar.A(1, i47, i18, i19)) {
                        i55 |= 1;
                    }
                    bArr[i22] = (byte) i55;
                    i23 -= 2;
                    i21 += 2;
                    i22 = i44;
                    z12 = true;
                } else if (i23 == i34 && i21 == 0 && (i19 & 7) == 4 && !z13) {
                    int i56 = i22 + 1;
                    int i57 = (xVar.A(i18 + (-3), 0, i18, i19) ? 1 : 0) << 1;
                    if (xVar.A(i34, 0, i18, i19)) {
                        i57 |= 1;
                    }
                    int i58 = i57 << 1;
                    if (xVar.A(i18 - 1, 0, i18, i19)) {
                        i58 |= 1;
                    }
                    int i59 = i58 << 1;
                    if (xVar.A(0, i19 - 2, i18, i19)) {
                        i59 |= 1;
                    }
                    int i60 = i59 << 1;
                    int i61 = i19 - 1;
                    if (xVar.A(0, i61, i18, i19)) {
                        i60 |= 1;
                    }
                    int i62 = i60 << 1;
                    if (xVar.A(1, i61, i18, i19)) {
                        i62 |= 1;
                    }
                    int i63 = i62 << 1;
                    if (xVar.A(2, i61, i18, i19)) {
                        i63 |= 1;
                    }
                    int i64 = i63 << 1;
                    if (xVar.A(3, i61, i18, i19)) {
                        i64 |= 1;
                    }
                    bArr[i22] = (byte) i64;
                    i23 -= 2;
                    i21 += 2;
                    i22 = i56;
                    z13 = true;
                } else {
                    while (true) {
                        if (i23 < i18 && i21 >= 0 && !bVar2.c(i21, i23)) {
                            bArr[i22] = (byte) xVar.B(i23, i21, i18, i19);
                            i22++;
                        }
                        int i65 = i23 - 2;
                        int i66 = i21 + 2;
                        if (i65 < 0 || i66 >= i19) {
                            break;
                        }
                        i23 = i65;
                        i21 = i66;
                    }
                    int i67 = i23 - 1;
                    int i68 = i21 + 5;
                    while (true) {
                        if (i67 >= 0 && i68 < i19 && !bVar2.c(i68, i67)) {
                            bArr[i22] = (byte) xVar.B(i67, i68, i18, i19);
                            i22++;
                        }
                        int i69 = i67 + 2;
                        int i70 = i68 - 2;
                        if (i69 >= i18 || i70 < 0) {
                            break;
                        }
                        i67 = i69;
                        i68 = i70;
                    }
                    i23 = i67 + 5;
                    i21 = i68 - 1;
                }
            }
            if (i23 >= i18 && i21 >= i19) {
                break;
            }
            i20 = 0;
            bArr3 = bArr;
        }
        if (i22 != eVar.f22151g) {
            throw FormatException.getFormatInstance();
        }
        n nVar = eVar.f22150f;
        p[] pVarArr = (p[]) nVar.c;
        int i71 = nVar.f32b;
        int i72 = 0;
        for (p pVar : pVarArr) {
            i72 += pVar.f619b;
        }
        a[] aVarArr = new a[i72];
        int i73 = 0;
        for (p pVar2 : pVarArr) {
            int i74 = 0;
            while (i74 < pVar2.f619b) {
                int i75 = pVar2.c;
                aVarArr[i73] = new a(i75, 0, new byte[i71 + i75]);
                i74++;
                i73++;
            }
        }
        int length = aVarArr[0].c.length - i71;
        int i76 = length - 1;
        int i77 = 0;
        for (int i78 = 0; i78 < i76; i78++) {
            int i79 = 0;
            while (i79 < i73) {
                aVarArr[i79].c[i78] = bArr[i77];
                i79++;
                i77++;
            }
        }
        boolean z14 = eVar.f22146a == 24;
        int i80 = z14 ? 8 : i73;
        int i81 = 0;
        while (i81 < i80) {
            aVarArr[i81].c[i76] = bArr[i77];
            i81++;
            i77++;
        }
        int length2 = aVarArr[0].c.length;
        while (length < length2) {
            int i82 = 0;
            while (i82 < i73) {
                int i83 = z14 ? (i82 + 8) % i73 : i82;
                aVarArr[i83].c[(!z14 || i83 <= 7) ? length : length - 1] = bArr[i77];
                i82++;
                i77++;
            }
            length++;
        }
        if (i77 != i17) {
            throw new IllegalArgumentException();
        }
        int i84 = 0;
        for (int i85 = 0; i85 < i72; i85++) {
            i84 += aVarArr[i85].f22138b;
        }
        byte[] bArr4 = new byte[i84];
        int i86 = 0;
        for (int i87 = 0; i87 < i72; i87++) {
            a aVar = aVarArr[i87];
            byte[] bArr5 = aVar.c;
            int i88 = aVar.f22138b;
            int length3 = bArr5.length;
            int[] iArr = new int[length3];
            for (int i89 = 0; i89 < length3; i89++) {
                iArr[i89] = bArr5[i89] & 255;
            }
            try {
                int iG = this.f22144a.g(bArr5.length - i88, iArr);
                for (int i90 = 0; i90 < i88; i90++) {
                    bArr5[i90] = (byte) iArr[i90];
                }
                i86 += iG;
                for (int i91 = 0; i91 < i88; i91++) {
                    bArr4[(i91 * i72) + i87] = bArr5[i91];
                }
            } catch (ReedSolomonException unused) {
                throw ChecksumException.getChecksumInstance();
            }
        }
        w wVar = new w(bArr4, 4, (byte) 0);
        J j = new J(100);
        StringBuilder sb2 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode2 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
        HashSet hashSet = new HashSet();
        DecodedBitStreamParser$Mode decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode2;
        boolean z15 = false;
        while (true) {
            if (decodedBitStreamParser$Mode3 == DecodedBitStreamParser$Mode.ASCII_ENCODE) {
                boolean z16 = false;
                while (true) {
                    int iD4 = wVar.d(8);
                    if (iD4 == 0) {
                        throw FormatException.getFormatInstance();
                    }
                    if (iD4 <= 128) {
                        if (z16) {
                            iD4 += 128;
                        }
                        j.g((char) (iD4 - 1));
                        decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                    } else {
                        if (iD4 == 129) {
                            decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.PAD_ENCODE;
                        } else {
                            if (iD4 > 229) {
                                switch (iD4) {
                                    case 230:
                                        i86 = i86;
                                        decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.C40_ENCODE;
                                        break;
                                    case 231:
                                        i86 = i86;
                                        decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.BASE256_ENCODE;
                                        break;
                                    case 232:
                                        i86 = i86;
                                        hashSet.add(Integer.valueOf(j.toString().length()));
                                        j.g((char) 29);
                                        z16 = z16;
                                        if (wVar.a() <= 0) {
                                            decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                                        } else {
                                            i86 = i86;
                                        }
                                        break;
                                    case 233:
                                    case 234:
                                        break;
                                    case 235:
                                        i86 = i86;
                                        z16 = true;
                                        if (wVar.a() <= 0) {
                                            decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                                        } else {
                                            i86 = i86;
                                        }
                                        break;
                                    case 236:
                                        i86 = i86;
                                        ((StringBuilder) j.f30880b).append("[)>\u001e05\u001d");
                                        sb2.insert(0, "\u001e\u0004");
                                        z16 = z16;
                                        if (wVar.a() <= 0) {
                                            decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                                        } else {
                                            i86 = i86;
                                        }
                                        break;
                                    case 237:
                                        i86 = i86;
                                        ((StringBuilder) j.f30880b).append("[)>\u001e06\u001d");
                                        sb2.insert(0, "\u001e\u0004");
                                        z16 = z16;
                                        if (wVar.a() <= 0) {
                                            decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                                        } else {
                                            i86 = i86;
                                        }
                                        break;
                                    case 238:
                                        decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ANSIX12_ENCODE;
                                        break;
                                    case 239:
                                        decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.TEXT_ENCODE;
                                        break;
                                    case 240:
                                        decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.EDIFACT_ENCODE;
                                        break;
                                    case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                                        decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ECI_ENCODE;
                                        break;
                                    default:
                                        if (iD4 != 254 || wVar.a() != 0) {
                                            throw FormatException.getFormatInstance();
                                        }
                                        z16 = z16;
                                        if (wVar.a() <= 0) {
                                            decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                                        } else {
                                            i86 = i86;
                                        }
                                        break;
                                }
                            } else {
                                int i92 = iD4 - 130;
                                if (i92 < 10) {
                                    j.g('0');
                                }
                                ((StringBuilder) j.f30880b).append(String.valueOf(i92));
                            }
                            z16 = z16;
                            if (wVar.a() <= 0) {
                                decodedBitStreamParser$Mode = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                            } else {
                                i86 = i86;
                            }
                        }
                        decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode;
                        bArr4 = bArr4;
                        i3 = 6;
                    }
                    decodedBitStreamParser$Mode3 = decodedBitStreamParser$Mode;
                    bArr4 = bArr4;
                    i3 = 6;
                }
            } else {
                i86 = i86;
                switch (b.f22139a[decodedBitStreamParser$Mode3.ordinal()]) {
                    case 1:
                        bArr4 = bArr4;
                        i3 = 6;
                        int[] iArr2 = new int[3];
                        boolean z17 = false;
                        int i93 = 0;
                        while (wVar.a() != 8 && (iD = wVar.d(8)) != 254) {
                            boolean z18 = z17;
                            c.a(iD, wVar.d(8), iArr2);
                            for (int i94 = 0; i94 < 3; i94++) {
                                int i95 = iArr2[i94];
                                if (i93 != 0) {
                                    if (i93 == 1) {
                                        c = 30;
                                        if (z18) {
                                            j.g((char) (i95 + 128));
                                            z18 = false;
                                        } else {
                                            j.g((char) i95);
                                        }
                                    } else if (i93 != 2) {
                                        if (i93 != 3) {
                                            throw FormatException.getFormatInstance();
                                        }
                                        if (z18) {
                                            j.g((char) (i95 + 224));
                                            z18 = false;
                                        } else {
                                            j.g((char) (i95 + 96));
                                        }
                                        i93 = 0;
                                    } else if (i95 < 27) {
                                        char c11 = c.f22141b[i95];
                                        if (z18) {
                                            j.g((char) (c11 + 128));
                                            z18 = false;
                                        } else {
                                            j.g(c11);
                                        }
                                        c10 = 29;
                                        c = 30;
                                    } else if (i95 != 27) {
                                        c = 30;
                                        if (i95 != 30) {
                                            throw FormatException.getFormatInstance();
                                        }
                                        c10 = 29;
                                        z18 = true;
                                    } else {
                                        c = 30;
                                        hashSet.add(Integer.valueOf(j.toString().length()));
                                        c10 = 29;
                                        j.g((char) 29);
                                    }
                                    i93 = 0;
                                } else if (i95 < 3) {
                                    i93 = i95 + 1;
                                } else {
                                    if (i95 >= 40) {
                                        throw FormatException.getFormatInstance();
                                    }
                                    char c12 = c.f22140a[i95];
                                    if (z18) {
                                        j.g((char) (c12 + 128));
                                        z18 = false;
                                    } else {
                                        j.g(c12);
                                    }
                                }
                            }
                            if (wVar.a() <= 0) {
                                decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                            } else {
                                z17 = z18;
                            }
                            break;
                        }
                        decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                        break;
                    case 2:
                        i3 = 6;
                        int[] iArr3 = new int[3];
                        boolean z19 = false;
                        int i96 = 0;
                        while (true) {
                            if (wVar.a() == 8 || (iD2 = wVar.d(8)) == 254) {
                                bArr4 = bArr4;
                            } else {
                                bArr4 = bArr4;
                                c.a(iD2, wVar.d(8), iArr3);
                                int i97 = i96;
                                int i98 = 0;
                                while (i98 < 3) {
                                    int i99 = iArr3[i98];
                                    if (i97 != 0) {
                                        i10 = i98;
                                        if (i97 != 1) {
                                            if (i97 != 2) {
                                                if (i97 != 3) {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                if (i99 >= 32) {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                char c13 = c.f22143e[i99];
                                                if (z19) {
                                                    j.g((char) (c13 + 128));
                                                    z19 = false;
                                                } else {
                                                    j.g(c13);
                                                }
                                            } else if (i99 < 27) {
                                                char c14 = c.f22142d[i99];
                                                if (z19) {
                                                    j.g((char) (c14 + 128));
                                                    z19 = false;
                                                } else {
                                                    j.g(c14);
                                                }
                                            } else if (i99 == 27) {
                                                hashSet.add(Integer.valueOf(j.toString().length()));
                                                j.g((char) 29);
                                            } else {
                                                if (i99 != 30) {
                                                    throw FormatException.getFormatInstance();
                                                }
                                                z19 = true;
                                            }
                                        } else if (z19) {
                                            j.g((char) (i99 + 128));
                                            z19 = false;
                                        } else {
                                            j.g((char) i99);
                                        }
                                        i97 = 0;
                                    } else {
                                        i10 = i98;
                                        if (i99 < 3) {
                                            i97 = i99 + 1;
                                        } else {
                                            if (i99 >= 40) {
                                                throw FormatException.getFormatInstance();
                                            }
                                            char c15 = c.c[i99];
                                            if (z19) {
                                                j.g((char) (c15 + 128));
                                                z19 = false;
                                            } else {
                                                j.g(c15);
                                            }
                                        }
                                    }
                                    i98 = i10 + 1;
                                }
                                if (wVar.a() > 0) {
                                    i96 = i97;
                                    bArr4 = bArr4;
                                }
                            }
                        }
                        decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                        break;
                    case 3:
                        int[] iArr4 = new int[3];
                        while (wVar.a() != 8 && (iD3 = wVar.d(8)) != 254) {
                            c.a(iD3, wVar.d(8), iArr4);
                            for (int i100 = 0; i100 < 3; i100++) {
                                int i101 = iArr4[i100];
                                if (i101 == 0) {
                                    j.g(StringUtil.CARRIAGE_RETURN);
                                } else if (i101 == 1) {
                                    j.g('*');
                                } else if (i101 == 2) {
                                    j.g('>');
                                } else if (i101 == 3) {
                                    j.g(' ');
                                } else if (i101 < 14) {
                                    j.g((char) (i101 + 44));
                                } else {
                                    if (i101 >= 40) {
                                        throw FormatException.getFormatInstance();
                                    }
                                    j.g((char) (i101 + 51));
                                }
                            }
                            if (wVar.a() <= 0) {
                                i3 = 6;
                                decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                                break;
                            }
                        }
                        i3 = 6;
                        decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                        break;
                    case 4:
                        do {
                            if (wVar.a() <= 16) {
                                i11 = 6;
                            } else {
                                int i102 = 0;
                                while (true) {
                                    if (i102 < 4) {
                                        i11 = 6;
                                        int iD5 = wVar.d(6);
                                        if (iD5 == 31) {
                                            int i103 = 8 - wVar.f647d;
                                            if (i103 != 8) {
                                                wVar.d(i103);
                                            }
                                        } else {
                                            if ((iD5 & 32) == 0) {
                                                iD5 |= 64;
                                            }
                                            j.g((char) iD5);
                                            i102++;
                                        }
                                    } else {
                                        i11 = 6;
                                    }
                                }
                            }
                            bArr4 = bArr4;
                            i3 = i11;
                            decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                            break;
                        } while (wVar.a() > 0);
                        bArr4 = bArr4;
                        i3 = i11;
                        decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                        break;
                    case 5:
                        int i104 = wVar.c;
                        int i105 = i104 + 2;
                        int iB = c.b(wVar.d(8), i104 + 1);
                        if (iB != 0) {
                            if (iB >= 250) {
                                i12 = 8;
                                iB = ((iB - 249) * 250) + c.b(wVar.d(8), i105);
                                i105 = i104 + 3;
                            }
                            if (iB >= 0) {
                                throw FormatException.getFormatInstance();
                            }
                            bArr2 = new byte[iB];
                            i13 = i105;
                            i14 = 0;
                            while (i14 < iB) {
                                i15 = iB;
                                if (wVar.a() >= i12) {
                                    throw FormatException.getFormatInstance();
                                }
                                int iD6 = wVar.d(i12);
                                int i106 = i13;
                                i13 = i106 + 1;
                                bArr2[i14] = (byte) c.b(iD6, i106);
                                i14++;
                                iB = i15;
                                i12 = 8;
                            }
                            arrayList.add(bArr2);
                            ((StringBuilder) j.f30880b).append(new String(bArr2, StandardCharsets.ISO_8859_1));
                            i3 = 6;
                            decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                        } else {
                            iB = wVar.a() / 8;
                        }
                        i12 = 8;
                        if (iB >= 0) {
                            throw FormatException.getFormatInstance();
                        }
                        bArr2 = new byte[iB];
                        i13 = i105;
                        i14 = 0;
                        while (i14 < iB) {
                            i15 = iB;
                            if (wVar.a() >= i12) {
                                throw FormatException.getFormatInstance();
                            }
                            int iD7 = wVar.d(i12);
                            int i107 = i13;
                            i13 = i107 + 1;
                            bArr2[i14] = (byte) c.b(iD7, i107);
                            i14++;
                            iB = i15;
                            i12 = 8;
                        }
                        arrayList.add(bArr2);
                        ((StringBuilder) j.f30880b).append(new String(bArr2, StandardCharsets.ISO_8859_1));
                        i3 = 6;
                        decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                        break;
                        break;
                    case 6:
                        if (wVar.a() < 8) {
                            throw FormatException.getFormatInstance();
                        }
                        int iD8 = wVar.d(8);
                        if (iD8 <= 127) {
                            j.h(iD8 - 1);
                        }
                        z15 = true;
                        i3 = 6;
                        decodedBitStreamParser$Mode3 = DecodedBitStreamParser$Mode.ASCII_ENCODE;
                        break;
                        break;
                    default:
                        throw FormatException.getFormatInstance();
                }
            }
            if (decodedBitStreamParser$Mode3 == DecodedBitStreamParser$Mode.PAD_ENCODE || wVar.a() <= 0) {
                if (sb2.length() > 0) {
                    j.j();
                    ((StringBuilder) j.c).append((CharSequence) sb2);
                }
                if (z15) {
                    i16 = (hashSet.contains(0) || hashSet.contains(4)) ? 5 : (hashSet.contains(1) || hashSet.contains(5)) ? i3 : 4;
                } else if (hashSet.contains(0) || hashSet.contains(4)) {
                    i16 = 2;
                } else {
                    i16 = (hashSet.contains(1) || hashSet.contains(5)) ? 3 : 1;
                }
                String string = j.toString();
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                p208q5.c cVar = new p208q5.c(bArr4, string, arrayList, null, -1, -1, i16);
                cVar.f37407e = Integer.valueOf(i86);
                return cVar;
            }
            i86 = i86;
            bArr4 = bArr4;
        }
    }
}
