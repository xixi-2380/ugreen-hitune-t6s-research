package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2MTFAndRLE2StageEncoder {
    private int alphabetSize;
    private final int[] bwtBlock;
    private final int bwtLength;
    private final boolean[] bwtValuesPresent;
    private final char[] mtfBlock;
    private int mtfLength;
    private final int[] mtfSymbolFrequencies = new int[258];

    public Bzip2MTFAndRLE2StageEncoder(int[] iArr, int i3, boolean[] zArr) {
        this.bwtBlock = iArr;
        this.bwtLength = i3;
        this.bwtValuesPresent = zArr;
        this.mtfBlock = new char[i3 + 1];
    }

    public void encode() {
        char c;
        int i3;
        int i10;
        int i11 = this.bwtLength;
        boolean[] zArr = this.bwtValuesPresent;
        int[] iArr = this.bwtBlock;
        char[] cArr = this.mtfBlock;
        int[] iArr2 = this.mtfSymbolFrequencies;
        byte[] bArr = new byte[256];
        Bzip2MoveToFrontTable bzip2MoveToFrontTable = new Bzip2MoveToFrontTable();
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            if (zArr[i13]) {
                bArr[i13] = (byte) i12;
                i12++;
            }
        }
        int i14 = i12 + 1;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < i11; i19++) {
            int iValueToFront = bzip2MoveToFrontTable.valueToFront(bArr[iArr[i19] & 255]);
            if (iValueToFront == 0) {
                i15++;
            } else {
                if (i15 > 0) {
                    int i20 = i15 - 1;
                    while (true) {
                        if ((i20 & 1) == 0) {
                            i10 = i16 + 1;
                            cArr[i16] = 0;
                            i17++;
                        } else {
                            i10 = i16 + 1;
                            cArr[i16] = 1;
                            i18++;
                        }
                        i16 = i10;
                        if (i20 <= 1) {
                            break;
                        } else {
                            i20 = (i20 - 2) >>> 1;
                        }
                    }
                    i15 = 0;
                }
                int i21 = iValueToFront + 1;
                cArr[i16] = (char) i21;
                iArr2[i21] = iArr2[i21] + 1;
                i16++;
            }
        }
        char c10 = 1;
        if (i15 > 0) {
            int i22 = i15 - 1;
            while (true) {
                if ((i22 & 1) == 0) {
                    i3 = i16 + 1;
                    cArr[i16] = 0;
                    i17++;
                } else {
                    i3 = i16 + 1;
                    cArr[i16] = c10;
                    i18++;
                }
                i16 = i3;
                c = c10;
                if (i22 <= c) {
                    break;
                }
                i22 = (i22 - 2) >>> c;
                c10 = c;
            }
        } else {
            c = 1;
        }
        cArr[i16] = (char) i14;
        iArr2[i14] = iArr2[i14] + c;
        iArr2[0] = iArr2[0] + i17;
        iArr2[c] = iArr2[c] + i18;
        this.mtfLength = i16 + c;
        this.alphabetSize = i12 + 2;
    }

    public int mtfAlphabetSize() {
        return this.alphabetSize;
    }

    public char[] mtfBlock() {
        return this.mtfBlock;
    }

    public int mtfLength() {
        return this.mtfLength;
    }

    public int[] mtfSymbolFrequencies() {
        return this.mtfSymbolFrequencies;
    }
}
