package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2BlockDecompressor {
    private final int blockCRC;
    private final boolean blockRandomised;
    private final byte[] bwtBlock;
    private int bwtBlockLength;
    private int bwtBytesDecoded;
    private int bwtCurrentMergedPointer;
    private int[] bwtMergedPointers;
    private final int bwtStartPointer;
    int huffmanEndOfBlockSymbol;
    int huffmanInUse16;
    private int mtfValue;
    private int randomIndex;
    private final Bzip2BitReader reader;
    private int repeatCount;
    private int rleAccumulator;
    private int rleRepeat;
    private final Crc32 crc = new Crc32();
    final byte[] huffmanSymbolMap = new byte[256];
    private final int[] bwtByteCounts = new int[256];
    private int rleLastDecodedByte = -1;
    private int randomCount = Bzip2Rand.rNums(0) - 1;
    private final Bzip2MoveToFrontTable symbolMTF = new Bzip2MoveToFrontTable();
    private int repeatIncrement = 1;

    public Bzip2BlockDecompressor(int i3, int i10, boolean z10, int i11, Bzip2BitReader bzip2BitReader) {
        this.bwtBlock = new byte[i3];
        this.blockCRC = i10;
        this.blockRandomised = z10;
        this.bwtStartPointer = i11;
        this.reader = bzip2BitReader;
    }

    private int decodeNextBWTByte() {
        int i3 = this.bwtCurrentMergedPointer;
        int i10 = i3 & 255;
        this.bwtCurrentMergedPointer = this.bwtMergedPointers[i3 >>> 8];
        if (this.blockRandomised) {
            int i11 = this.randomCount - 1;
            this.randomCount = i11;
            if (i11 == 0) {
                i10 ^= 1;
                int i12 = (this.randomIndex + 1) % 512;
                this.randomIndex = i12;
                this.randomCount = Bzip2Rand.rNums(i12);
            }
        }
        this.bwtBytesDecoded++;
        return i10;
    }

    private void initialiseInverseBWT() {
        int i3 = this.bwtStartPointer;
        byte[] bArr = this.bwtBlock;
        int i10 = this.bwtBlockLength;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[256];
        if (i3 < 0 || i3 >= i10) {
            throw new DecompressionException("start pointer invalid");
        }
        System.arraycopy(this.bwtByteCounts, 0, iArr2, 1, 255);
        for (int i11 = 2; i11 <= 255; i11++) {
            iArr2[i11] = iArr2[i11] + iArr2[i11 - 1];
        }
        for (int i12 = 0; i12 < this.bwtBlockLength; i12++) {
            int i13 = bArr[i12] & 255;
            int i14 = iArr2[i13];
            iArr2[i13] = i14 + 1;
            iArr[i14] = (i12 << 8) + i13;
        }
        this.bwtMergedPointers = iArr;
        this.bwtCurrentMergedPointer = iArr[i3];
    }

    public int blockLength() {
        return this.bwtBlockLength;
    }

    public int checkCRC() {
        int crc = this.crc.getCRC();
        if (this.blockCRC == crc) {
            return crc;
        }
        throw new DecompressionException("block CRC error");
    }

    public boolean decodeHuffmanData(Bzip2HuffmanStageDecoder bzip2HuffmanStageDecoder) {
        Bzip2BitReader bzip2BitReader = this.reader;
        byte[] bArr = this.bwtBlock;
        byte[] bArr2 = this.huffmanSymbolMap;
        int length = bArr.length;
        int i3 = this.huffmanEndOfBlockSymbol;
        int[] iArr = this.bwtByteCounts;
        Bzip2MoveToFrontTable bzip2MoveToFrontTable = this.symbolMTF;
        int i10 = this.bwtBlockLength;
        int i11 = this.repeatCount;
        int i12 = this.repeatIncrement;
        int iIndexToFront = this.mtfValue;
        while (bzip2BitReader.hasReadableBits(23)) {
            int iNextSymbol = bzip2HuffmanStageDecoder.nextSymbol();
            if (iNextSymbol == 0) {
                i11 += i12;
                i12 <<= 1;
            } else if (iNextSymbol == 1) {
                i12 <<= 1;
                i11 += i12;
            } else {
                if (i11 > 0) {
                    if (i10 + i11 > length) {
                        throw new DecompressionException("block exceeds declared block size");
                    }
                    byte b10 = bArr2[iIndexToFront];
                    int i13 = b10 & 255;
                    iArr[i13] = iArr[i13] + i11;
                    while (true) {
                        i11--;
                        if (i11 < 0) {
                            break;
                        }
                        bArr[i10] = b10;
                        i10++;
                    }
                    i11 = 0;
                    i12 = 1;
                }
                if (iNextSymbol == i3) {
                    this.bwtBlockLength = i10;
                    initialiseInverseBWT();
                    return true;
                }
                if (i10 >= length) {
                    throw new DecompressionException("block exceeds declared block size");
                }
                iIndexToFront = bzip2MoveToFrontTable.indexToFront(iNextSymbol - 1) & 255;
                byte b11 = bArr2[iIndexToFront];
                int i14 = b11 & 255;
                iArr[i14] = iArr[i14] + 1;
                bArr[i10] = b11;
                i10++;
            }
        }
        this.bwtBlockLength = i10;
        this.repeatCount = i11;
        this.repeatIncrement = i12;
        this.mtfValue = iIndexToFront;
        return false;
    }

    public int read() {
        while (true) {
            int i3 = this.rleRepeat;
            if (i3 >= 1) {
                this.rleRepeat = i3 - 1;
                return this.rleLastDecodedByte;
            }
            if (this.bwtBytesDecoded == this.bwtBlockLength) {
                return -1;
            }
            int iDecodeNextBWTByte = decodeNextBWTByte();
            if (iDecodeNextBWTByte != this.rleLastDecodedByte) {
                this.rleLastDecodedByte = iDecodeNextBWTByte;
                this.rleRepeat = 1;
                this.rleAccumulator = 1;
                this.crc.updateCRC(iDecodeNextBWTByte);
            } else {
                int i10 = this.rleAccumulator + 1;
                this.rleAccumulator = i10;
                if (i10 == 4) {
                    int iDecodeNextBWTByte2 = decodeNextBWTByte() + 1;
                    this.rleRepeat = iDecodeNextBWTByte2;
                    this.rleAccumulator = 0;
                    this.crc.updateCRC(iDecodeNextBWTByte, iDecodeNextBWTByte2);
                } else {
                    this.rleRepeat = 1;
                    this.crc.updateCRC(iDecodeNextBWTByte);
                }
            }
        }
    }
}
