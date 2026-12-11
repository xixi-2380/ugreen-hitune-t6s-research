package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends k {
    public static final int[] j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};
    public static final int[] k = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[][] f22177l = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f22178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f22179i;

    public e(int i3) {
        this.f22178h = i3;
        switch (i3) {
            case 1:
                this.f22179i = new int[4];
                break;
            case 2:
                this.f22179i = new int[4];
                break;
            case 3:
                this.f22179i = new e(0);
                break;
            default:
                this.f22179i = new int[4];
                break;
        }
    }

    public static String o(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb2 = new StringBuilder(12);
        sb2.append(str.charAt(0));
        char c = cArr[5];
        switch (c) {
            case '0':
            case '1':
            case '2':
                sb2.append(cArr, 0, 2);
                sb2.append(c);
                sb2.append("0000");
                sb2.append(cArr, 2, 3);
                break;
            case '3':
                sb2.append(cArr, 0, 3);
                sb2.append("00000");
                sb2.append(cArr, 3, 2);
                break;
            case '4':
                sb2.append(cArr, 0, 4);
                sb2.append("00000");
                sb2.append(cArr[4]);
                break;
            default:
                sb2.append(cArr, 0, 5);
                sb2.append("0000");
                sb2.append(c);
                break;
        }
        if (str.length() >= 8) {
            sb2.append(str.charAt(7));
        }
        return sb2.toString();
    }

    public static com.google.zxing.f p(com.google.zxing.f fVar) throws FormatException {
        String str = fVar.f22152a;
        if (str.charAt(0) != '0') {
            throw FormatException.getFormatInstance();
        }
        com.google.zxing.f fVar2 = new com.google.zxing.f(str.substring(1), null, fVar.c, BarcodeFormat.UPC_A);
        Map map = fVar.f22155e;
        if (map != null) {
            fVar2.a(map);
        }
        return fVar2;
    }

    @Override // com.google.zxing.oned.h, com.google.zxing.e
    public com.google.zxing.f a(com.google.zxing.a aVar, Map map) {
        switch (this.f22178h) {
            case 3:
                return p(((e) this.f22179i).a(aVar, map));
            default:
                return super.a(aVar, map);
        }
    }

    @Override // com.google.zxing.oned.k, com.google.zxing.oned.h
    public com.google.zxing.f b(int i3, p208q5.a aVar, Map map) {
        switch (this.f22178h) {
            case 3:
                return p(((e) this.f22179i).b(i3, aVar, map));
            default:
                return super.b(i3, aVar, map);
        }
    }

    @Override // com.google.zxing.oned.k
    public boolean g(String str) {
        switch (this.f22178h) {
            case 1:
                return super.g(o(str));
            default:
                return super.g(str);
        }
    }

    @Override // com.google.zxing.oned.k
    public int[] i(p208q5.a aVar, int i3) {
        switch (this.f22178h) {
            case 1:
                return k.l(aVar, i3, true, k, new int[6]);
            default:
                return super.i(aVar, i3);
        }
    }

    @Override // com.google.zxing.oned.k
    public final int j(p208q5.a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        int[][] iArr2;
        switch (this.f22178h) {
            case 0:
                int[] iArr3 = (int[]) this.f22179i;
                iArr3[0] = 0;
                iArr3[1] = 0;
                iArr3[2] = 0;
                iArr3[3] = 0;
                int i3 = aVar.f37400b;
                int i10 = iArr[1];
                int i11 = 0;
                for (int i12 = 0; i12 < 6 && i10 < i3; i12++) {
                    int iH = k.h(aVar, iArr3, i10, k.f22194g);
                    sb2.append((char) ((iH % 10) + 48));
                    for (int i13 : iArr3) {
                        i10 += i13;
                    }
                    if (iH >= 10) {
                        i11 |= 1 << (5 - i12);
                    }
                }
                for (int i14 = 0; i14 < 10; i14++) {
                    if (i11 == j[i14]) {
                        sb2.insert(0, (char) (i14 + 48));
                        int i15 = k.l(aVar, i10, true, k.f22192e, new int[5])[1];
                        for (int i16 = 0; i16 < 6 && i15 < i3; i16++) {
                            sb2.append((char) (k.h(aVar, iArr3, i15, k.f22193f) + 48));
                            for (int i17 : iArr3) {
                                i15 += i17;
                            }
                        }
                        return i15;
                    }
                }
                throw NotFoundException.getNotFoundInstance();
            case 1:
                int[] iArr4 = (int[]) this.f22179i;
                iArr4[0] = 0;
                iArr4[1] = 0;
                iArr4[2] = 0;
                iArr4[3] = 0;
                int i18 = aVar.f37400b;
                int i19 = iArr[1];
                int i20 = 0;
                for (int i21 = 0; i21 < 6 && i19 < i18; i21++) {
                    int iH2 = k.h(aVar, iArr4, i19, k.f22194g);
                    sb2.append((char) ((iH2 % 10) + 48));
                    for (int i22 : iArr4) {
                        i19 += i22;
                    }
                    if (iH2 >= 10) {
                        i20 |= 1 << (5 - i21);
                    }
                }
                for (int i23 = 0; i23 <= 1; i23++) {
                    for (int i24 = 0; i24 < 10; i24++) {
                        if (i20 == f22177l[i23][i24]) {
                            sb2.insert(0, (char) (i23 + 48));
                            sb2.append((char) (i24 + 48));
                            return i19;
                        }
                    }
                }
                throw NotFoundException.getNotFoundInstance();
            case 2:
                int[] iArr5 = (int[]) this.f22179i;
                iArr5[0] = 0;
                iArr5[1] = 0;
                iArr5[2] = 0;
                iArr5[3] = 0;
                int i25 = aVar.f37400b;
                int i26 = iArr[1];
                int i27 = 0;
                while (true) {
                    iArr2 = k.f22193f;
                    if (i27 < 4 && i26 < i25) {
                        sb2.append((char) (k.h(aVar, iArr5, i26, iArr2) + 48));
                        for (int i28 : iArr5) {
                            i26 += i28;
                        }
                        i27++;
                    }
                }
                int i29 = k.l(aVar, i26, true, k.f22192e, new int[5])[1];
                for (int i30 = 0; i30 < 4 && i29 < i25; i30++) {
                    sb2.append((char) (k.h(aVar, iArr5, i29, iArr2) + 48));
                    for (int i31 : iArr5) {
                        i29 += i31;
                    }
                }
                return i29;
            default:
                return ((e) this.f22179i).j(aVar, iArr, sb2);
        }
    }

    @Override // com.google.zxing.oned.k
    public com.google.zxing.f k(int i3, p208q5.a aVar, int[] iArr, Map map) {
        switch (this.f22178h) {
            case 3:
                return p(((e) this.f22179i).k(i3, aVar, iArr, map));
            default:
                return super.k(i3, aVar, iArr, map);
        }
    }

    @Override // com.google.zxing.oned.k
    public final BarcodeFormat n() {
        switch (this.f22178h) {
            case 0:
                return BarcodeFormat.EAN_13;
            case 1:
                return BarcodeFormat.UPC_E;
            case 2:
                return BarcodeFormat.EAN_8;
            default:
                return BarcodeFormat.UPC_A;
        }
    }
}
