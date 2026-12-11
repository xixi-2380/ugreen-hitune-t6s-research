package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends c {
    public final String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37098e;

    public n(String str, String str2) {
        super(ParsedResultType.SMS, 15);
        this.c = new String[]{str};
        this.f37097d = null;
        this.f37098e = str2;
    }

    @Override // Ac.c
    public final String j1() {
        StringBuilder sb2 = new StringBuilder(100);
        c.u1(this.c, sb2);
        c.t1(sb2, this.f37097d);
        c.t1(sb2, this.f37098e);
        return sb2.toString();
    }

    public n(String str, String str2, String[] strArr) {
        super(ParsedResultType.SMS, 15);
        this.c = strArr;
        this.f37097d = str;
        this.f37098e = str2;
    }
}
