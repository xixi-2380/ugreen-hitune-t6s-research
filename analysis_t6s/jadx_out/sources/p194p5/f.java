package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends c {
    public final String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f37071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f37072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37074g;

    public f(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(ParsedResultType.EMAIL_ADDRESS, 15);
        this.c = strArr;
        this.f37071d = strArr2;
        this.f37072e = strArr3;
        this.f37073f = str;
        this.f37074g = str2;
    }

    @Override // Ac.c
    public final String j1() {
        StringBuilder sb2 = new StringBuilder(30);
        c.u1(this.c, sb2);
        c.u1(this.f37071d, sb2);
        c.u1(this.f37072e, sb2);
        c.t1(sb2, this.f37073f);
        c.t1(sb2, this.f37074g);
        return sb2.toString();
    }
}
