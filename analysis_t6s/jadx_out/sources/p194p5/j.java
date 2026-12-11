package p194p5;

import Ac.c;
import com.google.zxing.client.result.ParsedResultType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends c {
    public final double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f37088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f37089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37090f;

    public j(double d10, double d11, double d12, String str) {
        super(ParsedResultType.GEO, 15);
        this.c = d10;
        this.f37088d = d11;
        this.f37089e = d12;
        this.f37090f = str;
    }

    @Override // Ac.c
    public final String j1() {
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(this.c);
        sb2.append(", ");
        sb2.append(this.f37088d);
        double d10 = this.f37089e;
        if (d10 > 0.0d) {
            sb2.append(", ");
            sb2.append(d10);
            sb2.append('m');
        }
        String str = this.f37090f;
        if (str != null) {
            sb2.append(" (");
            sb2.append(str);
            sb2.append(')');
        }
        return sb2.toString();
    }
}
