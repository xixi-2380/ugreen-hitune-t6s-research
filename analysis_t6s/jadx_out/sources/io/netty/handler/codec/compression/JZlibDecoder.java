package io.netty.handler.codec.compression;

import com.jcraft.jzlib.Inflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class JZlibDecoder extends ZlibDecoder {
    private byte[] dictionary;
    private volatile boolean finished;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Inflater f32648z;

    public JZlibDecoder() {
        this(ZlibWrapper.ZLIB);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (this.finished) {
            byteBuf.skipBytes(byteBuf.readableBytes());
            return;
        }
        int i3 = byteBuf.readableBytes();
        if (i3 == 0) {
            return;
        }
        try {
            this.f32648z.avail_in = i3;
            if (byteBuf.hasArray()) {
                this.f32648z.next_in = byteBuf.array();
                this.f32648z.next_in_index = byteBuf.arrayOffset() + byteBuf.readerIndex();
            } else {
                byte[] bArr = new byte[i3];
                byteBuf.getBytes(byteBuf.readerIndex(), bArr);
                this.f32648z.next_in = bArr;
                this.f32648z.next_in_index = 0;
            }
            int i10 = this.f32648z.next_in_index;
            ByteBuf byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i3 << 1);
            while (true) {
                try {
                    byteBufHeapBuffer.ensureWritable(this.f32648z.avail_in << 1);
                    this.f32648z.avail_out = byteBufHeapBuffer.writableBytes();
                    this.f32648z.next_out = byteBufHeapBuffer.array();
                    this.f32648z.next_out_index = byteBufHeapBuffer.arrayOffset() + byteBufHeapBuffer.writerIndex();
                    int i11 = this.f32648z.next_out_index;
                    int iInflate = this.f32648z.inflate(2);
                    int i12 = this.f32648z.next_out_index - i11;
                    if (i12 > 0) {
                        byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i12);
                    }
                    if (iInflate != -5) {
                        if (iInflate != 0) {
                            if (iInflate == 1) {
                                this.finished = true;
                                this.f32648z.inflateEnd();
                                break;
                            } else if (iInflate != 2) {
                                ZlibUtil.fail(this.f32648z, "decompression failure", iInflate);
                            } else {
                                byte[] bArr2 = this.dictionary;
                                if (bArr2 == null) {
                                    ZlibUtil.fail(this.f32648z, "decompression failure", iInflate);
                                } else {
                                    int iInflateSetDictionary = this.f32648z.inflateSetDictionary(bArr2, bArr2.length);
                                    if (iInflateSetDictionary != 0) {
                                        ZlibUtil.fail(this.f32648z, "failed to set the dictionary", iInflateSetDictionary);
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    } else if (this.f32648z.avail_in <= 0) {
                        break;
                    }
                } catch (Throwable th) {
                    byteBuf.skipBytes(this.f32648z.next_in_index - i10);
                    if (byteBufHeapBuffer.isReadable()) {
                        list.add(byteBufHeapBuffer);
                    } else {
                        byteBufHeapBuffer.release();
                    }
                    throw th;
                }
            }
            byteBuf.skipBytes(this.f32648z.next_in_index - i10);
            if (byteBufHeapBuffer.isReadable()) {
                list.add(byteBufHeapBuffer);
            } else {
                byteBufHeapBuffer.release();
            }
            this.f32648z.next_in = null;
            this.f32648z.next_out = null;
        } catch (Throwable th2) {
            this.f32648z.next_in = null;
            this.f32648z.next_out = null;
            throw th2;
        }
    }

    @Override // io.netty.handler.codec.compression.ZlibDecoder
    public boolean isClosed() {
        return this.finished;
    }

    public JZlibDecoder(ZlibWrapper zlibWrapper) {
        Inflater inflater = new Inflater();
        this.f32648z = inflater;
        if (zlibWrapper == null) {
            throw new NullPointerException("wrapper");
        }
        int iInit = inflater.init(ZlibUtil.convertWrapperType(zlibWrapper));
        if (iInit != 0) {
            ZlibUtil.fail(inflater, "initialization failure", iInit);
        }
    }

    public JZlibDecoder(byte[] bArr) {
        Inflater inflater = new Inflater();
        this.f32648z = inflater;
        if (bArr != null) {
            this.dictionary = bArr;
            int iInflateInit = inflater.inflateInit(JZlib.W_ZLIB);
            if (iInflateInit != 0) {
                ZlibUtil.fail(inflater, "initialization failure", iInflateInit);
                return;
            }
            return;
        }
        throw new NullPointerException("dictionary");
    }
}
