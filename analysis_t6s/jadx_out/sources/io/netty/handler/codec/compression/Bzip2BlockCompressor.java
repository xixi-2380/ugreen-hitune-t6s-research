package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.util.ByteProcessor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class Bzip2BlockCompressor {
    private final byte[] block;
    private int blockLength;
    private final int blockLengthLimit;
    private final int[] bwtBlock;
    private int rleLength;
    private final Bzip2BitWriter writer;
    private final ByteProcessor writeProcessor = new ByteProcessor() { // from class: io.netty.handler.codec.compression.Bzip2BlockCompressor.1
        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b10) throws Exception {
            return Bzip2BlockCompressor.this.write(b10);
        }
    };
    private final Crc32 crc = new Crc32();
    private final boolean[] blockValuesPresent = new boolean[256];
    private int rleCurrentValue = -1;

    public Bzip2BlockCompressor(Bzip2BitWriter bzip2BitWriter, int i3) {
        this.writer = bzip2BitWriter;
        int i10 = i3 + 1;
        this.block = new byte[i10];
        this.bwtBlock = new int[i10];
        this.blockLengthLimit = i3 - 6;
    }

    private void writeRun(int i3, int i10) {
        int i11 = this.blockLength;
        byte[] bArr = this.block;
        this.blockValuesPresent[i3] = true;
        this.crc.updateCRC(i3, i10);
        byte b10 = (byte) i3;
        if (i10 == 1) {
            bArr[i11] = b10;
            this.blockLength = i11 + 1;
            return;
        }
        if (i10 == 2) {
            bArr[i11] = b10;
            bArr[i11 + 1] = b10;
            this.blockLength = i11 + 2;
        } else {
            if (i10 == 3) {
                bArr[i11] = b10;
                bArr[i11 + 1] = b10;
                bArr[i11 + 2] = b10;
                this.blockLength = i11 + 3;
                return;
            }
            int i12 = i10 - 4;
            this.blockValuesPresent[i12] = true;
            bArr[i11] = b10;
            bArr[i11 + 1] = b10;
            bArr[i11 + 2] = b10;
            bArr[i11 + 3] = b10;
            bArr[i11 + 4] = (byte) i12;
            this.blockLength = i11 + 5;
        }
    }

    private void writeSymbolMap(ByteBuf byteBuf) {
        Bzip2BitWriter bzip2BitWriter = this.writer;
        boolean[] zArr = this.blockValuesPresent;
        boolean[] zArr2 = new boolean[16];
        for (int i3 = 0; i3 < 16; i3++) {
            int i10 = i3 << 4;
            int i11 = 0;
            while (i11 < 16) {
                if (zArr[i10]) {
                    zArr2[i3] = true;
                }
                i11++;
                i10++;
            }
        }
        for (int i12 = 0; i12 < 16; i12++) {
            bzip2BitWriter.writeBoolean(byteBuf, zArr2[i12]);
        }
        for (int i13 = 0; i13 < 16; i13++) {
            if (zArr2[i13]) {
                int i14 = i13 << 4;
                int i15 = 0;
                while (i15 < 16) {
                    bzip2BitWriter.writeBoolean(byteBuf, zArr[i14]);
                    i15++;
                    i14++;
                }
            }
        }
    }

    public int availableSize() {
        int i3 = this.blockLength;
        return i3 == 0 ? this.blockLengthLimit + 2 : (this.blockLengthLimit - i3) + 1;
    }

    public void close(ByteBuf byteBuf) {
        int i3 = this.rleLength;
        if (i3 > 0) {
            writeRun(this.rleCurrentValue & 255, i3);
        }
        byte[] bArr = this.block;
        int i10 = this.blockLength;
        bArr[i10] = bArr[0];
        int iBwt = new Bzip2DivSufSort(bArr, this.bwtBlock, i10).bwt();
        Bzip2BitWriter bzip2BitWriter = this.writer;
        bzip2BitWriter.writeBits(byteBuf, 24, 3227993L);
        bzip2BitWriter.writeBits(byteBuf, 24, 2511705L);
        bzip2BitWriter.writeInt(byteBuf, this.crc.getCRC());
        bzip2BitWriter.writeBoolean(byteBuf, false);
        bzip2BitWriter.writeBits(byteBuf, 24, iBwt);
        writeSymbolMap(byteBuf);
        Bzip2MTFAndRLE2StageEncoder bzip2MTFAndRLE2StageEncoder = new Bzip2MTFAndRLE2StageEncoder(this.bwtBlock, this.blockLength, this.blockValuesPresent);
        bzip2MTFAndRLE2StageEncoder.encode();
        new Bzip2HuffmanStageEncoder(bzip2BitWriter, bzip2MTFAndRLE2StageEncoder.mtfBlock(), bzip2MTFAndRLE2StageEncoder.mtfLength(), bzip2MTFAndRLE2StageEncoder.mtfAlphabetSize(), bzip2MTFAndRLE2StageEncoder.mtfSymbolFrequencies()).encode(byteBuf);
    }

    public int crc() {
        return this.crc.getCRC();
    }

    public boolean isEmpty() {
        return this.blockLength == 0 && this.rleLength == 0;
    }

    public boolean isFull() {
        return this.blockLength > this.blockLengthLimit;
    }

    public boolean write(int i3) {
        if (this.blockLength > this.blockLengthLimit) {
            return false;
        }
        int i10 = this.rleCurrentValue;
        int i11 = this.rleLength;
        if (i11 == 0) {
            this.rleCurrentValue = i3;
            this.rleLength = 1;
        } else if (i10 != i3) {
            writeRun(i10 & 255, i11);
            this.rleCurrentValue = i3;
            this.rleLength = 1;
        } else if (i11 == 254) {
            writeRun(i10 & 255, 255);
            this.rleLength = 0;
        } else {
            this.rleLength = i11 + 1;
        }
        return true;
    }

    public int write(ByteBuf byteBuf, int i3, int i10) {
        int iForEachByte = byteBuf.forEachByte(i3, i10, this.writeProcessor);
        return iForEachByte == -1 ? i10 : iForEachByte - i3;
    }
}
