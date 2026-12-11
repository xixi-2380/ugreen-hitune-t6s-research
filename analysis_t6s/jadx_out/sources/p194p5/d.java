package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends c {
    public final String[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f37052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f37054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f37055g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37057i;
    public final String[] j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f37058l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f37059m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String[] f37060n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String[] f37061o;

    public d(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(ParsedResultType.ADDRESSBOOK, 15);
        if (strArr3 != null && strArr4 != null && strArr3.length != strArr4.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        }
        if (strArr5 != null && strArr6 != null && strArr5.length != strArr6.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        }
        if (strArr7 != null && strArr8 != null && strArr7.length != strArr8.length) {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
        this.c = strArr;
        this.f37052d = strArr2;
        this.f37053e = str;
        this.f37054f = strArr3;
        this.f37055g = strArr5;
        this.f37056h = str2;
        this.f37057i = str3;
        this.j = strArr7;
        this.k = str4;
        this.f37058l = str5;
        this.f37059m = str6;
        this.f37060n = strArr9;
        this.f37061o = strArr10;
    }

    @Override // Ac.c
    public final String j1() {
        StringBuilder sb2 = new StringBuilder(100);
        c.u1(this.c, sb2);
        c.u1(this.f37052d, sb2);
        c.t1(sb2, this.f37053e);
        c.t1(sb2, this.f37059m);
        c.t1(sb2, this.k);
        c.u1(this.j, sb2);
        c.u1(this.f37054f, sb2);
        c.u1(this.f37055g, sb2);
        c.t1(sb2, this.f37056h);
        c.u1(this.f37060n, sb2);
        c.t1(sb2, this.f37058l);
        c.u1(this.f37061o, sb2);
        c.t1(sb2, this.f37057i);
        return sb2.toString();
    }
}
