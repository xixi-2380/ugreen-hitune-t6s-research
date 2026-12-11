package io.netty.handler.codec.compression;

import com.realsil.sdk.bbpro.params.Mmi;
import com.tencent.bugly.BuglyStrategy;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class Bzip2Decoder extends ByteToMessageDecoder {
    private int blockCRC;
    private Bzip2BlockDecompressor blockDecompressor;
    private int blockSize;
    private Bzip2HuffmanStageDecoder huffmanStageDecoder;
    private int streamCRC;
    private State currentState = State.INIT;
    private final Bzip2BitReader reader = new Bzip2BitReader();

    /* JADX INFO: renamed from: io.netty.handler.codec.compression.Bzip2Decoder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State = iArr;
            try {
                iArr[State.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.INIT_BLOCK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.INIT_BLOCK_PARAMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.RECEIVE_HUFFMAN_USED_MAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.RECEIVE_HUFFMAN_USED_BITMAPS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.RECEIVE_SELECTORS_NUMBER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.RECEIVE_SELECTORS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.RECEIVE_HUFFMAN_LENGTH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.DECODE_HUFFMAN_DATA.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[State.EOF.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum State {
        INIT,
        INIT_BLOCK,
        INIT_BLOCK_PARAMS,
        RECEIVE_HUFFMAN_USED_MAP,
        RECEIVE_HUFFMAN_USED_BITMAPS,
        RECEIVE_SELECTORS_NUMBER,
        RECEIVE_SELECTORS,
        RECEIVE_HUFFMAN_LENGTH,
        DECODE_HUFFMAN_DATA,
        EOF
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ab A[LOOP:7: B:103:0x01ab->B:118:0x01d7, LOOP_START, PHI: r6 r7
  0x01ab: PHI (r6v7 int) = (r6v5 int), (r6v8 int) binds: [B:101:0x01a8, B:118:0x01d7] A[DONT_GENERATE, DONT_INLINE]
  0x01ab: PHI (r7v6 boolean) = (r7v4 boolean), (r7v14 boolean) binds: [B:101:0x01a8, B:118:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:111:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:114:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d7 A[LOOP:7: B:103:0x01ab->B:118:0x01d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:128:0x0202  */
    /* JADX WARN: Code duplicated, block: B:130:0x0208  */
    /* JADX WARN: Code duplicated, block: B:136:0x0223 A[Catch: all -> 0x0227, LOOP:8: B:155:0x021d->B:136:0x0223, LOOP_END, TryCatch #0 {all -> 0x0227, blocks: (B:134:0x021d, B:136:0x0223, B:139:0x0229), top: B:155:0x021d }] */
    /* JADX WARN: Code duplicated, block: B:177:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0256 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x01e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:59:0x0105  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x0123 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:72:0x0140  */
    /* JADX WARN: Code duplicated, block: B:79:0x015f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0168  */
    /* JADX WARN: Code duplicated, block: B:86:0x016f A[LOOP:4: B:84:0x0169->B:86:0x016f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x018f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x019b  */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        Bzip2BlockDecompressor bzip2BlockDecompressor;
        int i3;
        ByteBuf byteBufBuffer;
        int i10;
        Bzip2HuffmanStageDecoder bzip2HuffmanStageDecoder;
        int i11;
        byte[][] bArr;
        int i12;
        int bits;
        boolean z10;
        int i13;
        int i14;
        int i15;
        Bzip2HuffmanStageDecoder bzip2HuffmanStageDecoder2;
        byte[] bArr2;
        int length;
        Bzip2MoveToFrontTable bzip2MoveToFrontTable;
        int i16;
        int i17;
        int bits2;
        Bzip2BlockDecompressor bzip2BlockDecompressor2;
        int i18;
        int iBitCount;
        byte[] bArr3;
        int i19;
        int bits3;
        int i20;
        int i21;
        int i22;
        if (byteBuf.isReadable()) {
            Bzip2BitReader bzip2BitReader = this.reader;
            bzip2BitReader.setByteBuf(byteBuf);
            while (true) {
                int i23 = 16;
                boolean z11 = false;
                switch (AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[this.currentState.ordinal()]) {
                    case 1:
                        if (byteBuf.readableBytes() < 4) {
                            return;
                        }
                        if (byteBuf.readUnsignedMedium() != 4348520) {
                            throw new DecompressionException("Unexpected stream identifier contents. Mismatched bzip2 protocol version?");
                        }
                        int i24 = byteBuf.readByte() + Mmi.AU_MMI_ANC_ON_OFF;
                        if (i24 < 1 || i24 > 9) {
                            throw new DecompressionException("block size is invalid");
                        }
                        this.blockSize = i24 * BuglyStrategy.a.MAX_USERDATA_VALUE_LENGTH;
                        this.streamCRC = 0;
                        this.currentState = State.INIT_BLOCK;
                        break;
                    case 2:
                        if (!bzip2BitReader.hasReadableBytes(10)) {
                            return;
                        }
                        int bits4 = bzip2BitReader.readBits(24);
                        int bits5 = bzip2BitReader.readBits(24);
                        if (bits4 == 1536581 && bits5 == 3690640) {
                            if (bzip2BitReader.readInt() != this.streamCRC) {
                                throw new DecompressionException("stream CRC error");
                            }
                            this.currentState = State.EOF;
                        } else {
                            if (bits4 != 3227993 || bits5 != 2511705) {
                                throw new DecompressionException("bad block header");
                            }
                            this.blockCRC = bzip2BitReader.readInt();
                            this.currentState = State.INIT_BLOCK_PARAMS;
                            if (!bzip2BitReader.hasReadableBits(25)) {
                                return;
                            }
                            this.blockDecompressor = new Bzip2BlockDecompressor(this.blockSize, this.blockCRC, bzip2BitReader.readBoolean(), bzip2BitReader.readBits(24), bzip2BitReader);
                            this.currentState = State.RECEIVE_HUFFMAN_USED_MAP;
                            if (!bzip2BitReader.hasReadableBits(16)) {
                                return;
                            }
                            this.blockDecompressor.huffmanInUse16 = bzip2BitReader.readBits(16);
                            this.currentState = State.RECEIVE_HUFFMAN_USED_BITMAPS;
                            bzip2BlockDecompressor2 = this.blockDecompressor;
                            i18 = bzip2BlockDecompressor2.huffmanInUse16;
                            iBitCount = Integer.bitCount(i18);
                            bArr3 = bzip2BlockDecompressor2.huffmanSymbolMap;
                            if (!bzip2BitReader.hasReadableBits((iBitCount * 16) + 3)) {
                                return;
                            }
                            if (iBitCount > 0) {
                                i20 = 0;
                                i19 = 0;
                                while (i20 < i23) {
                                    if (((32768 >>> i20) & i18) != 0) {
                                        i21 = i20 << 4;
                                        i22 = 0;
                                        while (i22 < i23) {
                                            if (bzip2BitReader.readBoolean()) {
                                                bArr3[i19] = (byte) i21;
                                                i19++;
                                            }
                                            i22++;
                                            i21++;
                                            i23 = 16;
                                        }
                                    }
                                    i20++;
                                    i23 = 16;
                                }
                            } else {
                                i19 = 0;
                            }
                            bzip2BlockDecompressor2.huffmanEndOfBlockSymbol = i19 + 1;
                            bits3 = bzip2BitReader.readBits(3);
                            if (bits3 >= 2 || bits3 > 6) {
                                throw new DecompressionException("incorrect huffman groups number");
                            }
                            int i25 = i19 + 2;
                            if (i25 > 258) {
                                throw new DecompressionException("incorrect alphabet size");
                            }
                            this.huffmanStageDecoder = new Bzip2HuffmanStageDecoder(bzip2BitReader, bits3, i25);
                            this.currentState = State.RECEIVE_SELECTORS_NUMBER;
                            if (!bzip2BitReader.hasReadableBits(15)) {
                                return;
                            }
                            bits2 = bzip2BitReader.readBits(15);
                            if (bits2 >= 1 || bits2 > 18002) {
                                throw new DecompressionException("incorrect selectors number");
                            }
                            this.huffmanStageDecoder.selectors = new byte[bits2];
                            this.currentState = State.RECEIVE_SELECTORS;
                            bzip2HuffmanStageDecoder2 = this.huffmanStageDecoder;
                            bArr2 = bzip2HuffmanStageDecoder2.selectors;
                            length = bArr2.length;
                            bzip2MoveToFrontTable = bzip2HuffmanStageDecoder2.tableMTF;
                            for (i16 = bzip2HuffmanStageDecoder2.currentSelector; i16 < length; i16++) {
                                if (!bzip2BitReader.hasReadableBits(6)) {
                                    bzip2HuffmanStageDecoder2.currentSelector = i16;
                                    return;
                                }
                                i17 = 0;
                                while (bzip2BitReader.readBoolean()) {
                                    i17++;
                                }
                                bArr2[i16] = bzip2MoveToFrontTable.indexToFront(i17);
                            }
                            this.currentState = State.RECEIVE_HUFFMAN_LENGTH;
                            bzip2HuffmanStageDecoder = this.huffmanStageDecoder;
                            i11 = bzip2HuffmanStageDecoder.totalTables;
                            bArr = bzip2HuffmanStageDecoder.tableCodeLengths;
                            i12 = bzip2HuffmanStageDecoder.alphabetSize;
                            bits = bzip2HuffmanStageDecoder.currentLength;
                            z10 = bzip2HuffmanStageDecoder.modifyLength;
                            i13 = bzip2HuffmanStageDecoder.currentGroup;
                            while (true) {
                                if (i13 < i11) {
                                    if (bzip2BitReader.hasReadableBits(5)) {
                                        if (bits < 0) {
                                            bits = bzip2BitReader.readBits(5);
                                        }
                                        i14 = bzip2HuffmanStageDecoder.currentAlpha;
                                        while (true) {
                                            if (i14 >= i12) {
                                                bzip2HuffmanStageDecoder.currentAlpha = 0;
                                                i13++;
                                                z10 = false;
                                                bits = -1;
                                            } else if (bzip2BitReader.isReadable()) {
                                                while (true) {
                                                    if (z10 && !bzip2BitReader.readBoolean()) {
                                                        bArr[i13][i14] = (byte) bits;
                                                        i14++;
                                                    } else if (bzip2BitReader.isReadable()) {
                                                        if (bzip2BitReader.readBoolean()) {
                                                            i15 = -1;
                                                        } else {
                                                            i15 = 1;
                                                        }
                                                        bits += i15;
                                                        if (bzip2BitReader.isReadable()) {
                                                            z10 = false;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                    } else {
                                                        z10 = true;
                                                        z11 = true;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i14 = 0;
                                    }
                                    z11 = true;
                                } else {
                                    i14 = 0;
                                }
                            }
                            if (z11) {
                                bzip2HuffmanStageDecoder.currentGroup = i13;
                                bzip2HuffmanStageDecoder.currentLength = bits;
                                bzip2HuffmanStageDecoder.currentAlpha = i14;
                                bzip2HuffmanStageDecoder.modifyLength = z10;
                                return;
                            }
                            bzip2HuffmanStageDecoder.createHuffmanDecodingTables();
                            this.currentState = State.DECODE_HUFFMAN_DATA;
                            bzip2BlockDecompressor = this.blockDecompressor;
                            i3 = byteBuf.readerIndex();
                            if (!bzip2BlockDecompressor.decodeHuffmanData(this.huffmanStageDecoder)) {
                                return;
                            }
                            if (byteBuf.readerIndex() == i3 && byteBuf.isReadable()) {
                                bzip2BitReader.refill();
                            }
                            byteBufBuffer = channelHandlerContext.alloc().buffer(bzip2BlockDecompressor.blockLength());
                            while (true) {
                                try {
                                    i10 = bzip2BlockDecompressor.read();
                                    if (i10 < 0) {
                                        byteBufBuffer.writeByte(i10);
                                    } else {
                                        int iCheckCRC = bzip2BlockDecompressor.checkCRC();
                                        int i26 = this.streamCRC;
                                        this.streamCRC = iCheckCRC ^ ((i26 >>> 31) | (i26 << 1));
                                        list.add(byteBufBuffer);
                                        this.currentState = State.INIT_BLOCK;
                                    }
                                } catch (Throwable th) {
                                    byteBufBuffer.release();
                                    throw th;
                                }
                            }
                        }
                        break;
                    case 3:
                        if (!bzip2BitReader.hasReadableBits(25)) {
                            return;
                        }
                        this.blockDecompressor = new Bzip2BlockDecompressor(this.blockSize, this.blockCRC, bzip2BitReader.readBoolean(), bzip2BitReader.readBits(24), bzip2BitReader);
                        this.currentState = State.RECEIVE_HUFFMAN_USED_MAP;
                        if (!bzip2BitReader.hasReadableBits(16)) {
                            return;
                        }
                        this.blockDecompressor.huffmanInUse16 = bzip2BitReader.readBits(16);
                        this.currentState = State.RECEIVE_HUFFMAN_USED_BITMAPS;
                        bzip2BlockDecompressor2 = this.blockDecompressor;
                        i18 = bzip2BlockDecompressor2.huffmanInUse16;
                        iBitCount = Integer.bitCount(i18);
                        bArr3 = bzip2BlockDecompressor2.huffmanSymbolMap;
                        if (!bzip2BitReader.hasReadableBits((iBitCount * 16) + 3)) {
                            return;
                        }
                        if (iBitCount > 0) {
                            i20 = 0;
                            i19 = 0;
                            while (i20 < i23) {
                                if (((32768 >>> i20) & i18) != 0) {
                                    i21 = i20 << 4;
                                    i22 = 0;
                                    while (i22 < i23) {
                                        if (bzip2BitReader.readBoolean()) {
                                            bArr3[i19] = (byte) i21;
                                            i19++;
                                        }
                                        i22++;
                                        i21++;
                                        i23 = 16;
                                    }
                                }
                                i20++;
                                i23 = 16;
                            }
                        } else {
                            i19 = 0;
                        }
                        bzip2BlockDecompressor2.huffmanEndOfBlockSymbol = i19 + 1;
                        bits3 = bzip2BitReader.readBits(3);
                        if (bits3 >= 2) {
                        }
                        throw new DecompressionException("incorrect huffman groups number");
                    case 4:
                        if (!bzip2BitReader.hasReadableBits(16)) {
                            return;
                        }
                        this.blockDecompressor.huffmanInUse16 = bzip2BitReader.readBits(16);
                        this.currentState = State.RECEIVE_HUFFMAN_USED_BITMAPS;
                        bzip2BlockDecompressor2 = this.blockDecompressor;
                        i18 = bzip2BlockDecompressor2.huffmanInUse16;
                        iBitCount = Integer.bitCount(i18);
                        bArr3 = bzip2BlockDecompressor2.huffmanSymbolMap;
                        if (!bzip2BitReader.hasReadableBits((iBitCount * 16) + 3)) {
                            return;
                        }
                        if (iBitCount > 0) {
                            i20 = 0;
                            i19 = 0;
                            while (i20 < i23) {
                                if (((32768 >>> i20) & i18) != 0) {
                                    i21 = i20 << 4;
                                    i22 = 0;
                                    while (i22 < i23) {
                                        if (bzip2BitReader.readBoolean()) {
                                            bArr3[i19] = (byte) i21;
                                            i19++;
                                        }
                                        i22++;
                                        i21++;
                                        i23 = 16;
                                    }
                                }
                                i20++;
                                i23 = 16;
                            }
                        } else {
                            i19 = 0;
                        }
                        bzip2BlockDecompressor2.huffmanEndOfBlockSymbol = i19 + 1;
                        bits3 = bzip2BitReader.readBits(3);
                        if (bits3 >= 2) {
                        }
                        throw new DecompressionException("incorrect huffman groups number");
                    case 5:
                        bzip2BlockDecompressor2 = this.blockDecompressor;
                        i18 = bzip2BlockDecompressor2.huffmanInUse16;
                        iBitCount = Integer.bitCount(i18);
                        bArr3 = bzip2BlockDecompressor2.huffmanSymbolMap;
                        if (!bzip2BitReader.hasReadableBits((iBitCount * 16) + 3)) {
                            return;
                        }
                        if (iBitCount > 0) {
                            i20 = 0;
                            i19 = 0;
                            while (i20 < i23) {
                                if (((32768 >>> i20) & i18) != 0) {
                                    i21 = i20 << 4;
                                    i22 = 0;
                                    while (i22 < i23) {
                                        if (bzip2BitReader.readBoolean()) {
                                            bArr3[i19] = (byte) i21;
                                            i19++;
                                        }
                                        i22++;
                                        i21++;
                                        i23 = 16;
                                    }
                                }
                                i20++;
                                i23 = 16;
                            }
                        } else {
                            i19 = 0;
                        }
                        bzip2BlockDecompressor2.huffmanEndOfBlockSymbol = i19 + 1;
                        bits3 = bzip2BitReader.readBits(3);
                        if (bits3 >= 2) {
                        }
                        throw new DecompressionException("incorrect huffman groups number");
                    case 6:
                        if (!bzip2BitReader.hasReadableBits(15)) {
                            return;
                        }
                        bits2 = bzip2BitReader.readBits(15);
                        if (bits2 >= 1) {
                        }
                        throw new DecompressionException("incorrect selectors number");
                    case 7:
                        bzip2HuffmanStageDecoder2 = this.huffmanStageDecoder;
                        bArr2 = bzip2HuffmanStageDecoder2.selectors;
                        length = bArr2.length;
                        bzip2MoveToFrontTable = bzip2HuffmanStageDecoder2.tableMTF;
                        while (i16 < length) {
                            if (!bzip2BitReader.hasReadableBits(6)) {
                                bzip2HuffmanStageDecoder2.currentSelector = i16;
                                return;
                            }
                            i17 = 0;
                            while (bzip2BitReader.readBoolean()) {
                                i17++;
                            }
                            bArr2[i16] = bzip2MoveToFrontTable.indexToFront(i17);
                        }
                        this.currentState = State.RECEIVE_HUFFMAN_LENGTH;
                        bzip2HuffmanStageDecoder = this.huffmanStageDecoder;
                        i11 = bzip2HuffmanStageDecoder.totalTables;
                        bArr = bzip2HuffmanStageDecoder.tableCodeLengths;
                        i12 = bzip2HuffmanStageDecoder.alphabetSize;
                        bits = bzip2HuffmanStageDecoder.currentLength;
                        z10 = bzip2HuffmanStageDecoder.modifyLength;
                        i13 = bzip2HuffmanStageDecoder.currentGroup;
                        while (true) {
                            if (i13 < i11) {
                                if (bzip2BitReader.hasReadableBits(5)) {
                                    i14 = 0;
                                } else {
                                    if (bits < 0) {
                                        bits = bzip2BitReader.readBits(5);
                                    }
                                    i14 = bzip2HuffmanStageDecoder.currentAlpha;
                                    while (true) {
                                        if (i14 >= i12) {
                                            bzip2HuffmanStageDecoder.currentAlpha = 0;
                                            i13++;
                                            z10 = false;
                                            bits = -1;
                                        } else if (bzip2BitReader.isReadable()) {
                                            while (true) {
                                                if (z10) {
                                                }
                                                if (bzip2BitReader.isReadable()) {
                                                    z10 = true;
                                                    z11 = true;
                                                } else {
                                                    if (bzip2BitReader.readBoolean()) {
                                                        i15 = -1;
                                                    } else {
                                                        i15 = 1;
                                                    }
                                                    bits += i15;
                                                    if (bzip2BitReader.isReadable()) {
                                                        z10 = false;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                        bArr[i13][i14] = (byte) bits;
                                        i14++;
                                    }
                                }
                                z11 = true;
                            } else {
                                i14 = 0;
                            }
                        }
                        if (z11) {
                            bzip2HuffmanStageDecoder.currentGroup = i13;
                            bzip2HuffmanStageDecoder.currentLength = bits;
                            bzip2HuffmanStageDecoder.currentAlpha = i14;
                            bzip2HuffmanStageDecoder.modifyLength = z10;
                            return;
                        }
                        bzip2HuffmanStageDecoder.createHuffmanDecodingTables();
                        this.currentState = State.DECODE_HUFFMAN_DATA;
                        bzip2BlockDecompressor = this.blockDecompressor;
                        i3 = byteBuf.readerIndex();
                        if (!bzip2BlockDecompressor.decodeHuffmanData(this.huffmanStageDecoder)) {
                            return;
                        }
                        if (byteBuf.readerIndex() == i3) {
                            bzip2BitReader.refill();
                        }
                        byteBufBuffer = channelHandlerContext.alloc().buffer(bzip2BlockDecompressor.blockLength());
                        while (true) {
                            i10 = bzip2BlockDecompressor.read();
                            if (i10 < 0) {
                                int iCheckCRC2 = bzip2BlockDecompressor.checkCRC();
                                int i27 = this.streamCRC;
                                this.streamCRC = iCheckCRC2 ^ ((i27 >>> 31) | (i27 << 1));
                                list.add(byteBufBuffer);
                                this.currentState = State.INIT_BLOCK;
                            } else {
                                byteBufBuffer.writeByte(i10);
                            }
                            break;
                        }
                        break;
                    case 8:
                        bzip2HuffmanStageDecoder = this.huffmanStageDecoder;
                        i11 = bzip2HuffmanStageDecoder.totalTables;
                        bArr = bzip2HuffmanStageDecoder.tableCodeLengths;
                        i12 = bzip2HuffmanStageDecoder.alphabetSize;
                        bits = bzip2HuffmanStageDecoder.currentLength;
                        z10 = bzip2HuffmanStageDecoder.modifyLength;
                        i13 = bzip2HuffmanStageDecoder.currentGroup;
                        while (true) {
                            if (i13 < i11) {
                                if (bzip2BitReader.hasReadableBits(5)) {
                                    i14 = 0;
                                } else {
                                    if (bits < 0) {
                                        bits = bzip2BitReader.readBits(5);
                                    }
                                    i14 = bzip2HuffmanStageDecoder.currentAlpha;
                                    while (true) {
                                        if (i14 >= i12) {
                                            bzip2HuffmanStageDecoder.currentAlpha = 0;
                                            i13++;
                                            z10 = false;
                                            bits = -1;
                                        } else if (bzip2BitReader.isReadable()) {
                                            while (true) {
                                                if (z10) {
                                                }
                                                if (bzip2BitReader.isReadable()) {
                                                    z10 = true;
                                                    z11 = true;
                                                } else {
                                                    if (bzip2BitReader.readBoolean()) {
                                                        i15 = -1;
                                                    } else {
                                                        i15 = 1;
                                                    }
                                                    bits += i15;
                                                    if (bzip2BitReader.isReadable()) {
                                                        z10 = false;
                                                    } else {
                                                        z10 = false;
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                        bArr[i13][i14] = (byte) bits;
                                        i14++;
                                    }
                                }
                                z11 = true;
                            } else {
                                i14 = 0;
                            }
                        }
                        if (z11) {
                            bzip2HuffmanStageDecoder.currentGroup = i13;
                            bzip2HuffmanStageDecoder.currentLength = bits;
                            bzip2HuffmanStageDecoder.currentAlpha = i14;
                            bzip2HuffmanStageDecoder.modifyLength = z10;
                            return;
                        }
                        bzip2HuffmanStageDecoder.createHuffmanDecodingTables();
                        this.currentState = State.DECODE_HUFFMAN_DATA;
                        bzip2BlockDecompressor = this.blockDecompressor;
                        i3 = byteBuf.readerIndex();
                        if (!bzip2BlockDecompressor.decodeHuffmanData(this.huffmanStageDecoder)) {
                            return;
                        }
                        if (byteBuf.readerIndex() == i3) {
                            bzip2BitReader.refill();
                        }
                        byteBufBuffer = channelHandlerContext.alloc().buffer(bzip2BlockDecompressor.blockLength());
                        while (true) {
                            i10 = bzip2BlockDecompressor.read();
                            if (i10 < 0) {
                                int iCheckCRC3 = bzip2BlockDecompressor.checkCRC();
                                int i28 = this.streamCRC;
                                this.streamCRC = iCheckCRC3 ^ ((i28 >>> 31) | (i28 << 1));
                                list.add(byteBufBuffer);
                                this.currentState = State.INIT_BLOCK;
                            } else {
                                byteBufBuffer.writeByte(i10);
                            }
                            break;
                        }
                        break;
                    case 9:
                        bzip2BlockDecompressor = this.blockDecompressor;
                        i3 = byteBuf.readerIndex();
                        if (!bzip2BlockDecompressor.decodeHuffmanData(this.huffmanStageDecoder)) {
                            return;
                        }
                        if (byteBuf.readerIndex() == i3) {
                            bzip2BitReader.refill();
                        }
                        byteBufBuffer = channelHandlerContext.alloc().buffer(bzip2BlockDecompressor.blockLength());
                        while (true) {
                            i10 = bzip2BlockDecompressor.read();
                            if (i10 < 0) {
                                int iCheckCRC4 = bzip2BlockDecompressor.checkCRC();
                                int i29 = this.streamCRC;
                                this.streamCRC = iCheckCRC4 ^ ((i29 >>> 31) | (i29 << 1));
                                list.add(byteBufBuffer);
                                this.currentState = State.INIT_BLOCK;
                            } else {
                                byteBufBuffer.writeByte(i10);
                            }
                            break;
                        }
                        break;
                    case 10:
                        byteBuf.skipBytes(byteBuf.readableBytes());
                        return;
                    default:
                        throw new IllegalStateException();
                }
            }
        }
    }

    public boolean isClosed() {
        return this.currentState == State.EOF;
    }
}
