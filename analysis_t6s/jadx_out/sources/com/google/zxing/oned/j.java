package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final int[] c = {1, 1, 2};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f22189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f22190b;

    public j(int i3) {
        switch (i3) {
            case 1:
                this.f22189a = new ArrayList();
                this.f22190b = new ArrayList();
                break;
            default:
                this.f22189a = new i(1);
                this.f22190b = new i(0);
                break;
        }
    }

    public void a(String str, int[] iArr) {
        ((ArrayList) this.f22189a).add(iArr);
        ((ArrayList) this.f22190b).add(str);
    }

    public com.google.zxing.f b(int i3, int i10, p208q5.a aVar) throws NotFoundException {
        EnumMap enumMap;
        int[] iArrL = k.l(aVar, i10, false, c, new int[3]);
        try {
            return ((i) this.f22190b).a(i3, aVar, iArrL);
        } catch (ReaderException unused) {
            i iVar = (i) this.f22189a;
            StringBuilder sb2 = iVar.f22188b;
            sb2.setLength(0);
            int[] iArr = iVar.f22187a;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            int i11 = aVar.f37400b;
            int iD = iArrL[1];
            int i12 = 0;
            for (int i13 = 0; i13 < 2 && iD < i11; i13++) {
                int iH = k.h(aVar, iArr, iD, k.f22194g);
                sb2.append((char) ((iH % 10) + 48));
                for (int i14 : iArr) {
                    iD += i14;
                }
                if (iH >= 10) {
                    i12 |= 1 << (1 - i13);
                }
                if (i13 != 1) {
                    iD = aVar.d(aVar.c(iD));
                }
            }
            if (sb2.length() != 2) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (Integer.parseInt(sb2.toString()) % 4 != i12) {
                throw NotFoundException.getNotFoundInstance();
            }
            String string = sb2.toString();
            if (string.length() != 2) {
                enumMap = null;
            } else {
                enumMap = new EnumMap(ResultMetadataType.class);
                enumMap.put(ResultMetadataType.ISSUE_NUMBER, Integer.valueOf(string));
            }
            float f10 = i3;
            com.google.zxing.f fVar = new com.google.zxing.f(string, null, new com.google.zxing.g[]{new com.google.zxing.g((iArrL[0] + iArrL[1]) / 2.0f, f10), new com.google.zxing.g(iD, f10)}, BarcodeFormat.UPC_EAN_EXTENSION);
            if (enumMap != null) {
                fVar.a(enumMap);
            }
            return fVar;
        }
    }
}
