package p079fd;

import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends b {
    @Override // p079fd.b
    public final int a(CharSequence charSequence, int i3, StringWriter stringWriter) {
        return b(Character.codePointAt(charSequence, i3), stringWriter) ? 1 : 0;
    }

    public abstract boolean b(int i3, StringWriter stringWriter);
}
