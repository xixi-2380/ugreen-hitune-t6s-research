package io.netty.handler.codec.spdy;

import androidx.appcompat.widget.d1;
import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.compression.CompressionException;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
class SpdyHeaderBlockJZlibEncoder extends SpdyHeaderBlockRawEncoder {
    private boolean finished;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Deflater f32670z;

    public SpdyHeaderBlockJZlibEncoder(SpdyVersion spdyVersion, int i3, int i10, int i11) {
        super(spdyVersion);
        Deflater deflater = new Deflater();
        this.f32670z = deflater;
        if (i3 < 0 || i3 > 9) {
            throw new IllegalArgumentException(d1.m(i3, "compressionLevel: ", " (expected: 0-9)"));
        }
        if (i10 < 9 || i10 > 15) {
            throw new IllegalArgumentException(d1.m(i10, "windowBits: ", " (expected: 9-15)"));
        }
        if (i11 < 1 || i11 > 9) {
            throw new IllegalArgumentException(d1.m(i11, "memLevel: ", " (expected: 1-9)"));
        }
        int iDeflateInit = deflater.deflateInit(i3, i10, i11, JZlib.W_ZLIB);
        if (iDeflateInit != 0) {
            throw new CompressionException(B.b(iDeflateInit, "failed to initialize an SPDY header block deflater: "));
        }
        byte[] bArr = SpdyCodecUtil.SPDY_DICT;
        int iDeflateSetDictionary = deflater.deflateSetDictionary(bArr, bArr.length);
        if (iDeflateSetDictionary != 0) {
            throw new CompressionException(B.b(iDeflateSetDictionary, "failed to set the SPDY dictionary: "));
        }
    }

    private ByteBuf encode(ByteBufAllocator byteBufAllocator) throws Throwable {
        ByteBuf byteBufHeapBuffer;
        try {
            int i3 = this.f32670z.next_in_index;
            int i10 = this.f32670z.next_out_index;
            int iCeil = ((int) Math.ceil(((double) this.f32670z.next_in.length) * 1.001d)) + 12;
            byteBufHeapBuffer = byteBufAllocator.heapBuffer(iCeil);
            try {
                this.f32670z.next_out = byteBufHeapBuffer.array();
                this.f32670z.next_out_index = byteBufHeapBuffer.arrayOffset() + byteBufHeapBuffer.writerIndex();
                this.f32670z.avail_out = iCeil;
                try {
                    int iDeflate = this.f32670z.deflate(2);
                    byteBufHeapBuffer.skipBytes(this.f32670z.next_in_index - i3);
                    if (iDeflate != 0) {
                        throw new CompressionException("compression failure: " + iDeflate);
                    }
                    int i11 = this.f32670z.next_out_index - i10;
                    if (i11 > 0) {
                        byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i11);
                    }
                    this.f32670z.next_in = null;
                    this.f32670z.next_out = null;
                    return byteBufHeapBuffer;
                } catch (Throwable th) {
                    byteBufHeapBuffer.skipBytes(this.f32670z.next_in_index - i3);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                this.f32670z.next_in = null;
                this.f32670z.next_out = null;
                if (byteBufHeapBuffer != null) {
                    byteBufHeapBuffer.release();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            byteBufHeapBuffer = null;
        }
    }

    private void setInput(ByteBuf byteBuf) {
        byte[] bArrArray;
        int iArrayOffset;
        int i3 = byteBuf.readableBytes();
        if (byteBuf.hasArray()) {
            bArrArray = byteBuf.array();
            iArrayOffset = byteBuf.readerIndex() + byteBuf.arrayOffset();
        } else {
            bArrArray = new byte[i3];
            byteBuf.getBytes(byteBuf.readerIndex(), bArrArray);
            iArrayOffset = 0;
        }
        this.f32670z.next_in = bArrArray;
        this.f32670z.next_in_index = iArrayOffset;
        this.f32670z.avail_in = i3;
    }

    @Override // io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder, io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder
    public void end() {
        if (this.finished) {
            return;
        }
        this.finished = true;
        this.f32670z.deflateEnd();
        this.f32670z.next_in = null;
        this.f32670z.next_out = null;
    }

    @Override // io.netty.handler.codec.spdy.SpdyHeaderBlockRawEncoder, io.netty.handler.codec.spdy.SpdyHeaderBlockEncoder
    public ByteBuf encode(ByteBufAllocator byteBufAllocator, SpdyHeadersFrame spdyHeadersFrame) throws Exception {
        if (spdyHeadersFrame != null) {
            if (this.finished) {
                return Unpooled.EMPTY_BUFFER;
            }
            ByteBuf byteBufEncode = super.encode(byteBufAllocator, spdyHeadersFrame);
            try {
                if (!byteBufEncode.isReadable()) {
                    return Unpooled.EMPTY_BUFFER;
                }
                setInput(byteBufEncode);
                return encode(byteBufAllocator);
            } finally {
                byteBufEncode.release();
            }
        }
        throw new IllegalArgumentException("frame");
    }
}
