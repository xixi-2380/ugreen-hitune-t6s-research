package p120id;

import java.io.IOException;
import java.io.StringWriter;
import java.security.InvalidParameterException;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f31175b;
    public final BitSet c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31177e;

    public f(Map map) {
        if (map == null) {
            throw new InvalidParameterException("lookupMap cannot be null");
        }
        this.f31175b = new HashMap();
        this.c = new BitSet();
        int i3 = Integer.MAX_VALUE;
        int i10 = 0;
        for (Map.Entry entry : map.entrySet()) {
            this.f31175b.put(((CharSequence) entry.getKey()).toString(), ((CharSequence) entry.getValue()).toString());
            this.c.set(((CharSequence) entry.getKey()).charAt(0));
            int length = ((CharSequence) entry.getKey()).length();
            i3 = length < i3 ? length : i3;
            if (length > i10) {
                i10 = length;
            }
        }
        this.f31176d = i3;
        this.f31177e = i10;
    }

    @Override // p120id.b
    public final int a(CharSequence charSequence, int i3, StringWriter stringWriter) throws IOException {
        if (!this.c.get(charSequence.charAt(i3))) {
            return 0;
        }
        int length = this.f31177e;
        if (i3 + length > charSequence.length()) {
            length = charSequence.length() - i3;
        }
        while (length >= this.f31176d) {
            String str = (String) this.f31175b.get(charSequence.subSequence(i3, i3 + length).toString());
            if (str != null) {
                stringWriter.write(str);
                return length;
            }
            length--;
        }
        return 0;
    }
}
