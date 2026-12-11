package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class HpackHuffmanEncoder {
    private final int[] codes;
    private final EncodeProcessor encodeProcessor;
    private final EncodedLengthProcessor encodedLengthProcessor;
    private final byte[] lengths;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class EncodeProcessor implements ByteProcessor {
        private long current;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f32656n;
        ByteBuf out;

        private EncodeProcessor() {
        }

        public void end() {
            try {
                int i3 = this.f32656n;
                if (i3 > 0) {
                    long j = (this.current << (8 - i3)) | ((long) (255 >>> i3));
                    this.current = j;
                    this.out.writeByte((int) j);
                }
            } finally {
                this.out = null;
                this.current = 0L;
                this.f32656n = 0;
            }
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b10) {
            int i3 = b10 & 255;
            byte b11 = HpackHuffmanEncoder.this.lengths[i3];
            long j = this.current << b11;
            this.current = j;
            this.current = j | ((long) HpackHuffmanEncoder.this.codes[i3]);
            this.f32656n += b11;
            while (true) {
                int i10 = this.f32656n;
                if (i10 < 8) {
                    return true;
                }
                int i11 = i10 - 8;
                this.f32656n = i11;
                this.out.writeByte((int) (this.current >> i11));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public final class EncodedLengthProcessor implements ByteProcessor {
        private long len;

        private EncodedLengthProcessor() {
        }

        public int length() {
            return (int) ((this.len + 7) >> 3);
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b10) {
            this.len += (long) HpackHuffmanEncoder.this.lengths[b10 & 255];
            return true;
        }

        public void reset() {
            this.len = 0L;
        }
    }

    public HpackHuffmanEncoder() {
        this(HpackUtil.HUFFMAN_CODES, HpackUtil.HUFFMAN_CODE_LENGTHS);
    }

    private void encodeSlowPath(ByteBuf byteBuf, CharSequence charSequence) {
        long j = 0;
        int i3 = 0;
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            int iCharAt = charSequence.charAt(i10) & 255;
            int i11 = this.codes[iCharAt];
            byte b10 = this.lengths[iCharAt];
            j = (j << b10) | ((long) i11);
            i3 += b10;
            while (i3 >= 8) {
                i3 -= 8;
                byteBuf.writeByte((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            byteBuf.writeByte((int) ((j << (8 - i3)) | ((long) (255 >>> i3))));
        }
    }

    private int getEncodedLengthSlowPath(CharSequence charSequence) {
        long j = 0;
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            j += (long) this.lengths[charSequence.charAt(i3) & 255];
        }
        return (int) ((j + 7) >> 3);
    }

    public void encode(ByteBuf byteBuf, CharSequence charSequence) {
        ObjectUtil.checkNotNull(byteBuf, "out");
        if (!(charSequence instanceof AsciiString)) {
            encodeSlowPath(byteBuf, charSequence);
            return;
        }
        AsciiString asciiString = (AsciiString) charSequence;
        try {
            try {
                EncodeProcessor encodeProcessor = this.encodeProcessor;
                encodeProcessor.out = byteBuf;
                asciiString.forEachByte(encodeProcessor);
            } catch (Exception e10) {
                PlatformDependent.throwException(e10);
            }
        } finally {
            this.encodeProcessor.end();
        }
    }

    public int getEncodedLength(CharSequence charSequence) {
        if (!(charSequence instanceof AsciiString)) {
            return getEncodedLengthSlowPath(charSequence);
        }
        AsciiString asciiString = (AsciiString) charSequence;
        try {
            this.encodedLengthProcessor.reset();
            asciiString.forEachByte(this.encodedLengthProcessor);
            return this.encodedLengthProcessor.length();
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    private HpackHuffmanEncoder(int[] iArr, byte[] bArr) {
        this.encodedLengthProcessor = new EncodedLengthProcessor();
        this.encodeProcessor = new EncodeProcessor();
        this.codes = iArr;
        this.lengths = bArr;
    }
}
