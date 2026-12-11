package io.netty.handler.codec.compression;

import androidx.appcompat.widget.d1;
import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkEncoder;
import com.ning.compress.lzf.LZFEncoder;
import com.ning.compress.lzf.util.ChunkEncoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class LzfEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final int MIN_BLOCK_TO_COMPRESS = 16;
    private final ChunkEncoder encoder;
    private final BufferRecycler recycler;

    public LzfEncoder() {
        this(false, 65535);
    }

    public LzfEncoder(boolean z10) {
        this(z10, 65535);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        byte[] bArrAllocInputBuffer;
        int iArrayOffset;
        int i3 = byteBuf.readableBytes();
        int i10 = byteBuf.readerIndex();
        if (byteBuf.hasArray()) {
            bArrAllocInputBuffer = byteBuf.array();
            iArrayOffset = byteBuf.arrayOffset() + i10;
        } else {
            bArrAllocInputBuffer = this.recycler.allocInputBuffer(i3);
            iArrayOffset = 0;
            byteBuf.getBytes(i10, bArrAllocInputBuffer, 0, i3);
        }
        int i11 = iArrayOffset;
        byte[] bArr = bArrAllocInputBuffer;
        byteBuf2.ensureWritable(LZFEncoder.estimateMaxWorkspaceSize(i3));
        byte[] bArrArray = byteBuf2.array();
        int iWriterIndex = byteBuf2.writerIndex() + byteBuf2.arrayOffset();
        byteBuf2.writerIndex(byteBuf2.writerIndex() + (LZFEncoder.appendEncoded(this.encoder, bArr, i11, i3, bArrArray, iWriterIndex) - iWriterIndex));
        byteBuf.skipBytes(i3);
        if (byteBuf.hasArray()) {
            return;
        }
        this.recycler.releaseInputBuffer(bArr);
    }

    public LzfEncoder(int i3) {
        this(false, i3);
    }

    public LzfEncoder(boolean z10, int i3) {
        ChunkEncoder chunkEncoderOptimalNonAllocatingInstance;
        super(false);
        if (i3 >= 16 && i3 <= 65535) {
            if (z10) {
                chunkEncoderOptimalNonAllocatingInstance = ChunkEncoderFactory.safeNonAllocatingInstance(i3);
            } else {
                chunkEncoderOptimalNonAllocatingInstance = ChunkEncoderFactory.optimalNonAllocatingInstance(i3);
            }
            this.encoder = chunkEncoderOptimalNonAllocatingInstance;
            this.recycler = BufferRecycler.instance();
            return;
        }
        throw new IllegalArgumentException(d1.m(i3, "totalLength: ", " (expected: 16-65535)"));
    }
}
