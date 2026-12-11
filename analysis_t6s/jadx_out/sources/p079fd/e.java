package p079fd;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f30412b;

    @Override // p079fd.c
    public final boolean b(int i3, StringWriter stringWriter) throws IOException {
        switch (this.f30412b) {
            case 0:
                if (i3 >= 32 && i3 <= 127) {
                    return false;
                }
                if (i3 > 65535) {
                    char[] chars = Character.toChars(i3);
                    StringBuilder sb2 = new StringBuilder("\\u");
                    String hexString = Integer.toHexString(chars[0]);
                    Locale locale = Locale.ENGLISH;
                    sb2.append(hexString.toUpperCase(locale));
                    sb2.append("\\u");
                    sb2.append(Integer.toHexString(chars[1]).toUpperCase(locale));
                    stringWriter.write(sb2.toString());
                } else {
                    stringWriter.write("\\u");
                    char[] cArr = b.f30403a;
                    stringWriter.write(cArr[(i3 >> 12) & 15]);
                    stringWriter.write(cArr[(i3 >> 8) & 15]);
                    stringWriter.write(cArr[(i3 >> 4) & 15]);
                    stringWriter.write(cArr[i3 & 15]);
                }
                return true;
            default:
                return i3 >= 55296 && i3 <= 57343;
        }
    }
}
