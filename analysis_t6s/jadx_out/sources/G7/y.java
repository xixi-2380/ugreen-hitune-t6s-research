package G7;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f2312d = new y(-1.0d, 0.0d);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y f2313e = new y(1.0d, 0.0d);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f2314f = new y(0.0d, -1.0d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f2315g = new y(0.0d, 1.0d);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final y f2316h = new y(1.0d, -1.0d);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y f2317i = new y(1.0d, 1.0d);
    public static final y j = new y(-1.0d, -1.0d);
    public static final y k = new y(-1.0d, 1.0d);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final y f2318l = new y(0.0d, 0.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f2320b;
    public final double c;

    public y(double d10, double d11) {
        double dHypot = Math.hypot(d10, d11);
        this.c = dHypot;
        boolean z10 = dHypot > 0.1d;
        this.f2319a = z10 ? d10 / dHypot : 0.0d;
        this.f2320b = z10 ? d11 / dHypot : 0.0d;
    }
}
