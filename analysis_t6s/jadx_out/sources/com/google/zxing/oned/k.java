package com.google.zxing.oned;

import com.aliyun.alink.dm.api.DMErrorCode;
import com.baidu.platform.comapi.UIMsg;
import com.facebook.react.common.assets.ReactFontManager;
import com.google.protobuf.DescriptorProtos;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f22191d = {1, 1, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f22192e = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[][] f22193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f22194g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f22195a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f22196b = new j(0);
    public final j c = new j(1);

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f22193f = iArr;
        int[][] iArr2 = new int[20][];
        f22194g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i3 = 10; i3 < 20; i3++) {
            int[] iArr3 = f22193f[i3 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i10 = 0; i10 < iArr3.length; i10++) {
                iArr4[i10] = iArr3[(iArr3.length - i10) - 1];
            }
            f22194g[i3] = iArr4;
        }
    }

    public static int h(p208q5.a aVar, int[] iArr, int i3, int[][] iArr2) {
        h.e(i3, aVar, iArr);
        int length = iArr2.length;
        float f10 = 0.48f;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            float fD = h.d(iArr, iArr2[i11], 0.7f);
            if (fD < f10) {
                i10 = i11;
                f10 = fD;
            }
        }
        if (i10 >= 0) {
            return i10;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] l(p208q5.a aVar, int i3, boolean z10, int[] iArr, int[] iArr2) {
        int i10 = aVar.f37400b;
        int iD = z10 ? aVar.d(i3) : aVar.c(i3);
        int length = iArr.length;
        boolean z11 = z10;
        int i11 = 0;
        int i12 = iD;
        while (iD < i10) {
            if (aVar.b(iD) != z11) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else {
                    if (h.d(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i12, iD};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                }
                iArr2[i11] = 1;
                z11 = !z11;
            }
            iD++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] m(p208q5.a aVar) {
        int[] iArr = new int[3];
        int[] iArrL = null;
        boolean zE = false;
        int i3 = 0;
        while (!zE) {
            Arrays.fill(iArr, 0, 3, 0);
            iArrL = l(aVar, i3, false, f22191d, iArr);
            int i10 = iArrL[0];
            int i11 = iArrL[1];
            int i12 = i10 - (i11 - i10);
            if (i12 >= 0) {
                zE = aVar.e(i12, i10);
            }
            i3 = i11;
        }
        return iArrL;
    }

    @Override // com.google.zxing.oned.h
    public com.google.zxing.f b(int i3, p208q5.a aVar, Map map) {
        return k(i3, aVar, m(aVar), map);
    }

    public boolean g(String str) throws FormatException {
        int length = str.length();
        if (length != 0) {
            int i3 = length - 1;
            int iDigit = Character.digit(str.charAt(i3), 10);
            CharSequence charSequenceSubSequence = str.subSequence(0, i3);
            int length2 = charSequenceSubSequence.length();
            int i10 = 0;
            for (int i11 = length2 - 1; i11 >= 0; i11 -= 2) {
                int iCharAt = charSequenceSubSequence.charAt(i11) - '0';
                if (iCharAt < 0 || iCharAt > 9) {
                    throw FormatException.getFormatInstance();
                }
                i10 += iCharAt;
            }
            int i12 = i10 * 3;
            for (int i13 = length2 - 2; i13 >= 0; i13 -= 2) {
                int iCharAt2 = charSequenceSubSequence.charAt(i13) - '0';
                if (iCharAt2 < 0 || iCharAt2 > 9) {
                    throw FormatException.getFormatInstance();
                }
                i12 += iCharAt2;
            }
            if ((1000 - i12) % 10 == iDigit) {
                return true;
            }
        }
        return false;
    }

    public int[] i(p208q5.a aVar, int i3) {
        return l(aVar, i3, false, f22191d, new int[3]);
    }

    public abstract int j(p208q5.a aVar, int[] iArr, StringBuilder sb2);

    public com.google.zxing.f k(int i3, p208q5.a aVar, int[] iArr, Map map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String str = null;
        com.google.zxing.h hVar = map == null ? null : (com.google.zxing.h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        if (hVar != null) {
            hVar.a(new com.google.zxing.g((iArr[0] + iArr[1]) / 2.0f, i3));
        }
        StringBuilder sb2 = this.f22195a;
        sb2.setLength(0);
        int iJ = j(aVar, iArr, sb2);
        if (hVar != null) {
            hVar.a(new com.google.zxing.g(iJ, i3));
        }
        int[] iArrI = i(aVar, iJ);
        if (hVar != null) {
            hVar.a(new com.google.zxing.g((iArrI[0] + iArrI[1]) / 2.0f, i3));
        }
        int i10 = iArrI[1];
        int i11 = (i10 - iArrI[0]) + i10;
        if (i11 >= aVar.f37400b || !aVar.e(i10, i11)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String string = sb2.toString();
        if (string.length() < 8) {
            throw FormatException.getFormatInstance();
        }
        if (!g(string)) {
            throw ChecksumException.getChecksumInstance();
        }
        float f10 = (iArr[1] + iArr[0]) / 2.0f;
        float f11 = (iArrI[1] + iArrI[0]) / 2.0f;
        BarcodeFormat barcodeFormatN = n();
        float f12 = i3;
        com.google.zxing.f fVar = new com.google.zxing.f(string, null, new com.google.zxing.g[]{new com.google.zxing.g(f10, f12), new com.google.zxing.g(f11, f12)}, barcodeFormatN);
        try {
            com.google.zxing.f fVarB = this.f22196b.b(i3, iArrI[1], aVar);
            fVar.b(ResultMetadataType.UPC_EAN_EXTENSION, fVarB.f22152a);
            fVar.a(fVarB.f22155e);
            com.google.zxing.g[] gVarArr = fVarB.c;
            com.google.zxing.g[] gVarArr2 = fVar.c;
            if (gVarArr2 == null) {
                fVar.c = gVarArr;
            } else if (gVarArr != null && gVarArr.length > 0) {
                com.google.zxing.g[] gVarArr3 = new com.google.zxing.g[gVarArr2.length + gVarArr.length];
                System.arraycopy(gVarArr2, 0, gVarArr3, 0, gVarArr2.length);
                System.arraycopy(gVarArr, 0, gVarArr3, gVarArr2.length, gVarArr.length);
                fVar.c = gVarArr3;
            }
            length = fVarB.f22152a.length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map == null ? null : (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS);
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (length == iArr2[i12]) {
                    break;
                }
                i12++;
            }
        }
        if (barcodeFormatN == BarcodeFormat.EAN_13 || barcodeFormatN == BarcodeFormat.UPC_A) {
            j jVar = this.c;
            synchronized (jVar) {
                if (((ArrayList) jVar.f22189a).isEmpty()) {
                    jVar.a("US/CA", new int[]{0, 19});
                    jVar.a("US", new int[]{30, 39});
                    jVar.a("US/CA", new int[]{60, 139});
                    jVar.a("FR", new int[]{300, 379});
                    jVar.a("BG", new int[]{380});
                    jVar.a("SI", new int[]{383});
                    jVar.a("HR", new int[]{385});
                    jVar.a("BA", new int[]{387});
                    jVar.a("DE", new int[]{400, 440});
                    jVar.a("JP", new int[]{450, 459});
                    jVar.a("RU", new int[]{460, 469});
                    jVar.a("TW", new int[]{471});
                    jVar.a("EE", new int[]{474});
                    jVar.a("LV", new int[]{475});
                    jVar.a("AZ", new int[]{476});
                    jVar.a("LT", new int[]{477});
                    jVar.a("UZ", new int[]{478});
                    jVar.a("LK", new int[]{479});
                    jVar.a("PH", new int[]{480});
                    jVar.a("BY", new int[]{481});
                    jVar.a("UA", new int[]{482});
                    jVar.a("MD", new int[]{484});
                    jVar.a("AM", new int[]{485});
                    jVar.a("GE", new int[]{486});
                    jVar.a("KZ", new int[]{487});
                    jVar.a("HK", new int[]{489});
                    jVar.a("JP", new int[]{490, 499});
                    jVar.a("GB", new int[]{500, 509});
                    jVar.a("GR", new int[]{520});
                    jVar.a("LB", new int[]{DMErrorCode.ERROR_API_CLIENT_SEND_FAIL});
                    jVar.a("CY", new int[]{DMErrorCode.ERROR_CMP_REGISTER_CONNECT_IS_REGISTERING});
                    jVar.a("MK", new int[]{531});
                    jVar.a("MT", new int[]{535});
                    jVar.a("IE", new int[]{UIMsg.MsgDefine.MSG_USERINFO_SECURE});
                    jVar.a("BE/LU", new int[]{UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 549});
                    jVar.a("PT", new int[]{560});
                    jVar.a("IS", new int[]{569});
                    jVar.a("DK", new int[]{570, 579});
                    jVar.a("PL", new int[]{590});
                    jVar.a("RO", new int[]{594});
                    jVar.a("HU", new int[]{599});
                    jVar.a("ZA", new int[]{600, 601});
                    jVar.a("GH", new int[]{603});
                    jVar.a("BH", new int[]{608});
                    jVar.a("MU", new int[]{609});
                    jVar.a("MA", new int[]{611});
                    jVar.a("DZ", new int[]{613});
                    jVar.a("KE", new int[]{616});
                    jVar.a("CI", new int[]{618});
                    jVar.a("TN", new int[]{619});
                    jVar.a("SY", new int[]{621});
                    jVar.a("EG", new int[]{622});
                    jVar.a("LY", new int[]{624});
                    jVar.a("JO", new int[]{625});
                    jVar.a("IR", new int[]{626});
                    jVar.a("KW", new int[]{627});
                    jVar.a("SA", new int[]{628});
                    jVar.a("AE", new int[]{629});
                    jVar.a("FI", new int[]{640, 649});
                    jVar.a("CN", new int[]{690, 695});
                    jVar.a("NO", new int[]{ReactFontManager.TypefaceStyle.BOLD, 709});
                    jVar.a("IL", new int[]{729});
                    jVar.a("SE", new int[]{730, 739});
                    jVar.a("GT", new int[]{740});
                    jVar.a("SV", new int[]{741});
                    jVar.a("HN", new int[]{742});
                    jVar.a("NI", new int[]{743});
                    jVar.a("CR", new int[]{744});
                    jVar.a("PA", new int[]{745});
                    jVar.a("DO", new int[]{746});
                    jVar.a("MX", new int[]{750});
                    jVar.a("CA", new int[]{754, 755});
                    jVar.a("VE", new int[]{759});
                    jVar.a("CH", new int[]{760, 769});
                    jVar.a("CO", new int[]{770});
                    jVar.a("UY", new int[]{773});
                    jVar.a("PE", new int[]{775});
                    jVar.a("BO", new int[]{777});
                    jVar.a("AR", new int[]{779});
                    jVar.a("CL", new int[]{780});
                    jVar.a("PY", new int[]{784});
                    jVar.a("PE", new int[]{785});
                    jVar.a("EC", new int[]{786});
                    jVar.a("BR", new int[]{789, 790});
                    jVar.a("IT", new int[]{800, 839});
                    jVar.a("ES", new int[]{840, 849});
                    jVar.a("CU", new int[]{850});
                    jVar.a("SK", new int[]{858});
                    jVar.a("CZ", new int[]{859});
                    jVar.a("YU", new int[]{860});
                    jVar.a("MN", new int[]{865});
                    jVar.a("KP", new int[]{867});
                    jVar.a("TR", new int[]{868, 869});
                    jVar.a("NL", new int[]{870, 879});
                    jVar.a("KR", new int[]{880});
                    jVar.a("TH", new int[]{885});
                    jVar.a("SG", new int[]{888});
                    jVar.a("IN", new int[]{890});
                    jVar.a("VN", new int[]{893});
                    jVar.a("PK", new int[]{896});
                    jVar.a("ID", new int[]{899});
                    jVar.a("AT", new int[]{DescriptorProtos.Edition.EDITION_LEGACY_VALUE, 919});
                    jVar.a("AU", new int[]{930, 939});
                    jVar.a("AZ", new int[]{940, 949});
                    jVar.a("MY", new int[]{955});
                    jVar.a("MO", new int[]{958});
                }
            }
            int i13 = Integer.parseInt(string.substring(0, 3));
            int size = ((ArrayList) jVar.f22189a).size();
            for (int i14 = 0; i14 < size; i14++) {
                int[] iArr3 = (int[]) ((ArrayList) jVar.f22189a).get(i14);
                int i15 = iArr3[0];
                if (i13 < i15) {
                    break;
                }
                if (iArr3.length != 1) {
                    i15 = iArr3[1];
                }
                if (i13 <= i15) {
                    str = (String) ((ArrayList) jVar.f22190b).get(i14);
                    break;
                }
            }
            if (str != null) {
                fVar.b(ResultMetadataType.POSSIBLE_COUNTRY, str);
            }
        }
        int i16 = barcodeFormatN == BarcodeFormat.EAN_8 ? 4 : 0;
        fVar.b(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]E" + i16);
        return fVar;
    }

    public abstract BarcodeFormat n();
}
