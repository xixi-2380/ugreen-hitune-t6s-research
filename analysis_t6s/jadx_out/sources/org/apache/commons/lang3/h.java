package org.apache.commons.lang3;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends p079fd.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f36435b = String.valueOf(StringUtil.DOUBLE_QUOTE);
    public static final char[] c = {StringUtil.COMMA, StringUtil.DOUBLE_QUOTE, StringUtil.CARRIAGE_RETURN, '\n'};

    @Override // p079fd.b
    public final int a(CharSequence charSequence, int i3, StringWriter stringWriter) throws IOException {
        if (i3 != 0) {
            throw new IllegalStateException("CsvUnescaper should never reach the [1] index");
        }
        if (charSequence.charAt(0) != '\"' || charSequence.charAt(charSequence.length() - 1) != '\"') {
            stringWriter.write(charSequence.toString());
            return Character.codePointCount(charSequence, 0, charSequence.length());
        }
        String string = charSequence.subSequence(1, charSequence.length() - 1).toString();
        if (j.a(string, c)) {
            StringBuilder sb2 = new StringBuilder();
            String str = f36435b;
            sb2.append(str);
            sb2.append(str);
            stringWriter.write(j.g(string, sb2.toString(), str));
        } else {
            stringWriter.write(charSequence.toString());
        }
        return Character.codePointCount(charSequence, 0, charSequence.length());
    }
}
