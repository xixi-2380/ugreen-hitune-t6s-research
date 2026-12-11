package com.ugreen.aiaudio.contract;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import kotlin.jvm.functions.Function1;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f27010a = new M();

    public static final boolean a(M m2, int i3) {
        m2.getClass();
        if (13312 <= i3 && i3 < 19904) {
            return true;
        }
        if (19968 <= i3 && i3 < 40960) {
            return true;
        }
        if (63744 > i3 || i3 >= 64256) {
            return 131072 <= i3 && i3 < 195104;
        }
        return true;
    }

    public static int b(String str, Function1 function1) {
        int iCharCount = 0;
        int i3 = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (((Boolean) function1.invoke(Integer.valueOf(iCodePointAt))).booleanValue()) {
                i3++;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return i3;
    }

    public final String c(String str) {
        int i3;
        L l3;
        String str2;
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.h.f(UTF_8, "UTF_8");
        byte[] bytes = str.getBytes(UTF_8);
        kotlin.jvm.internal.h.f(bytes, "getBytes(...)");
        int iCodePointCount = str.codePointCount(0, str.length());
        int i10 = 0;
        for (int i11 = 0; i11 < str.length(); i11++) {
            if (str.charAt(i11) == 65533) {
                i10++;
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt = str.charAt(i13);
            if (Character.isISOControl(cCharAt) && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                i12++;
            }
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < str.length()) {
            char cCharAt2 = str.charAt(i14);
            if (Character.isHighSurrogate(cCharAt2)) {
                int i16 = i14 + 1;
                if (i16 >= str.length() || !Character.isLowSurrogate(str.charAt(i16))) {
                    i15++;
                    i14 = i16;
                } else {
                    i14 += 2;
                }
            } else {
                if (Character.isLowSurrogate(cCharAt2)) {
                    i15++;
                }
                i14++;
            }
        }
        int iB = b(str, new AiTextEncodingDiagnostics$summarize$cjkCount$1(this));
        int iCharCount = 0;
        int i17 = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (Character.UnicodeScript.of(iCodePointAt) == Character.UnicodeScript.LATIN) {
                i17++;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        int iCharCount2 = 0;
        int i18 = 0;
        while (true) {
            i3 = 128;
            if (iCharCount2 >= str.length()) {
                break;
            }
            int iCodePointAt2 = str.codePointAt(iCharCount2);
            if (128 <= iCodePointAt2 && iCodePointAt2 < 256) {
                i18++;
            }
            iCharCount2 += Character.charCount(iCodePointAt2);
        }
        if (str.length() == 0) {
            l3 = new L(false, false);
            break;
        }
        int i19 = 0;
        while (true) {
            if (i19 >= str.length()) {
                try {
                    Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
                    kotlin.jvm.internal.h.f(ISO_8859_1, "ISO_8859_1");
                    byte[] bytes2 = str.getBytes(ISO_8859_1);
                    kotlin.jvm.internal.h.f(bytes2, "getBytes(...)");
                    CharsetDecoder charsetDecoderNewDecoder = StandardCharsets.UTF_8.newDecoder();
                    CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                    String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bytes2)).toString();
                    kotlin.jvm.internal.h.f(string, "toString(...)");
                    int iB2 = b(string, new AiTextEncodingDiagnostics$inspectUtf8DecodedAsLatin1$decodedCjkCount$1(this));
                    int iCharCount3 = 0;
                    int i20 = 0;
                    while (iCharCount3 < string.length()) {
                        int iCodePointAt3 = string.codePointAt(iCharCount3);
                        if (i3 <= iCodePointAt3 && iCodePointAt3 < 256) {
                            i20++;
                        }
                        iCharCount3 += Character.charCount(iCodePointAt3);
                        i3 = 128;
                    }
                    l3 = new L(true, !string.equals(str) && i18 > 0 && (iB2 > 0 || i20 < i18));
                    break;
                } catch (Exception unused) {
                    l3 = new L(false, false);
                }
            } else {
                if (str.charAt(i19) > 255) {
                    l3 = new L(false, false);
                    break;
                }
                i19++;
            }
        }
        boolean z10 = l3.f27008b;
        if (i10 > 0) {
            str2 = "DECODE_REPLACEMENT_FOUND";
        } else if (i15 > 0) {
            str2 = "INVALID_UTF16_SURROGATE";
        } else if (z10) {
            str2 = "LIKELY_UTF8_DECODED_AS_LATIN1";
        } else {
            str2 = i12 > 0 ? "UNEXPECTED_CONTROL_CHARACTER" : "NORMAL";
        }
        byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bytes);
        kotlin.jvm.internal.h.f(bArrDigest, "digest(...)");
        String strK1 = kotlin.text.q.k1(12, kotlin.collections.p.D0(bArrDigest, "", new F7.c(12)));
        StringBuilder sbS = D0.c.s("decision=", str2, ",chars=");
        sbS.append(str.length());
        sbS.append(",utf8Bytes=");
        androidx.media3.common.d.B(sbS, bytes.length, ",codePoints=", iCodePointCount, ",replacement=");
        androidx.media3.common.d.B(sbS, i10, ",control=", i12, ",unpairedSurrogate=");
        androidx.media3.common.d.B(sbS, i15, ",cjk=", iB, ",latin=");
        androidx.media3.common.d.B(sbS, i17, ",latin1Supplement=", i18, ",latin1BytesValidUtf8=");
        sbS.append(l3.f27007a);
        sbS.append(",likelyUtf8DecodedAsLatin1=");
        sbS.append(z10);
        sbS.append(",hash=");
        sbS.append(strK1);
        return sbS.toString();
    }
}
