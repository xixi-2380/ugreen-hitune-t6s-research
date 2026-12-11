package org.apache.commons.lang3;

import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends p079fd.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f36434b = String.valueOf(StringUtil.DOUBLE_QUOTE);
    public static final char[] c = {StringUtil.COMMA, StringUtil.DOUBLE_QUOTE, StringUtil.CARRIAGE_RETURN, '\n'};

    @Override // p079fd.b
    public final int a(CharSequence charSequence, int i3, StringWriter stringWriter) throws IOException {
        if (i3 != 0) {
            throw new IllegalStateException("CsvEscaper should never reach the [1] index");
        }
        if (j.b(charSequence.toString(), c)) {
            stringWriter.write(charSequence.toString());
        } else {
            stringWriter.write(34);
            String string = charSequence.toString();
            StringBuilder sb2 = new StringBuilder();
            String str = f36434b;
            sb2.append(str);
            sb2.append(str);
            stringWriter.write(j.g(string, str, sb2.toString()));
            stringWriter.write(34);
        }
        return Character.codePointCount(charSequence, 0, charSequence.length());
    }
}
