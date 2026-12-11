package io.netty.handler.codec.http2;

import com.realsil.sdk.bbpro.params.Mmi;
import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;
import okio.Utf8;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class HpackDecoder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Http2Exception DECODE_ILLEGAL_INDEX_VALUE;
    private static final Http2Exception DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
    private static final Http2Exception INDEX_HEADER_ILLEGAL_INDEX_VALUE;
    private static final Http2Exception INVALID_MAX_DYNAMIC_TABLE_SIZE;
    private static final Http2Exception MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED;
    private static final byte READ_HEADER_REPRESENTATION = 0;
    private static final byte READ_INDEXED_HEADER = 2;
    private static final byte READ_INDEXED_HEADER_NAME = 3;
    private static final byte READ_LITERAL_HEADER_NAME = 6;
    private static final byte READ_LITERAL_HEADER_NAME_LENGTH = 5;
    private static final byte READ_LITERAL_HEADER_NAME_LENGTH_PREFIX = 4;
    private static final byte READ_LITERAL_HEADER_VALUE = 9;
    private static final byte READ_LITERAL_HEADER_VALUE_LENGTH = 8;
    private static final byte READ_LITERAL_HEADER_VALUE_LENGTH_PREFIX = 7;
    private static final byte READ_MAX_DYNAMIC_TABLE_SIZE = 1;
    private static final Http2Exception READ_NAME_ILLEGAL_INDEX_VALUE;
    private long encoderMaxDynamicTableSize;
    private final HpackDynamicTable hpackDynamicTable;
    private final HpackHuffmanDecoder hpackHuffmanDecoder;
    private long maxDynamicTableSize;
    private boolean maxDynamicTableSizeChangeRequired;
    private long maxHeaderListSize;
    private long maxHeaderListSizeGoAway;

    /* JADX INFO: renamed from: io.netty.handler.codec.http2.HpackDecoder$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType;

        static {
            int[] iArr = new int[HpackUtil.IndexType.values().length];
            $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType = iArr;
            try {
                iArr[HpackUtil.IndexType.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[HpackUtil.IndexType.NEVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[HpackUtil.IndexType.INCREMENTAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum HeaderType {
        REGULAR_HEADER,
        REQUEST_PSEUDO_HEADER,
        RESPONSE_PSEUDO_HEADER
    }

    static {
        Http2Error http2Error = Http2Error.COMPRESSION_ERROR;
        DECODE_ULE_128_DECOMPRESSION_EXCEPTION = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - decompression failure", new Object[0]), HpackDecoder.class, "decodeULE128(..)");
        DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - long overflow", new Object[0]), HpackDecoder.class, "decodeULE128(..)");
        DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - int overflow", new Object[0]), HpackDecoder.class, "decodeULE128ToInt(..)");
        DECODE_ILLEGAL_INDEX_VALUE = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - illegal index value", new Object[0]), HpackDecoder.class, "decode(..)");
        INDEX_HEADER_ILLEGAL_INDEX_VALUE = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - illegal index value", new Object[0]), HpackDecoder.class, "indexHeader(..)");
        READ_NAME_ILLEGAL_INDEX_VALUE = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - illegal index value", new Object[0]), HpackDecoder.class, "readName(..)");
        INVALID_MAX_DYNAMIC_TABLE_SIZE = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - invalid max dynamic table size", new Object[0]), HpackDecoder.class, "setDynamicTableSize(..)");
        MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED = (Http2Exception) ThrowableUtil.unknownStackTrace(Http2Exception.connectionError(http2Error, "HPACK - max dynamic table size change required", new Object[0]), HpackDecoder.class, "decode(..)");
    }

    public HpackDecoder(long j, int i3) {
        this(j, i3, 4096);
    }

    private long addHeader(Http2Headers http2Headers, CharSequence charSequence, CharSequence charSequence2, long j) throws Http2Exception {
        long jSizeOf = j + HpackHeaderField.sizeOf(charSequence, charSequence2);
        long j2 = this.maxHeaderListSizeGoAway;
        if (jSizeOf > j2) {
            Http2CodecUtil.headerListSizeExceeded(j2);
        }
        http2Headers.add(charSequence, charSequence2);
        return jSizeOf;
    }

    public static int decodeULE128(ByteBuf byteBuf, int i3) throws Http2Exception {
        int i10 = byteBuf.readerIndex();
        long jDecodeULE128 = decodeULE128(byteBuf, i3);
        if (jDecodeULE128 <= 2147483647L) {
            return (int) jDecodeULE128;
        }
        byteBuf.readerIndex(i10);
        throw DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
    }

    private HpackHeaderField getIndexedHeader(int i3) throws Http2Exception {
        int i10 = HpackStaticTable.length;
        if (i3 <= i10) {
            return HpackStaticTable.getEntry(i3);
        }
        if (i3 - i10 <= this.hpackDynamicTable.length()) {
            return this.hpackDynamicTable.getEntry(i3 - i10);
        }
        throw INDEX_HEADER_ILLEGAL_INDEX_VALUE;
    }

    private long insertHeader(Http2Headers http2Headers, CharSequence charSequence, CharSequence charSequence2, HpackUtil.IndexType indexType, long j) throws Http2Exception {
        long jAddHeader = addHeader(http2Headers, charSequence, charSequence2, j);
        int i3 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType[indexType.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return jAddHeader;
        }
        if (i3 != 3) {
            throw new Error("should not reach here");
        }
        this.hpackDynamicTable.add(new HpackHeaderField(charSequence, charSequence2));
        return jAddHeader;
    }

    private static IllegalArgumentException notEnoughDataException(ByteBuf byteBuf) {
        return new IllegalArgumentException("decode only works with an entire header block! " + byteBuf);
    }

    private CharSequence readName(int i3) throws Http2Exception {
        int i10 = HpackStaticTable.length;
        if (i3 <= i10) {
            return HpackStaticTable.getEntry(i3).name;
        }
        if (i3 - i10 <= this.hpackDynamicTable.length()) {
            return this.hpackDynamicTable.getEntry(i3 - i10).name;
        }
        throw READ_NAME_ILLEGAL_INDEX_VALUE;
    }

    private CharSequence readStringLiteral(ByteBuf byteBuf, int i3, boolean z10) throws Http2Exception {
        if (z10) {
            return this.hpackHuffmanDecoder.decode(byteBuf, i3);
        }
        byte[] bArr = new byte[i3];
        byteBuf.readBytes(bArr);
        return new AsciiString(bArr, false);
    }

    private void setDynamicTableSize(long j) throws Http2Exception {
        if (j > this.maxDynamicTableSize) {
            throw INVALID_MAX_DYNAMIC_TABLE_SIZE;
        }
        this.encoderMaxDynamicTableSize = j;
        this.maxDynamicTableSizeChangeRequired = false;
        this.hpackDynamicTable.setCapacity(j);
    }

    private HeaderType validate(CharSequence charSequence, HeaderType headerType, boolean z10) throws Http2Exception {
        if (!z10) {
            return null;
        }
        if (!Http2Headers.PseudoHeaderName.hasPseudoHeaderFormat(charSequence)) {
            return HeaderType.REGULAR_HEADER;
        }
        if (headerType == HeaderType.REGULAR_HEADER) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Pseudo-header field '%s' found after regular header.", charSequence);
        }
        Http2Headers.PseudoHeaderName pseudoHeader = Http2Headers.PseudoHeaderName.getPseudoHeader(charSequence);
        if (pseudoHeader == null) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 pseudo-header '%s' encountered.", charSequence);
        }
        HeaderType headerType2 = pseudoHeader.isRequestOnly() ? HeaderType.REQUEST_PSEUDO_HEADER : HeaderType.RESPONSE_PSEUDO_HEADER;
        if (headerType == null || headerType2 == headerType) {
            return headerType2;
        }
        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Mix of request and response pseudo-headers.", new Object[0]);
    }

    public void decode(int i3, ByteBuf byteBuf, Http2Headers http2Headers, boolean z10) throws Http2Exception {
        HpackUtil.IndexType indexType;
        HeaderType headerTypeValidate;
        CharSequence charSequence;
        HpackUtil.IndexType indexType2;
        long jInsertHeader = 0;
        CharSequence name = null;
        int i10 = 0;
        int i11 = 0;
        int length = 0;
        int iDecodeULE128 = 0;
        boolean z11 = false;
        HpackUtil.IndexType indexType3 = HpackUtil.IndexType.NONE;
        HeaderType headerTypeValidate2 = null;
        while (byteBuf.isReadable()) {
            switch (i10) {
                case 0:
                    charSequence = name;
                    indexType2 = indexType3;
                    byte b10 = byteBuf.readByte();
                    if (this.maxDynamicTableSizeChangeRequired && (b10 & 224) != 32) {
                        throw MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED;
                    }
                    if (b10 >= 0) {
                        i10 = 4;
                        if ((b10 & 64) == 64) {
                            indexType3 = HpackUtil.IndexType.INCREMENTAL;
                            i11 = b10 & Utf8.REPLACEMENT_BYTE;
                            if (i11 != 0) {
                                if (i11 != 63) {
                                    name = readName(i11);
                                    headerTypeValidate2 = validate(name, headerTypeValidate2, z10);
                                    length = name.length();
                                    i10 = 7;
                                } else {
                                    i10 = 3;
                                }
                            }
                            name = charSequence;
                        } else if ((b10 & 32) == 32) {
                            i11 = b10 & 31;
                            if (i11 == 31) {
                                i10 = 1;
                            } else {
                                setDynamicTableSize(i11);
                                name = charSequence;
                                indexType3 = indexType2;
                                i10 = 0;
                            }
                        } else {
                            indexType3 = (b10 & 16) == 16 ? HpackUtil.IndexType.NEVER : HpackUtil.IndexType.NONE;
                            i11 = b10 & 15;
                            if (i11 != 0) {
                                if (i11 != 15) {
                                    name = readName(i11);
                                    headerTypeValidate2 = validate(name, headerTypeValidate2, z10);
                                    length = name.length();
                                    i10 = 7;
                                } else {
                                    i10 = 3;
                                }
                            }
                            name = charSequence;
                        }
                        break;
                    } else {
                        i11 = b10 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
                        if (i11 == 0) {
                            throw DECODE_ILLEGAL_INDEX_VALUE;
                        }
                        if (i11 != 127) {
                            HpackHeaderField indexedHeader = getIndexedHeader(i11);
                            HeaderType headerTypeValidate3 = validate(indexedHeader.name, headerTypeValidate2, z10);
                            jInsertHeader = addHeader(http2Headers, indexedHeader.name, indexedHeader.value, jInsertHeader);
                            headerTypeValidate2 = headerTypeValidate3;
                        } else {
                            i10 = 2;
                        }
                    }
                    name = charSequence;
                    indexType3 = indexType2;
                    break;
                    break;
                case 1:
                    setDynamicTableSize(decodeULE128(byteBuf, i11));
                    name = name;
                    i10 = 0;
                    break;
                case 2:
                    charSequence = name;
                    indexType2 = indexType3;
                    HpackHeaderField indexedHeader2 = getIndexedHeader(decodeULE128(byteBuf, i11));
                    HeaderType headerTypeValidate4 = validate(indexedHeader2.name, headerTypeValidate2, z10);
                    jInsertHeader = addHeader(http2Headers, indexedHeader2.name, indexedHeader2.value, jInsertHeader);
                    headerTypeValidate2 = headerTypeValidate4;
                    name = charSequence;
                    indexType3 = indexType2;
                    i10 = 0;
                    break;
                case 3:
                    name = readName(decodeULE128(byteBuf, i11));
                    headerTypeValidate2 = validate(name, headerTypeValidate2, z10);
                    length = name.length();
                    i10 = 7;
                    break;
                case 4:
                    charSequence = name;
                    indexType2 = indexType3;
                    byte b11 = byteBuf.readByte();
                    z11 = (b11 & 128) == 128;
                    i11 = b11 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
                    if (i11 != 127) {
                        long j = i11;
                        long j2 = this.maxHeaderListSizeGoAway;
                        if (j > j2 - jInsertHeader) {
                            Http2CodecUtil.headerListSizeExceeded(j2);
                        }
                        length = i11;
                        name = charSequence;
                        indexType3 = indexType2;
                        i10 = 6;
                    } else {
                        i10 = 5;
                        name = charSequence;
                        indexType3 = indexType2;
                    }
                    break;
                case 5:
                    charSequence = name;
                    indexType2 = indexType3;
                    length = decodeULE128(byteBuf, i11);
                    long j3 = length;
                    long j9 = this.maxHeaderListSizeGoAway;
                    if (j3 > j9 - jInsertHeader) {
                        Http2CodecUtil.headerListSizeExceeded(j9);
                    }
                    name = charSequence;
                    indexType3 = indexType2;
                    i10 = 6;
                    break;
                case 6:
                    indexType2 = indexType3;
                    if (byteBuf.readableBytes() < length) {
                        throw notEnoughDataException(byteBuf);
                    }
                    name = readStringLiteral(byteBuf, length, z11);
                    headerTypeValidate2 = validate(name, headerTypeValidate2, z10);
                    i10 = 7;
                    indexType3 = indexType2;
                    break;
                    break;
                case 7:
                    indexType = indexType3;
                    byte b12 = byteBuf.readByte();
                    z11 = (b12 & 128) == 128;
                    i11 = b12 & Mmi.BBPro.AU_MMI_RWS_ENGAGED_COUNT;
                    if (i11 == 0) {
                        headerTypeValidate = validate(name, headerTypeValidate2, z10);
                        indexType3 = indexType;
                        jInsertHeader = insertHeader(http2Headers, name, AsciiString.EMPTY_STRING, indexType3, jInsertHeader);
                        headerTypeValidate2 = headerTypeValidate;
                        i10 = 0;
                    } else {
                        if (i11 != 127) {
                            long j10 = ((long) i11) + ((long) length);
                            long j11 = this.maxHeaderListSizeGoAway;
                            if (j10 > j11 - jInsertHeader) {
                                Http2CodecUtil.headerListSizeExceeded(j11);
                            }
                            iDecodeULE128 = i11;
                            i10 = 9;
                        } else {
                            i10 = 8;
                        }
                        indexType3 = indexType;
                    }
                    break;
                case 8:
                    iDecodeULE128 = decodeULE128(byteBuf, i11);
                    indexType = indexType3;
                    long j12 = ((long) iDecodeULE128) + ((long) length);
                    long j13 = this.maxHeaderListSizeGoAway;
                    if (j12 > j13 - jInsertHeader) {
                        Http2CodecUtil.headerListSizeExceeded(j13);
                    }
                    i10 = 9;
                    indexType3 = indexType;
                    break;
                case 9:
                    if (byteBuf.readableBytes() < iDecodeULE128) {
                        throw notEnoughDataException(byteBuf);
                    }
                    CharSequence stringLiteral = readStringLiteral(byteBuf, iDecodeULE128, z11);
                    headerTypeValidate = validate(name, headerTypeValidate2, z10);
                    jInsertHeader = insertHeader(http2Headers, name, stringLiteral, indexType3, jInsertHeader);
                    headerTypeValidate2 = headerTypeValidate;
                    i10 = 0;
                    break;
                    break;
                default:
                    throw new Error(B.b(i10, "should not reach here state: "));
            }
        }
        long j14 = this.maxHeaderListSize;
        if (jInsertHeader > j14) {
            Http2CodecUtil.headerListSizeExceeded(i3, j14, true);
        }
        if (i10 != 0) {
            throw Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, "Incomplete header block fragment.", new Object[0]);
        }
    }

    public HpackHeaderField getHeaderField(int i3) {
        return this.hpackDynamicTable.getEntry(i3 + 1);
    }

    public long getMaxHeaderListSize() {
        return this.maxHeaderListSize;
    }

    public long getMaxHeaderListSizeGoAway() {
        return this.maxHeaderListSizeGoAway;
    }

    public long getMaxHeaderTableSize() {
        return this.hpackDynamicTable.capacity();
    }

    public int length() {
        return this.hpackDynamicTable.length();
    }

    public void setMaxHeaderListSize(long j, long j2) throws Http2Exception {
        if (j2 < j || j2 < 0) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Header List Size GO_AWAY %d must be positive and >= %d", Long.valueOf(j2), Long.valueOf(j));
        }
        if (j < 0 || j > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header List Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j));
        }
        this.maxHeaderListSize = j;
        this.maxHeaderListSizeGoAway = j2;
    }

    public void setMaxHeaderTableSize(long j) throws Http2Exception {
        if (j < 0 || j > 4294967295L) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Header Table Size must be >= %d and <= %d but was %d", 0L, 4294967295L, Long.valueOf(j));
        }
        this.maxDynamicTableSize = j;
        if (j < this.encoderMaxDynamicTableSize) {
            this.maxDynamicTableSizeChangeRequired = true;
            this.hpackDynamicTable.setCapacity(j);
        }
    }

    public long size() {
        return this.hpackDynamicTable.size();
    }

    public HpackDecoder(long j, int i3, int i10) {
        this.maxHeaderListSize = ObjectUtil.checkPositive(j, "maxHeaderListSize");
        this.maxHeaderListSizeGoAway = Http2CodecUtil.calculateMaxHeaderListSizeGoAway(j);
        long j2 = i10;
        this.encoderMaxDynamicTableSize = j2;
        this.maxDynamicTableSize = j2;
        this.maxDynamicTableSizeChangeRequired = false;
        this.hpackDynamicTable = new HpackDynamicTable(j2);
        this.hpackHuffmanDecoder = new HpackHuffmanDecoder(i3);
    }

    public static long decodeULE128(ByteBuf byteBuf, long j) throws Http2Exception {
        int i3 = 0;
        boolean z10 = j == 0;
        int iWriterIndex = byteBuf.writerIndex();
        int i10 = byteBuf.readerIndex();
        while (i10 < iWriterIndex) {
            byte b10 = byteBuf.getByte(i10);
            if (i3 == 56 && ((b10 & 128) != 0 || (b10 == 127 && !z10))) {
                throw DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
            }
            if ((b10 & 128) == 0) {
                byteBuf.readerIndex(i10 + 1);
                return j + ((((long) b10) & 127) << i3);
            }
            j += (((long) b10) & 127) << i3;
            i10++;
            i3 += 7;
        }
        throw DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
    }
}
