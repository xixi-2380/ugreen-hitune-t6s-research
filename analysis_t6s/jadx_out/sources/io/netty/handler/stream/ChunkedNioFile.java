package io.netty.handler.stream;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class ChunkedNioFile implements ChunkedInput<ByteBuf> {
    private final int chunkSize;
    private final long endOffset;
    private final FileChannel in;
    private long offset;
    private final long startOffset;

    public ChunkedNioFile(File file) throws IOException {
        this(new FileInputStream(file).getChannel());
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public void close() throws Exception {
        this.in.close();
    }

    public long currentOffset() {
        return this.offset;
    }

    public long endOffset() {
        return this.endOffset;
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public boolean isEndOfInput() throws Exception {
        return this.offset >= this.endOffset || !this.in.isOpen();
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public long length() {
        return this.endOffset - this.startOffset;
    }

    @Override // io.netty.handler.stream.ChunkedInput
    public long progress() {
        return this.offset - this.startOffset;
    }

    public long startOffset() {
        return this.startOffset;
    }

    public ChunkedNioFile(File file, int i3) throws IOException {
        this(new FileInputStream(file).getChannel(), i3);
    }

    public ChunkedNioFile(FileChannel fileChannel) throws IOException {
        this(fileChannel, 8192);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.stream.ChunkedInput
    @Deprecated
    public ByteBuf readChunk(ChannelHandlerContext channelHandlerContext) throws Exception {
        return readChunk(channelHandlerContext.alloc());
    }

    public ChunkedNioFile(FileChannel fileChannel, int i3) throws IOException {
        this(fileChannel, 0L, fileChannel.size(), i3);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.stream.ChunkedInput
    public ByteBuf readChunk(ByteBufAllocator byteBufAllocator) throws Exception {
        long j = this.offset;
        long j2 = this.endOffset;
        if (j >= j2) {
            return null;
        }
        int iMin = (int) Math.min(this.chunkSize, j2 - j);
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(iMin);
        int i3 = 0;
        do {
            try {
                int iWriteBytes = byteBufBuffer.writeBytes(this.in, iMin - i3);
                if (iWriteBytes < 0) {
                    break;
                }
                i3 += iWriteBytes;
            } catch (Throwable th) {
                byteBufBuffer.release();
                throw th;
            }
        } while (i3 != iMin);
        this.offset += (long) i3;
        return byteBufBuffer;
    }

    public ChunkedNioFile(FileChannel fileChannel, long j, long j2, int i3) throws IOException {
        if (fileChannel == null) {
            throw new NullPointerException("in");
        }
        if (j < 0) {
            throw new IllegalArgumentException(o.j(j, "offset: ", " (expected: 0 or greater)"));
        }
        if (j2 < 0) {
            throw new IllegalArgumentException(o.j(j2, "length: ", " (expected: 0 or greater)"));
        }
        if (i3 > 0) {
            if (j != 0) {
                fileChannel.position(j);
            }
            this.in = fileChannel;
            this.chunkSize = i3;
            this.startOffset = j;
            this.offset = j;
            this.endOffset = j + j2;
            return;
        }
        throw new IllegalArgumentException(d1.m(i3, "chunkSize: ", " (expected: a positive integer)"));
    }
}
