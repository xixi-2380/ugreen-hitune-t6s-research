package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkDecoder;
import com.ning.compress.lzf.util.ChunkDecoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class LzfDecoder extends ByteToMessageDecoder {
    private static final short MAGIC_NUMBER = 23126;
    private int chunkLength;
    private State currentState;
    private ChunkDecoder decoder;
    private boolean isCompressed;
    private int originalLength;
    private BufferRecycler recycler;

    /* JADX INFO: renamed from: io.netty.handler.codec.compression.LzfDecoder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State = iArr;
            try {
                iArr[State.INIT_BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[State.INIT_ORIGINAL_LENGTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[State.DECOMPRESS_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[State.CORRUPTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum State {
        INIT_BLOCK,
        INIT_ORIGINAL_LENGTH,
        DECOMPRESS_DATA,
        CORRUPTED
    }

    public LzfDecoder() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008d A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:9:0x0017, B:13:0x0023, B:14:0x0028, B:34:0x0084, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00b4, B:46:0x00df, B:48:0x00e5, B:54:0x00fa, B:50:0x00ec, B:51:0x00f0, B:42:0x00a9, B:53:0x00f3, B:30:0x0073, B:33:0x007a, B:15:0x0029, B:18:0x0031, B:20:0x0039, B:23:0x0041, B:27:0x006a, B:24:0x0048, B:25:0x0063, B:26:0x0064, B:56:0x00ff, B:57:0x0106, B:45:0x00ca), top: B:60:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0093 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:9:0x0017, B:13:0x0023, B:14:0x0028, B:34:0x0084, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00b4, B:46:0x00df, B:48:0x00e5, B:54:0x00fa, B:50:0x00ec, B:51:0x00f0, B:42:0x00a9, B:53:0x00f3, B:30:0x0073, B:33:0x007a, B:15:0x0029, B:18:0x0031, B:20:0x0039, B:23:0x0041, B:27:0x006a, B:24:0x0048, B:25:0x0063, B:26:0x0064, B:56:0x00ff, B:57:0x0106, B:45:0x00ca), top: B:60:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009d A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:9:0x0017, B:13:0x0023, B:14:0x0028, B:34:0x0084, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00b4, B:46:0x00df, B:48:0x00e5, B:54:0x00fa, B:50:0x00ec, B:51:0x00f0, B:42:0x00a9, B:53:0x00f3, B:30:0x0073, B:33:0x007a, B:15:0x0029, B:18:0x0031, B:20:0x0039, B:23:0x0041, B:27:0x006a, B:24:0x0048, B:25:0x0063, B:26:0x0064, B:56:0x00ff, B:57:0x0106, B:45:0x00ca), top: B:60:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:9:0x0017, B:13:0x0023, B:14:0x0028, B:34:0x0084, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00b4, B:46:0x00df, B:48:0x00e5, B:54:0x00fa, B:50:0x00ec, B:51:0x00f0, B:42:0x00a9, B:53:0x00f3, B:30:0x0073, B:33:0x007a, B:15:0x0029, B:18:0x0031, B:20:0x0039, B:23:0x0041, B:27:0x006a, B:24:0x0048, B:25:0x0063, B:26:0x0064, B:56:0x00ff, B:57:0x0106, B:45:0x00ca), top: B:60:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:9:0x0017, B:13:0x0023, B:14:0x0028, B:34:0x0084, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00b4, B:46:0x00df, B:48:0x00e5, B:54:0x00fa, B:50:0x00ec, B:51:0x00f0, B:42:0x00a9, B:53:0x00f3, B:30:0x0073, B:33:0x007a, B:15:0x0029, B:18:0x0031, B:20:0x0039, B:23:0x0041, B:27:0x006a, B:24:0x0048, B:25:0x0063, B:26:0x0064, B:56:0x00ff, B:57:0x0106, B:45:0x00ca), top: B:60:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:9:0x0017, B:13:0x0023, B:14:0x0028, B:34:0x0084, B:37:0x008d, B:39:0x0093, B:41:0x009d, B:43:0x00b4, B:46:0x00df, B:48:0x00e5, B:54:0x00fa, B:50:0x00ec, B:51:0x00f0, B:42:0x00a9, B:53:0x00f3, B:30:0x0073, B:33:0x007a, B:15:0x0029, B:18:0x0031, B:20:0x0039, B:23:0x0041, B:27:0x006a, B:24:0x0048, B:25:0x0063, B:26:0x0064, B:56:0x00ff, B:57:0x0106, B:45:0x00ca), top: B:60:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i3;
        int i10;
        int i11;
        int iArrayOffset;
        byte[] bArrArray;
        ByteBuf byteBufHeapBuffer;
        try {
            int i12 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[this.currentState.ordinal()];
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            throw new IllegalStateException();
                        }
                        byteBuf.skipBytes(byteBuf.readableBytes());
                        return;
                    }
                }
                i3 = this.chunkLength;
                if (byteBuf.readableBytes() < i3) {
                    return;
                }
                i10 = this.originalLength;
                if (this.isCompressed) {
                    i11 = byteBuf.readerIndex();
                    if (byteBuf.hasArray()) {
                        bArrArray = byteBuf.array();
                        iArrayOffset = i11 + byteBuf.arrayOffset();
                    } else {
                        byte[] bArrAllocInputBuffer = this.recycler.allocInputBuffer(i3);
                        byteBuf.getBytes(i11, bArrAllocInputBuffer, 0, i3);
                        iArrayOffset = 0;
                        bArrArray = bArrAllocInputBuffer;
                    }
                    byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i10, i10);
                    byte[] bArrArray2 = byteBufHeapBuffer.array();
                    int iArrayOffset2 = byteBufHeapBuffer.arrayOffset() + byteBufHeapBuffer.writerIndex();
                    try {
                        this.decoder.decodeChunk(bArrArray, iArrayOffset, bArrArray2, iArrayOffset2, iArrayOffset2 + i10);
                        byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i10);
                        list.add(byteBufHeapBuffer);
                        byteBuf.skipBytes(i3);
                        if (!byteBuf.hasArray()) {
                            this.recycler.releaseInputBuffer(bArrArray);
                        }
                    } catch (Throwable th) {
                        byteBufHeapBuffer.release();
                        throw th;
                    }
                } else if (i3 > 0) {
                    list.add(byteBuf.readRetainedSlice(i3));
                }
                this.currentState = State.INIT_BLOCK;
            }
            if (byteBuf.readableBytes() < 5) {
                return;
            }
            if (byteBuf.readUnsignedShort() != 23126) {
                throw new DecompressionException("unexpected block identifier");
            }
            byte b10 = byteBuf.readByte();
            if (b10 == 0) {
                this.isCompressed = false;
                this.currentState = State.DECOMPRESS_DATA;
            } else {
                if (b10 != 1) {
                    throw new DecompressionException(String.format("unknown type of chunk: %d (expected: %d or %d)", Integer.valueOf(b10), 0, 1));
                }
                this.isCompressed = true;
                this.currentState = State.INIT_ORIGINAL_LENGTH;
            }
            this.chunkLength = byteBuf.readUnsignedShort();
            if (b10 != 1) {
                return;
            }
            if (byteBuf.readableBytes() < 2) {
                return;
            }
            this.originalLength = byteBuf.readUnsignedShort();
            this.currentState = State.DECOMPRESS_DATA;
            i3 = this.chunkLength;
            if (byteBuf.readableBytes() < i3) {
                return;
            }
            i10 = this.originalLength;
            if (this.isCompressed) {
                i11 = byteBuf.readerIndex();
                if (byteBuf.hasArray()) {
                    bArrArray = byteBuf.array();
                    iArrayOffset = i11 + byteBuf.arrayOffset();
                } else {
                    byte[] bArrAllocInputBuffer2 = this.recycler.allocInputBuffer(i3);
                    byteBuf.getBytes(i11, bArrAllocInputBuffer2, 0, i3);
                    iArrayOffset = 0;
                    bArrArray = bArrAllocInputBuffer2;
                }
                byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i10, i10);
                byte[] bArrArray3 = byteBufHeapBuffer.array();
                int iArrayOffset3 = byteBufHeapBuffer.arrayOffset() + byteBufHeapBuffer.writerIndex();
                this.decoder.decodeChunk(bArrArray, iArrayOffset, bArrArray3, iArrayOffset3, iArrayOffset3 + i10);
                byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i10);
                list.add(byteBufHeapBuffer);
                byteBuf.skipBytes(i3);
                if (!byteBuf.hasArray()) {
                    this.recycler.releaseInputBuffer(bArrArray);
                }
            } else if (i3 > 0) {
                list.add(byteBuf.readRetainedSlice(i3));
            }
            this.currentState = State.INIT_BLOCK;
        } catch (Exception e10) {
            this.currentState = State.CORRUPTED;
            this.decoder = null;
            this.recycler = null;
            throw e10;
        }
    }

    public LzfDecoder(boolean z10) {
        this.currentState = State.INIT_BLOCK;
        this.decoder = z10 ? ChunkDecoderFactory.safeInstance() : ChunkDecoderFactory.optimalInstance();
        this.recycler = BufferRecycler.instance();
    }
}
