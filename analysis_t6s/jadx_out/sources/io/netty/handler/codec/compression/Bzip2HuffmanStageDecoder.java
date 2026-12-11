package io.netty.handler.codec.compression;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2HuffmanStageDecoder {
    final int alphabetSize;
    private final int[][] codeBases;
    private final int[][] codeLimits;
    private final int[][] codeSymbols;
    int currentAlpha;
    int currentGroup;
    int currentSelector;
    private int currentTable;
    private final int[] minimumLengths;
    boolean modifyLength;
    private final Bzip2BitReader reader;
    byte[] selectors;
    final byte[][] tableCodeLengths;
    final int totalTables;
    private int groupIndex = -1;
    private int groupPosition = -1;
    final Bzip2MoveToFrontTable tableMTF = new Bzip2MoveToFrontTable();
    int currentLength = -1;

    public Bzip2HuffmanStageDecoder(Bzip2BitReader bzip2BitReader, int i3, int i10) {
        this.reader = bzip2BitReader;
        this.totalTables = i3;
        this.alphabetSize = i10;
        this.minimumLengths = new int[i3];
        Class cls = Integer.TYPE;
        this.codeBases = (int[][]) Array.newInstance((Class<?>) cls, i3, 25);
        this.codeLimits = (int[][]) Array.newInstance((Class<?>) cls, i3, 24);
        this.codeSymbols = (int[][]) Array.newInstance((Class<?>) cls, i3, 258);
        this.tableCodeLengths = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, 258);
    }

    public void createHuffmanDecodingTables() {
        int i3 = this.alphabetSize;
        int i10 = 0;
        while (true) {
            byte[][] bArr = this.tableCodeLengths;
            if (i10 >= bArr.length) {
                this.currentTable = this.selectors[0];
                return;
            }
            int[] iArr = this.codeBases[i10];
            int[] iArr2 = this.codeLimits[i10];
            int[] iArr3 = this.codeSymbols[i10];
            byte[] bArr2 = bArr[i10];
            int iMin = 23;
            int iMax = 0;
            for (int i11 = 0; i11 < i3; i11++) {
                byte b10 = bArr2[i11];
                iMax = Math.max((int) b10, iMax);
                iMin = Math.min((int) b10, iMin);
            }
            this.minimumLengths[i10] = iMin;
            for (int i12 = 0; i12 < i3; i12++) {
                int i13 = bArr2[i12] + 1;
                iArr[i13] = iArr[i13] + 1;
            }
            int i14 = iArr[0];
            for (int i15 = 1; i15 < 25; i15++) {
                i14 += iArr[i15];
                iArr[i15] = i14;
            }
            int i16 = 0;
            int i17 = iMin;
            while (i17 <= iMax) {
                int i18 = i17 + 1;
                int i19 = iArr[i18];
                int i20 = iArr[i17];
                int i21 = (i19 - i20) + i16;
                iArr[i17] = i16 - i20;
                iArr2[i17] = i21 - 1;
                i16 = i21 << 1;
                i17 = i18;
            }
            int i22 = 0;
            while (iMin <= iMax) {
                for (int i23 = 0; i23 < i3; i23++) {
                    if (bArr2[i23] == iMin) {
                        iArr3[i22] = i23;
                        i22++;
                    }
                }
                iMin++;
            }
            i10++;
        }
    }

    public int nextSymbol() {
        int i3 = this.groupPosition + 1;
        this.groupPosition = i3;
        if (i3 % 50 == 0) {
            int i10 = this.groupIndex + 1;
            this.groupIndex = i10;
            byte[] bArr = this.selectors;
            if (i10 == bArr.length) {
                throw new DecompressionException("error decoding block");
            }
            this.currentTable = bArr[i10] & 255;
        }
        Bzip2BitReader bzip2BitReader = this.reader;
        int i11 = this.currentTable;
        int[] iArr = this.codeLimits[i11];
        int[] iArr2 = this.codeBases[i11];
        int[] iArr3 = this.codeSymbols[i11];
        int i12 = this.minimumLengths[i11];
        int bits = bzip2BitReader.readBits(i12);
        while (i12 <= 23) {
            if (bits <= iArr[i12]) {
                return iArr3[bits - iArr2[i12]];
            }
            bits = (bits << 1) | bzip2BitReader.readBits(1);
            i12++;
        }
        throw new DecompressionException("a valid code was not recognised");
    }
}
