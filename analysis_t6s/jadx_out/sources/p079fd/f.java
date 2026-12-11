package p079fd;

import java.io.IOException;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f30413b = new HashMap();
    public final HashSet c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30415e;

    public f(CharSequence[]... charSequenceArr) {
        int i3 = Integer.MAX_VALUE;
        int i10 = 0;
        for (CharSequence[] charSequenceArr2 : charSequenceArr) {
            this.f30413b.put(charSequenceArr2[0].toString(), charSequenceArr2[1].toString());
            this.c.add(Character.valueOf(charSequenceArr2[0].charAt(0)));
            int length = charSequenceArr2[0].length();
            i3 = length < i3 ? length : i3;
            if (length > i10) {
                i10 = length;
            }
        }
        this.f30414d = i3;
        this.f30415e = i10;
    }

    @Override // p079fd.b
    public final int a(CharSequence charSequence, int i3, StringWriter stringWriter) throws IOException {
        if (!this.c.contains(Character.valueOf(charSequence.charAt(i3)))) {
            return 0;
        }
        int length = this.f30415e;
        if (i3 + length > charSequence.length()) {
            length = charSequence.length() - i3;
        }
        while (length >= this.f30414d) {
            String str = (String) this.f30413b.get(charSequence.subSequence(i3, i3 + length).toString());
            if (str != null) {
                stringWriter.write(str);
                return length;
            }
            length--;
        }
        return 0;
    }
}
