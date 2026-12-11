package com.google.protobuf;

import D0.c;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.jieli.lib.gif.GifError;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class CodedOutputStream extends ByteOutput {
    public static final int DEFAULT_BUFFER_SIZE = 4096;

    @Deprecated
    public static final int LITTLE_ENDIAN_32_SIZE = 4;
    private boolean serializationDeterministic;
    CodedOutputStreamWriter wrapper;
    private static final Logger logger = Logger.getLogger(CodedOutputStream.class.getName());
    private static final boolean HAS_UNSAFE_ARRAY_OPERATIONS = UnsafeUtil.hasUnsafeArrayOperations();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class AbstractBufferedEncoder extends CodedOutputStream {
        final byte[] buffer;
        final int limit;
        int position;
        int totalBytesWritten;

        public AbstractBufferedEncoder(int i3) {
            super();
            if (i3 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i3, 20)];
            this.buffer = bArr;
            this.limit = bArr.length;
        }

        public final void buffer(byte b10) {
            int i3 = this.position;
            this.buffer[i3] = b10;
            this.position = i3 + 1;
            this.totalBytesWritten++;
        }

        public final void bufferFixed32NoTag(int i3) {
            int i10 = this.position;
            byte[] bArr = this.buffer;
            bArr[i10] = (byte) i3;
            bArr[i10 + 1] = (byte) (i3 >> 8);
            bArr[i10 + 2] = (byte) (i3 >> 16);
            bArr[i10 + 3] = (byte) (i3 >> 24);
            this.position = i10 + 4;
            this.totalBytesWritten += 4;
        }

        public final void bufferFixed64NoTag(long j) {
            int i3 = this.position;
            byte[] bArr = this.buffer;
            bArr[i3] = (byte) j;
            bArr[i3 + 1] = (byte) (j >> 8);
            bArr[i3 + 2] = (byte) (j >> 16);
            bArr[i3 + 3] = (byte) (j >> 24);
            bArr[i3 + 4] = (byte) (j >> 32);
            bArr[i3 + 5] = (byte) (j >> 40);
            bArr[i3 + 6] = (byte) (j >> 48);
            bArr[i3 + 7] = (byte) (j >> 56);
            this.position = i3 + 8;
            this.totalBytesWritten += 8;
        }

        public final void bufferInt32NoTag(int i3) {
            if (i3 >= 0) {
                bufferUInt32NoTag(i3);
            } else {
                bufferUInt64NoTag(i3);
            }
        }

        public final void bufferTag(int i3, int i10) {
            bufferUInt32NoTag(WireFormat.makeTag(i3, i10));
        }

        public final void bufferUInt32NoTag(int i3) {
            if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
                while ((i3 & GifError.ERR_UNKNOWN_MODE) != 0) {
                    byte[] bArr = this.buffer;
                    int i10 = this.position;
                    this.position = i10 + 1;
                    bArr[i10] = (byte) (i3 | 128);
                    this.totalBytesWritten++;
                    i3 >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i11 = this.position;
                this.position = i11 + 1;
                bArr2[i11] = (byte) i3;
                this.totalBytesWritten++;
                return;
            }
            long j = this.position;
            while ((i3 & GifError.ERR_UNKNOWN_MODE) != 0) {
                byte[] bArr3 = this.buffer;
                int i12 = this.position;
                this.position = i12 + 1;
                UnsafeUtil.putByte(bArr3, i12, (byte) (i3 | 128));
                i3 >>>= 7;
            }
            byte[] bArr4 = this.buffer;
            int i13 = this.position;
            this.position = i13 + 1;
            UnsafeUtil.putByte(bArr4, i13, (byte) i3);
            this.totalBytesWritten += (int) (((long) this.position) - j);
        }

        public final void bufferUInt64NoTag(long j) {
            if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    bArr[i3] = (byte) (((int) j) | 128);
                    this.totalBytesWritten++;
                    j >>>= 7;
                }
                byte[] bArr2 = this.buffer;
                int i10 = this.position;
                this.position = i10 + 1;
                bArr2[i10] = (byte) j;
                this.totalBytesWritten++;
                return;
            }
            long j2 = this.position;
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.buffer;
                int i11 = this.position;
                this.position = i11 + 1;
                UnsafeUtil.putByte(bArr3, i11, (byte) (((int) j) | 128));
                j >>>= 7;
            }
            byte[] bArr4 = this.buffer;
            int i12 = this.position;
            this.position = i12 + 1;
            UnsafeUtil.putByte(bArr4, i12, (byte) j);
            this.totalBytesWritten += (int) (((long) this.position) - j2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.totalBytesWritten;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int spaceLeft() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ArrayEncoder extends CodedOutputStream {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        public ArrayEncoder(byte[] bArr, int i3, int i10) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i11 = i3 + i10;
            if ((i3 | i10 | (bArr.length - i11)) < 0) {
                Locale locale = Locale.US;
                StringBuilder sbL = d.l(bArr.length, i3, "Array range is invalid. Buffer.length=", ", offset=", ", length=");
                sbL.append(i10);
                throw new IllegalArgumentException(sbL.toString());
            }
            this.buffer = bArr;
            this.offset = i3;
            this.position = i3;
            this.limit = i11;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.position - this.offset;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final int spaceLeft() {
            return this.limit - this.position;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void write(byte b10) throws IOException {
            int i3 = this.position;
            try {
                int i10 = i3 + 1;
                try {
                    this.buffer[i3] = b10;
                    this.position = i10;
                } catch (IndexOutOfBoundsException e10) {
                    e = e10;
                    i3 = i10;
                    throw new OutOfSpaceException(i3, this.limit, 1, (Throwable) e);
                }
            } catch (IndexOutOfBoundsException e11) {
                e = e11;
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeBool(int i3, boolean z10) throws IOException {
            writeTag(i3, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeByteArray(int i3, byte[] bArr) throws IOException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeByteArrayNoTag(byte[] bArr, int i3, int i10) throws IOException {
            writeUInt32NoTag(i10);
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeFixed32(int i3, int i10) throws IOException {
            writeTag(i3, 5);
            writeFixed32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeFixed32NoTag(int i3) throws IOException {
            int i10 = this.position;
            try {
                byte[] bArr = this.buffer;
                bArr[i10] = (byte) i3;
                bArr[i10 + 1] = (byte) (i3 >> 8);
                bArr[i10 + 2] = (byte) (i3 >> 16);
                bArr[i10 + 3] = (byte) (i3 >> 24);
                this.position = i10 + 4;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(i10, this.limit, 4, (Throwable) e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeFixed64(int i3, long j) throws IOException {
            writeTag(i3, 1);
            writeFixed64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeFixed64NoTag(long j) throws IOException {
            int i3 = this.position;
            try {
                byte[] bArr = this.buffer;
                bArr[i3] = (byte) j;
                bArr[i3 + 1] = (byte) (j >> 8);
                bArr[i3 + 2] = (byte) (j >> 16);
                bArr[i3 + 3] = (byte) (j >> 24);
                bArr[i3 + 4] = (byte) (j >> 32);
                bArr[i3 + 5] = (byte) (j >> 40);
                bArr[i3 + 6] = (byte) (j >> 48);
                bArr[i3 + 7] = (byte) (j >> 56);
                this.position = i3 + 8;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(i3, this.limit, 8, (Throwable) e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeInt32(int i3, int i10) throws IOException {
            writeTag(i3, 0);
            writeInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeInt32NoTag(int i3) throws IOException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void writeLazy(byte[] bArr, int i3, int i10) throws IOException {
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.clear(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeStringNoTag(String str) throws IOException {
            int i3 = this.position;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                    writeUInt32NoTag(Utf8.encodedLength(str));
                    this.position = Utf8.encode(str, this.buffer, this.position, spaceLeft());
                    return;
                }
                int i10 = i3 + iComputeUInt32SizeNoTag2;
                this.position = i10;
                int iEncode = Utf8.encode(str, this.buffer, i10, spaceLeft());
                this.position = i3;
                writeUInt32NoTag((iEncode - i3) - iComputeUInt32SizeNoTag2);
                this.position = iEncode;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.position = i3;
                inefficientWriteStringNoTag(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeTag(int i3, int i10) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i10));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeUInt32(int i3, int i10) throws IOException {
            writeTag(i3, 0);
            writeUInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeUInt32NoTag(int i3) throws IOException {
            int i10;
            int i11 = this.position;
            while ((i3 & GifError.ERR_UNKNOWN_MODE) != 0) {
                try {
                    i10 = i11 + 1;
                    try {
                        this.buffer[i11] = (byte) (i3 | 128);
                        i3 >>>= 7;
                        i11 = i10;
                    } catch (IndexOutOfBoundsException e10) {
                        e = e10;
                        i11 = i10;
                        throw new OutOfSpaceException(i11, this.limit, 1, (Throwable) e);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    throw new OutOfSpaceException(i11, this.limit, 1, (Throwable) e);
                }
            }
            i10 = i11 + 1;
            this.buffer[i11] = (byte) i3;
            this.position = i10;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeUInt64(int i3, long j) throws IOException {
            writeTag(i3, 0);
            writeUInt64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeUInt64NoTag(long j) throws IOException {
            int i3;
            int i10 = this.position;
            if (!CodedOutputStream.HAS_UNSAFE_ARRAY_OPERATIONS || spaceLeft() < 10) {
                while ((j & (-128)) != 0) {
                    try {
                        int i11 = i10 + 1;
                        try {
                            this.buffer[i10] = (byte) (((int) j) | 128);
                            j >>>= 7;
                            i10 = i11;
                        } catch (IndexOutOfBoundsException e10) {
                            e = e10;
                            i10 = i11;
                            throw new OutOfSpaceException(i10, this.limit, 1, (Throwable) e);
                        }
                    } catch (IndexOutOfBoundsException e11) {
                        e = e11;
                    }
                }
                i3 = i10 + 1;
                try {
                    this.buffer[i10] = (byte) j;
                } catch (IndexOutOfBoundsException e12) {
                    e = e12;
                    i10 = i3;
                    throw new OutOfSpaceException(i10, this.limit, 1, (Throwable) e);
                }
            } else {
                while ((j & (-128)) != 0) {
                    UnsafeUtil.putByte(this.buffer, i10, (byte) (((int) j) | 128));
                    j >>>= 7;
                    i10++;
                }
                i3 = i10 + 1;
                UnsafeUtil.putByte(this.buffer, i10, (byte) j);
            }
            this.position = i3;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeByteArray(int i3, byte[] bArr, int i10, int i11) throws IOException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i10, i11);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i3, 2);
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void write(byte[] bArr, int i3, int i10) throws IOException {
            try {
                System.arraycopy(bArr, i3, this.buffer, this.position, i10);
                this.position += i10;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(this.position, this.limit, i10, (Throwable) e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public final void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.buffer, this.position, iRemaining);
                this.position += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(this.position, this.limit, iRemaining, (Throwable) e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ByteOutputEncoder extends AbstractBufferedEncoder {
        private final ByteOutput out;

        public ByteOutputEncoder(ByteOutput byteOutput, int i3) {
            super(i3);
            if (byteOutput == null) {
                throw new NullPointerException("out");
            }
            this.out = byteOutput;
        }

        private void doFlush() throws IOException {
            this.out.write(this.buffer, 0, this.position);
            this.position = 0;
        }

        private void flushIfNotAvailable(int i3) throws IOException {
            if (this.limit - this.position < i3) {
                doFlush();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() throws IOException {
            if (this.position > 0) {
                doFlush();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte b10) throws IOException {
            if (this.position == this.limit) {
                doFlush();
            }
            buffer(b10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z10) throws IOException {
            flushIfNotAvailable(11);
            bufferTag(i3, 0);
            buffer(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr) throws IOException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i3, int i10) throws IOException {
            writeUInt32NoTag(i10);
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i10) throws IOException {
            flushIfNotAvailable(14);
            bufferTag(i3, 5);
            bufferFixed32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i3) throws IOException {
            flushIfNotAvailable(4);
            bufferFixed32NoTag(i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j) throws IOException {
            flushIfNotAvailable(18);
            bufferTag(i3, 1);
            bufferFixed64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j) throws IOException {
            flushIfNotAvailable(8);
            bufferFixed64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i10) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i3, 0);
            bufferInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i3) throws IOException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i10) throws IOException {
            flush();
            this.out.writeLazy(bArr, i3, i10);
            this.totalBytesWritten += i10;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.clear(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int length = str.length() * 3;
            int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
            int i3 = iComputeUInt32SizeNoTag + length;
            int i10 = this.limit;
            if (i3 > i10) {
                byte[] bArr = new byte[length];
                int iEncode = Utf8.encode(str, bArr, 0, length);
                writeUInt32NoTag(iEncode);
                writeLazy(bArr, 0, iEncode);
                return;
            }
            if (i3 > i10 - this.position) {
                doFlush();
            }
            int i11 = this.position;
            try {
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                    int iEncodedLength = Utf8.encodedLength(str);
                    bufferUInt32NoTag(iEncodedLength);
                    this.position = Utf8.encode(str, this.buffer, this.position, iEncodedLength);
                    this.totalBytesWritten += iEncodedLength;
                    return;
                }
                int i12 = i11 + iComputeUInt32SizeNoTag2;
                this.position = i12;
                int iEncode2 = Utf8.encode(str, this.buffer, i12, this.limit - i12);
                this.position = i11;
                int i13 = (iEncode2 - i11) - iComputeUInt32SizeNoTag2;
                bufferUInt32NoTag(i13);
                this.position = iEncode2;
                this.totalBytesWritten += i13;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.totalBytesWritten -= this.position - i11;
                this.position = i11;
                inefficientWriteStringNoTag(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeTag(int i3, int i10) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i10));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i10) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i3, 0);
            bufferUInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i3) throws IOException {
            flushIfNotAvailable(5);
            bufferUInt32NoTag(i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i3, 0);
            bufferUInt64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j) throws IOException {
            flushIfNotAvailable(10);
            bufferUInt64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr, int i10, int i11) throws IOException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i10, i11);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i10) throws IOException {
            flush();
            this.out.write(bArr, i3, i10);
            this.totalBytesWritten += i10;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            flush();
            int iRemaining = byteBuffer.remaining();
            this.out.writeLazy(byteBuffer);
            this.totalBytesWritten += iRemaining;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            flush();
            int iRemaining = byteBuffer.remaining();
            this.out.write(byteBuffer);
            this.totalBytesWritten += iRemaining;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class HeapNioEncoder extends ArrayEncoder {
        private final ByteBuffer byteBuffer;
        private int initialPosition;

        public HeapNioEncoder(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            this.byteBuffer = byteBuffer;
            this.initialPosition = byteBuffer.position();
        }

        @Override // com.google.protobuf.CodedOutputStream.ArrayEncoder, com.google.protobuf.CodedOutputStream
        public void flush() {
            Java8Compatibility.position(this.byteBuffer, this.initialPosition + getTotalBytesWritten());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class OutOfSpaceException extends IOException {
        private static final String MESSAGE = "CodedOutputStream was writing to a flat byte array and ran out of space.";
        private static final long serialVersionUID = -6947486886997889499L;

        public OutOfSpaceException() {
            super(MESSAGE);
        }

        public OutOfSpaceException(String str) {
            super(c.k("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str));
        }

        public OutOfSpaceException(Throwable th) {
            super(MESSAGE, th);
        }

        public OutOfSpaceException(String str, Throwable th) {
            super(c.k("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }

        public OutOfSpaceException(int i3, int i10, int i11) {
            this(i3, i10, i11, (Throwable) null);
        }

        public OutOfSpaceException(int i3, int i10, int i11, Throwable th) {
            this(i3, i10, i11, th);
        }

        public OutOfSpaceException(long j, long j2, int i3) {
            this(j, j2, i3, (Throwable) null);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public OutOfSpaceException(long j, long j2, int i3, Throwable th) {
            Locale locale = Locale.US;
            StringBuilder sbV = o.v(j, "Pos: ", ", limit: ");
            sbV.append(j2);
            sbV.append(", len: ");
            sbV.append(i3);
            this(sbV.toString(), th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class OutputStreamEncoder extends AbstractBufferedEncoder {
        private final OutputStream out;

        public OutputStreamEncoder(OutputStream outputStream, int i3) {
            super(i3);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.out = outputStream;
        }

        private void doFlush() throws IOException {
            this.out.write(this.buffer, 0, this.position);
            this.position = 0;
        }

        private void flushIfNotAvailable(int i3) throws IOException {
            if (this.limit - this.position < i3) {
                doFlush();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() throws IOException {
            if (this.position > 0) {
                doFlush();
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte b10) throws IOException {
            if (this.position == this.limit) {
                doFlush();
            }
            buffer(b10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z10) throws IOException {
            flushIfNotAvailable(11);
            bufferTag(i3, 0);
            buffer(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr) throws IOException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i3, int i10) throws IOException {
            writeUInt32NoTag(i10);
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i10) throws IOException {
            flushIfNotAvailable(14);
            bufferTag(i3, 5);
            bufferFixed32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i3) throws IOException {
            flushIfNotAvailable(4);
            bufferFixed32NoTag(i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j) throws IOException {
            flushIfNotAvailable(18);
            bufferTag(i3, 1);
            bufferFixed64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j) throws IOException {
            flushIfNotAvailable(8);
            bufferFixed64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i10) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i3, 0);
            bufferInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i3) throws IOException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i10) throws IOException {
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.clear(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iEncodedLength;
            try {
                int length = str.length() * 3;
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
                int i3 = iComputeUInt32SizeNoTag + length;
                int i10 = this.limit;
                if (i3 > i10) {
                    byte[] bArr = new byte[length];
                    int iEncode = Utf8.encode(str, bArr, 0, length);
                    writeUInt32NoTag(iEncode);
                    writeLazy(bArr, 0, iEncode);
                    return;
                }
                if (i3 > i10 - this.position) {
                    doFlush();
                }
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                int i11 = this.position;
                try {
                    if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                        int i12 = i11 + iComputeUInt32SizeNoTag2;
                        this.position = i12;
                        int iEncode2 = Utf8.encode(str, this.buffer, i12, this.limit - i12);
                        this.position = i11;
                        iEncodedLength = (iEncode2 - i11) - iComputeUInt32SizeNoTag2;
                        bufferUInt32NoTag(iEncodedLength);
                        this.position = iEncode2;
                    } else {
                        iEncodedLength = Utf8.encodedLength(str);
                        bufferUInt32NoTag(iEncodedLength);
                        this.position = Utf8.encode(str, this.buffer, this.position, iEncodedLength);
                    }
                    this.totalBytesWritten += iEncodedLength;
                } catch (Utf8.UnpairedSurrogateException e10) {
                    this.totalBytesWritten -= this.position - i11;
                    this.position = i11;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (Utf8.UnpairedSurrogateException e12) {
                inefficientWriteStringNoTag(str, e12);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeTag(int i3, int i10) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i10));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i10) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i3, 0);
            bufferUInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i3) throws IOException {
            flushIfNotAvailable(5);
            bufferUInt32NoTag(i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j) throws IOException {
            flushIfNotAvailable(20);
            bufferTag(i3, 0);
            bufferUInt64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j) throws IOException {
            flushIfNotAvailable(10);
            bufferUInt64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr, int i10, int i11) throws IOException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i10, i11);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i10) throws IOException {
            int i11 = this.limit;
            int i12 = this.position;
            if (i11 - i12 >= i10) {
                System.arraycopy(bArr, i3, this.buffer, i12, i10);
                this.position += i10;
                this.totalBytesWritten += i10;
                return;
            }
            int i13 = i11 - i12;
            System.arraycopy(bArr, i3, this.buffer, i12, i13);
            int i14 = i3 + i13;
            int i15 = i10 - i13;
            this.position = this.limit;
            this.totalBytesWritten += i13;
            doFlush();
            if (i15 <= this.limit) {
                System.arraycopy(bArr, i14, this.buffer, 0, i15);
                this.position = i15;
            } else {
                this.out.write(bArr, i14, i15);
            }
            this.totalBytesWritten += i15;
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i3 = this.limit;
            int i10 = this.position;
            if (i3 - i10 >= iRemaining) {
                byteBuffer.get(this.buffer, i10, iRemaining);
                this.position += iRemaining;
                this.totalBytesWritten += iRemaining;
                return;
            }
            int i11 = i3 - i10;
            byteBuffer.get(this.buffer, i10, i11);
            int i12 = iRemaining - i11;
            this.position = this.limit;
            this.totalBytesWritten += i11;
            doFlush();
            while (true) {
                int i13 = this.limit;
                if (i12 > i13) {
                    byteBuffer.get(this.buffer, 0, i13);
                    this.out.write(this.buffer, 0, this.limit);
                    int i14 = this.limit;
                    i12 -= i14;
                    this.totalBytesWritten += i14;
                } else {
                    byteBuffer.get(this.buffer, 0, i12);
                    this.position = i12;
                    this.totalBytesWritten += i12;
                    return;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class SafeDirectNioEncoder extends CodedOutputStream {
        private final ByteBuffer buffer;
        private final int initialPosition;
        private final ByteBuffer originalBuffer;

        public SafeDirectNioEncoder(ByteBuffer byteBuffer) {
            super();
            this.originalBuffer = byteBuffer;
            this.buffer = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.initialPosition = byteBuffer.position();
        }

        private void encode(String str) throws IOException {
            try {
                Utf8.encodeUtf8(str, this.buffer);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() {
            Java8Compatibility.position(this.originalBuffer, this.buffer.position());
        }

        @Override // com.google.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return this.buffer.position() - this.initialPosition;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public int spaceLeft() {
            return this.buffer.remaining();
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte b10) throws IOException {
            try {
                this.buffer.put(b10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit(), 1, (Throwable) e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z10) throws IOException {
            writeTag(i3, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr) throws IOException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i3, int i10) throws IOException {
            writeUInt32NoTag(i10);
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i10) throws IOException {
            writeTag(i3, 5);
            writeFixed32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i3) throws IOException {
            try {
                this.buffer.putInt(i3);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit(), 4, (Throwable) e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j) throws IOException {
            writeTag(i3, 1);
            writeFixed64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j) throws IOException {
            try {
                this.buffer.putLong(j);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(this.buffer.position(), this.buffer.limit(), 8, (Throwable) e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i10) throws IOException {
            writeTag(i3, 0);
            writeInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i3) throws IOException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i10) throws IOException {
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.clear(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iPosition = this.buffer.position();
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                    writeUInt32NoTag(Utf8.encodedLength(str));
                    encode(str);
                    return;
                }
                int iPosition2 = this.buffer.position() + iComputeUInt32SizeNoTag2;
                Java8Compatibility.position(this.buffer, iPosition2);
                encode(str);
                int iPosition3 = this.buffer.position();
                Java8Compatibility.position(this.buffer, iPosition);
                writeUInt32NoTag(iPosition3 - iPosition2);
                Java8Compatibility.position(this.buffer, iPosition3);
            } catch (Utf8.UnpairedSurrogateException e10) {
                Java8Compatibility.position(this.buffer, iPosition);
                inefficientWriteStringNoTag(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeTag(int i3, int i10) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i10));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i10) throws IOException {
            writeTag(i3, 0);
            writeUInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i3) throws IOException {
            while ((i3 & GifError.ERR_UNKNOWN_MODE) != 0) {
                try {
                    this.buffer.put((byte) (i3 | 128));
                    i3 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.buffer.put((byte) i3);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j) throws IOException {
            writeTag(i3, 0);
            writeUInt64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j) throws IOException {
            while (((-128) & j) != 0) {
                try {
                    this.buffer.put((byte) (((int) j) | 128));
                    j >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.buffer.put((byte) j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr, int i10, int i11) throws IOException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i10, i11);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i10) throws IOException {
            try {
                this.buffer.put(bArr, i3, i10);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            } catch (BufferOverflowException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            try {
                this.buffer.put(byteBuffer);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class UnsafeDirectNioEncoder extends CodedOutputStream {
        private final long address;
        private final ByteBuffer buffer;
        private final long initialPosition;
        private final long limit;
        private final long oneVarintLimit;
        private final ByteBuffer originalBuffer;
        private long position;

        public UnsafeDirectNioEncoder(ByteBuffer byteBuffer) {
            super();
            this.originalBuffer = byteBuffer;
            this.buffer = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer);
            this.address = jAddressOffset;
            long jPosition = ((long) byteBuffer.position()) + jAddressOffset;
            this.initialPosition = jPosition;
            long jLimit = jAddressOffset + ((long) byteBuffer.limit());
            this.limit = jLimit;
            this.oneVarintLimit = jLimit - 10;
            this.position = jPosition;
        }

        private int bufferPos(long j) {
            return (int) (j - this.address);
        }

        public static boolean isSupported() {
            return UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private void repositionBuffer(long j) {
            Java8Compatibility.position(this.buffer, bufferPos(j));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void flush() {
            Java8Compatibility.position(this.originalBuffer, bufferPos(this.position));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return (int) (this.position - this.initialPosition);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public int spaceLeft() {
            return (int) (this.limit - this.position);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte b10) throws IOException {
            long j = this.position;
            if (j >= this.limit) {
                throw new OutOfSpaceException(this.position, this.limit, 1);
            }
            this.position = 1 + j;
            UnsafeUtil.putByte(j, b10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBool(int i3, boolean z10) throws IOException {
            writeTag(i3, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr) throws IOException {
            writeByteArray(i3, bArr, 0, bArr.length);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i3, int i10) throws IOException {
            writeUInt32NoTag(i10);
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException {
            writeTag(i3, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytes(int i3, ByteString byteString) throws IOException {
            writeTag(i3, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32(int i3, int i10) throws IOException {
            writeTag(i3, 5);
            writeFixed32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i3) throws IOException {
            try {
                this.buffer.putInt(bufferPos(this.position), i3);
                this.position += 4;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(this.position, this.limit, 4, e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64(int i3, long j) throws IOException {
            writeTag(i3, 1);
            writeFixed64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j) throws IOException {
            try {
                this.buffer.putLong(bufferPos(this.position), j);
                this.position += 8;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(this.position, this.limit, 8, e10);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32(int i3, int i10) throws IOException {
            writeTag(i3, 0);
            writeInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i3) throws IOException {
            if (i3 >= 0) {
                writeUInt32NoTag(i3);
            } else {
                writeUInt64NoTag(i3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(byte[] bArr, int i3, int i10) throws IOException {
            write(bArr, i3, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            Java8Compatibility.clear(byteBufferDuplicate);
            write(byteBufferDuplicate);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i3);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeString(int i3, String str) throws IOException {
            writeTag(i3, 2);
            writeStringNoTag(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            long j = this.position;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 != iComputeUInt32SizeNoTag) {
                    int iEncodedLength = Utf8.encodedLength(str);
                    writeUInt32NoTag(iEncodedLength);
                    repositionBuffer(this.position);
                    Utf8.encodeUtf8(str, this.buffer);
                    this.position += (long) iEncodedLength;
                    return;
                }
                int iBufferPos = bufferPos(this.position) + iComputeUInt32SizeNoTag2;
                Java8Compatibility.position(this.buffer, iBufferPos);
                Utf8.encodeUtf8(str, this.buffer);
                int iPosition = this.buffer.position() - iBufferPos;
                writeUInt32NoTag(iPosition);
                this.position += (long) iPosition;
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.position = j;
                repositionBuffer(j);
                inefficientWriteStringNoTag(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeTag(int i3, int i10) throws IOException {
            writeUInt32NoTag(WireFormat.makeTag(i3, i10));
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32(int i3, int i10) throws IOException {
            writeTag(i3, 0);
            writeUInt32NoTag(i10);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i3) throws IOException {
            long j;
            long j2 = this.position;
            if (j2 > this.oneVarintLimit) {
                while (j2 < this.limit) {
                    if ((i3 & GifError.ERR_UNKNOWN_MODE) == 0) {
                        j = 1 + j2;
                        UnsafeUtil.putByte(j2, (byte) i3);
                    } else {
                        UnsafeUtil.putByte(j2, (byte) (i3 | 128));
                        i3 >>>= 7;
                        j2++;
                    }
                }
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(j2), Long.valueOf(this.limit), 1));
            }
            while ((i3 & GifError.ERR_UNKNOWN_MODE) != 0) {
                UnsafeUtil.putByte(j2, (byte) (i3 | 128));
                i3 >>>= 7;
                j2++;
            }
            j = 1 + j2;
            UnsafeUtil.putByte(j2, (byte) i3);
            this.position = j;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64(int i3, long j) throws IOException {
            writeTag(i3, 0);
            writeUInt64NoTag(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j) throws IOException {
            long j2;
            long j3 = this.position;
            if (j3 > this.oneVarintLimit) {
                long j9 = j3;
                long j10 = j;
                while (j9 < this.limit) {
                    if ((j10 & (-128)) == 0) {
                        j2 = 1 + j9;
                        UnsafeUtil.putByte(j9, (byte) j10);
                    } else {
                        UnsafeUtil.putByte(j9, (byte) (((int) j10) | 128));
                        j10 >>>= 7;
                        j9++;
                    }
                }
                throw new OutOfSpaceException(j9, this.limit, 1);
            }
            long j11 = j3;
            long j12 = j;
            while ((j12 & (-128)) != 0) {
                UnsafeUtil.putByte(j11, (byte) (((int) j12) | 128));
                j12 >>>= 7;
                j11++;
            }
            j2 = 1 + j11;
            UnsafeUtil.putByte(j11, (byte) j12);
            this.position = j2;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeByteArray(int i3, byte[] bArr, int i10, int i11) throws IOException {
            writeTag(i3, 2);
            writeByteArrayNoTag(bArr, i10, i11);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException {
            writeTag(i3, 2);
            writeMessageNoTag(messageLite, schema);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException {
            writeUInt32NoTag(((AbstractMessageLite) messageLite).getSerializedSize(schema));
            schema.writeTo(messageLite, this.wrapper);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(byte[] bArr, int i3, int i10) throws IOException {
            if (bArr != null && i3 >= 0 && i10 >= 0 && bArr.length - i10 >= i3) {
                long j = i10;
                long j2 = this.limit - j;
                long j3 = this.position;
                if (j2 >= j3) {
                    UnsafeUtil.copyMemory(bArr, i3, j3, j);
                    this.position += j;
                    return;
                }
            }
            if (bArr == null) {
                throw new NullPointerException(TmpConstant.PROPERTY_VALUE);
            }
            throw new OutOfSpaceException(this.position, this.limit, i10);
        }

        @Override // com.google.protobuf.CodedOutputStream, com.google.protobuf.ByteOutput
        public void write(ByteBuffer byteBuffer) throws IOException {
            try {
                int iRemaining = byteBuffer.remaining();
                repositionBuffer(this.position);
                this.buffer.put(byteBuffer);
                this.position += (long) iRemaining;
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }
    }

    public static int computeBoolSize(int i3, boolean z10) {
        return computeBoolSizeNoTag(z10) + computeTagSize(i3);
    }

    public static int computeBoolSizeNoTag(boolean z10) {
        return 1;
    }

    public static int computeByteArraySize(int i3, byte[] bArr) {
        return computeByteArraySizeNoTag(bArr) + computeTagSize(i3);
    }

    public static int computeByteArraySizeNoTag(byte[] bArr) {
        return computeLengthDelimitedFieldSize(bArr.length);
    }

    public static int computeByteBufferSize(int i3, ByteBuffer byteBuffer) {
        return computeByteBufferSizeNoTag(byteBuffer) + computeTagSize(i3);
    }

    public static int computeByteBufferSizeNoTag(ByteBuffer byteBuffer) {
        return computeLengthDelimitedFieldSize(byteBuffer.capacity());
    }

    public static int computeBytesSize(int i3, ByteString byteString) {
        return computeBytesSizeNoTag(byteString) + computeTagSize(i3);
    }

    public static int computeBytesSizeNoTag(ByteString byteString) {
        return computeLengthDelimitedFieldSize(byteString.size());
    }

    public static int computeDoubleSize(int i3, double d10) {
        return computeDoubleSizeNoTag(d10) + computeTagSize(i3);
    }

    public static int computeDoubleSizeNoTag(double d10) {
        return 8;
    }

    public static int computeEnumSize(int i3, int i10) {
        return computeEnumSizeNoTag(i10) + computeTagSize(i3);
    }

    public static int computeEnumSizeNoTag(int i3) {
        return computeInt32SizeNoTag(i3);
    }

    public static int computeFixed32Size(int i3, int i10) {
        return computeFixed32SizeNoTag(i10) + computeTagSize(i3);
    }

    public static int computeFixed32SizeNoTag(int i3) {
        return 4;
    }

    public static int computeFixed64Size(int i3, long j) {
        return computeFixed64SizeNoTag(j) + computeTagSize(i3);
    }

    public static int computeFixed64SizeNoTag(long j) {
        return 8;
    }

    public static int computeFloatSize(int i3, float f10) {
        return computeFloatSizeNoTag(f10) + computeTagSize(i3);
    }

    public static int computeFloatSizeNoTag(float f10) {
        return 4;
    }

    @Deprecated
    public static int computeGroupSize(int i3, MessageLite messageLite) {
        return messageLite.getSerializedSize() + (computeTagSize(i3) * 2);
    }

    @InlineMe(replacement = "value.getSerializedSize()")
    @Deprecated
    public static int computeGroupSizeNoTag(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    public static int computeInt32Size(int i3, int i10) {
        return computeInt32SizeNoTag(i10) + computeTagSize(i3);
    }

    public static int computeInt32SizeNoTag(int i3) {
        return computeUInt64SizeNoTag(i3);
    }

    public static int computeInt64Size(int i3, long j) {
        return computeInt64SizeNoTag(j) + computeTagSize(i3);
    }

    public static int computeInt64SizeNoTag(long j) {
        return computeUInt64SizeNoTag(j);
    }

    public static int computeLazyFieldMessageSetExtensionSize(int i3, LazyFieldLite lazyFieldLite) {
        return computeLazyFieldSize(3, lazyFieldLite) + computeUInt32Size(2, i3) + (computeTagSize(1) * 2);
    }

    public static int computeLazyFieldSize(int i3, LazyFieldLite lazyFieldLite) {
        return computeLazyFieldSizeNoTag(lazyFieldLite) + computeTagSize(i3);
    }

    public static int computeLazyFieldSizeNoTag(LazyFieldLite lazyFieldLite) {
        return computeLengthDelimitedFieldSize(lazyFieldLite.getSerializedSize());
    }

    public static int computeLengthDelimitedFieldSize(int i3) {
        return computeUInt32SizeNoTag(i3) + i3;
    }

    public static int computeMessageSetExtensionSize(int i3, MessageLite messageLite) {
        return computeMessageSize(3, messageLite) + computeUInt32Size(2, i3) + (computeTagSize(1) * 2);
    }

    public static int computeMessageSize(int i3, MessageLite messageLite) {
        return computeMessageSizeNoTag(messageLite) + computeTagSize(i3);
    }

    public static int computeMessageSizeNoTag(MessageLite messageLite) {
        return computeLengthDelimitedFieldSize(messageLite.getSerializedSize());
    }

    public static int computePreferredBufferSize(int i3) {
        if (i3 > 4096) {
            return 4096;
        }
        return i3;
    }

    public static int computeRawMessageSetExtensionSize(int i3, ByteString byteString) {
        return computeBytesSize(3, byteString) + computeUInt32Size(2, i3) + (computeTagSize(1) * 2);
    }

    @InlineMe(imports = {"com.google.protobuf.CodedOutputStream"}, replacement = "CodedOutputStream.computeUInt32SizeNoTag(value)")
    @Deprecated
    public static int computeRawVarint32Size(int i3) {
        return computeUInt32SizeNoTag(i3);
    }

    @InlineMe(imports = {"com.google.protobuf.CodedOutputStream"}, replacement = "CodedOutputStream.computeUInt64SizeNoTag(value)")
    @Deprecated
    public static int computeRawVarint64Size(long j) {
        return computeUInt64SizeNoTag(j);
    }

    public static int computeSFixed32Size(int i3, int i10) {
        return computeSFixed32SizeNoTag(i10) + computeTagSize(i3);
    }

    public static int computeSFixed32SizeNoTag(int i3) {
        return 4;
    }

    public static int computeSFixed64Size(int i3, long j) {
        return computeSFixed64SizeNoTag(j) + computeTagSize(i3);
    }

    public static int computeSFixed64SizeNoTag(long j) {
        return 8;
    }

    public static int computeSInt32Size(int i3, int i10) {
        return computeSInt32SizeNoTag(i10) + computeTagSize(i3);
    }

    public static int computeSInt32SizeNoTag(int i3) {
        return computeUInt32SizeNoTag(encodeZigZag32(i3));
    }

    public static int computeSInt64Size(int i3, long j) {
        return computeSInt64SizeNoTag(j) + computeTagSize(i3);
    }

    public static int computeSInt64SizeNoTag(long j) {
        return computeUInt64SizeNoTag(encodeZigZag64(j));
    }

    public static int computeStringSize(int i3, String str) {
        return computeStringSizeNoTag(str) + computeTagSize(i3);
    }

    public static int computeStringSizeNoTag(String str) {
        int length;
        try {
            length = Utf8.encodedLength(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(Internal.UTF_8).length;
        }
        return computeLengthDelimitedFieldSize(length);
    }

    public static int computeTagSize(int i3) {
        return computeUInt32SizeNoTag(WireFormat.makeTag(i3, 0));
    }

    public static int computeUInt32Size(int i3, int i10) {
        return computeUInt32SizeNoTag(i10) + computeTagSize(i3);
    }

    public static int computeUInt32SizeNoTag(int i3) {
        return (352 - (Integer.numberOfLeadingZeros(i3) * 9)) >>> 6;
    }

    public static int computeUInt64Size(int i3, long j) {
        return computeUInt64SizeNoTag(j) + computeTagSize(i3);
    }

    public static int computeUInt64SizeNoTag(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int encodeZigZag32(int i3) {
        return (i3 >> 31) ^ (i3 << 1);
    }

    public static long encodeZigZag64(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static CodedOutputStream newInstance(OutputStream outputStream) {
        return newInstance(outputStream, 4096);
    }

    public static CodedOutputStream newSafeInstance(ByteBuffer byteBuffer) {
        return new SafeDirectNioEncoder(byteBuffer);
    }

    public static CodedOutputStream newUnsafeInstance(ByteBuffer byteBuffer) {
        return new UnsafeDirectNioEncoder(byteBuffer);
    }

    public final void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void flush() throws IOException;

    public abstract int getTotalBytesWritten();

    public final void inefficientWriteStringNoTag(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        logger.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(Internal.UTF_8);
        try {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new OutOfSpaceException(e10);
        }
    }

    public boolean isSerializationDeterministic() {
        return this.serializationDeterministic;
    }

    public abstract int spaceLeft();

    public void useDeterministicSerialization() {
        this.serializationDeterministic = true;
    }

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(byte b10) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(ByteBuffer byteBuffer) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void write(byte[] bArr, int i3, int i10) throws IOException;

    public abstract void writeBool(int i3, boolean z10) throws IOException;

    public final void writeBoolNoTag(boolean z10) throws IOException {
        write(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract void writeByteArray(int i3, byte[] bArr) throws IOException;

    public abstract void writeByteArray(int i3, byte[] bArr, int i10, int i11) throws IOException;

    public final void writeByteArrayNoTag(byte[] bArr) throws IOException {
        writeByteArrayNoTag(bArr, 0, bArr.length);
    }

    public abstract void writeByteArrayNoTag(byte[] bArr, int i3, int i10) throws IOException;

    public abstract void writeByteBuffer(int i3, ByteBuffer byteBuffer) throws IOException;

    public abstract void writeBytes(int i3, ByteString byteString) throws IOException;

    public abstract void writeBytesNoTag(ByteString byteString) throws IOException;

    public final void writeDouble(int i3, double d10) throws IOException {
        writeFixed64(i3, Double.doubleToRawLongBits(d10));
    }

    public final void writeDoubleNoTag(double d10) throws IOException {
        writeFixed64NoTag(Double.doubleToRawLongBits(d10));
    }

    public final void writeEnum(int i3, int i10) throws IOException {
        writeInt32(i3, i10);
    }

    public final void writeEnumNoTag(int i3) throws IOException {
        writeInt32NoTag(i3);
    }

    public abstract void writeFixed32(int i3, int i10) throws IOException;

    public abstract void writeFixed32NoTag(int i3) throws IOException;

    public abstract void writeFixed64(int i3, long j) throws IOException;

    public abstract void writeFixed64NoTag(long j) throws IOException;

    public final void writeFloat(int i3, float f10) throws IOException {
        writeFixed32(i3, Float.floatToRawIntBits(f10));
    }

    public final void writeFloatNoTag(float f10) throws IOException {
        writeFixed32NoTag(Float.floatToRawIntBits(f10));
    }

    @Deprecated
    public final void writeGroup(int i3, MessageLite messageLite) throws IOException {
        writeTag(i3, 3);
        writeGroupNoTag(messageLite);
        writeTag(i3, 4);
    }

    @Deprecated
    public final void writeGroupNoTag(MessageLite messageLite) throws IOException {
        messageLite.writeTo(this);
    }

    public abstract void writeInt32(int i3, int i10) throws IOException;

    public abstract void writeInt32NoTag(int i3) throws IOException;

    public final void writeInt64(int i3, long j) throws IOException {
        writeUInt64(i3, j);
    }

    public final void writeInt64NoTag(long j) throws IOException {
        writeUInt64NoTag(j);
    }

    @Override // com.google.protobuf.ByteOutput
    public abstract void writeLazy(ByteBuffer byteBuffer) throws IOException;

    @Override // com.google.protobuf.ByteOutput
    public abstract void writeLazy(byte[] bArr, int i3, int i10) throws IOException;

    public abstract void writeMessage(int i3, MessageLite messageLite) throws IOException;

    public abstract void writeMessage(int i3, MessageLite messageLite, Schema schema) throws IOException;

    public abstract void writeMessageNoTag(MessageLite messageLite) throws IOException;

    public abstract void writeMessageNoTag(MessageLite messageLite, Schema schema) throws IOException;

    public abstract void writeMessageSetExtension(int i3, MessageLite messageLite) throws IOException;

    public final void writeRawByte(byte b10) throws IOException {
        write(b10);
    }

    public abstract void writeRawBytes(ByteBuffer byteBuffer) throws IOException;

    public final void writeRawBytes(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @InlineMe(replacement = "this.writeFixed32NoTag(value)")
    @Deprecated
    public final void writeRawLittleEndian32(int i3) throws IOException {
        writeFixed32NoTag(i3);
    }

    @InlineMe(replacement = "this.writeFixed64NoTag(value)")
    @Deprecated
    public final void writeRawLittleEndian64(long j) throws IOException {
        writeFixed64NoTag(j);
    }

    public abstract void writeRawMessageSetExtension(int i3, ByteString byteString) throws IOException;

    @InlineMe(replacement = "this.writeUInt32NoTag(value)")
    @Deprecated
    public final void writeRawVarint32(int i3) throws IOException {
        writeUInt32NoTag(i3);
    }

    @InlineMe(replacement = "this.writeUInt64NoTag(value)")
    @Deprecated
    public final void writeRawVarint64(long j) throws IOException {
        writeUInt64NoTag(j);
    }

    public final void writeSFixed32(int i3, int i10) throws IOException {
        writeFixed32(i3, i10);
    }

    public final void writeSFixed32NoTag(int i3) throws IOException {
        writeFixed32NoTag(i3);
    }

    public final void writeSFixed64(int i3, long j) throws IOException {
        writeFixed64(i3, j);
    }

    public final void writeSFixed64NoTag(long j) throws IOException {
        writeFixed64NoTag(j);
    }

    public final void writeSInt32(int i3, int i10) throws IOException {
        writeUInt32(i3, encodeZigZag32(i10));
    }

    public final void writeSInt32NoTag(int i3) throws IOException {
        writeUInt32NoTag(encodeZigZag32(i3));
    }

    public final void writeSInt64(int i3, long j) throws IOException {
        writeUInt64(i3, encodeZigZag64(j));
    }

    public final void writeSInt64NoTag(long j) throws IOException {
        writeUInt64NoTag(encodeZigZag64(j));
    }

    public abstract void writeString(int i3, String str) throws IOException;

    public abstract void writeStringNoTag(String str) throws IOException;

    public abstract void writeTag(int i3, int i10) throws IOException;

    public abstract void writeUInt32(int i3, int i10) throws IOException;

    public abstract void writeUInt32NoTag(int i3) throws IOException;

    public abstract void writeUInt64(int i3, long j) throws IOException;

    public abstract void writeUInt64NoTag(long j) throws IOException;

    private CodedOutputStream() {
    }

    @Deprecated
    public static int computeGroupSize(int i3, MessageLite messageLite, Schema schema) {
        return computeGroupSizeNoTag(messageLite, schema) + (computeTagSize(i3) * 2);
    }

    @Deprecated
    public static int computeGroupSizeNoTag(MessageLite messageLite, Schema schema) {
        return ((AbstractMessageLite) messageLite).getSerializedSize(schema);
    }

    public static int computeMessageSize(int i3, MessageLite messageLite, Schema schema) {
        return computeMessageSizeNoTag(messageLite, schema) + computeTagSize(i3);
    }

    public static int computeMessageSizeNoTag(MessageLite messageLite, Schema schema) {
        return computeLengthDelimitedFieldSize(((AbstractMessageLite) messageLite).getSerializedSize(schema));
    }

    public static CodedOutputStream newInstance(OutputStream outputStream, int i3) {
        return new OutputStreamEncoder(outputStream, i3);
    }

    @Deprecated
    public final void writeGroupNoTag(MessageLite messageLite, Schema schema) throws IOException {
        schema.writeTo(messageLite, this.wrapper);
    }

    public final void writeRawByte(int i3) throws IOException {
        write((byte) i3);
    }

    public final void writeRawBytes(byte[] bArr, int i3, int i10) throws IOException {
        write(bArr, i3, i10);
    }

    public static CodedOutputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public final void writeRawBytes(ByteString byteString) throws IOException {
        byteString.writeTo(this);
    }

    public static CodedOutputStream newInstance(byte[] bArr, int i3, int i10) {
        return new ArrayEncoder(bArr, i3, i10);
    }

    @Deprecated
    public final void writeGroup(int i3, MessageLite messageLite, Schema schema) throws IOException {
        writeTag(i3, 3);
        writeGroupNoTag(messageLite, schema);
        writeTag(i3, 4);
    }

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new HeapNioEncoder(byteBuffer);
        }
        if (byteBuffer.isDirect() && !byteBuffer.isReadOnly()) {
            if (UnsafeDirectNioEncoder.isSupported()) {
                return newUnsafeInstance(byteBuffer);
            }
            return newSafeInstance(byteBuffer);
        }
        throw new IllegalArgumentException("ByteBuffer is read-only");
    }

    @Deprecated
    public static CodedOutputStream newInstance(ByteBuffer byteBuffer, int i3) {
        return newInstance(byteBuffer);
    }

    public static CodedOutputStream newInstance(ByteOutput byteOutput, int i3) {
        if (i3 >= 0) {
            return new ByteOutputEncoder(byteOutput, i3);
        }
        throw new IllegalArgumentException("bufferSize must be positive");
    }
}
