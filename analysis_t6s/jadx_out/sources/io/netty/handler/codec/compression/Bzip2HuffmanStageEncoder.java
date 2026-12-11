package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2HuffmanStageEncoder {
    private static final int HUFFMAN_HIGH_SYMBOL_COST = 15;
    private final int[][] huffmanCodeLengths;
    private final int[][] huffmanMergedCodeSymbols;
    private final int mtfAlphabetSize;
    private final char[] mtfBlock;
    private final int mtfLength;
    private final int[] mtfSymbolFrequencies;
    private final byte[] selectors;
    private final Bzip2BitWriter writer;

    public Bzip2HuffmanStageEncoder(Bzip2BitWriter bzip2BitWriter, char[] cArr, int i3, int i10, int[] iArr) {
        this.writer = bzip2BitWriter;
        this.mtfBlock = cArr;
        this.mtfLength = i3;
        this.mtfAlphabetSize = i10;
        this.mtfSymbolFrequencies = iArr;
        int iSelectTableCount = selectTableCount(i3);
        Class cls = Integer.TYPE;
        this.huffmanCodeLengths = (int[][]) Array.newInstance((Class<?>) cls, iSelectTableCount, i10);
        this.huffmanMergedCodeSymbols = (int[][]) Array.newInstance((Class<?>) cls, iSelectTableCount, i10);
        this.selectors = new byte[(i3 + 49) / 50];
    }

    private void assignHuffmanCodeSymbols() {
        int[][] iArr = this.huffmanMergedCodeSymbols;
        int[][] iArr2 = this.huffmanCodeLengths;
        int i3 = this.mtfAlphabetSize;
        int length = iArr2.length;
        for (int i10 = 0; i10 < length; i10++) {
            int[] iArr3 = iArr2[i10];
            int i11 = 32;
            int i12 = 0;
            for (int i13 = 0; i13 < i3; i13++) {
                int i14 = iArr3[i13];
                if (i14 > i12) {
                    i12 = i14;
                }
                if (i14 < i11) {
                    i11 = i14;
                }
            }
            int i15 = 0;
            while (i11 <= i12) {
                for (int i16 = 0; i16 < i3; i16++) {
                    if ((iArr2[i10][i16] & 255) == i11) {
                        iArr[i10][i16] = (i11 << 24) | i15;
                        i15++;
                    }
                }
                i15 <<= 1;
                i11++;
            }
        }
    }

    private static void generateHuffmanCodeLengths(int i3, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[i3];
        int[] iArr4 = new int[i3];
        for (int i10 = 0; i10 < i3; i10++) {
            iArr3[i10] = (iArr[i10] << 9) | i10;
        }
        Arrays.sort(iArr3);
        for (int i11 = 0; i11 < i3; i11++) {
            iArr4[i11] = iArr3[i11] >>> 9;
        }
        Bzip2HuffmanAllocator.allocateHuffmanCodeLengths(iArr4, 20);
        for (int i12 = 0; i12 < i3; i12++) {
            iArr2[iArr3[i12] & 511] = iArr4[i12];
        }
    }

    private void generateHuffmanOptimisationSeeds() {
        int[][] iArr = this.huffmanCodeLengths;
        int[] iArr2 = this.mtfSymbolFrequencies;
        int i3 = this.mtfAlphabetSize;
        int length = iArr.length;
        int i10 = this.mtfLength;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = length - i12;
            int i14 = i10 / i13;
            int i15 = i11 + 1;
            int i16 = 0;
            while (i16 < i14 && i11 < i3 - 1) {
                i11++;
                i16 += iArr2[i11];
            }
            if (i11 > i15 && i12 != 0 && i12 != length - 1 && (i13 & 1) == 0) {
                i16 -= iArr2[i11];
                i11--;
            }
            int[] iArr3 = iArr[i12];
            for (int i17 = 0; i17 < i3; i17++) {
                if (i17 < i15 || i17 > i11) {
                    iArr3[i17] = 15;
                }
            }
            i10 -= i16;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void optimiseSelectorsAndHuffmanTables(boolean z10) {
        char[] cArr = this.mtfBlock;
        byte[] bArr = this.selectors;
        int[][] iArr = this.huffmanCodeLengths;
        int i3 = this.mtfLength;
        int i10 = this.mtfAlphabetSize;
        int length = iArr.length;
        byte b10 = 1;
        int i11 = 0;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length, i10);
        int i12 = 0;
        int i13 = 0;
        while (i12 < i3) {
            int iMin = Math.min(i12 + 50, i3);
            int i14 = iMin - 1;
            short[] sArr = new short[length];
            int i15 = i12;
            while (i15 <= i14) {
                char c = cArr[i15];
                byte b11 = b10;
                int i16 = i11;
                while (i16 < length) {
                    sArr[i16] = (short) (sArr[i16] + iArr[i16][c]);
                    i16++;
                    i11 = i11;
                }
                i15++;
                b10 = b11;
            }
            byte b12 = b10;
            int i17 = i11;
            short s10 = sArr[i17];
            byte b13 = b12;
            byte b14 = i17;
            while (b13 < length) {
                short s11 = sArr[b13];
                if (s11 < s10) {
                    s10 = s11;
                    b14 = b13;
                }
                b13 = (byte) (b13 + 1);
                b14 = b14;
            }
            int[] iArr3 = iArr2[b14];
            while (i12 <= i14) {
                char c10 = cArr[i12];
                iArr3[c10] = iArr3[c10] + 1;
                i12++;
            }
            if (z10) {
                bArr[i13] = b14;
                i13++;
            }
            i12 = iMin;
            b10 = b12;
            i11 = i17;
        }
        while (i11 < length) {
            generateHuffmanCodeLengths(i10, iArr2[i11], iArr[i11]);
            i11++;
        }
    }

    private static int selectTableCount(int i3) {
        if (i3 >= 2400) {
            return 6;
        }
        if (i3 >= 1200) {
            return 5;
        }
        if (i3 >= 600) {
            return 4;
        }
        return i3 >= 200 ? 3 : 2;
    }

    private void writeBlockData(ByteBuf byteBuf) {
        Bzip2BitWriter bzip2BitWriter = this.writer;
        int[][] iArr = this.huffmanMergedCodeSymbols;
        byte[] bArr = this.selectors;
        char[] cArr = this.mtfBlock;
        int i3 = this.mtfLength;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i3) {
            int iMin = Math.min(i10 + 50, i3) - 1;
            int i12 = i11 + 1;
            int[] iArr2 = iArr[bArr[i11]];
            while (i10 <= iMin) {
                int i13 = i10 + 1;
                int i14 = iArr2[cArr[i10]];
                bzip2BitWriter.writeBits(byteBuf, i14 >>> 24, i14);
                i10 = i13;
            }
            i11 = i12;
        }
    }

    private void writeSelectorsAndHuffmanTables(ByteBuf byteBuf) {
        Bzip2BitWriter bzip2BitWriter = this.writer;
        byte[] bArr = this.selectors;
        int length = bArr.length;
        int[][] iArr = this.huffmanCodeLengths;
        int length2 = iArr.length;
        int i3 = this.mtfAlphabetSize;
        long j = length2;
        int i10 = 3;
        bzip2BitWriter.writeBits(byteBuf, 3, j);
        bzip2BitWriter.writeBits(byteBuf, 15, length);
        Bzip2MoveToFrontTable bzip2MoveToFrontTable = new Bzip2MoveToFrontTable();
        for (byte b10 : bArr) {
            bzip2BitWriter.writeUnary(byteBuf, bzip2MoveToFrontTable.valueToFront(b10));
        }
        int length3 = iArr.length;
        int i11 = 0;
        while (i11 < length3) {
            int[] iArr2 = iArr[i11];
            int i12 = iArr2[0];
            bzip2BitWriter.writeBits(byteBuf, 5, i12);
            int i13 = 0;
            while (i13 < i3) {
                int i14 = iArr2[i13];
                int i15 = i12 < i14 ? 2 : i10;
                int iAbs = Math.abs(i14 - i12);
                while (true) {
                    int i16 = iAbs - 1;
                    if (iAbs > 0) {
                        bzip2BitWriter.writeBits(byteBuf, 2, i15);
                        i3 = i3;
                        iAbs = i16;
                    }
                }
                bzip2BitWriter.writeBoolean(byteBuf, false);
                i13++;
                i12 = i14;
                i10 = 3;
            }
            i11++;
            i10 = 3;
        }
    }

    public void encode(ByteBuf byteBuf) {
        generateHuffmanOptimisationSeeds();
        int i3 = 3;
        while (i3 >= 0) {
            optimiseSelectorsAndHuffmanTables(i3 == 0);
            i3--;
        }
        assignHuffmanCodeSymbols();
        writeSelectorsAndHuffmanTables(byteBuf);
        writeBlockData(byteBuf);
    }
}
