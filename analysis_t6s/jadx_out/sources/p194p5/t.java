package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends c {
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37122f;

    public t(String str, String str2, String str3, boolean z10) {
        super(ParsedResultType.WIFI, 15);
        this.c = str2;
        this.f37120d = str;
        this.f37121e = str3;
        this.f37122f = z10;
    }

    @Override // Ac.c
    public final String j1() {
        StringBuilder sb2 = new StringBuilder(80);
        c.t1(sb2, this.c);
        c.t1(sb2, this.f37120d);
        c.t1(sb2, this.f37121e);
        c.t1(sb2, Boolean.toString(this.f37122f));
        return sb2.toString();
    }
}
