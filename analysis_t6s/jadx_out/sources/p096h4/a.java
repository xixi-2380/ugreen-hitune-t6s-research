package p096h4;

import com.google.common.base.h;
import com.google.common.base.y;
import com.th3rdwave.safeareacontext.g;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p044d4.c;
import p044d4.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f30787m = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder k = h.c.newDecoder();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharsetDecoder f30788l = h.f21519b.newDecoder();

    @Override // com.th3rdwave.safeareacontext.g
    public final c v(e eVar, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.f30788l;
        CharsetDecoder charsetDecoder2 = this.k;
        String str = null;
        try {
            string = charsetDecoder2.decode(byteBuffer).toString();
            charsetDecoder2.reset();
            byteBuffer.rewind();
        } catch (CharacterCodingException unused) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            try {
                String string2 = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = string2;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } catch (Throwable th2) {
            charsetDecoder2.reset();
            byteBuffer.rewind();
            throw th2;
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new c(new c(null, null, bArr));
        }
        Matcher matcher = f30787m.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strB = y.B(strGroup);
                strB.getClass();
                if (strB.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strB.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new c(new c(str, str2, bArr));
    }
}
