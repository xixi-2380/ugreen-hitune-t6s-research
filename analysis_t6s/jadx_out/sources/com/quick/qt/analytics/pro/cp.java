package com.quick.qt.analytics.pro;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class cp extends cd {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a implements cl {
        @Override // com.quick.qt.analytics.pro.cl
        public cj a(cx cxVar) {
            return new cp(cxVar);
        }
    }

    public cp(cx cxVar) {
        super(cxVar);
    }

    @Override // com.quick.qt.analytics.pro.cj
    public Class<? extends cr> D() {
        return cu.class;
    }

    public void a(BitSet bitSet, int i3) throws bq {
        for (byte b10 : b(bitSet, i3)) {
            a(b10);
        }
    }

    public BitSet b(int i3) throws bq {
        int iCeil = (int) Math.ceil(((double) i3) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i10 = 0; i10 < iCeil; i10++) {
            bArr[i10] = u();
        }
        return a(bArr);
    }

    public static BitSet a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i3 = 0; i3 < bArr.length * 8; i3++) {
            if ((bArr[(bArr.length - (i3 / 8)) - 1] & (1 << (i3 % 8))) > 0) {
                bitSet.set(i3);
            }
        }
        return bitSet;
    }

    public static byte[] b(BitSet bitSet, int i3) {
        int iCeil = (int) Math.ceil(((double) i3) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i10 = 0; i10 < bitSet.length(); i10++) {
            if (bitSet.get(i10)) {
                int i11 = (iCeil - (i10 / 8)) - 1;
                bArr[i11] = (byte) ((1 << (i10 % 8)) | bArr[i11]);
            }
        }
        return bArr;
    }
}
