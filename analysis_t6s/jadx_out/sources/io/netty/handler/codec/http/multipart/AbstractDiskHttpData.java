package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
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
public abstract class AbstractDiskHttpData extends AbstractHttpData {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AbstractDiskHttpData.class);
    private File file;
    private FileChannel fileChannel;
    private boolean isRenamed;

    public AbstractDiskHttpData(String str, Charset charset, long j) {
        super(str, charset, j);
    }

    private static byte[] readFrom(File file) throws IOException {
        long length = file.length();
        if (length > 2147483647L) {
            throw new IllegalArgumentException("File too big to be loaded in memory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[(int) length];
        try {
            FileChannel channel = fileInputStream.getChannel();
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            for (int i3 = 0; i3 < length; i3 += channel.read(byteBufferWrap)) {
            }
            fileInputStream.close();
            return bArr;
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    private File tempFile() throws IOException {
        String diskFilename = getDiskFilename();
        String strConcat = diskFilename != null ? "_".concat(diskFilename) : getPostfix();
        File fileCreateTempFile = getBaseDirectory() == null ? File.createTempFile(getPrefix(), strConcat) : File.createTempFile(getPrefix(), strConcat, new File(getBaseDirectory()));
        if (deleteOnExit()) {
            fileCreateTempFile.deleteOnExit();
        }
        return fileCreateTempFile;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void addContent(ByteBuf byteBuf, boolean z10) throws IOException {
        if (byteBuf != null) {
            try {
                int i3 = byteBuf.readableBytes();
                long j = i3;
                checkSize(this.size + j);
                long j2 = this.definedSize;
                if (j2 > 0 && j2 < this.size + j) {
                    throw new IOException("Out of size: " + (this.size + j) + " > " + this.definedSize);
                }
                ByteBuffer byteBufferNioBuffer = byteBuf.nioBufferCount() == 1 ? byteBuf.nioBuffer() : byteBuf.copy().nioBuffer();
                if (this.file == null) {
                    this.file = tempFile();
                }
                if (this.fileChannel == null) {
                    this.fileChannel = new FileOutputStream(this.file).getChannel();
                }
                int iWrite = 0;
                while (iWrite < i3) {
                    iWrite += this.fileChannel.write(byteBufferNioBuffer);
                }
                this.size += j;
                byteBuf.readerIndex(byteBuf.readerIndex() + iWrite);
                byteBuf.release();
            } catch (Throwable th) {
                byteBuf.release();
                throw th;
            }
        }
        if (!z10) {
            if (byteBuf == null) {
                throw new NullPointerException("buffer");
            }
            return;
        }
        if (this.file == null) {
            this.file = tempFile();
        }
        if (this.fileChannel == null) {
            this.fileChannel = new FileOutputStream(this.file).getChannel();
        }
        this.fileChannel.force(false);
        this.fileChannel.close();
        this.fileChannel = null;
        setCompleted();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void delete() {
        FileChannel fileChannel = this.fileChannel;
        if (fileChannel != null) {
            try {
                fileChannel.force(false);
                this.fileChannel.close();
            } catch (IOException e10) {
                logger.warn("Failed to close a file.", (Throwable) e10);
            }
            this.fileChannel = null;
        }
        if (this.isRenamed) {
            return;
        }
        File file = this.file;
        if (file != null && file.exists() && !this.file.delete()) {
            logger.warn("Failed to delete: {}", this.file);
        }
        this.file = null;
    }

    public abstract boolean deleteOnExit();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public byte[] get() throws IOException {
        File file = this.file;
        return file == null ? EmptyArrays.EMPTY_BYTES : readFrom(file);
    }

    public abstract String getBaseDirectory();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getByteBuf() throws IOException {
        File file = this.file;
        return file == null ? Unpooled.EMPTY_BUFFER : Unpooled.wrappedBuffer(readFrom(file));
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getChunk(int i3) throws IOException {
        if (this.file == null || i3 == 0) {
            return Unpooled.EMPTY_BUFFER;
        }
        if (this.fileChannel == null) {
            this.fileChannel = new FileInputStream(this.file).getChannel();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3);
        int i10 = 0;
        while (i10 < i3) {
            int i11 = this.fileChannel.read(byteBufferAllocate);
            if (i11 == -1) {
                this.fileChannel.close();
                this.fileChannel = null;
                break;
            }
            i10 += i11;
        }
        if (i10 == 0) {
            return Unpooled.EMPTY_BUFFER;
        }
        byteBufferAllocate.flip();
        ByteBuf byteBufWrappedBuffer = Unpooled.wrappedBuffer(byteBufferAllocate);
        byteBufWrappedBuffer.readerIndex(0);
        byteBufWrappedBuffer.writerIndex(i10);
        return byteBufWrappedBuffer;
    }

    public abstract String getDiskFilename();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public File getFile() throws IOException {
        return this.file;
    }

    public abstract String getPostfix();

    public abstract String getPrefix();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString() throws IOException {
        return getString(HttpConstants.DEFAULT_CHARSET);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean isInMemory() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:94:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean renameTo(File file) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        long jTransferTo;
        if (file == null) {
            throw new NullPointerException("dest");
        }
        File file2 = this.file;
        if (file2 == null) {
            throw new IOException("No file defined so cannot be renamed");
        }
        if (file2.renameTo(file)) {
            this.file = file;
            this.isRenamed = true;
            return true;
        }
        IOException iOException = null;
        long j = 0;
        try {
            fileInputStream = new FileInputStream(this.file);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    try {
                        FileChannel channel = fileInputStream.getChannel();
                        FileChannel channel2 = fileOutputStream.getChannel();
                        jTransferTo = 0;
                        long j2 = 8196;
                        while (true) {
                            try {
                                long j3 = this.size;
                                if (jTransferTo < j3) {
                                    if (j2 < j3 - jTransferTo) {
                                        j2 = j3 - jTransferTo;
                                    }
                                    long j9 = j2;
                                    jTransferTo += channel.transferTo(jTransferTo, j9, channel2);
                                    j2 = j9;
                                } else {
                                    try {
                                        break;
                                    } catch (IOException e10) {
                                        iOException = e10;
                                    }
                                }
                            } catch (IOException e11) {
                                iOException = e11;
                                j = jTransferTo;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e12) {
                                        logger.warn("Multiple exceptions detected, the following will be suppressed {}", (Throwable) e12);
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e13) {
                                        logger.warn("Multiple exceptions detected, the following will be suppressed {}", (Throwable) e13);
                                    }
                                }
                                jTransferTo = j;
                            }
                        }
                        fileInputStream.close();
                        try {
                            fileOutputStream.close();
                        } catch (IOException e14) {
                            if (iOException == null) {
                                iOException = e14;
                            } else {
                                logger.warn("Multiple exceptions detected, the following will be suppressed {}", (Throwable) e14);
                            }
                        }
                    } catch (IOException e15) {
                        e = e15;
                        iOException = e;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        jTransferTo = j;
                        if (iOException == null) {
                            throw iOException;
                        }
                        if (jTransferTo == this.size) {
                            if (!file.delete()) {
                                return false;
                            }
                            logger.warn("Failed to delete: {}", file);
                            return false;
                        }
                        if (!this.file.delete()) {
                            logger.warn("Failed to delete: {}", this.file);
                        }
                        this.file = file;
                        this.isRenamed = true;
                        return true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e16) {
                            iOException = e16;
                        }
                    }
                    if (fileOutputStream == null) {
                        throw th;
                    }
                    try {
                        fileOutputStream.close();
                        throw th;
                    } catch (IOException e17) {
                        if (iOException == null) {
                            throw th;
                        }
                        logger.warn("Multiple exceptions detected, the following will be suppressed {}", (Throwable) e17);
                        throw th;
                    }
                }
            } catch (IOException e18) {
                e = e18;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e19) {
            e = e19;
            fileInputStream = null;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
            fileOutputStream = null;
        }
        if (iOException == null) {
            throw iOException;
        }
        if (jTransferTo == this.size) {
            if (!file.delete()) {
                return false;
            }
            logger.warn("Failed to delete: {}", file);
            return false;
        }
        if (!this.file.delete()) {
            logger.warn("Failed to delete: {}", this.file);
        }
        this.file = file;
        this.isRenamed = true;
        return true;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(ByteBuf byteBuf) throws IOException {
        if (byteBuf == null) {
            throw new NullPointerException("buffer");
        }
        try {
            long j = byteBuf.readableBytes();
            this.size = j;
            checkSize(j);
            long j2 = this.definedSize;
            if (j2 > 0 && j2 < this.size) {
                throw new IOException("Out of size: " + this.size + " > " + this.definedSize);
            }
            if (this.file == null) {
                this.file = tempFile();
            }
            if (byteBuf.readableBytes() == 0) {
                if (this.file.createNewFile()) {
                    byteBuf.release();
                    return;
                } else {
                    throw new IOException("file exists already: " + this.file);
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(this.file);
            try {
                FileChannel channel = fileOutputStream.getChannel();
                ByteBuffer byteBufferNioBuffer = byteBuf.nioBuffer();
                int iWrite = 0;
                while (iWrite < this.size) {
                    iWrite += channel.write(byteBufferNioBuffer);
                }
                byteBuf.readerIndex(byteBuf.readerIndex() + iWrite);
                channel.force(false);
                fileOutputStream.close();
                setCompleted();
                byteBuf.release();
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            byteBuf.release();
            throw th2;
        }
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted
    public HttpData touch() {
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString(Charset charset) throws IOException {
        File file = this.file;
        if (file == null) {
            return "";
        }
        return charset == null ? new String(readFrom(file), HttpConstants.DEFAULT_CHARSET.name()) : new String(readFrom(file), charset.name());
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.ReferenceCounted
    public HttpData touch(Object obj) {
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(File file) throws IOException {
        if (this.file != null) {
            delete();
        }
        this.file = file;
        long length = file.length();
        this.size = length;
        checkSize(length);
        this.isRenamed = true;
        setCompleted();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            if (this.file != null) {
                delete();
            }
            this.file = tempFile();
            FileOutputStream fileOutputStream = new FileOutputStream(this.file);
            try {
                FileChannel channel = fileOutputStream.getChannel();
                byte[] bArr = new byte[16384];
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                int i3 = inputStream.read(bArr);
                int iWrite = 0;
                while (i3 > 0) {
                    byteBufferWrap.position(i3).flip();
                    iWrite += channel.write(byteBufferWrap);
                    checkSize(iWrite);
                    i3 = inputStream.read(bArr);
                }
                channel.force(false);
                fileOutputStream.close();
                long j = iWrite;
                this.size = j;
                long j2 = this.definedSize;
                if (j2 > 0 && j2 < j) {
                    if (!this.file.delete()) {
                        logger.warn("Failed to delete: {}", this.file);
                    }
                    this.file = null;
                    throw new IOException("Out of size: " + this.size + " > " + this.definedSize);
                }
                this.isRenamed = true;
                setCompleted();
                return;
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        }
        throw new NullPointerException("inputStream");
    }
}
