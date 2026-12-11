package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class HpackHuffmanDecoder {
    private static final Http2Exception EOS_DECODED;
    private static final Http2Exception INVALID_PADDING;
    private static final Node ROOT;
    private final DecoderProcessor processor;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class DecoderProcessor implements ByteProcessor {
        private byte[] bytes;
        private int current;
        private int currentBits;
        private int index;
        private final int initialCapacity;
        private Node node;
        private int symbolBits;

        public DecoderProcessor(int i3) {
            this.initialCapacity = ObjectUtil.checkPositive(i3, "initialCapacity");
        }

        private void append(int i3) {
            byte[] bArr = this.bytes;
            if (bArr.length == this.index) {
                byte[] bArr2 = new byte[bArr.length >= 1024 ? bArr.length + this.initialCapacity : bArr.length << 1];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.bytes = bArr2;
            }
            byte[] bArr3 = this.bytes;
            int i10 = this.index;
            this.index = i10 + 1;
            bArr3[i10] = (byte) i3;
        }

        public AsciiString end() throws Http2Exception {
            while (this.currentBits > 0) {
                Node node = this.node.children[(this.current << (8 - this.currentBits)) & 255];
                this.node = node;
                if (!node.isTerminal() || this.node.bits > this.currentBits) {
                    break;
                }
                if (this.node.symbol == 256) {
                    throw HpackHuffmanDecoder.EOS_DECODED;
                }
                this.currentBits -= this.node.bits;
                append(this.node.symbol);
                this.node = HpackHuffmanDecoder.ROOT;
                this.symbolBits = this.currentBits;
            }
            int i3 = this.symbolBits;
            int i10 = (1 << i3) - 1;
            if (i3 > 7 || (this.current & i10) != i10) {
                throw HpackHuffmanDecoder.INVALID_PADDING;
            }
            return new AsciiString(this.bytes, 0, this.index, false);
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b10) throws Http2Exception {
            this.current = (b10 & 255) | (this.current << 8);
            this.currentBits += 8;
            this.symbolBits += 8;
            do {
                Node[] nodeArr = this.node.children;
                int i3 = this.current;
                int i10 = this.currentBits;
                Node node = nodeArr[(i3 >>> (i10 - 8)) & 255];
                this.node = node;
                this.currentBits = i10 - node.bits;
                if (this.node.isTerminal()) {
                    if (this.node.symbol == 256) {
                        throw HpackHuffmanDecoder.EOS_DECODED;
                    }
                    append(this.node.symbol);
                    this.node = HpackHuffmanDecoder.ROOT;
                    this.symbolBits = this.currentBits;
                }
            } while (this.currentBits >= 8);
            return true;
        }

        public void reset() {
            this.node = HpackHuffmanDecoder.ROOT;
            this.current = 0;
            this.currentBits = 0;
            this.symbolBits = 0;
            this.bytes = new byte[this.initialCapacity];
            this.index = 0;
        }
    }

    static {
        Http2Error http2Error = Http2Error.COMPRESSION_ERROR;
        EOS_DECODED = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - EOS Decoded", new Object[0]), HpackHuffmanDecoder.class, "decode(..)");
        INVALID_PADDING = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - Invalid Padding", new Object[0]), HpackHuffmanDecoder.class, "decode(..)");
        ROOT = buildTree(HpackUtil.HUFFMAN_CODES, HpackUtil.HUFFMAN_CODE_LENGTHS);
    }

    public HpackHuffmanDecoder(int i3) {
        this.processor = new DecoderProcessor(i3);
    }

    private static Node buildTree(int[] iArr, byte[] bArr) {
        Node node = new Node();
        for (int i3 = 0; i3 < iArr.length; i3++) {
            insert(node, i3, iArr[i3], bArr[i3]);
        }
        return node;
    }

    private static void insert(Node node, int i3, int i10, byte b10) {
        while (b10 > 8) {
            if (node.isTerminal()) {
                throw new IllegalStateException("invalid Huffman code: prefix not unique");
            }
            b10 = (byte) (b10 - 8);
            int i11 = (i10 >>> b10) & 255;
            if (node.children[i11] == null) {
                node.children[i11] = new Node();
            }
            node = node.children[i11];
        }
        Node node2 = new Node(i3, b10);
        int i12 = 8 - b10;
        int i13 = (i10 << i12) & 255;
        int i14 = 1 << i12;
        for (int i15 = i13; i15 < i13 + i14; i15++) {
            node.children[i15] = node2;
        }
    }

    public AsciiString decode(ByteBuf byteBuf, int i3) throws Http2Exception {
        this.processor.reset();
        byteBuf.forEachByte(byteBuf.readerIndex(), i3, this.processor);
        byteBuf.skipBytes(i3);
        return this.processor.end();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class Node {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final int bits;
        private final Node[] children;
        private final int symbol;

        public Node() {
            this.symbol = 0;
            this.bits = 8;
            this.children = new Node[256];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isTerminal() {
            return this.children == null;
        }

        public Node(int i3, int i10) {
            this.symbol = i3;
            this.bits = i10;
            this.children = null;
        }
    }
}
