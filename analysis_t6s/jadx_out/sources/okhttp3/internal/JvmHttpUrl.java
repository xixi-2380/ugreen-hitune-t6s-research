package okhttp3.internal;

import java.io.EOFException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.c;
import kotlin.text.q;
import okio.Buffer;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0015\u001a\u00020\u0012*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014Jc\u0010\u0018\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/JvmHttpUrl;", "", "<init>", "()V", "Lokio/Buffer;", "", "input", "", "pos", "limit", "encodeSet", "", "alreadyEncoded", "strict", "plusIsSpace", "unicodeAllowed", "Ljava/nio/charset/Charset;", "charset", "Lkotlin/m;", "writeCanonicalized$okhttp", "(Lokio/Buffer;Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)V", "writeCanonicalized", "canonicalizeWithCharset$okhttp", "(Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)Ljava/lang/String;", "canonicalizeWithCharset", "okhttp"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class JvmHttpUrl {
    public static final JvmHttpUrl INSTANCE = new JvmHttpUrl();

    private JvmHttpUrl() {
    }

    public static /* synthetic */ String canonicalizeWithCharset$okhttp$default(JvmHttpUrl jvmHttpUrl, String str, int i3, int i10, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i11, Object obj) {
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
        if ((i11 & 128) != 0) {
            charset = null;
        }
        return jvmHttpUrl.canonicalizeWithCharset$okhttp(str, i3, i10, str2, z10, z11, z12, z13, charset);
    }

    public final String canonicalizeWithCharset$okhttp(String str, int i3, int i10, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
        h.g(str, "<this>");
        h.g(encodeSet, "encodeSet");
        int iCharCount = i3;
        while (iCharCount < i10) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || q.A0(encodeSet, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z10 || (z11 && !CommonHttpUrl.INSTANCE.isPercentEncoded$okhttp(str, iCharCount, i10)))) || (iCodePointAt == 43 && z12)))) {
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i3, iCharCount);
                writeCanonicalized$okhttp(buffer, str, iCharCount, i10, encodeSet, z10, z11, z12, z13, charset);
                return buffer.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        String strSubstring = str.substring(i3, i10);
        h.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final void writeCanonicalized$okhttp(Buffer buffer, String input, int i3, int i10, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
        h.g(buffer, "<this>");
        h.g(input, "input");
        h.g(encodeSet, "encodeSet");
        Buffer buffer2 = null;
        while (i3 < i10) {
            int iCodePointAt = input.codePointAt(i3);
            if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                String str = MqttTopic.SINGLE_LEVEL_WILDCARD;
                if (iCodePointAt == 32 && encodeSet == CommonHttpUrl.FORM_ENCODE_SET) {
                    buffer.writeUtf8(MqttTopic.SINGLE_LEVEL_WILDCARD);
                } else if (iCodePointAt == 43 && z12) {
                    if (!z10) {
                        str = "%2B";
                    }
                    buffer.writeUtf8(str);
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || q.A0(encodeSet, (char) iCodePointAt) || (iCodePointAt == 37 && (!z10 || (z11 && !CommonHttpUrl.INSTANCE.isPercentEncoded$okhttp(input, i3, i10)))))) {
                    if (buffer2 == null) {
                        buffer2 = new Buffer();
                    }
                    if (charset == null || charset.equals(c.f35000a)) {
                        buffer2.writeUtf8CodePoint(iCodePointAt);
                    } else {
                        buffer2.writeString(input, i3, Character.charCount(iCodePointAt) + i3, charset);
                    }
                    while (!buffer2.exhausted()) {
                        byte b10 = buffer2.readByte();
                        buffer.writeByte(37);
                        CommonHttpUrl commonHttpUrl = CommonHttpUrl.INSTANCE;
                        buffer.writeByte((int) commonHttpUrl.getHEX_DIGITS$okhttp()[((b10 & 255) >> 4) & 15]);
                        buffer.writeByte((int) commonHttpUrl.getHEX_DIGITS$okhttp()[b10 & 15]);
                    }
                } else {
                    buffer.writeUtf8CodePoint(iCodePointAt);
                }
            }
            i3 += Character.charCount(iCodePointAt);
        }
    }
}
