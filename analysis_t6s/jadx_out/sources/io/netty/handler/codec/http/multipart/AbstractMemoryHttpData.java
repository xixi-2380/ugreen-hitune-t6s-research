package io.netty.handler.codec.http.multipart;

import androidx.compose.foundation.text.o;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractMemoryHttpData extends AbstractHttpData {
    private ByteBuf byteBuf;
    private int chunkPosition;

    public AbstractMemoryHttpData(String str, Charset charset, long j) {
        super(str, charset, j);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void addContent(ByteBuf byteBuf, boolean z10) throws Throwable {
        if (byteBuf != null) {
            long j = byteBuf.readableBytes();
            checkSize(this.size + j);
            long j2 = this.definedSize;
            if (j2 > 0 && j2 < this.size + j) {
                throw new IOException("Out of size: " + (this.size + j) + " > " + this.definedSize);
            }
            this.size += j;
            ByteBuf byteBuf2 = this.byteBuf;
            if (byteBuf2 == null) {
                this.byteBuf = byteBuf;
            } else if (byteBuf2 instanceof CompositeByteBuf) {
                ((CompositeByteBuf) byteBuf2).addComponent(true, byteBuf);
            } else {
                CompositeByteBuf compositeByteBufCompositeBuffer = Unpooled.compositeBuffer(Integer.MAX_VALUE);
                compositeByteBufCompositeBuffer.addComponents(true, this.byteBuf, byteBuf);
                this.byteBuf = compositeByteBufCompositeBuffer;
            }
        }
        if (z10) {
            setCompleted();
        } else if (byteBuf == null) {
            throw new NullPointerException("buffer");
        }
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void delete() {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf != null) {
            byteBuf.release();
            this.byteBuf = null;
        }
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public byte[] get() {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf == null) {
            return Unpooled.EMPTY_BUFFER.array();
        }
        byte[] bArr = new byte[byteBuf.readableBytes()];
        ByteBuf byteBuf2 = this.byteBuf;
        byteBuf2.getBytes(byteBuf2.readerIndex(), bArr);
        return bArr;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getByteBuf() {
        return this.byteBuf;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getChunk(int i3) throws IOException {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf == null || i3 == 0 || byteBuf.readableBytes() == 0) {
            this.chunkPosition = 0;
            return Unpooled.EMPTY_BUFFER;
        }
        int i10 = this.byteBuf.readableBytes();
        int i11 = this.chunkPosition;
        int i12 = i10 - i11;
        if (i12 == 0) {
            this.chunkPosition = 0;
            return Unpooled.EMPTY_BUFFER;
        }
        if (i12 < i3) {
            i3 = i12;
        }
        ByteBuf byteBufRetainedSlice = this.byteBuf.retainedSlice(i11, i3);
        this.chunkPosition += i3;
        return byteBufRetainedSlice;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public File getFile() throws IOException {
        throw new IOException("Not represented by a file");
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString() {
        return getString(HttpConstants.DEFAULT_CHARSET);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean isInMemory() {
        return true;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean renameTo(File file) throws IOException {
        int iWrite;
        if (file == null) {
            throw new NullPointerException("dest");
        }
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf == null) {
            if (file.createNewFile()) {
                return true;
            }
            throw new IOException("file exists already: " + file);
        }
        int i3 = byteBuf.readableBytes();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        FileChannel channel = fileOutputStream.getChannel();
        if (this.byteBuf.nioBufferCount() == 1) {
            ByteBuffer byteBufferNioBuffer = this.byteBuf.nioBuffer();
            iWrite = 0;
            while (iWrite < i3) {
                iWrite += channel.write(byteBufferNioBuffer);
            }
        } else {
            ByteBuffer[] byteBufferArrNioBuffers = this.byteBuf.nioBuffers();
            iWrite = 0;
            while (iWrite < i3) {
                iWrite = (int) (((long) iWrite) + channel.write(byteBufferArrNioBuffers));
            }
        }
        channel.force(false);
        channel.close();
        fileOutputStream.close();
        return iWrite == i3;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(ByteBuf byteBuf) throws IOException {
        if (byteBuf == null) {
            throw new NullPointerException("buffer");
        }
        long j = byteBuf.readableBytes();
        checkSize(j);
        long j2 = this.definedSize;
        if (j2 > 0 && j2 < j) {
            StringBuilder sbV = o.v(j, "Out of size: ", " > ");
            sbV.append(this.definedSize);
            throw new IOException(sbV.toString());
        }
        ByteBuf byteBuf2 = this.byteBuf;
        if (byteBuf2 != null) {
            byteBuf2.release();
        }
        this.byteBuf = byteBuf;
        this.size = j;
        setCompleted();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString(Charset charset) {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf == null) {
            return "";
        }
        if (charset == null) {
            charset = HttpConstants.DEFAULT_CHARSET;
        }
        return byteBuf.toString(charset);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public HttpData touch() {
        return touch((Object) null);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.ReferenceCounted
    public HttpData touch(Object obj) {
        ByteBuf byteBuf = this.byteBuf;
        if (byteBuf != null) {
            byteBuf.touch(obj);
        }
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            ByteBuf byteBufBuffer = Unpooled.buffer();
            byte[] bArr = new byte[16384];
            int i3 = inputStream.read(bArr);
            int i10 = 0;
            while (i3 > 0) {
                byteBufBuffer.writeBytes(bArr, 0, i3);
                i10 += i3;
                checkSize(i10);
                i3 = inputStream.read(bArr);
            }
            long j = i10;
            this.size = j;
            long j2 = this.definedSize;
            if (j2 > 0 && j2 < j) {
                throw new IOException("Out of size: " + this.size + " > " + this.definedSize);
            }
            ByteBuf byteBuf = this.byteBuf;
            if (byteBuf != null) {
                byteBuf.release();
            }
            this.byteBuf = byteBufBuffer;
            setCompleted();
            return;
        }
        throw new NullPointerException("inputStream");
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(File file) throws IOException {
        if (file != null) {
            long length = file.length();
            if (length <= 2147483647L) {
                checkSize(length);
                FileInputStream fileInputStream = new FileInputStream(file);
                FileChannel channel = fileInputStream.getChannel();
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[(int) length]);
                for (int i3 = 0; i3 < length; i3 += channel.read(byteBufferWrap)) {
                }
                channel.close();
                fileInputStream.close();
                byteBufferWrap.flip();
                ByteBuf byteBuf = this.byteBuf;
                if (byteBuf != null) {
                    byteBuf.release();
                }
                this.byteBuf = Unpooled.wrappedBuffer(Integer.MAX_VALUE, byteBufferWrap);
                this.size = length;
                setCompleted();
                return;
            }
            throw new IllegalArgumentException("File too big to be loaded in memory");
        }
        throw new NullPointerException("file");
    }
}
