package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends c {
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37099d;

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    public o(String str, String str2) {
        int i3;
        super(ParsedResultType.URI, 15);
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(58);
        if (iIndexOf < 0) {
            strTrim = "http://".concat(strTrim);
        } else {
            int i10 = iIndexOf + 1;
            int iIndexOf2 = strTrim.indexOf(47, i10);
            int length = (iIndexOf2 < 0 ? strTrim.length() : iIndexOf2) - i10;
            m[] mVarArr = m.f37093a;
            if (length > 0 && strTrim.length() >= (i3 = length + i10) && m.f37094b.matcher(strTrim.subSequence(i10, i3)).matches()) {
                strTrim = "http://".concat(strTrim);
            }
        }
        this.c = strTrim;
        this.f37099d = str2;
    }

    @Override // Ac.c
    public final String j1() {
        StringBuilder sb2 = new StringBuilder(30);
        c.t1(sb2, this.f37099d);
        c.t1(sb2, this.c);
        return sb2.toString();
    }
}
