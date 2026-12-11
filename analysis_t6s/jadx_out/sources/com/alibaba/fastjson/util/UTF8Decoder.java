package com.alibaba.fastjson.util;

import com.iflytek.sparkchain.utils.DataUtil;
import com.realsil.sdk.bbpro.params.Mmi;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class UTF8Decoder extends CharsetDecoder {
    private static final Charset charset = Charset.forName("UTF-8");

    public UTF8Decoder() {
        super(charset, 1.0f, 1.0f);
    }

    private CoderResult decodeArrayLoop(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        ByteBuffer byteBuffer2;
        CharBuffer charBuffer2;
        int i3;
        int i10;
        int i11;
        byte[] bArrArray = byteBuffer.array();
        int iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
        int iLimit = byteBuffer.limit() + byteBuffer.arrayOffset();
        char[] cArrArray = charBuffer.array();
        int iPosition2 = charBuffer.position() + charBuffer.arrayOffset();
        int iLimit2 = charBuffer.limit() + charBuffer.arrayOffset();
        int iMin = Math.min(iLimit - iPosition, iLimit2 - iPosition2) + iPosition2;
        while (iPosition2 < iMin) {
            byte b10 = bArrArray[iPosition];
            if (b10 < 0) {
                break;
            }
            iPosition++;
            cArrArray[iPosition2] = (char) b10;
            iPosition2++;
        }
        int i12 = iPosition2;
        while (iPosition < iLimit) {
            byte b11 = bArrArray[iPosition];
            if (b11 < 0) {
                byteBuffer2 = byteBuffer;
                charBuffer2 = charBuffer;
                i3 = iLimit2;
                int i13 = iPosition;
                if ((b11 >> 5) == -2) {
                    if (iLimit - i13 < 2 || i12 >= i3) {
                        return xflow(byteBuffer2, i13, iLimit, charBuffer2, i12, 2);
                    }
                    byte b12 = bArrArray[i13 + 1];
                    if (isMalformed2(b11, b12)) {
                        return malformed(byteBuffer2, i13, charBuffer2, i12, 2);
                    }
                    i10 = i12 + 1;
                    cArrArray[i12] = (char) ((b12 ^ (b11 << 6)) ^ Utf8.MASK_2BYTES);
                    i11 = i13 + 2;
                } else if ((b11 >> 4) == -2) {
                    if (iLimit - i13 < 3 || i12 >= i3) {
                        return xflow(byteBuffer2, i13, iLimit, charBuffer2, i12, 3);
                    }
                    byte b13 = bArrArray[i13 + 1];
                    byte b14 = bArrArray[i13 + 2];
                    if (isMalformed3(b11, b13, b14)) {
                        return malformed(byteBuffer2, i13, charBuffer2, i12, 3);
                    }
                    i10 = i12 + 1;
                    cArrArray[i12] = (char) ((((b13 << 6) ^ (b11 << 12)) ^ b14) ^ 8064);
                    i11 = i13 + 3;
                } else {
                    if ((b11 >> 3) != -2) {
                        return malformed(byteBuffer2, i13, charBuffer2, i12, 1);
                    }
                    if (iLimit - i13 < 4 || i3 - i12 < 2) {
                        return xflow(byteBuffer2, i13, iLimit, charBuffer2, i12, 4);
                    }
                    byte b15 = bArrArray[i13 + 1];
                    byte b16 = bArrArray[i13 + 2];
                    byte b17 = bArrArray[i13 + 3];
                    int i14 = ((b11 & 7) << 18) | ((b15 & Utf8.REPLACEMENT_BYTE) << 12) | ((b16 & Utf8.REPLACEMENT_BYTE) << 6) | (b17 & Utf8.REPLACEMENT_BYTE);
                    if (isMalformed4(b15, b16, b17) || i14 < 65536 || i14 > 1114111) {
                        return malformed(byteBuffer2, i13, charBuffer2, i12, 4);
                    }
                    int i15 = i12 + 1;
                    int i16 = i14 - DataUtil.SIZE_64K;
                    cArrArray[i12] = (char) (((i16 >> 10) & 1023) | 55296);
                    i12 += 2;
                    cArrArray[i15] = (char) (56320 | (i16 & 1023));
                    iPosition = i13 + 4;
                }
                i12 = i10;
                iPosition = i11;
            } else {
                if (i12 >= iLimit2) {
                    return xflow(byteBuffer, iPosition, iLimit, charBuffer, i12, 1);
                }
                byteBuffer2 = byteBuffer;
                charBuffer2 = charBuffer;
                i3 = iLimit2;
                cArrArray[i12] = (char) b11;
                iPosition++;
                i12++;
            }
            iLimit2 = i3;
            byteBuffer = byteBuffer2;
            charBuffer = charBuffer2;
        }
        return xflow(byteBuffer, iPosition, iLimit, charBuffer, i12, 0);
    }

    private static boolean isMalformed2(int i3, int i10) {
        return (i3 & 30) == 0 || (i10 & 192) != 128;
    }

    private static boolean isMalformed3(int i3, int i10, int i11) {
        return ((i3 != -32 || (i10 & 224) != 128) && (i10 & 192) == 128 && (i11 & 192) == 128) ? false : true;
    }

    private static boolean isMalformed4(int i3, int i10, int i11) {
        return ((i3 & 192) == 128 && (i10 & 192) == 128 && (i11 & 192) == 128) ? false : true;
    }

    private static boolean isNotContinuation(int i3) {
        return (i3 & 192) != 128;
    }

    private static CoderResult lookupN(ByteBuffer byteBuffer, int i3) {
        for (int i10 = 1; i10 < i3; i10++) {
            if (isNotContinuation(byteBuffer.get())) {
                return CoderResult.malformedForLength(i10);
            }
        }
        return CoderResult.malformedForLength(i3);
    }

    private static CoderResult malformed(ByteBuffer byteBuffer, int i3, CharBuffer charBuffer, int i10, int i11) {
        byteBuffer.position(i3 - byteBuffer.arrayOffset());
        CoderResult coderResultMalformedN = malformedN(byteBuffer, i11);
        byteBuffer.position(i3);
        charBuffer.position(i10);
        return coderResultMalformedN;
    }

    public static CoderResult malformedN(ByteBuffer byteBuffer, int i3) {
        int i10 = 1;
        if (i3 == 1) {
            byte b10 = byteBuffer.get();
            if ((b10 >> 2) == -2) {
                return byteBuffer.remaining() < 4 ? CoderResult.UNDERFLOW : lookupN(byteBuffer, 5);
            }
            if ((b10 >> 1) == -2) {
                return byteBuffer.remaining() < 5 ? CoderResult.UNDERFLOW : lookupN(byteBuffer, 6);
            }
            return CoderResult.malformedForLength(1);
        }
        if (i3 == 2) {
            return CoderResult.malformedForLength(1);
        }
        if (i3 == 3) {
            byte b11 = byteBuffer.get();
            byte b12 = byteBuffer.get();
            if ((b11 != -32 || (b12 & 224) != 128) && !isNotContinuation(b12)) {
                i10 = 2;
            }
            return CoderResult.malformedForLength(i10);
        }
        if (i3 != 4) {
            throw new IllegalStateException();
        }
        int i11 = byteBuffer.get() & 255;
        byte b13 = byteBuffer.get();
        int i12 = b13 & 255;
        if (i11 > 244 || ((i11 == 240 && (i12 < 144 || i12 > 191)) || ((i11 == 244 && (b13 & Mmi.AU_MMI_START_ROLESWAP) != 128) || isNotContinuation(i12)))) {
            return CoderResult.malformedForLength(1);
        }
        return isNotContinuation(byteBuffer.get()) ? CoderResult.malformedForLength(2) : CoderResult.malformedForLength(3);
    }

    private static CoderResult xflow(Buffer buffer, int i3, int i10, Buffer buffer2, int i11, int i12) {
        buffer.position(i3);
        buffer2.position(i11);
        return (i12 == 0 || i10 - i3 < i12) ? CoderResult.UNDERFLOW : CoderResult.OVERFLOW;
    }

    @Override // java.nio.charset.CharsetDecoder
    public CoderResult decodeLoop(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        return decodeArrayLoop(byteBuffer, charBuffer);
    }
}
