package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends c {
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37080g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37081h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37082i;
    public final String j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f37083l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f37084m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f37085n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f37086o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashMap f37087p;

    public i(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, HashMap map) {
        super(ParsedResultType.PRODUCT, 15);
        this.c = str;
        this.f37077d = str2;
        this.f37078e = str3;
        this.f37079f = str4;
        this.f37080g = str5;
        this.f37081h = str6;
        this.f37082i = str7;
        this.j = str8;
        this.k = str9;
        this.f37083l = str10;
        this.f37084m = str11;
        this.f37085n = str12;
        this.f37086o = str13;
        this.f37087p = map;
    }

    @Override // Ac.c
    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Objects.equals(this.f37077d, iVar.f37077d) && Objects.equals(this.f37078e, iVar.f37078e) && Objects.equals(this.f37079f, iVar.f37079f) && Objects.equals(this.f37080g, iVar.f37080g) && Objects.equals(this.f37081h, iVar.f37081h) && Objects.equals(this.f37082i, iVar.f37082i) && Objects.equals(this.j, iVar.j) && Objects.equals(this.k, iVar.k) && Objects.equals(this.f37083l, iVar.f37083l) && Objects.equals(this.f37084m, iVar.f37084m) && Objects.equals(this.f37085n, iVar.f37085n) && Objects.equals(this.f37086o, iVar.f37086o) && Objects.equals(this.f37087p, iVar.f37087p);
    }

    public final int hashCode() {
        return (((((((((((Objects.hashCode(this.f37077d) ^ Objects.hashCode(this.f37078e)) ^ Objects.hashCode(this.f37079f)) ^ Objects.hashCode(this.f37080g)) ^ Objects.hashCode(this.f37081h)) ^ Objects.hashCode(this.f37082i)) ^ Objects.hashCode(this.j)) ^ Objects.hashCode(this.k)) ^ Objects.hashCode(this.f37083l)) ^ Objects.hashCode(this.f37084m)) ^ Objects.hashCode(this.f37085n)) ^ Objects.hashCode(this.f37086o)) ^ Objects.hashCode(this.f37087p);
    }

    @Override // Ac.c
    public final String j1() {
        return String.valueOf(this.c);
    }
}
