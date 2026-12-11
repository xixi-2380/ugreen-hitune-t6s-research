package com.google.protobuf;

import androidx.appcompat.widget.d1;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class Utf8 {
    private static final long ASCII_MASK_LONG = -9187201950435737472L;
    static final int COMPLETE = 0;
    static final int MALFORMED = -1;
    static final int MAX_BYTES_PER_CHAR = 3;
    private static final int UNSAFE_COUNT_ASCII_THRESHOLD = 16;
    private static final Processor processor;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class DecodeUtil {
        private DecodeUtil() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleFourBytes(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (!isNotTrailingByte(b11)) {
                if ((((b11 + 112) + (b10 << BinaryMemcacheOpcodes.TOUCH)) >> 30) == 0 && !isNotTrailingByte(b12) && !isNotTrailingByte(b13)) {
                    int iTrailingByteValue = ((b10 & 7) << 18) | (trailingByteValue(b11) << 12) | (trailingByteValue(b12) << 6) | trailingByteValue(b13);
                    cArr[i3] = highSurrogate(iTrailingByteValue);
                    cArr[i3 + 1] = lowSurrogate(iTrailingByteValue);
                    return;
                }
            }
            throw InvalidProtocolBufferException.invalidUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleOneByte(byte b10, char[] cArr, int i3) {
            cArr[i3] = (char) b10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleThreeBytes(byte b10, byte b11, byte b12, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || isNotTrailingByte(b12)))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i3] = (char) (((b10 & 15) << 12) | (trailingByteValue(b11) << 6) | trailingByteValue(b12));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleTwoBytes(byte b10, byte b11, char[] cArr, int i3) throws InvalidProtocolBufferException {
            if (b10 < -62 || isNotTrailingByte(b11)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            cArr[i3] = (char) (((b10 & 31) << 6) | trailingByteValue(b11));
        }

        private static char highSurrogate(int i3) {
            return (char) ((i3 >>> 10) + okio.Utf8.HIGH_SURROGATE_HEADER);
        }

        private static boolean isNotTrailingByte(byte b10) {
            return b10 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isOneByte(byte b10) {
            return b10 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isThreeBytes(byte b10) {
            return b10 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isTwoBytes(byte b10) {
            return b10 < -32;
        }

        private static char lowSurrogate(int i3) {
            return (char) ((i3 & 1023) + okio.Utf8.LOG_SURROGATE_HEADER);
        }

        private static int trailingByteValue(byte b10) {
            return b10 & okio.Utf8.REPLACEMENT_BYTE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class Processor {
        public final String decodeUtf8(ByteBuffer byteBuffer, int i3, int i10) throws InvalidProtocolBufferException {
            if (byteBuffer.hasArray()) {
                return decodeUtf8(byteBuffer.array(), byteBuffer.arrayOffset() + i3, i10);
            }
            return byteBuffer.isDirect() ? decodeUtf8Direct(byteBuffer, i3, i10) : decodeUtf8Default(byteBuffer, i3, i10);
        }

        public abstract String decodeUtf8(byte[] bArr, int i3, int i10) throws InvalidProtocolBufferException;

        public final String decodeUtf8Default(ByteBuffer byteBuffer, int i3, int i10) throws InvalidProtocolBufferException {
            if ((i3 | i10 | ((byteBuffer.limit() - i3) - i10)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i10)));
            }
            int i11 = i3 + i10;
            char[] cArr = new char[i10];
            int i12 = 0;
            while (i3 < i11) {
                byte b10 = byteBuffer.get(i3);
                if (!DecodeUtil.isOneByte(b10)) {
                    break;
                }
                i3++;
                DecodeUtil.handleOneByte(b10, cArr, i12);
                i12++;
            }
            int i13 = i12;
            while (i3 < i11) {
                int i14 = i3 + 1;
                byte b11 = byteBuffer.get(i3);
                if (DecodeUtil.isOneByte(b11)) {
                    int i15 = i13 + 1;
                    DecodeUtil.handleOneByte(b11, cArr, i13);
                    int i16 = i14;
                    while (i16 < i11) {
                        byte b12 = byteBuffer.get(i16);
                        if (!DecodeUtil.isOneByte(b12)) {
                            break;
                        }
                        i16++;
                        DecodeUtil.handleOneByte(b12, cArr, i15);
                        i15++;
                    }
                    i13 = i15;
                    i3 = i16;
                } else if (DecodeUtil.isTwoBytes(b11)) {
                    if (i14 >= i11) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i3 += 2;
                    DecodeUtil.handleTwoBytes(b11, byteBuffer.get(i14), cArr, i13);
                    i13++;
                } else if (DecodeUtil.isThreeBytes(b11)) {
                    if (i14 >= i11 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i17 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.handleThreeBytes(b11, byteBuffer.get(i14), byteBuffer.get(i17), cArr, i13);
                    i13++;
                } else {
                    if (i14 >= i11 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b13 = byteBuffer.get(i14);
                    int i18 = i3 + 3;
                    byte b14 = byteBuffer.get(i3 + 2);
                    i3 += 4;
                    DecodeUtil.handleFourBytes(b11, b13, b14, byteBuffer.get(i18), cArr, i13);
                    i13 += 2;
                }
            }
            return new String(cArr, 0, i13);
        }

        public abstract String decodeUtf8Direct(ByteBuffer byteBuffer, int i3, int i10) throws InvalidProtocolBufferException;

        public abstract int encodeUtf8(String str, byte[] bArr, int i3, int i10);

        public final void encodeUtf8(String str, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                Java8Compatibility.position(byteBuffer, Utf8.encode(str, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                encodeUtf8Direct(str, byteBuffer);
            } else {
                encodeUtf8Default(str, byteBuffer);
            }
        }

        public final void encodeUtf8Default(String str, ByteBuffer byteBuffer) {
            int length = str.length();
            int iPosition = byteBuffer.position();
            int i3 = 0;
            while (i3 < length) {
                try {
                    char cCharAt = str.charAt(i3);
                    if (cCharAt >= 128) {
                        break;
                    }
                    byteBuffer.put(iPosition + i3, (byte) cCharAt);
                    i3++;
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            if (i3 == length) {
                Java8Compatibility.position(byteBuffer, iPosition + i3);
                return;
            }
            iPosition += i3;
            while (i3 < length) {
                char cCharAt2 = str.charAt(i3);
                if (cCharAt2 < 128) {
                    byteBuffer.put(iPosition, (byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    int i10 = iPosition + 1;
                    try {
                        byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                        byteBuffer.put(i10, (byte) ((cCharAt2 & '?') | 128));
                        iPosition = i10;
                    } catch (IndexOutOfBoundsException unused2) {
                        iPosition = i10;
                    }
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i11 = i3 + 1;
                        if (i11 != length) {
                            try {
                                char cCharAt3 = str.charAt(i11);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i12 = iPosition + 1;
                                    try {
                                        byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | 240));
                                        int i13 = iPosition + 2;
                                        try {
                                            byteBuffer.put(i12, (byte) (((codePoint >>> 12) & 63) | 128));
                                            iPosition += 3;
                                            byteBuffer.put(i13, (byte) (((codePoint >>> 6) & 63) | 128));
                                            byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                            i3 = i11;
                                        } catch (IndexOutOfBoundsException unused3) {
                                            i3 = i11;
                                            iPosition = i13;
                                        }
                                    } catch (IndexOutOfBoundsException unused4) {
                                        iPosition = i12;
                                        i3 = i11;
                                    }
                                } else {
                                    i3 = i11;
                                }
                            } catch (IndexOutOfBoundsException unused5) {
                            }
                            i3 = i11;
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(i3) + " at index " + (Math.max(i3, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
                        }
                        throw new UnpairedSurrogateException(i3, length);
                    }
                    int i14 = iPosition + 1;
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                    iPosition += 2;
                    byteBuffer.put(i14, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
                }
                i3++;
                iPosition++;
            }
            Java8Compatibility.position(byteBuffer, iPosition);
        }

        public abstract void encodeUtf8Direct(String str, ByteBuffer byteBuffer);

        public final boolean isValidUtf8(byte[] bArr, int i3, int i10) {
            return partialIsValidUtf8(0, bArr, i3, i10) == 0;
        }

        public final int partialIsValidUtf8(int i3, ByteBuffer byteBuffer, int i10, int i11) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? partialIsValidUtf8Direct(i3, byteBuffer, i10, i11) : partialIsValidUtf8Default(i3, byteBuffer, i10, i11);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return partialIsValidUtf8(i3, byteBuffer.array(), i10 + iArrayOffset, iArrayOffset + i11);
        }

        public abstract int partialIsValidUtf8(int i3, byte[] bArr, int i10, int i11);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int partialIsValidUtf8Default(int r7, java.nio.ByteBuffer r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L92
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1e
                r7 = -62
                if (r0 < r7) goto L1d
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
                goto L1d
            L1a:
                r9 = r7
                goto L92
            L1d:
                return r2
            L1e:
                r4 = -16
                if (r0 >= r4) goto L4f
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L38
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r7 < r10) goto L35
                int r7 = com.google.protobuf.Utf8.access$000(r0, r9)
                return r7
            L35:
                r5 = r9
                r9 = r7
                r7 = r5
            L38:
                if (r7 > r3) goto L4e
                r4 = -96
                if (r0 != r1) goto L40
                if (r7 < r4) goto L4e
            L40:
                r1 = -19
                if (r0 != r1) goto L46
                if (r7 >= r4) goto L4e
            L46:
                int r7 = r9 + 1
                byte r9 = r8.get(r9)
                if (r9 <= r3) goto L1a
            L4e:
                return r2
            L4f:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L64
                int r7 = r9 + 1
                byte r1 = r8.get(r9)
                if (r7 < r10) goto L62
                int r7 = com.google.protobuf.Utf8.access$000(r0, r1)
                return r7
            L62:
                r9 = 0
                goto L6a
            L64:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L6a:
                if (r9 != 0) goto L7c
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r9 < r10) goto L79
                int r7 = com.google.protobuf.Utf8.access$100(r0, r1, r7)
                return r7
            L79:
                r5 = r9
                r9 = r7
                r7 = r5
            L7c:
                if (r1 > r3) goto L91
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L91
                if (r9 > r3) goto L91
                int r9 = r7 + 1
                byte r7 = r8.get(r7)
                if (r7 <= r3) goto L92
            L91:
                return r2
            L92:
                int r7 = partialIsValidUtf8(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.Processor.partialIsValidUtf8Default(int, java.nio.ByteBuffer, int, int):int");
        }

        public abstract int partialIsValidUtf8Direct(int i3, ByteBuffer byteBuffer, int i10, int i11);

        public final boolean isValidUtf8(ByteBuffer byteBuffer, int i3, int i10) {
            return partialIsValidUtf8(0, byteBuffer, i3, i10) == 0;
        }

        private static int partialIsValidUtf8(ByteBuffer byteBuffer, int i3, int i10) {
            int iEstimateConsecutiveAscii = i3 + Utf8.estimateConsecutiveAscii(byteBuffer, i3, i10);
            while (iEstimateConsecutiveAscii < i10) {
                int i11 = iEstimateConsecutiveAscii + 1;
                byte b10 = byteBuffer.get(iEstimateConsecutiveAscii);
                if (b10 >= 0) {
                    iEstimateConsecutiveAscii = i11;
                } else if (b10 < -32) {
                    if (i11 >= i10) {
                        return b10;
                    }
                    if (b10 < -62 || byteBuffer.get(i11) > -65) {
                        return -1;
                    }
                    iEstimateConsecutiveAscii += 2;
                } else {
                    if (b10 >= -16) {
                        if (i11 >= i10 - 2) {
                            return Utf8.incompleteStateFor(byteBuffer, b10, i11, i10 - i11);
                        }
                        int i12 = iEstimateConsecutiveAscii + 2;
                        byte b11 = byteBuffer.get(i11);
                        if (b11 <= -65) {
                            if ((((b11 + 112) + (b10 << BinaryMemcacheOpcodes.TOUCH)) >> 30) == 0) {
                                int i13 = iEstimateConsecutiveAscii + 3;
                                if (byteBuffer.get(i12) <= -65) {
                                    iEstimateConsecutiveAscii += 4;
                                    if (byteBuffer.get(i13) > -65) {
                                    }
                                }
                            }
                        }
                        return -1;
                    }
                    if (i11 >= i10 - 1) {
                        return Utf8.incompleteStateFor(byteBuffer, b10, i11, i10 - i11);
                    }
                    int i14 = iEstimateConsecutiveAscii + 2;
                    byte b12 = byteBuffer.get(i11);
                    if (b12 > -65 || ((b10 == -32 && b12 < -96) || ((b10 == -19 && b12 >= -96) || byteBuffer.get(i14) > -65))) {
                        return -1;
                    }
                    iEstimateConsecutiveAscii += 3;
                }
            }
            return 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i3, int i10) {
            super(d1.k(i3, i10, "Unpaired surrogate at index ", " of "));
        }
    }

    static {
        processor = (!UnsafeProcessor.isAvailable() || Android.isOnAndroidDevice()) ? new SafeProcessor() : new UnsafeProcessor();
    }

    private Utf8() {
    }

    public static String decodeUtf8(ByteBuffer byteBuffer, int i3, int i10) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(byteBuffer, i3, i10);
    }

    public static int encode(String str, byte[] bArr, int i3, int i10) {
        return processor.encodeUtf8(str, bArr, i3, i10);
    }

    public static void encodeUtf8(String str, ByteBuffer byteBuffer) {
        processor.encodeUtf8(str, byteBuffer);
    }

    public static int encodedLength(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length && str.charAt(i3) < 128) {
            i3++;
        }
        int iEncodedLengthGeneral = length;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt >= 2048) {
                iEncodedLengthGeneral += encodedLengthGeneral(str, i3);
                break;
            }
            iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
            i3++;
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iEncodedLengthGeneral) + 4294967296L));
    }

    private static int encodedLengthGeneral(String str, int i3) {
        int length = str.length();
        int i10 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 2048) {
                i10 += (127 - cCharAt) >>> 31;
            } else {
                i10 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(str, i3) < 65536) {
                        throw new UnpairedSurrogateException(i3, length);
                    }
                    i3++;
                }
            }
            i3++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int estimateConsecutiveAscii(ByteBuffer byteBuffer, int i3, int i10) {
        int i11 = i10 - 7;
        int i12 = i3;
        while (i12 < i11 && (byteBuffer.getLong(i12) & ASCII_MASK_LONG) == 0) {
            i12 += 8;
        }
        return i12 - i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i3) {
        if (i3 > -12) {
            return -1;
        }
        return i3;
    }

    public static boolean isValidUtf8(byte[] bArr) {
        return processor.isValidUtf8(bArr, 0, bArr.length);
    }

    public static int partialIsValidUtf8(int i3, byte[] bArr, int i10, int i11) {
        return processor.partialIsValidUtf8(i3, bArr, i10, i11);
    }

    public static String decodeUtf8(byte[] bArr, int i3, int i10) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(bArr, i3, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i3, int i10) {
        if (i3 > -12 || i10 > -65) {
            return -1;
        }
        return i3 ^ (i10 << 8);
    }

    public static boolean isValidUtf8(byte[] bArr, int i3, int i10) {
        return processor.isValidUtf8(bArr, i3, i10);
    }

    public static int partialIsValidUtf8(int i3, ByteBuffer byteBuffer, int i10, int i11) {
        return processor.partialIsValidUtf8(i3, byteBuffer, i10, i11);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class UnsafeProcessor extends Processor {
        public static boolean isAvailable() {
            return UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        private static int unsafeEstimateConsecutiveAscii(byte[] bArr, long j, int i3) {
            int i10 = 0;
            if (i3 < 16) {
                return 0;
            }
            int i11 = 8 - (((int) j) & 7);
            while (i10 < i11) {
                long j2 = 1 + j;
                if (UnsafeUtil.getByte(bArr, j) < 0) {
                    return i10;
                }
                i10++;
                j = j2;
            }
            while (true) {
                int i12 = i10 + 8;
                if (i12 > i3 || (UnsafeUtil.getLong((Object) bArr, UnsafeUtil.BYTE_ARRAY_BASE_OFFSET + j) & Utf8.ASCII_MASK_LONG) != 0) {
                    break;
                }
                j += 8;
                i10 = i12;
            }
            while (i10 < i3) {
                long j3 = j + 1;
                if (UnsafeUtil.getByte(bArr, j) < 0) {
                    return i10;
                }
                i10++;
                j = j3;
            }
            return i3;
        }

        private static int unsafeIncompleteStateFor(byte[] bArr, int i3, long j, int i10) {
            if (i10 == 0) {
                return Utf8.incompleteStateFor(i3);
            }
            if (i10 == 1) {
                return Utf8.incompleteStateFor(i3, UnsafeUtil.getByte(bArr, j));
            }
            if (i10 == 2) {
                return Utf8.incompleteStateFor(i3, UnsafeUtil.getByte(bArr, j), UnsafeUtil.getByte(bArr, j + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.protobuf.Utf8.Processor
        public String decodeUtf8(byte[] bArr, int i3, int i10) throws InvalidProtocolBufferException {
            Charset charset = Internal.UTF_8;
            String str = new String(bArr, i3, i10, charset);
            if (str.indexOf(okio.Utf8.REPLACEMENT_CODE_POINT) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i3, i10 + i3))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            return str;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public String decodeUtf8Direct(ByteBuffer byteBuffer, int i3, int i10) throws InvalidProtocolBufferException {
            if ((i3 | i10 | ((byteBuffer.limit() - i3) - i10)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i3), Integer.valueOf(i10)));
            }
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer) + ((long) i3);
            long j = ((long) i10) + jAddressOffset;
            char[] cArr = new char[i10];
            int i11 = 0;
            while (jAddressOffset < j) {
                byte b10 = UnsafeUtil.getByte(jAddressOffset);
                if (!DecodeUtil.isOneByte(b10)) {
                    break;
                }
                jAddressOffset++;
                DecodeUtil.handleOneByte(b10, cArr, i11);
                i11++;
            }
            int i12 = i11;
            while (jAddressOffset < j) {
                long j2 = jAddressOffset + 1;
                byte b11 = UnsafeUtil.getByte(jAddressOffset);
                if (DecodeUtil.isOneByte(b11)) {
                    int i13 = i12 + 1;
                    DecodeUtil.handleOneByte(b11, cArr, i12);
                    long j3 = j2;
                    while (j3 < j) {
                        byte b12 = UnsafeUtil.getByte(j3);
                        if (!DecodeUtil.isOneByte(b12)) {
                            break;
                        }
                        j3++;
                        DecodeUtil.handleOneByte(b12, cArr, i13);
                        i13++;
                    }
                    i12 = i13;
                    jAddressOffset = j3;
                } else if (DecodeUtil.isTwoBytes(b11)) {
                    if (j2 >= j) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    jAddressOffset += 2;
                    DecodeUtil.handleTwoBytes(b11, UnsafeUtil.getByte(j2), cArr, i12);
                    i12++;
                } else if (DecodeUtil.isThreeBytes(b11)) {
                    if (j2 >= j - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    long j9 = 2 + jAddressOffset;
                    jAddressOffset += 3;
                    DecodeUtil.handleThreeBytes(b11, UnsafeUtil.getByte(j2), UnsafeUtil.getByte(j9), cArr, i12);
                    i12++;
                } else {
                    if (j2 >= j - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b13 = UnsafeUtil.getByte(j2);
                    long j10 = jAddressOffset + 3;
                    byte b14 = UnsafeUtil.getByte(2 + jAddressOffset);
                    jAddressOffset += 4;
                    DecodeUtil.handleFourBytes(b11, b13, b14, UnsafeUtil.getByte(j10), cArr, i12);
                    i12 += 2;
                }
            }
            return new String(cArr, 0, i12);
        }

        @Override // com.google.protobuf.Utf8.Processor
        public int encodeUtf8(String str, byte[] bArr, int i3, int i10) {
            long j;
            long j2;
            long j3;
            int i11;
            char cCharAt;
            long j9 = i3;
            long j10 = ((long) i10) + j9;
            int length = str.length();
            if (length > i10 || bArr.length - i10 < i3) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + (i3 + i10));
            }
            int i12 = 0;
            while (true) {
                j = 1;
                if (i12 >= length || (cCharAt = str.charAt(i12)) >= 128) {
                    break;
                }
                UnsafeUtil.putByte(bArr, j9, (byte) cCharAt);
                i12++;
                j9 = 1 + j9;
            }
            if (i12 == length) {
                return (int) j9;
            }
            while (i12 < length) {
                char cCharAt2 = str.charAt(i12);
                if (cCharAt2 < 128 && j9 < j10) {
                    UnsafeUtil.putByte(bArr, j9, (byte) cCharAt2);
                    j3 = j10;
                    j2 = j;
                    j9 += j;
                } else if (cCharAt2 >= 2048 || j9 > j10 - 2) {
                    j2 = j;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j9 > j10 - 3) {
                        j3 = j10;
                        if (j9 > j3 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i11 = i12 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i11)))) {
                                throw new UnpairedSurrogateException(i12, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j9);
                        }
                        int i13 = i12 + 1;
                        if (i13 != length) {
                            char cCharAt3 = str.charAt(i13);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                UnsafeUtil.putByte(bArr, j9, (byte) ((codePoint >>> 18) | 240));
                                UnsafeUtil.putByte(bArr, j9 + j2, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j11 = j9 + 3;
                                UnsafeUtil.putByte(bArr, j9 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j9 += 4;
                                UnsafeUtil.putByte(bArr, j11, (byte) ((codePoint & 63) | 128));
                                i12 = i13;
                            } else {
                                i12 = i13;
                            }
                        }
                        throw new UnpairedSurrogateException(i12 - 1, length);
                    }
                    UnsafeUtil.putByte(bArr, j9, (byte) ((cCharAt2 >>> '\f') | 480));
                    long j12 = j9 + 2;
                    j3 = j10;
                    UnsafeUtil.putByte(bArr, j9 + j2, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j9 += 3;
                    UnsafeUtil.putByte(bArr, j12, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j2 = j;
                    long j13 = j9 + j2;
                    UnsafeUtil.putByte(bArr, j9, (byte) ((cCharAt2 >>> 6) | 960));
                    j9 += 2;
                    UnsafeUtil.putByte(bArr, j13, (byte) ((cCharAt2 & '?') | 128));
                    j3 = j10;
                }
                i12++;
                j = j2;
                j10 = j3;
            }
            return (int) j9;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public void encodeUtf8Direct(String str, ByteBuffer byteBuffer) {
            long j;
            char c;
            long j2;
            int i3;
            char c10;
            char cCharAt;
            long jAddressOffset = UnsafeUtil.addressOffset(byteBuffer);
            long jPosition = ((long) byteBuffer.position()) + jAddressOffset;
            long jLimit = ((long) byteBuffer.limit()) + jAddressOffset;
            int length = str.length();
            if (length > jLimit - jPosition) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + byteBuffer.limit());
            }
            int i10 = 0;
            while (true) {
                j = 1;
                c = 128;
                if (i10 >= length || (cCharAt = str.charAt(i10)) >= 128) {
                    break;
                }
                UnsafeUtil.putByte(jPosition, (byte) cCharAt);
                i10++;
                jPosition = 1 + jPosition;
            }
            if (i10 == length) {
                Java8Compatibility.position(byteBuffer, (int) (jPosition - jAddressOffset));
                return;
            }
            while (i10 < length) {
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 >= c || jPosition >= jLimit) {
                    j2 = j;
                    if (cCharAt2 < 2048 && jPosition <= jLimit - 2) {
                        long j3 = jPosition + j2;
                        UnsafeUtil.putByte(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                        jPosition += 2;
                        UnsafeUtil.putByte(j3, (byte) ((cCharAt2 & '?') | 128));
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                            jAddressOffset = jAddressOffset;
                            jLimit = jLimit;
                            if (jPosition > jLimit - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i3 = i10 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                                    throw new UnpairedSurrogateException(i10, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + jPosition);
                            }
                            int i11 = i10 + 1;
                            if (i11 != length) {
                                char cCharAt3 = str.charAt(i11);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    UnsafeUtil.putByte(jPosition, (byte) ((codePoint >>> 18) | 240));
                                    c10 = 128;
                                    UnsafeUtil.putByte(jPosition + j2, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j9 = jPosition + 3;
                                    UnsafeUtil.putByte(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    jPosition += 4;
                                    UnsafeUtil.putByte(j9, (byte) ((codePoint & 63) | 128));
                                    i10 = i11;
                                } else {
                                    i10 = i11;
                                }
                            }
                            throw new UnpairedSurrogateException(i10 - 1, length);
                        }
                        UnsafeUtil.putByte(jPosition, (byte) ((cCharAt2 >>> '\f') | 480));
                        long j10 = jPosition + 2;
                        UnsafeUtil.putByte(jPosition + j2, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        jPosition += 3;
                        UnsafeUtil.putByte(j10, (byte) ((cCharAt2 & '?') | 128));
                    }
                    c10 = 128;
                } else {
                    UnsafeUtil.putByte(jPosition, (byte) cCharAt2);
                    jAddressOffset = jAddressOffset;
                    jLimit = jLimit;
                    c10 = c;
                    jPosition += j;
                    j2 = j;
                }
                i10++;
                c = c10;
                j = j2;
                jAddressOffset = jAddressOffset;
                jLimit = jLimit;
            }
            Java8Compatibility.position(byteBuffer, (int) (jPosition - jAddressOffset));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r12, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r12, r0) > (-65)) goto L59;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int partialIsValidUtf8(int r11, byte[] r12, int r13, int r14) {
            /*
                r10 = this;
                r0 = r13 | r14
                int r1 = r12.length
                int r1 = r1 - r14
                r0 = r0 | r1
                if (r0 < 0) goto La8
                long r0 = (long) r13
                long r13 = (long) r14
                if (r11 == 0) goto La1
                int r2 = (r0 > r13 ? 1 : (r0 == r13 ? 0 : -1))
                if (r2 < 0) goto L10
                return r11
            L10:
                byte r2 = (byte) r11
                r3 = -32
                r4 = -1
                r5 = -65
                r6 = 1
                if (r2 >= r3) goto L2a
                r11 = -62
                if (r2 < r11) goto L29
                long r6 = r6 + r0
                byte r11 = com.google.protobuf.UnsafeUtil.getByte(r12, r0)
                if (r11 <= r5) goto L26
                goto L29
            L26:
                r0 = r6
                goto La1
            L29:
                return r4
            L2a:
                r8 = -16
                if (r2 >= r8) goto L5e
                int r11 = r11 >> 8
                int r11 = ~r11
                byte r11 = (byte) r11
                if (r11 != 0) goto L44
                long r8 = r0 + r6
                byte r11 = com.google.protobuf.UnsafeUtil.getByte(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L43
                int r11 = com.google.protobuf.Utf8.access$000(r2, r11)
                return r11
            L43:
                r0 = r8
            L44:
                if (r11 > r5) goto L5d
                r8 = -96
                if (r2 != r3) goto L4c
                if (r11 < r8) goto L5d
            L4c:
                r3 = -19
                if (r2 != r3) goto L52
                if (r11 >= r8) goto L5d
            L52:
                long r2 = r0 + r6
                byte r11 = com.google.protobuf.UnsafeUtil.getByte(r12, r0)
                if (r11 <= r5) goto L5b
                goto L5d
            L5b:
                r0 = r2
                goto La1
            L5d:
                return r4
            L5e:
                int r3 = r11 >> 8
                int r3 = ~r3
                byte r3 = (byte) r3
                if (r3 != 0) goto L76
                long r8 = r0 + r6
                byte r3 = com.google.protobuf.UnsafeUtil.getByte(r12, r0)
                int r11 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r11 < 0) goto L73
                int r11 = com.google.protobuf.Utf8.access$000(r2, r3)
                return r11
            L73:
                r11 = 0
                r0 = r8
                goto L79
            L76:
                int r11 = r11 >> 16
                byte r11 = (byte) r11
            L79:
                if (r11 != 0) goto L8b
                long r8 = r0 + r6
                byte r11 = com.google.protobuf.UnsafeUtil.getByte(r12, r0)
                int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
                if (r0 < 0) goto L8a
                int r11 = com.google.protobuf.Utf8.access$100(r2, r3, r11)
                return r11
            L8a:
                r0 = r8
            L8b:
                if (r3 > r5) goto La0
                int r2 = r2 << 28
                int r3 = r3 + 112
                int r3 = r3 + r2
                int r2 = r3 >> 30
                if (r2 != 0) goto La0
                if (r11 > r5) goto La0
                long r2 = r0 + r6
                byte r11 = com.google.protobuf.UnsafeUtil.getByte(r12, r0)
                if (r11 <= r5) goto L5b
            La0:
                return r4
            La1:
                long r13 = r13 - r0
                int r11 = (int) r13
                int r11 = partialIsValidUtf8(r12, r0, r11)
                return r11
            La8:
                java.lang.ArrayIndexOutOfBoundsException r11 = new java.lang.ArrayIndexOutOfBoundsException
                int r12 = r12.length
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
                java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
                java.lang.Object[] r12 = new java.lang.Object[]{r12, r13, r14}
                java.lang.String r13 = "Array length=%d, index=%d, limit=%d"
                java.lang.String r12 = java.lang.String.format(r13, r12)
                r11.<init>(r12)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r0) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r0) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (com.google.protobuf.UnsafeUtil.getByte(r0) > (-65)) goto L57;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int partialIsValidUtf8Direct(int r10, java.nio.ByteBuffer r11, int r12, int r13) {
            /*
                Method dump skipped, instruction units count: 205
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8Direct(int, java.nio.ByteBuffer, int, int):int");
        }

        private static int unsafeEstimateConsecutiveAscii(long j, int i3) {
            if (i3 < 16) {
                return 0;
            }
            int i10 = (int) ((-j) & 7);
            int i11 = i10;
            while (i11 > 0) {
                long j2 = 1 + j;
                if (UnsafeUtil.getByte(j) < 0) {
                    return i10 - i11;
                }
                i11--;
                j = j2;
            }
            int i12 = i3 - i10;
            while (i12 >= 8 && (UnsafeUtil.getLong(j) & Utf8.ASCII_MASK_LONG) == 0) {
                j += 8;
                i12 -= 8;
            }
            return i3 - i12;
        }

        private static int unsafeIncompleteStateFor(long j, int i3, int i10) {
            if (i10 == 0) {
                return Utf8.incompleteStateFor(i3);
            }
            if (i10 == 1) {
                return Utf8.incompleteStateFor(i3, UnsafeUtil.getByte(j));
            }
            if (i10 == 2) {
                return Utf8.incompleteStateFor(i3, UnsafeUtil.getByte(j), UnsafeUtil.getByte(j + 1));
            }
            throw new AssertionError();
        }

        private static int partialIsValidUtf8(byte[] bArr, long j, int i3) {
            int iUnsafeEstimateConsecutiveAscii = unsafeEstimateConsecutiveAscii(bArr, j, i3);
            int i10 = i3 - iUnsafeEstimateConsecutiveAscii;
            long j2 = j + ((long) iUnsafeEstimateConsecutiveAscii);
            while (true) {
                byte b10 = 0;
                while (i10 > 0) {
                    long j3 = j2 + 1;
                    b10 = UnsafeUtil.getByte(bArr, j2);
                    if (b10 < 0) {
                        j2 = j3;
                        break;
                    }
                    i10--;
                    j2 = j3;
                }
                if (i10 == 0) {
                    return 0;
                }
                int i11 = i10 - 1;
                if (b10 < -32) {
                    if (i11 == 0) {
                        return b10;
                    }
                    i10 -= 2;
                    if (b10 >= -62) {
                        long j9 = 1 + j2;
                        if (UnsafeUtil.getByte(bArr, j2) <= -65) {
                            j2 = j9;
                        }
                    }
                    return -1;
                }
                if (b10 < -16) {
                    if (i11 < 2) {
                        return unsafeIncompleteStateFor(bArr, b10, j2, i11);
                    }
                    i10 -= 3;
                    long j10 = 1 + j2;
                    byte b11 = UnsafeUtil.getByte(bArr, j2);
                    if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                        j2 += 2;
                        if (UnsafeUtil.getByte(bArr, j10) > -65) {
                        }
                    }
                    return -1;
                }
                if (i11 < 3) {
                    return unsafeIncompleteStateFor(bArr, b10, j2, i11);
                }
                i10 -= 4;
                long j11 = 1 + j2;
                byte b12 = UnsafeUtil.getByte(bArr, j2);
                if (b12 <= -65) {
                    if ((((b12 + 112) + (b10 << BinaryMemcacheOpcodes.TOUCH)) >> 30) == 0) {
                        long j12 = 2 + j2;
                        if (UnsafeUtil.getByte(bArr, j11) <= -65) {
                            j2 += 3;
                            if (UnsafeUtil.getByte(bArr, j12) > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
        }

        private static int partialIsValidUtf8(long j, int i3) {
            int iUnsafeEstimateConsecutiveAscii = unsafeEstimateConsecutiveAscii(j, i3);
            long j2 = j + ((long) iUnsafeEstimateConsecutiveAscii);
            int i10 = i3 - iUnsafeEstimateConsecutiveAscii;
            while (true) {
                byte b10 = 0;
                while (i10 > 0) {
                    long j3 = j2 + 1;
                    b10 = UnsafeUtil.getByte(j2);
                    if (b10 < 0) {
                        j2 = j3;
                        break;
                    }
                    i10--;
                    j2 = j3;
                }
                if (i10 == 0) {
                    return 0;
                }
                int i11 = i10 - 1;
                if (b10 < -32) {
                    if (i11 == 0) {
                        return b10;
                    }
                    i10 -= 2;
                    if (b10 >= -62) {
                        long j9 = 1 + j2;
                        if (UnsafeUtil.getByte(j2) <= -65) {
                            j2 = j9;
                        }
                    }
                    return -1;
                }
                if (b10 < -16) {
                    if (i11 < 2) {
                        return unsafeIncompleteStateFor(j2, b10, i11);
                    }
                    i10 -= 3;
                    long j10 = 1 + j2;
                    byte b11 = UnsafeUtil.getByte(j2);
                    if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                        j2 += 2;
                        if (UnsafeUtil.getByte(j10) > -65) {
                        }
                    }
                    return -1;
                }
                if (i11 < 3) {
                    return unsafeIncompleteStateFor(j2, b10, i11);
                }
                i10 -= 4;
                long j11 = 1 + j2;
                byte b12 = UnsafeUtil.getByte(j2);
                if (b12 <= -65) {
                    if ((((b12 + 112) + (b10 << BinaryMemcacheOpcodes.TOUCH)) >> 30) == 0) {
                        long j12 = 2 + j2;
                        if (UnsafeUtil.getByte(j11) <= -65) {
                            j2 += 3;
                            if (UnsafeUtil.getByte(j12) > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int i3, int i10, int i11) {
        if (i3 > -12 || i10 > -65 || i11 > -65) {
            return -1;
        }
        return (i3 ^ (i10 << 8)) ^ (i11 << 16);
    }

    public static boolean isValidUtf8(ByteBuffer byteBuffer) {
        return processor.isValidUtf8(byteBuffer, byteBuffer.position(), byteBuffer.remaining());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(byte[] bArr, int i3, int i10) {
        byte b10 = bArr[i3 - 1];
        int i11 = i10 - i3;
        if (i11 == 0) {
            return incompleteStateFor(b10);
        }
        if (i11 == 1) {
            return incompleteStateFor(b10, bArr[i3]);
        }
        if (i11 == 2) {
            return incompleteStateFor(b10, bArr[i3], bArr[i3 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(ByteBuffer byteBuffer, int i3, int i10, int i11) {
        if (i11 == 0) {
            return incompleteStateFor(i3);
        }
        if (i11 == 1) {
            return incompleteStateFor(i3, byteBuffer.get(i10));
        }
        if (i11 == 2) {
            return incompleteStateFor(i3, byteBuffer.get(i10), byteBuffer.get(i10 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class SafeProcessor extends Processor {
        private static int partialIsValidUtf8NonAscii(byte[] bArr, int i3, int i10) {
            while (i3 < i10) {
                int i11 = i3 + 1;
                byte b10 = bArr[i3];
                if (b10 < 0) {
                    if (b10 < -32) {
                        if (i11 >= i10) {
                            return b10;
                        }
                        if (b10 >= -62) {
                            i3 += 2;
                            if (bArr[i11] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b10 < -16) {
                        if (i11 >= i10 - 1) {
                            return Utf8.incompleteStateFor(bArr, i11, i10);
                        }
                        int i12 = i3 + 2;
                        byte b11 = bArr[i11];
                        if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                            i3 += 3;
                            if (bArr[i12] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (i11 >= i10 - 2) {
                        return Utf8.incompleteStateFor(bArr, i11, i10);
                    }
                    int i13 = i3 + 2;
                    byte b12 = bArr[i11];
                    if (b12 <= -65) {
                        if ((((b12 + 112) + (b10 << BinaryMemcacheOpcodes.TOUCH)) >> 30) == 0) {
                            int i14 = i3 + 3;
                            if (bArr[i13] <= -65) {
                                i3 += 4;
                                if (bArr[i14] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                i3 = i11;
            }
            return 0;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public String decodeUtf8(byte[] bArr, int i3, int i10) throws InvalidProtocolBufferException {
            if ((i3 | i10 | ((bArr.length - i3) - i10)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i10)));
            }
            int i11 = i3 + i10;
            char[] cArr = new char[i10];
            int i12 = 0;
            while (i3 < i11) {
                byte b10 = bArr[i3];
                if (!DecodeUtil.isOneByte(b10)) {
                    break;
                }
                i3++;
                DecodeUtil.handleOneByte(b10, cArr, i12);
                i12++;
            }
            int i13 = i12;
            while (i3 < i11) {
                int i14 = i3 + 1;
                byte b11 = bArr[i3];
                if (DecodeUtil.isOneByte(b11)) {
                    int i15 = i13 + 1;
                    DecodeUtil.handleOneByte(b11, cArr, i13);
                    int i16 = i14;
                    while (i16 < i11) {
                        byte b12 = bArr[i16];
                        if (!DecodeUtil.isOneByte(b12)) {
                            break;
                        }
                        i16++;
                        DecodeUtil.handleOneByte(b12, cArr, i15);
                        i15++;
                    }
                    i13 = i15;
                    i3 = i16;
                } else if (DecodeUtil.isTwoBytes(b11)) {
                    if (i14 >= i11) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    i3 += 2;
                    DecodeUtil.handleTwoBytes(b11, bArr[i14], cArr, i13);
                    i13++;
                } else if (DecodeUtil.isThreeBytes(b11)) {
                    if (i14 >= i11 - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i17 = i3 + 2;
                    i3 += 3;
                    DecodeUtil.handleThreeBytes(b11, bArr[i14], bArr[i17], cArr, i13);
                    i13++;
                } else {
                    if (i14 >= i11 - 2) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    byte b13 = bArr[i14];
                    int i18 = i3 + 3;
                    byte b14 = bArr[i3 + 2];
                    i3 += 4;
                    DecodeUtil.handleFourBytes(b11, b13, b14, bArr[i18], cArr, i13);
                    i13 += 2;
                }
            }
            return new String(cArr, 0, i13);
        }

        @Override // com.google.protobuf.Utf8.Processor
        public String decodeUtf8Direct(ByteBuffer byteBuffer, int i3, int i10) throws InvalidProtocolBufferException {
            return decodeUtf8Default(byteBuffer, i3, i10);
        }

        @Override // com.google.protobuf.Utf8.Processor
        public int encodeUtf8(String str, byte[] bArr, int i3, int i10) {
            int i11;
            int i12;
            char cCharAt;
            int length = str.length();
            int i13 = i10 + i3;
            int i14 = 0;
            while (i14 < length && (i12 = i14 + i3) < i13 && (cCharAt = str.charAt(i14)) < 128) {
                bArr[i12] = (byte) cCharAt;
                i14++;
            }
            if (i14 == length) {
                return i3 + length;
            }
            int i15 = i3 + i14;
            while (i14 < length) {
                char cCharAt2 = str.charAt(i14);
                if (cCharAt2 < 128 && i15 < i13) {
                    bArr[i15] = (byte) cCharAt2;
                    i15++;
                } else if (cCharAt2 < 2048 && i15 <= i13 - 2) {
                    int i16 = i15 + 1;
                    bArr[i15] = (byte) ((cCharAt2 >>> 6) | 960);
                    i15 += 2;
                    bArr[i16] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i15 > i13 - 3) {
                        if (i15 > i13 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i11 = i14 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i11)))) {
                                throw new UnpairedSurrogateException(i14, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i15);
                        }
                        int i17 = i14 + 1;
                        if (i17 != str.length()) {
                            char cCharAt3 = str.charAt(i17);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i15] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i15 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i18 = i15 + 3;
                                bArr[i15 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i15 += 4;
                                bArr[i18] = (byte) ((codePoint & 63) | 128);
                                i14 = i17;
                            } else {
                                i14 = i17;
                            }
                        }
                        throw new UnpairedSurrogateException(i14 - 1, length);
                    }
                    bArr[i15] = (byte) ((cCharAt2 >>> '\f') | 480);
                    int i19 = i15 + 2;
                    bArr[i15 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i15 += 3;
                    bArr[i19] = (byte) ((cCharAt2 & '?') | 128);
                }
                i14++;
            }
            return i15;
        }

        @Override // com.google.protobuf.Utf8.Processor
        public void encodeUtf8Direct(String str, ByteBuffer byteBuffer) {
            encodeUtf8Default(str, byteBuffer);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int partialIsValidUtf8(int r7, byte[] r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L86
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L1c
                r7 = -62
                if (r0 < r7) goto L1b
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
                goto L1b
            L18:
                r9 = r7
                goto L86
            L1b:
                return r2
            L1c:
                r4 = -16
                if (r0 >= r4) goto L49
                int r7 = r7 >> 8
                int r7 = ~r7
                byte r7 = (byte) r7
                if (r7 != 0) goto L34
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r7 < r10) goto L31
                int r7 = com.google.protobuf.Utf8.access$000(r0, r9)
                return r7
            L31:
                r5 = r9
                r9 = r7
                r7 = r5
            L34:
                if (r7 > r3) goto L48
                r4 = -96
                if (r0 != r1) goto L3c
                if (r7 < r4) goto L48
            L3c:
                r1 = -19
                if (r0 != r1) goto L42
                if (r7 >= r4) goto L48
            L42:
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L18
            L48:
                return r2
            L49:
                int r1 = r7 >> 8
                int r1 = ~r1
                byte r1 = (byte) r1
                if (r1 != 0) goto L5c
                int r7 = r9 + 1
                r1 = r8[r9]
                if (r7 < r10) goto L5a
                int r7 = com.google.protobuf.Utf8.access$000(r0, r1)
                return r7
            L5a:
                r9 = 0
                goto L62
            L5c:
                int r7 = r7 >> 16
                byte r7 = (byte) r7
                r5 = r9
                r9 = r7
                r7 = r5
            L62:
                if (r9 != 0) goto L72
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r9 < r10) goto L6f
                int r7 = com.google.protobuf.Utf8.access$100(r0, r1, r7)
                return r7
            L6f:
                r5 = r9
                r9 = r7
                r7 = r5
            L72:
                if (r1 > r3) goto L85
                int r0 = r0 << 28
                int r1 = r1 + 112
                int r1 = r1 + r0
                int r0 = r1 >> 30
                if (r0 != 0) goto L85
                if (r9 > r3) goto L85
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r7 <= r3) goto L86
            L85:
                return r2
            L86:
                int r7 = partialIsValidUtf8(r8, r9, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.SafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }

        @Override // com.google.protobuf.Utf8.Processor
        public int partialIsValidUtf8Direct(int i3, ByteBuffer byteBuffer, int i10, int i11) {
            return partialIsValidUtf8Default(i3, byteBuffer, i10, i11);
        }

        private static int partialIsValidUtf8(byte[] bArr, int i3, int i10) {
            while (i3 < i10 && bArr[i3] >= 0) {
                i3++;
            }
            if (i3 >= i10) {
                return 0;
            }
            return partialIsValidUtf8NonAscii(bArr, i3, i10);
        }
    }
}
