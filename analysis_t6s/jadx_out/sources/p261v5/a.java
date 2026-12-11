package p261v5;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.e;
import com.google.zxing.f;
import com.google.zxing.g;
import java.text.DecimalFormat;
import java.util.Map;
import p208q5.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g[] f37937b = new g[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.unisdk.h6magic.custom.ota.e f37938a = new com.ugreen.unisdk.h6magic.custom.ota.e(23);

    @Override // com.google.zxing.e
    public final f a(com.google.zxing.a aVar, Map map) throws NotFoundException, ChecksumException, FormatException {
        int iF;
        byte[] bArr;
        String string;
        b bVarA = aVar.a();
        int i3 = bVarA.f37401a;
        int i10 = bVarA.f37402b;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < bVarA.f37402b; i13++) {
            int i14 = 0;
            while (true) {
                int i15 = bVarA.c;
                if (i14 < i15) {
                    int i16 = bVarA.f37403d[(i15 * i13) + i14];
                    if (i16 != 0) {
                        if (i13 < i10) {
                            i10 = i13;
                        }
                        if (i13 > i12) {
                            i12 = i13;
                        }
                        int i17 = i14 * 32;
                        if (i17 < i3) {
                            int i18 = 0;
                            while ((i16 << (31 - i18)) == 0) {
                                i18++;
                            }
                            int i19 = i18 + i17;
                            if (i19 < i3) {
                                i3 = i19;
                            }
                        }
                        if (i17 + 31 > i11) {
                            int i20 = 31;
                            while ((i16 >>> i20) == 0) {
                                i20--;
                            }
                            int i21 = i17 + i20;
                            if (i21 > i11) {
                                i11 = i21;
                            }
                        }
                    }
                    i14++;
                }
            }
        }
        int i22 = 1;
        int[] iArr = (i11 < i3 || i12 < i10) ? null : new int[]{i3, i10, (i11 - i3) + 1, (i12 - i10) + 1};
        if (iArr == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i23 = iArr[0];
        int i24 = iArr[1];
        int i25 = iArr[2];
        int i26 = iArr[3];
        int i27 = (30 + 31) / 32;
        int[] iArr2 = new int[i27 * 33];
        for (int i28 = 0; i28 < 33; i28++) {
            int iMin = Math.min(((i26 / 2) + (i28 * i26)) / 33, i26 - 1) + i24;
            int i29 = 0;
            while (i29 < 30) {
                int i30 = i22;
                if (bVarA.c(Math.min(((((i28 & 1) * i25) / 2) + ((i25 / 2) + (i29 * i25))) / 30, i25 - 1) + i23, iMin)) {
                    int i31 = (i29 / 32) + (i28 * i27);
                    iArr2[i31] = iArr2[i31] | (i30 << (i29 & 31));
                }
                i29++;
                i22 = i30;
            }
        }
        int i32 = i22;
        com.ugreen.unisdk.h6magic.custom.ota.e eVar = this.f37938a;
        eVar.getClass();
        byte[] bArr2 = new byte[144];
        for (int i33 = 0; i33 < 33; i33++) {
            int[] iArr3 = w5.a.f38135a[i33];
            for (int i34 = 0; i34 < 30; i34++) {
                int i35 = iArr3[i34];
                if (i35 >= 0) {
                    if ((((iArr2[(i34 / 32) + (i33 * i27)] >>> (i34 & 31)) & 1) != 0 ? i32 : 0) != 0) {
                        int i36 = i35 / 6;
                        bArr2[i36] = (byte) (bArr2[i36] | ((byte) (i32 << (5 - (i35 % 6)))));
                    }
                }
            }
        }
        int iF2 = eVar.f(0, 10, 10, 0, bArr2);
        int i37 = bArr2[0] & 15;
        if (i37 == 2 || i37 == 3 || i37 == 4) {
            iF = iF2 + eVar.f(20, 84, 40, 1, bArr2) + eVar.f(20, 84, 40, 2, bArr2);
            bArr = new byte[94];
        } else {
            if (i37 != 5) {
                throw FormatException.getFormatInstance();
            }
            iF = iF2 + eVar.f(20, 68, 56, 1, bArr2) + eVar.f(20, 68, 56, 2, bArr2);
            bArr = new byte[78];
        }
        System.arraycopy(r19, 0, bArr, 0, 10);
        System.arraycopy(bArr2, 20, bArr, 10, bArr.length - 10);
        StringBuilder sb2 = new StringBuilder(144);
        if (i37 == 2 || i37 == 3) {
            if (i37 == 2) {
                int iA = w5.a.a(bArr, w5.a.f38138e);
                int iA2 = w5.a.a(bArr, w5.a.f38137d);
                if (iA2 > 10) {
                    throw FormatException.getFormatInstance();
                }
                string = new DecimalFormat("0000000000".substring(0, iA2)).format(iA);
            } else {
                byte[][] bArr3 = w5.a.f38139f;
                StringBuilder sb3 = new StringBuilder(6);
                for (int i38 = 0; i38 < 6; i38++) {
                    sb3.append(w5.a.f38140g[0].charAt(w5.a.a(bArr, bArr3[i38])));
                }
                string = sb3.toString();
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String str = decimalFormat.format(w5.a.a(bArr, w5.a.f38136b));
            String str2 = decimalFormat.format(w5.a.a(bArr, w5.a.c));
            sb2.append(w5.a.b(10, 84, bArr));
            if (sb2.toString().startsWith("[)>\u001e01\u001d")) {
                sb2.insert(9, string + (char) 29 + str + (char) 29 + str2 + (char) 29);
            } else {
                sb2.insert(0, string + (char) 29 + str + (char) 29 + str2 + (char) 29);
            }
        } else if (i37 == 4) {
            sb2.append(w5.a.b(i32, 93, bArr));
        } else if (i37 == 5) {
            sb2.append(w5.a.b(i32, 77, bArr));
        }
        String string2 = sb2.toString();
        String strValueOf = String.valueOf(i37);
        Integer numValueOf = Integer.valueOf(iF);
        f fVar = new f(string2, bArr, f37937b, BarcodeFormat.MAXICODE);
        fVar.b(ResultMetadataType.ERRORS_CORRECTED, numValueOf);
        if (strValueOf != null) {
            fVar.b(ResultMetadataType.ERROR_CORRECTION_LEVEL, strValueOf);
        }
        return fVar;
    }

    @Override // com.google.zxing.e
    public final void reset() {
    }
}
