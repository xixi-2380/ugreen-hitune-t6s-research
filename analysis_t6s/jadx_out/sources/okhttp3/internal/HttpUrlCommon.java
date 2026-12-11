package okhttp3.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.h;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000f\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJW\u0010\u0016\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lokhttp3/internal/HttpUrlCommon;", "", "<init>", "()V", "Lokio/Buffer;", "", "encoded", "", "pos", "limit", "", "plusIsSpace", "Lkotlin/m;", "writePercentDecoded$okhttp", "(Lokio/Buffer;Ljava/lang/String;IIZ)V", "writePercentDecoded", "encodeSet", "alreadyEncoded", "strict", "unicodeAllowed", "canonicalize$okhttp", "(Ljava/lang/String;IILjava/lang/String;ZZZZ)Ljava/lang/String;", "canonicalize", "okhttp"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HttpUrlCommon {
    public static final HttpUrlCommon INSTANCE = new HttpUrlCommon();

    private HttpUrlCommon() {
    }

    public static /* synthetic */ String canonicalize$okhttp$default(HttpUrlCommon httpUrlCommon, String str, int i3, int i10, String str2, boolean z10, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        if ((i11 & 32) != 0) {
            z12 = false;
        }
        if ((i11 & 64) != 0) {
            z13 = false;
        }
        return httpUrlCommon.canonicalize$okhttp(str, i3, i10, str2, z10, z11, z12, z13);
    }

    public final String canonicalize$okhttp(String str, int i3, int i10, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13) {
        h.g(str, "<this>");
        h.g(encodeSet, "encodeSet");
        return JvmHttpUrl.canonicalizeWithCharset$okhttp$default(JvmHttpUrl.INSTANCE, str, i3, i10, encodeSet, z10, z11, z12, z13, null, 128, null);
    }

    public final void writePercentDecoded$okhttp(Buffer buffer, String encoded, int i3, int i10, boolean z10) {
        int i11;
        h.g(buffer, "<this>");
        h.g(encoded, "encoded");
        while (i3 < i10) {
            int iCodePointAt = encoded.codePointAt(i3);
            if (iCodePointAt == 37 && (i11 = i3 + 2) < i10) {
                int hexDigit = _UtilCommonKt.parseHexDigit(encoded.charAt(i3 + 1));
                int hexDigit2 = _UtilCommonKt.parseHexDigit(encoded.charAt(i11));
                if (hexDigit == -1 || hexDigit2 == -1) {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                    i3 += Character.charCount(iCodePointAt);
                } else {
                    buffer.writeByte((hexDigit << 4) + hexDigit2);
                    i3 = Character.charCount(iCodePointAt) + i11;
                }
            } else if (iCodePointAt == 43 && z10) {
                buffer.writeByte(32);
                i3++;
            } else {
                buffer.writeUtf8CodePoint(iCodePointAt);
                i3 += Character.charCount(iCodePointAt);
            }
        }
    }
}
