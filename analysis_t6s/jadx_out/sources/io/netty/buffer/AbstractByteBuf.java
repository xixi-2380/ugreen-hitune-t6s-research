package io.netty.buffer;

import D0.c;
import androidx.appcompat.widget.d1;
import com.baidu.platform.comapi.map.MapBundleKey;
import io.netty.util.ByteProcessor;
import io.netty.util.CharsetUtil;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractByteBuf extends ByteBuf {
    private static final String PROP_MODE = "io.netty.buffer.bytebuf.checkAccessible";
    private static final boolean checkAccessible;
    static final ResourceLeakDetector<ByteBuf> leakDetector;
    private static final InternalLogger logger;
    private int markedReaderIndex;
    private int markedWriterIndex;
    private int maxCapacity;
    int readerIndex;
    int writerIndex;

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) AbstractByteBuf.class);
        logger = internalLoggerFactory;
        boolean z10 = SystemPropertyUtil.getBoolean(PROP_MODE, true);
        checkAccessible = z10;
        if (internalLoggerFactory.isDebugEnabled()) {
            internalLoggerFactory.debug("-D{}: {}", PROP_MODE, Boolean.valueOf(z10));
        }
        leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(ByteBuf.class);
    }

    public AbstractByteBuf(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "maxCapacity: ", " (expected: >= 0)"));
        }
        this.maxCapacity = i3;
    }

    private void checkReadableBytes0(int i3) {
        ensureAccessible();
        if (this.readerIndex > this.writerIndex - i3) {
            throw new IndexOutOfBoundsException(String.format("readerIndex(%d) + length(%d) exceeds writerIndex(%d): %s", Integer.valueOf(this.readerIndex), Integer.valueOf(i3), Integer.valueOf(this.writerIndex), this));
        }
    }

    private int forEachByteAsc0(int i3, int i10, ByteProcessor byteProcessor) throws Exception {
        while (i3 < i10) {
            if (!byteProcessor.process(_getByte(i3))) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    private int forEachByteDesc0(int i3, int i10, ByteProcessor byteProcessor) throws Exception {
        while (i3 >= i10) {
            if (!byteProcessor.process(_getByte(i3))) {
                return i3;
            }
            i3--;
        }
        return -1;
    }

    private int setCharSequence0(int i3, CharSequence charSequence, Charset charset, boolean z10) {
        if (charset.equals(CharsetUtil.UTF_8)) {
            int iUtf8MaxBytes = ByteBufUtil.utf8MaxBytes(charSequence);
            if (z10) {
                ensureWritable0(iUtf8MaxBytes);
                checkIndex0(i3, iUtf8MaxBytes);
            } else {
                checkIndex(i3, iUtf8MaxBytes);
            }
            return ByteBufUtil.writeUtf8(this, i3, charSequence, charSequence.length());
        }
        if (!charset.equals(CharsetUtil.US_ASCII) && !charset.equals(CharsetUtil.ISO_8859_1)) {
            byte[] bytes = charSequence.toString().getBytes(charset);
            if (z10) {
                ensureWritable0(bytes.length);
            }
            setBytes(i3, bytes);
            return bytes.length;
        }
        int length = charSequence.length();
        if (z10) {
            ensureWritable0(length);
            checkIndex0(i3, length);
        } else {
            checkIndex(i3, length);
        }
        return ByteBufUtil.writeAscii(this, i3, charSequence, length);
    }

    public abstract byte _getByte(int i3);

    public abstract int _getInt(int i3);

    public abstract int _getIntLE(int i3);

    public abstract long _getLong(int i3);

    public abstract long _getLongLE(int i3);

    public abstract short _getShort(int i3);

    public abstract short _getShortLE(int i3);

    public abstract int _getUnsignedMedium(int i3);

    public abstract int _getUnsignedMediumLE(int i3);

    public abstract void _setByte(int i3, int i10);

    public abstract void _setInt(int i3, int i10);

    public abstract void _setIntLE(int i3, int i10);

    public abstract void _setLong(int i3, long j);

    public abstract void _setLongLE(int i3, long j);

    public abstract void _setMedium(int i3, int i10);

    public abstract void _setMediumLE(int i3, int i10);

    public abstract void _setShort(int i3, int i10);

    public abstract void _setShortLE(int i3, int i10);

    public final void adjustMarkers(int i3) {
        int i10 = this.markedReaderIndex;
        if (i10 > i3) {
            this.markedReaderIndex = i10 - i3;
            this.markedWriterIndex -= i3;
            return;
        }
        this.markedReaderIndex = 0;
        int i11 = this.markedWriterIndex;
        if (i11 <= i3) {
            this.markedWriterIndex = 0;
        } else {
            this.markedWriterIndex = i11 - i3;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf asReadOnly() {
        return isReadOnly() ? this : Unpooled.unmodifiableBuffer(this);
    }

    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(byte b10) {
        return bytesBefore(readerIndex(), readableBytes(), b10);
    }

    public final void checkDstIndex(int i3, int i10, int i11, int i12) {
        checkIndex(i3, i10);
        if (MathUtil.isOutOfBounds(i11, i10, i12)) {
            throw new IndexOutOfBoundsException(String.format("dstIndex: %d, length: %d (expected: range(0, %d))", Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(i12)));
        }
    }

    public final void checkIndex(int i3) {
        checkIndex(i3, 1);
    }

    public final void checkIndex0(int i3, int i10) {
        if (MathUtil.isOutOfBounds(i3, i10, capacity())) {
            throw new IndexOutOfBoundsException(String.format("index: %d, length: %d (expected: range(0, %d))", Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(capacity())));
        }
    }

    public final void checkNewCapacity(int i3) {
        ensureAccessible();
        if (i3 < 0 || i3 > maxCapacity()) {
            StringBuilder sbP = c.p(i3, "newCapacity: ", " (expected: 0-");
            sbP.append(maxCapacity());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString());
        }
    }

    public final void checkReadableBytes(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "minimumReadableBytes: ", " (expected: >= 0)"));
        }
        checkReadableBytes0(i3);
    }

    public final void checkSrcIndex(int i3, int i10, int i11, int i12) {
        checkIndex(i3, i10);
        if (MathUtil.isOutOfBounds(i11, i10, i12)) {
            throw new IndexOutOfBoundsException(String.format("srcIndex: %d, length: %d (expected: range(0, %d))", Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(i12)));
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf clear() {
        this.writerIndex = 0;
        this.readerIndex = 0;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf copy() {
        return copy(this.readerIndex, readableBytes());
    }

    public final void discardMarks() {
        this.markedWriterIndex = 0;
        this.markedReaderIndex = 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf discardReadBytes() {
        ensureAccessible();
        int i3 = this.readerIndex;
        if (i3 == 0) {
            return this;
        }
        int i10 = this.writerIndex;
        if (i3 == i10) {
            adjustMarkers(i3);
            this.readerIndex = 0;
            this.writerIndex = 0;
            return this;
        }
        setBytes(0, this, i3, i10 - i3);
        int i11 = this.writerIndex;
        int i12 = this.readerIndex;
        this.writerIndex = i11 - i12;
        adjustMarkers(i12);
        this.readerIndex = 0;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf discardSomeReadBytes() {
        ensureAccessible();
        int i3 = this.readerIndex;
        if (i3 != 0) {
            if (i3 == this.writerIndex) {
                adjustMarkers(i3);
                this.readerIndex = 0;
                this.writerIndex = 0;
                return this;
            }
            if (i3 >= (capacity() >>> 1)) {
                int i10 = this.readerIndex;
                setBytes(0, this, i10, this.writerIndex - i10);
                int i11 = this.writerIndex;
                int i12 = this.readerIndex;
                this.writerIndex = i11 - i12;
                adjustMarkers(i12);
                this.readerIndex = 0;
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf duplicate() {
        return new UnpooledDuplicatedByteBuf(this);
    }

    public final void ensureAccessible() {
        if (checkAccessible && refCnt() == 0) {
            throw new IllegalReferenceCountException(0);
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf ensureWritable(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(String.format("minWritableBytes: %d (expected: >= 0)", Integer.valueOf(i3)));
        }
        ensureWritable0(i3);
        return this;
    }

    public final void ensureWritable0(int i3) {
        ensureAccessible();
        if (i3 <= writableBytes()) {
            return;
        }
        if (i3 > this.maxCapacity - this.writerIndex) {
            throw new IndexOutOfBoundsException(String.format("writerIndex(%d) + minWritableBytes(%d) exceeds maxCapacity(%d): %s", Integer.valueOf(this.writerIndex), Integer.valueOf(i3), Integer.valueOf(this.maxCapacity), this));
        }
        capacity(alloc().calculateNewCapacity(this.writerIndex + i3, this.maxCapacity));
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ByteBuf) && ByteBufUtil.equals(this, (ByteBuf) obj);
        }
        return true;
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByte(ByteProcessor byteProcessor) {
        ensureAccessible();
        try {
            return forEachByteAsc0(this.readerIndex, this.writerIndex, byteProcessor);
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByteDesc(ByteProcessor byteProcessor) {
        ensureAccessible();
        try {
            return forEachByteDesc0(this.writerIndex - 1, this.readerIndex, byteProcessor);
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean getBoolean(int i3) {
        return getByte(i3) != 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte getByte(int i3) {
        checkIndex(i3);
        return _getByte(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, byte[] bArr) {
        getBytes(i3, bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public char getChar(int i3) {
        return (char) getShort(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public CharSequence getCharSequence(int i3, int i10, Charset charset) {
        return toString(i3, i10, charset);
    }

    @Override // io.netty.buffer.ByteBuf
    public double getDouble(int i3) {
        return Double.longBitsToDouble(getLong(i3));
    }

    @Override // io.netty.buffer.ByteBuf
    public float getFloat(int i3) {
        return Float.intBitsToFloat(getInt(i3));
    }

    @Override // io.netty.buffer.ByteBuf
    public int getInt(int i3) {
        checkIndex(i3, 4);
        return _getInt(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getIntLE(int i3) {
        checkIndex(i3, 4);
        return _getIntLE(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public long getLong(int i3) {
        checkIndex(i3, 8);
        return _getLong(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public long getLongLE(int i3) {
        checkIndex(i3, 8);
        return _getLongLE(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getMedium(int i3) {
        int unsignedMedium = getUnsignedMedium(i3);
        return (8388608 & unsignedMedium) != 0 ? unsignedMedium | (-16777216) : unsignedMedium;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getMediumLE(int i3) {
        int unsignedMediumLE = getUnsignedMediumLE(i3);
        return (8388608 & unsignedMediumLE) != 0 ? unsignedMediumLE | (-16777216) : unsignedMediumLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public short getShort(int i3) {
        checkIndex(i3, 2);
        return _getShort(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public short getShortLE(int i3) {
        checkIndex(i3, 2);
        return _getShortLE(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public short getUnsignedByte(int i3) {
        return (short) (getByte(i3) & 255);
    }

    @Override // io.netty.buffer.ByteBuf
    public long getUnsignedInt(int i3) {
        return ((long) getInt(i3)) & 4294967295L;
    }

    @Override // io.netty.buffer.ByteBuf
    public long getUnsignedIntLE(int i3) {
        return ((long) getIntLE(i3)) & 4294967295L;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedMedium(int i3) {
        checkIndex(i3, 3);
        return _getUnsignedMedium(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedMediumLE(int i3) {
        checkIndex(i3, 3);
        return _getUnsignedMediumLE(i3);
    }

    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedShort(int i3) {
        return getShort(i3) & 65535;
    }

    @Override // io.netty.buffer.ByteBuf
    public int getUnsignedShortLE(int i3) {
        return getShortLE(i3) & 65535;
    }

    @Override // io.netty.buffer.ByteBuf
    public int hashCode() {
        return ByteBufUtil.hashCode(this);
    }

    @Override // io.netty.buffer.ByteBuf
    public int indexOf(int i3, int i10, byte b10) {
        return ByteBufUtil.indexOf(this, i3, i10, b10);
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadOnly() {
        return false;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadable() {
        return this.writerIndex > this.readerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isWritable() {
        return capacity() > this.writerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf markReaderIndex() {
        this.markedReaderIndex = this.readerIndex;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf markWriterIndex() {
        this.markedWriterIndex = this.writerIndex;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int maxCapacity() {
        return this.maxCapacity;
    }

    @Override // io.netty.buffer.ByteBuf
    public int maxWritableBytes() {
        return maxCapacity() - this.writerIndex;
    }

    public SwappedByteBuf newSwappedByteBuf() {
        return new SwappedByteBuf(this);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer() {
        return nioBuffer(this.readerIndex, readableBytes());
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuffer[] nioBuffers() {
        return nioBuffers(this.readerIndex, readableBytes());
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf order(ByteOrder byteOrder) {
        if (byteOrder != null) {
            return byteOrder == order() ? this : newSwappedByteBuf();
        }
        throw new NullPointerException("endianness");
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean readBoolean() {
        return readByte() != 0;
    }

    @Override // io.netty.buffer.ByteBuf
    public byte readByte() {
        checkReadableBytes0(1);
        int i3 = this.readerIndex;
        byte b_getByte = _getByte(i3);
        this.readerIndex = i3 + 1;
        return b_getByte;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(int i3) {
        checkReadableBytes(i3);
        if (i3 == 0) {
            return Unpooled.EMPTY_BUFFER;
        }
        ByteBuf byteBufBuffer = alloc().buffer(i3, this.maxCapacity);
        byteBufBuffer.writeBytes(this, this.readerIndex, i3);
        this.readerIndex += i3;
        return byteBufBuffer;
    }

    @Override // io.netty.buffer.ByteBuf
    public char readChar() {
        return (char) readShort();
    }

    @Override // io.netty.buffer.ByteBuf
    public CharSequence readCharSequence(int i3, Charset charset) {
        CharSequence charSequence = getCharSequence(this.readerIndex, i3, charset);
        this.readerIndex += i3;
        return charSequence;
    }

    @Override // io.netty.buffer.ByteBuf
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // io.netty.buffer.ByteBuf
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // io.netty.buffer.ByteBuf
    public int readInt() {
        checkReadableBytes0(4);
        int i_getInt = _getInt(this.readerIndex);
        this.readerIndex += 4;
        return i_getInt;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readIntLE() {
        checkReadableBytes0(4);
        int i_getIntLE = _getIntLE(this.readerIndex);
        this.readerIndex += 4;
        return i_getIntLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public long readLong() {
        checkReadableBytes0(8);
        long j_getLong = _getLong(this.readerIndex);
        this.readerIndex += 8;
        return j_getLong;
    }

    @Override // io.netty.buffer.ByteBuf
    public long readLongLE() {
        checkReadableBytes0(8);
        long j_getLongLE = _getLongLE(this.readerIndex);
        this.readerIndex += 8;
        return j_getLongLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readMedium() {
        int unsignedMedium = readUnsignedMedium();
        return (8388608 & unsignedMedium) != 0 ? unsignedMedium | (-16777216) : unsignedMedium;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readMediumLE() {
        int unsignedMediumLE = readUnsignedMediumLE();
        return (8388608 & unsignedMediumLE) != 0 ? unsignedMediumLE | (-16777216) : unsignedMediumLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readRetainedSlice(int i3) {
        checkReadableBytes(i3);
        ByteBuf byteBufRetainedSlice = retainedSlice(this.readerIndex, i3);
        this.readerIndex += i3;
        return byteBufRetainedSlice;
    }

    @Override // io.netty.buffer.ByteBuf
    public short readShort() {
        checkReadableBytes0(2);
        short s_getShort = _getShort(this.readerIndex);
        this.readerIndex += 2;
        return s_getShort;
    }

    @Override // io.netty.buffer.ByteBuf
    public short readShortLE() {
        checkReadableBytes0(2);
        short s_getShortLE = _getShortLE(this.readerIndex);
        this.readerIndex += 2;
        return s_getShortLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readSlice(int i3) {
        checkReadableBytes(i3);
        ByteBuf byteBufSlice = slice(this.readerIndex, i3);
        this.readerIndex += i3;
        return byteBufSlice;
    }

    @Override // io.netty.buffer.ByteBuf
    public short readUnsignedByte() {
        return (short) (readByte() & 255);
    }

    @Override // io.netty.buffer.ByteBuf
    public long readUnsignedInt() {
        return ((long) readInt()) & 4294967295L;
    }

    @Override // io.netty.buffer.ByteBuf
    public long readUnsignedIntLE() {
        return ((long) readIntLE()) & 4294967295L;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedMedium() {
        checkReadableBytes0(3);
        int i_getUnsignedMedium = _getUnsignedMedium(this.readerIndex);
        this.readerIndex += 3;
        return i_getUnsignedMedium;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedMediumLE() {
        checkReadableBytes0(3);
        int i_getUnsignedMediumLE = _getUnsignedMediumLE(this.readerIndex);
        this.readerIndex += 3;
        return i_getUnsignedMediumLE;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedShort() {
        return readShort() & 65535;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readUnsignedShortLE() {
        return readShortLE() & 65535;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readableBytes() {
        return this.writerIndex - this.readerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readerIndex() {
        return this.readerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf resetReaderIndex() {
        readerIndex(this.markedReaderIndex);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf resetWriterIndex() {
        writerIndex(this.markedWriterIndex);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedDuplicate() {
        return duplicate().retain();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice() {
        return slice().retain();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBoolean(int i3, boolean z10) {
        setByte(i3, z10 ? 1 : 0);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setByte(int i3, int i10) {
        checkIndex(i3);
        _setByte(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, byte[] bArr) {
        setBytes(i3, bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setChar(int i3, int i10) {
        setShort(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int setCharSequence(int i3, CharSequence charSequence, Charset charset) {
        return setCharSequence0(i3, charSequence, charset, false);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setDouble(int i3, double d10) {
        setLong(i3, Double.doubleToRawLongBits(d10));
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setFloat(int i3, float f10) {
        setInt(i3, Float.floatToRawIntBits(f10));
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setIndex(int i3, int i10) {
        if (i3 < 0 || i3 > i10 || i10 > capacity()) {
            throw new IndexOutOfBoundsException(String.format("readerIndex: %d, writerIndex: %d (expected: 0 <= readerIndex <= writerIndex <= capacity(%d))", Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(capacity())));
        }
        setIndex0(i3, i10);
        return this;
    }

    public final void setIndex0(int i3, int i10) {
        this.readerIndex = i3;
        this.writerIndex = i10;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setInt(int i3, int i10) {
        checkIndex(i3, 4);
        _setInt(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setIntLE(int i3, int i10) {
        checkIndex(i3, 4);
        _setIntLE(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setLong(int i3, long j) {
        checkIndex(i3, 8);
        _setLong(i3, j);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setLongLE(int i3, long j) {
        checkIndex(i3, 8);
        _setLongLE(i3, j);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setMedium(int i3, int i10) {
        checkIndex(i3, 3);
        _setMedium(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setMediumLE(int i3, int i10) {
        checkIndex(i3, 3);
        _setMediumLE(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setShort(int i3, int i10) {
        checkIndex(i3, 2);
        _setShort(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setShortLE(int i3, int i10) {
        checkIndex(i3, 2);
        _setShortLE(i3, i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setZero(int i3, int i10) {
        if (i10 != 0) {
            checkIndex(i3, i10);
            int i11 = i10 & 7;
            for (int i12 = i10 >>> 3; i12 > 0; i12--) {
                _setLong(i3, 0L);
                i3 += 8;
            }
            if (i11 == 4) {
                _setInt(i3, 0);
                return this;
            }
            if (i11 < 4) {
                while (i11 > 0) {
                    _setByte(i3, 0);
                    i3++;
                    i11--;
                }
            } else {
                _setInt(i3, 0);
                int i13 = i3 + 4;
                for (int i14 = i11 - 4; i14 > 0; i14--) {
                    _setByte(i13, 0);
                    i13++;
                }
            }
        }
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf skipBytes(int i3) {
        checkReadableBytes(i3);
        this.readerIndex += i3;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf slice() {
        return slice(this.readerIndex, readableBytes());
    }

    @Override // io.netty.buffer.ByteBuf
    public String toString(Charset charset) {
        return toString(this.readerIndex, readableBytes(), charset);
    }

    @Override // io.netty.buffer.ByteBuf
    public int writableBytes() {
        return capacity() - this.writerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBoolean(boolean z10) {
        writeByte(z10 ? 1 : 0);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeByte(int i3) {
        ensureWritable0(1);
        int i10 = this.writerIndex;
        this.writerIndex = i10 + 1;
        _setByte(i10, i3);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(byte[] bArr, int i3, int i10) {
        ensureWritable(i10);
        setBytes(this.writerIndex, bArr, i3, i10);
        this.writerIndex += i10;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeChar(int i3) {
        writeShort(i3);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        int charSequence0 = setCharSequence0(this.writerIndex, charSequence, charset, true);
        this.writerIndex += charSequence0;
        return charSequence0;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeDouble(double d10) {
        writeLong(Double.doubleToRawLongBits(d10));
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeFloat(float f10) {
        writeInt(Float.floatToRawIntBits(f10));
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeInt(int i3) {
        ensureWritable0(4);
        _setInt(this.writerIndex, i3);
        this.writerIndex += 4;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeIntLE(int i3) {
        ensureWritable0(4);
        _setIntLE(this.writerIndex, i3);
        this.writerIndex += 4;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeLong(long j) {
        ensureWritable0(8);
        _setLong(this.writerIndex, j);
        this.writerIndex += 8;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeLongLE(long j) {
        ensureWritable0(8);
        _setLongLE(this.writerIndex, j);
        this.writerIndex += 8;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeMedium(int i3) {
        ensureWritable0(3);
        _setMedium(this.writerIndex, i3);
        this.writerIndex += 3;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeMediumLE(int i3) {
        ensureWritable0(3);
        _setMediumLE(this.writerIndex, i3);
        this.writerIndex += 3;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeShort(int i3) {
        ensureWritable0(2);
        _setShort(this.writerIndex, i3);
        this.writerIndex += 2;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeShortLE(int i3) {
        ensureWritable0(2);
        _setShortLE(this.writerIndex, i3);
        this.writerIndex += 2;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeZero(int i3) {
        if (i3 == 0) {
            return this;
        }
        ensureWritable(i3);
        int i10 = this.writerIndex;
        checkIndex0(i10, i3);
        int i11 = i3 & 7;
        for (int i12 = i3 >>> 3; i12 > 0; i12--) {
            _setLong(i10, 0L);
            i10 += 8;
        }
        if (i11 == 4) {
            _setInt(i10, 0);
            i10 += 4;
        } else if (i11 < 4) {
            while (i11 > 0) {
                _setByte(i10, 0);
                i10++;
                i11--;
            }
        } else {
            _setInt(i10, 0);
            i10 += 4;
            for (int i13 = i11 - 4; i13 > 0; i13--) {
                _setByte(i10, 0);
                i10++;
            }
        }
        this.writerIndex = i10;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writerIndex() {
        return this.writerIndex;
    }

    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(int i3, byte b10) {
        checkReadableBytes(i3);
        return bytesBefore(readerIndex(), i3, b10);
    }

    public final void checkIndex(int i3, int i10) {
        ensureAccessible();
        checkIndex0(i3, i10);
    }

    @Override // io.netty.buffer.ByteBuf, java.lang.Comparable
    public int compareTo(ByteBuf byteBuf) {
        return ByteBufUtil.compare(this, byteBuf);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuf byteBuf) {
        getBytes(i3, byteBuf, byteBuf.writableBytes());
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isReadable(int i3) {
        return this.writerIndex - this.readerIndex >= i3;
    }

    @Override // io.netty.buffer.ByteBuf
    public boolean isWritable(int i3) {
        return capacity() - this.writerIndex >= i3;
    }

    public final void maxCapacity(int i3) {
        this.maxCapacity = i3;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readerIndex(int i3) {
        if (i3 < 0 || i3 > this.writerIndex) {
            throw new IndexOutOfBoundsException(String.format("readerIndex: %d (expected: 0 <= readerIndex <= writerIndex(%d))", Integer.valueOf(i3), Integer.valueOf(this.writerIndex)));
        }
        this.readerIndex = i3;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice(int i3, int i10) {
        return slice(i3, i10).retain();
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuf byteBuf) {
        setBytes(i3, byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf slice(int i3, int i10) {
        ensureAccessible();
        return new UnpooledSlicedByteBuf(this, i3, i10);
    }

    @Override // io.netty.buffer.ByteBuf
    public String toString(int i3, int i10, Charset charset) {
        return ByteBufUtil.decodeString(this, i3, i10, charset);
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writerIndex(int i3) {
        if (i3 < this.readerIndex || i3 > capacity()) {
            throw new IndexOutOfBoundsException(String.format("writerIndex: %d (expected: readerIndex(%d) <= writerIndex <= capacity(%d))", Integer.valueOf(i3), Integer.valueOf(this.readerIndex), Integer.valueOf(capacity())));
        }
        this.writerIndex = i3;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i3, ByteBuf byteBuf, int i10) {
        getBytes(i3, byteBuf, byteBuf.writerIndex(), i10);
        byteBuf.writerIndex(byteBuf.writerIndex() + i10);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf setBytes(int i3, ByteBuf byteBuf, int i10) {
        checkIndex(i3, i10);
        if (byteBuf != null) {
            if (i10 <= byteBuf.readableBytes()) {
                setBytes(i3, byteBuf, byteBuf.readerIndex(), i10);
                byteBuf.readerIndex(byteBuf.readerIndex() + i10);
                return this;
            }
            throw new IndexOutOfBoundsException(String.format("length(%d) exceeds src.readableBytes(%d) where src is: %s", Integer.valueOf(i10), Integer.valueOf(byteBuf.readableBytes()), byteBuf));
        }
        throw new NullPointerException(MapBundleKey.MapObjKey.OBJ_SRC);
    }

    @Override // io.netty.buffer.ByteBuf
    public String toString() {
        if (refCnt() == 0) {
            return StringUtil.simpleClassName(this) + "(freed)";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName(this));
        sb2.append("(ridx: ");
        sb2.append(this.readerIndex);
        sb2.append(", widx: ");
        sb2.append(this.writerIndex);
        sb2.append(", cap: ");
        sb2.append(capacity());
        if (this.maxCapacity != Integer.MAX_VALUE) {
            sb2.append('/');
            sb2.append(this.maxCapacity);
        }
        ByteBuf byteBufUnwrap = unwrap();
        if (byteBufUnwrap != null) {
            sb2.append(", unwrapped: ");
            sb2.append(byteBufUnwrap);
        }
        sb2.append(')');
        return sb2.toString();
    }

    @Override // io.netty.buffer.ByteBuf
    public int bytesBefore(int i3, int i10, byte b10) {
        int iIndexOf = indexOf(i3, i10 + i3, b10);
        if (iIndexOf < 0) {
            return -1;
        }
        return iIndexOf - i3;
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByte(int i3, int i10, ByteProcessor byteProcessor) {
        checkIndex(i3, i10);
        try {
            return forEachByteAsc0(i3, i10 + i3, byteProcessor);
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public int forEachByteDesc(int i3, int i10, ByteProcessor byteProcessor) {
        checkIndex(i3, i10);
        try {
            return forEachByteDesc0((i10 + i3) - 1, i3, byteProcessor);
        } catch (Exception e10) {
            PlatformDependent.throwException(e10);
            return -1;
        }
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(byte[] bArr) {
        writeBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int ensureWritable(int i3, boolean z10) {
        ensureAccessible();
        if (i3 >= 0) {
            if (i3 <= writableBytes()) {
                return 0;
            }
            int iMaxCapacity = maxCapacity();
            int iWriterIndex = writerIndex();
            if (i3 > iMaxCapacity - iWriterIndex) {
                if (!z10 || capacity() == iMaxCapacity) {
                    return 1;
                }
                capacity(iMaxCapacity);
                return 3;
            }
            capacity(alloc().calculateNewCapacity(iWriterIndex + i3, iMaxCapacity));
            return 2;
        }
        throw new IllegalArgumentException(String.format("minWritableBytes: %d (expected: >= 0)", Integer.valueOf(i3)));
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf) {
        writeBytes(byteBuf, byteBuf.readableBytes());
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(byte[] bArr, int i3, int i10) {
        checkReadableBytes(i10);
        getBytes(this.readerIndex, bArr, i3, i10);
        this.readerIndex += i10;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf, int i3) {
        if (i3 <= byteBuf.readableBytes()) {
            writeBytes(byteBuf, byteBuf.readerIndex(), i3);
            byteBuf.readerIndex(byteBuf.readerIndex() + i3);
            return this;
        }
        throw new IndexOutOfBoundsException(String.format("length(%d) exceeds src.readableBytes(%d) where src is: %s", Integer.valueOf(i3), Integer.valueOf(byteBuf.readableBytes()), byteBuf));
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(byte[] bArr) {
        readBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf) {
        readBytes(byteBuf, byteBuf.writableBytes());
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf, int i3) {
        if (i3 <= byteBuf.writableBytes()) {
            readBytes(byteBuf, byteBuf.writerIndex(), i3);
            byteBuf.writerIndex(byteBuf.writerIndex() + i3);
            return this;
        }
        throw new IndexOutOfBoundsException(String.format("length(%d) exceeds dst.writableBytes(%d) where dst is: %s", Integer.valueOf(i3), Integer.valueOf(byteBuf.writableBytes()), byteBuf));
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuf byteBuf, int i3, int i10) {
        ensureWritable(i10);
        setBytes(this.writerIndex, byteBuf, i3, i10);
        this.writerIndex += i10;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf writeBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        ensureWritable0(iRemaining);
        setBytes(this.writerIndex, byteBuffer);
        this.writerIndex += iRemaining;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuf byteBuf, int i3, int i10) {
        checkReadableBytes(i10);
        getBytes(this.readerIndex, byteBuf, i3, i10);
        this.readerIndex += i10;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(InputStream inputStream, int i3) throws IOException {
        ensureWritable(i3);
        int bytes = setBytes(this.writerIndex, inputStream, i3);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        checkReadableBytes(iRemaining);
        getBytes(this.readerIndex, byteBuffer);
        this.readerIndex += iRemaining;
        return this;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i3) throws IOException {
        ensureWritable(i3);
        int bytes = setBytes(this.writerIndex, scatteringByteChannel, i3);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, gatheringByteChannel, i3);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public int writeBytes(FileChannel fileChannel, long j, int i3) throws IOException {
        ensureWritable(i3);
        int bytes = setBytes(this.writerIndex, fileChannel, j, i3);
        if (bytes > 0) {
            this.writerIndex += bytes;
        }
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public int readBytes(FileChannel fileChannel, long j, int i3) throws IOException {
        checkReadableBytes(i3);
        int bytes = getBytes(this.readerIndex, fileChannel, j, i3);
        this.readerIndex += bytes;
        return bytes;
    }

    @Override // io.netty.buffer.ByteBuf
    public ByteBuf readBytes(OutputStream outputStream, int i3) throws IOException {
        checkReadableBytes(i3);
        getBytes(this.readerIndex, outputStream, i3);
        this.readerIndex += i3;
        return this;
    }
}
