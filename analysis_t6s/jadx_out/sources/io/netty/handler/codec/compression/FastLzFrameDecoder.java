package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.internal.EmptyArrays;
import java.util.List;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class FastLzFrameDecoder extends ByteToMessageDecoder {
    private final Checksum checksum;
    private int chunkLength;
    private int currentChecksum;
    private State currentState;
    private boolean hasChecksum;
    private boolean isCompressed;
    private int originalLength;

    /* JADX INFO: renamed from: io.netty.handler.codec.compression.FastLzFrameDecoder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State = iArr;
            try {
                iArr[State.INIT_BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[State.INIT_BLOCK_PARAMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[State.DECOMPRESS_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[State.CORRUPTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum State {
        INIT_BLOCK,
        INIT_BLOCK_PARAMS,
        DECOMPRESS_DATA,
        CORRUPTED
    }

    public FastLzFrameDecoder() {
        this(false);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0091 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:8:0x0017, B:12:0x0023, B:13:0x0028, B:46:0x0088, B:49:0x0091, B:51:0x0099, B:83:0x0141, B:84:0x0144, B:53:0x00b1, B:28:0x0054, B:32:0x005f, B:36:0x0066, B:40:0x006c, B:42:0x0072, B:44:0x007e, B:45:0x0082, B:14:0x0029, B:17:0x0031, B:19:0x003a, B:23:0x0045, B:27:0x004e, B:85:0x0145, B:86:0x014c, B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:89:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0099 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:8:0x0017, B:12:0x0023, B:13:0x0028, B:46:0x0088, B:49:0x0091, B:51:0x0099, B:83:0x0141, B:84:0x0144, B:53:0x00b1, B:28:0x0054, B:32:0x005f, B:36:0x0066, B:40:0x006c, B:42:0x0072, B:44:0x007e, B:45:0x0082, B:14:0x0029, B:17:0x0031, B:19:0x003a, B:23:0x0045, B:27:0x004e, B:85:0x0145, B:86:0x014c, B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:89:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b1 A[Catch: Exception -> 0x001f, TRY_LEAVE, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:8:0x0017, B:12:0x0023, B:13:0x0028, B:46:0x0088, B:49:0x0091, B:51:0x0099, B:83:0x0141, B:84:0x0144, B:53:0x00b1, B:28:0x0054, B:32:0x005f, B:36:0x0066, B:40:0x006c, B:42:0x0072, B:44:0x007e, B:45:0x0082, B:14:0x0029, B:17:0x0031, B:19:0x003a, B:23:0x0045, B:27:0x004e, B:85:0x0145, B:86:0x014c, B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:89:0x0000, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:90:0x00b6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c0 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:90:0x00b6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:90:0x00b6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:90:0x00b6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:90:0x00b6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x010f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0110 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:90:0x00b6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x012c A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:55:0x00b6, B:57:0x00ba, B:59:0x00c0, B:64:0x00d6, B:70:0x00f8, B:73:0x0100, B:76:0x0110, B:77:0x0129, B:79:0x012c, B:80:0x0137, B:67:0x00dd, B:68:0x00f4, B:63:0x00d0, B:69:0x00f5), top: B:90:0x00b6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i3;
        int i10;
        int i11;
        byte[] bArrArray;
        ByteBuf byteBufHeapBuffer;
        int iArrayOffset;
        byte[] bArr;
        Checksum checksum;
        int value;
        byte[] bArrArray2;
        int iDecompress;
        try {
            int i12 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[this.currentState.ordinal()];
            int i13 = 4;
            boolean z10 = true;
            int iArrayOffset2 = 0;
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
                i10 = byteBuf.readerIndex();
                i11 = this.originalLength;
                if (i11 != 0) {
                    byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i11, i11);
                    bArrArray = byteBufHeapBuffer.array();
                    iArrayOffset = byteBufHeapBuffer.arrayOffset() + byteBufHeapBuffer.writerIndex();
                } else {
                    bArrArray = EmptyArrays.EMPTY_BYTES;
                    byteBufHeapBuffer = null;
                    iArrayOffset = 0;
                }
                bArr = bArrArray;
                try {
                    if (this.isCompressed) {
                        if (byteBuf.hasArray()) {
                            bArrArray2 = byteBuf.array();
                            iArrayOffset2 = byteBuf.arrayOffset() + i10;
                        } else {
                            bArrArray2 = new byte[i3];
                            byteBuf.getBytes(i10, bArrArray2);
                        }
                        iDecompress = FastLz.decompress(bArrArray2, iArrayOffset2, i3, bArr, iArrayOffset, i11);
                        if (i11 == iDecompress) {
                            throw new DecompressionException(String.format("stream corrupted: originalLength(%d) and actual length(%d) mismatch", Integer.valueOf(i11), Integer.valueOf(iDecompress)));
                        }
                    } else {
                        byteBuf.getBytes(i10, bArr, iArrayOffset, i3);
                    }
                    checksum = this.checksum;
                    if (this.hasChecksum && checksum != null) {
                        checksum.reset();
                        checksum.update(bArr, iArrayOffset, i11);
                        value = (int) checksum.getValue();
                        if (value == this.currentChecksum) {
                            throw new DecompressionException(String.format("stream corrupted: mismatching checksum: %d (expected: %d)", Integer.valueOf(value), Integer.valueOf(this.currentChecksum)));
                        }
                    }
                    if (byteBufHeapBuffer != null) {
                        byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i11);
                        list.add(byteBufHeapBuffer);
                    }
                    byteBuf.skipBytes(i3);
                    this.currentState = State.INIT_BLOCK;
                } catch (Throwable th) {
                    if (byteBufHeapBuffer == null) {
                        throw th;
                    }
                    byteBufHeapBuffer.release();
                    throw th;
                }
            }
            if (byteBuf.readableBytes() < 4) {
                return;
            }
            if (byteBuf.readUnsignedMedium() != 4607066) {
                throw new DecompressionException("unexpected block identifier");
            }
            byte b10 = byteBuf.readByte();
            this.isCompressed = (b10 & 1) == 1;
            if ((b10 & 16) != 16) {
                z10 = false;
            }
            this.hasChecksum = z10;
            this.currentState = State.INIT_BLOCK_PARAMS;
            int i14 = byteBuf.readableBytes();
            int i15 = 2 + (this.isCompressed ? 2 : 0);
            boolean z11 = this.hasChecksum;
            if (!z11) {
                i13 = 0;
            }
            if (i14 < i15 + i13) {
                return;
            }
            this.currentChecksum = z11 ? byteBuf.readInt() : 0;
            int unsignedShort = byteBuf.readUnsignedShort();
            this.chunkLength = unsignedShort;
            if (this.isCompressed) {
                unsignedShort = byteBuf.readUnsignedShort();
            }
            this.originalLength = unsignedShort;
            this.currentState = State.DECOMPRESS_DATA;
            i3 = this.chunkLength;
            if (byteBuf.readableBytes() < i3) {
                return;
            }
            i10 = byteBuf.readerIndex();
            i11 = this.originalLength;
            if (i11 != 0) {
                byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i11, i11);
                bArrArray = byteBufHeapBuffer.array();
                iArrayOffset = byteBufHeapBuffer.arrayOffset() + byteBufHeapBuffer.writerIndex();
            } else {
                bArrArray = EmptyArrays.EMPTY_BYTES;
                byteBufHeapBuffer = null;
                iArrayOffset = 0;
            }
            bArr = bArrArray;
            if (this.isCompressed) {
                if (byteBuf.hasArray()) {
                    bArrArray2 = byteBuf.array();
                    iArrayOffset2 = byteBuf.arrayOffset() + i10;
                } else {
                    bArrArray2 = new byte[i3];
                    byteBuf.getBytes(i10, bArrArray2);
                }
                iDecompress = FastLz.decompress(bArrArray2, iArrayOffset2, i3, bArr, iArrayOffset, i11);
                if (i11 == iDecompress) {
                    throw new DecompressionException(String.format("stream corrupted: originalLength(%d) and actual length(%d) mismatch", Integer.valueOf(i11), Integer.valueOf(iDecompress)));
                }
            } else {
                byteBuf.getBytes(i10, bArr, iArrayOffset, i3);
            }
            checksum = this.checksum;
            if (this.hasChecksum) {
                checksum.reset();
                checksum.update(bArr, iArrayOffset, i11);
                value = (int) checksum.getValue();
                if (value == this.currentChecksum) {
                    throw new DecompressionException(String.format("stream corrupted: mismatching checksum: %d (expected: %d)", Integer.valueOf(value), Integer.valueOf(this.currentChecksum)));
                }
            }
            if (byteBufHeapBuffer != null) {
                byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i11);
                list.add(byteBufHeapBuffer);
            }
            byteBuf.skipBytes(i3);
            this.currentState = State.INIT_BLOCK;
        } catch (Exception e10) {
            this.currentState = State.CORRUPTED;
            throw e10;
        }
    }

    public FastLzFrameDecoder(boolean z10) {
        this(z10 ? new Adler32() : null);
    }

    public FastLzFrameDecoder(Checksum checksum) {
        this.currentState = State.INIT_BLOCK;
        this.checksum = checksum;
    }
}
