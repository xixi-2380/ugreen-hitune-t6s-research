package p120id;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31174b;

    public e(int i3) {
        this.f31174b = i3;
    }

    @Override // p120id.c
    public final boolean b(int i3, StringWriter stringWriter) throws IOException {
        if (i3 >= 32 && i3 <= this.f31174b) {
            return false;
        }
        if (i3 <= 65535) {
            stringWriter.write("\\u");
            char[] cArr = b.f31165a;
            stringWriter.write(cArr[(i3 >> 12) & 15]);
            stringWriter.write(cArr[(i3 >> 8) & 15]);
            stringWriter.write(cArr[(i3 >> 4) & 15]);
            stringWriter.write(cArr[i3 & 15]);
            return true;
        }
        char[] chars = Character.toChars(i3);
        StringBuilder sb2 = new StringBuilder("\\u");
        String hexString = Integer.toHexString(chars[0]);
        Locale locale = Locale.ENGLISH;
        sb2.append(hexString.toUpperCase(locale));
        sb2.append("\\u");
        sb2.append(Integer.toHexString(chars[1]).toUpperCase(locale));
        stringWriter.write(sb2.toString());
        return true;
    }
}
