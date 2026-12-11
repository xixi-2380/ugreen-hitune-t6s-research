package io.netty.handler.codec.compression;

import com.jieli.lib.gif.GifError;
import io.netty.buffer.ByteBuf;
import org.eclipse.paho.client.mqttv3.MqttException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Snappy {
    private static final int COPY_1_BYTE_OFFSET = 1;
    private static final int COPY_2_BYTE_OFFSET = 2;
    private static final int COPY_4_BYTE_OFFSET = 3;
    private static final int LITERAL = 0;
    private static final int MAX_HT_SIZE = 16384;
    private static final int MIN_COMPRESSIBLE_BYTES = 15;
    private static final int NOT_ENOUGH_INPUT = -1;
    private static final int PREAMBLE_NOT_FULL = -1;
    private State state = State.READY;
    private byte tag;
    private int written;

    /* JADX INFO: renamed from: io.netty.handler.codec.compression.Snappy$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$Snappy$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$io$netty$handler$codec$compression$Snappy$State = iArr;
            try {
                iArr[State.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Snappy$State[State.READING_PREAMBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Snappy$State[State.READING_TAG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Snappy$State[State.READING_LITERAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$Snappy$State[State.READING_COPY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum State {
        READY,
        READING_PREAMBLE,
        READING_TAG,
        READING_LITERAL,
        READING_COPY
    }

    private static int bitsToEncode(int i3) {
        int iHighestOneBit = Integer.highestOneBit(i3);
        int i10 = 0;
        while (true) {
            iHighestOneBit >>= 1;
            if (iHighestOneBit == 0) {
                return i10;
            }
            i10++;
        }
    }

    public static int calculateChecksum(ByteBuf byteBuf) {
        return calculateChecksum(byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    private static int decodeCopyWith1ByteOffset(byte b10, ByteBuf byteBuf, ByteBuf byteBuf2, int i3) {
        if (!byteBuf.isReadable()) {
            return -1;
        }
        int iWriterIndex = byteBuf2.writerIndex();
        int i10 = ((b10 & 28) >> 2) + 4;
        int unsignedByte = (((b10 & 224) << 8) >> 5) | byteBuf.readUnsignedByte();
        validateOffset(unsignedByte, i3);
        byteBuf2.markReaderIndex();
        if (unsignedByte < i10) {
            for (int i11 = i10 / unsignedByte; i11 > 0; i11--) {
                byteBuf2.readerIndex(iWriterIndex - unsignedByte);
                byteBuf2.readBytes(byteBuf2, unsignedByte);
            }
            int i12 = i10 % unsignedByte;
            if (i12 != 0) {
                byteBuf2.readerIndex(iWriterIndex - unsignedByte);
                byteBuf2.readBytes(byteBuf2, i12);
            }
        } else {
            byteBuf2.readerIndex(iWriterIndex - unsignedByte);
            byteBuf2.readBytes(byteBuf2, i10);
        }
        byteBuf2.resetReaderIndex();
        return i10;
    }

    private static int decodeCopyWith2ByteOffset(byte b10, ByteBuf byteBuf, ByteBuf byteBuf2, int i3) {
        if (byteBuf.readableBytes() < 2) {
            return -1;
        }
        int iWriterIndex = byteBuf2.writerIndex();
        int i10 = ((b10 >> 2) & 63) + 1;
        int unsignedShortLE = byteBuf.readUnsignedShortLE();
        validateOffset(unsignedShortLE, i3);
        byteBuf2.markReaderIndex();
        if (unsignedShortLE < i10) {
            for (int i11 = i10 / unsignedShortLE; i11 > 0; i11--) {
                byteBuf2.readerIndex(iWriterIndex - unsignedShortLE);
                byteBuf2.readBytes(byteBuf2, unsignedShortLE);
            }
            int i12 = i10 % unsignedShortLE;
            if (i12 != 0) {
                byteBuf2.readerIndex(iWriterIndex - unsignedShortLE);
                byteBuf2.readBytes(byteBuf2, i12);
            }
        } else {
            byteBuf2.readerIndex(iWriterIndex - unsignedShortLE);
            byteBuf2.readBytes(byteBuf2, i10);
        }
        byteBuf2.resetReaderIndex();
        return i10;
    }

    private static int decodeCopyWith4ByteOffset(byte b10, ByteBuf byteBuf, ByteBuf byteBuf2, int i3) {
        if (byteBuf.readableBytes() < 4) {
            return -1;
        }
        int iWriterIndex = byteBuf2.writerIndex();
        int i10 = ((b10 >> 2) & 63) + 1;
        int intLE = byteBuf.readIntLE();
        validateOffset(intLE, i3);
        byteBuf2.markReaderIndex();
        if (intLE < i10) {
            for (int i11 = i10 / intLE; i11 > 0; i11--) {
                byteBuf2.readerIndex(iWriterIndex - intLE);
                byteBuf2.readBytes(byteBuf2, intLE);
            }
            int i12 = i10 % intLE;
            if (i12 != 0) {
                byteBuf2.readerIndex(iWriterIndex - intLE);
                byteBuf2.readBytes(byteBuf2, i12);
            }
        } else {
            byteBuf2.readerIndex(iWriterIndex - intLE);
            byteBuf2.readBytes(byteBuf2, i10);
        }
        byteBuf2.resetReaderIndex();
        return i10;
    }

    public static int decodeLiteral(byte b10, ByteBuf byteBuf, ByteBuf byteBuf2) {
        byteBuf.markReaderIndex();
        int unsignedByte = (b10 >> 2) & 63;
        switch (unsignedByte) {
            case 60:
                if (!byteBuf.isReadable()) {
                    return -1;
                }
                unsignedByte = byteBuf.readUnsignedByte();
                break;
                break;
            case 61:
                if (byteBuf.readableBytes() < 2) {
                    return -1;
                }
                unsignedByte = byteBuf.readUnsignedShortLE();
                break;
            case 62:
                if (byteBuf.readableBytes() < 3) {
                    return -1;
                }
                unsignedByte = byteBuf.readUnsignedMediumLE();
                break;
            case 63:
                if (byteBuf.readableBytes() < 4) {
                    return -1;
                }
                unsignedByte = byteBuf.readIntLE();
                break;
        }
        int i3 = unsignedByte + 1;
        if (byteBuf.readableBytes() < i3) {
            byteBuf.resetReaderIndex();
            return -1;
        }
        byteBuf2.writeBytes(byteBuf, i3);
        return i3;
    }

    private static void encodeCopy(ByteBuf byteBuf, int i3, int i10) {
        while (i10 >= 68) {
            encodeCopyWithOffset(byteBuf, i3, 64);
            i10 -= 64;
        }
        if (i10 > 64) {
            encodeCopyWithOffset(byteBuf, i3, 60);
            i10 -= 60;
        }
        encodeCopyWithOffset(byteBuf, i3, i10);
    }

    private static void encodeCopyWithOffset(ByteBuf byteBuf, int i3, int i10) {
        if (i10 < 12 && i3 < 2048) {
            byteBuf.writeByte(((i10 - 4) << 2) | 1 | ((i3 >> 8) << 5));
            byteBuf.writeByte(i3 & 255);
        } else {
            byteBuf.writeByte(((i10 - 1) << 2) | 2);
            byteBuf.writeByte(i3 & 255);
            byteBuf.writeByte((i3 >> 8) & 255);
        }
    }

    public static void encodeLiteral(ByteBuf byteBuf, ByteBuf byteBuf2, int i3) {
        if (i3 < 61) {
            byteBuf2.writeByte((i3 - 1) << 2);
        } else {
            int i10 = i3 - 1;
            int iBitsToEncode = bitsToEncode(i10) / 8;
            int i11 = iBitsToEncode + 1;
            byteBuf2.writeByte((iBitsToEncode + 60) << 2);
            for (int i12 = 0; i12 < i11; i12++) {
                byteBuf2.writeByte((i10 >> (i12 * 8)) & 255);
            }
        }
        byteBuf2.writeBytes(byteBuf, i3);
    }

    private static int findMatchingLength(ByteBuf byteBuf, int i3, int i10, int i11) {
        int i12 = 0;
        while (i10 <= i11 - 4 && byteBuf.getInt(i10) == byteBuf.getInt(i3 + i12)) {
            i10 += 4;
            i12 += 4;
        }
        while (i10 < i11 && byteBuf.getByte(i3 + i12) == byteBuf.getByte(i10)) {
            i10++;
            i12++;
        }
        return i12;
    }

    private static short[] getHashTable(int i3) {
        int i10 = 256;
        while (i10 < 16384 && i10 < i3) {
            i10 <<= 1;
        }
        return new short[i10];
    }

    private static int hash(ByteBuf byteBuf, int i3, int i10) {
        return (byteBuf.getInt(i3) * 506832829) >>> i10;
    }

    public static int maskChecksum(int i3) {
        return ((i3 << 17) | (i3 >> 15)) - 1568478504;
    }

    private static int readPreamble(ByteBuf byteBuf) {
        int i3 = 0;
        int i10 = 0;
        while (byteBuf.isReadable()) {
            short unsignedByte = byteBuf.readUnsignedByte();
            int i11 = i10 + 1;
            i3 |= (unsignedByte & 127) << (i10 * 7);
            if ((unsignedByte & MqttException.REASON_CODE_SUBSCRIBE_FAILED) == 0) {
                return i3;
            }
            if (i11 >= 4) {
                throw new DecompressionException("Preamble is greater than 4 bytes");
            }
            i10 = i11;
        }
        return 0;
    }

    public static void validateChecksum(int i3, ByteBuf byteBuf) {
        validateChecksum(i3, byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes());
    }

    private static void validateOffset(int i3, int i10) {
        if (i3 == 0) {
            throw new DecompressionException("Offset is less than minimum permissible value");
        }
        if (i3 < 0) {
            throw new DecompressionException("Offset is greater than maximum value supported by this implementation");
        }
        if (i3 > i10) {
            throw new DecompressionException("Offset exceeds size of chunk");
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0094  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x009d A[SYNTHETIC] */
    public void decode(ByteBuf byteBuf, ByteBuf byteBuf2) {
        int i3;
        while (byteBuf.isReadable()) {
            int i10 = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$Snappy$State[this.state.ordinal()];
            if (i10 == 1) {
                this.state = State.READING_PREAMBLE;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        int iDecodeLiteral = decodeLiteral(this.tag, byteBuf, byteBuf2);
                        if (iDecodeLiteral == -1) {
                            return;
                        }
                        this.state = State.READING_TAG;
                        this.written += iDecodeLiteral;
                    } else if (i10 == 5) {
                        byte b10 = this.tag;
                        int i11 = b10 & 3;
                        if (i11 == 1) {
                            int iDecodeCopyWith1ByteOffset = decodeCopyWith1ByteOffset(b10, byteBuf, byteBuf2, this.written);
                            if (iDecodeCopyWith1ByteOffset == -1) {
                                return;
                            }
                            this.state = State.READING_TAG;
                            this.written += iDecodeCopyWith1ByteOffset;
                        } else if (i11 == 2) {
                            int iDecodeCopyWith2ByteOffset = decodeCopyWith2ByteOffset(b10, byteBuf, byteBuf2, this.written);
                            if (iDecodeCopyWith2ByteOffset == -1) {
                                return;
                            }
                            this.state = State.READING_TAG;
                            this.written += iDecodeCopyWith2ByteOffset;
                        } else if (i11 == 3) {
                            int iDecodeCopyWith4ByteOffset = decodeCopyWith4ByteOffset(b10, byteBuf, byteBuf2, this.written);
                            if (iDecodeCopyWith4ByteOffset == -1) {
                                return;
                            }
                            this.state = State.READING_TAG;
                            this.written += iDecodeCopyWith4ByteOffset;
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (!byteBuf.isReadable()) {
                        return;
                    }
                    byte b11 = byteBuf.readByte();
                    this.tag = b11;
                    i3 = b11 & 3;
                    if (i3 == 0) {
                        this.state = State.READING_LITERAL;
                    } else if (i3 != 1 || i3 == 2 || i3 == 3) {
                        this.state = State.READING_COPY;
                    }
                }
            }
            int preamble = readPreamble(byteBuf);
            if (preamble == -1) {
                return;
            }
            if (preamble == 0) {
                this.state = State.READY;
                return;
            }
            byteBuf2.ensureWritable(preamble);
            this.state = State.READING_TAG;
            if (!byteBuf.isReadable()) {
                return;
            }
            byte b12 = byteBuf.readByte();
            this.tag = b12;
            i3 = b12 & 3;
            if (i3 == 0) {
                if (i3 != 1) {
                }
                this.state = State.READING_COPY;
            } else {
                this.state = State.READING_LITERAL;
            }
        }
    }

    public void encode(ByteBuf byteBuf, ByteBuf byteBuf2, int i3) {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        while (true) {
            i10 = i3 >>> (i13 * 7);
            if ((i10 & GifError.ERR_UNKNOWN_MODE) == 0) {
                break;
            }
            byteBuf2.writeByte((i10 & 127) | 128);
            i13++;
        }
        byteBuf2.writeByte(i10);
        int i14 = byteBuf.readerIndex();
        short[] hashTable = getHashTable(i3);
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(hashTable.length) + 1;
        if (i3 - i14 >= 15) {
            int i15 = i14 + 1;
            int iHash = hash(byteBuf, i15, iNumberOfLeadingZeros);
            int i16 = i14;
            loop1: while (true) {
                int i17 = 32;
                while (true) {
                    int i18 = i17 + 1;
                    int i19 = (i17 >> 5) + i15;
                    i11 = i3 - 4;
                    if (i19 > i11) {
                        break loop1;
                    }
                    int iHash2 = hash(byteBuf, i19, iNumberOfLeadingZeros);
                    i12 = hashTable[iHash] + i14;
                    hashTable[iHash] = (short) (i15 - i14);
                    if (byteBuf.getInt(i15) == byteBuf.getInt(i12)) {
                        break;
                    }
                    i15 = i19;
                    i17 = i18;
                    iHash = iHash2;
                }
                encodeLiteral(byteBuf, byteBuf2, i15 - i16);
                while (true) {
                    int iFindMatchingLength = findMatchingLength(byteBuf, i12 + 4, i15 + 4, i3) + 4;
                    i16 = i15 + iFindMatchingLength;
                    encodeCopy(byteBuf2, i15 - i12, iFindMatchingLength);
                    byteBuf.readerIndex(byteBuf.readerIndex() + iFindMatchingLength);
                    int i20 = i16 - 1;
                    if (i16 >= i11) {
                        break loop1;
                    }
                    int i21 = i16 - i14;
                    hashTable[hash(byteBuf, i20, iNumberOfLeadingZeros)] = (short) (i21 - 1);
                    int iHash3 = hash(byteBuf, i16, iNumberOfLeadingZeros);
                    i12 = i14 + hashTable[iHash3];
                    hashTable[iHash3] = (short) i21;
                    if (byteBuf.getInt(i16) != byteBuf.getInt(i12)) {
                        break;
                    } else {
                        i15 = i16;
                    }
                }
                iHash = hash(byteBuf, i16 + 1, iNumberOfLeadingZeros);
                i15 = i16 + 1;
            }
            i14 = i16;
        }
        if (i14 < i3) {
            encodeLiteral(byteBuf, byteBuf2, i3 - i14);
        }
    }

    public void reset() {
        this.state = State.READY;
        this.tag = (byte) 0;
        this.written = 0;
    }

    public static int calculateChecksum(ByteBuf byteBuf, int i3, int i10) {
        Crc32c crc32c = new Crc32c();
        try {
            crc32c.update(byteBuf, i3, i10);
            return maskChecksum((int) crc32c.getValue());
        } finally {
            crc32c.reset();
        }
    }

    public static void validateChecksum(int i3, ByteBuf byteBuf, int i10, int i11) {
        int iCalculateChecksum = calculateChecksum(byteBuf, i10, i11);
        if (iCalculateChecksum == i3) {
            return;
        }
        throw new DecompressionException("mismatching checksum: " + Integer.toHexString(iCalculateChecksum) + " (expected: " + Integer.toHexString(i3) + ')');
    }
}
