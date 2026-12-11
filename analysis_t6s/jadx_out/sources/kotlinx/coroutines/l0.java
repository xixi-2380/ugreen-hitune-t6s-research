package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f35326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f35327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2126o f35328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f35329h;

    public l0(p0 p0Var, m0 m0Var, C2126o c2126o, Object obj) {
        this.f35326e = p0Var;
        this.f35327f = m0Var;
        this.f35328g = c2126o;
        this.f35329h = obj;
    }

    @Override // kotlinx.coroutines.InterfaceC2063e0
    public final void a(Throwable th) {
        C2126o c2126oC0 = p0.c0(this.f35328g);
        p0 p0Var = this.f35326e;
        m0 m0Var = this.f35327f;
        Object obj = this.f35329h;
        if (c2126oC0 != null) {
            while (D.v(c2126oC0.f35337e, new l0(p0Var, m0Var, c2126oC0, obj), 1) == u0.f35413a) {
                c2126oC0 = p0.c0(c2126oC0);
                if (c2126oC0 == null) {
                }
            }
            return;
        }
        p0Var.y(p0Var.M(m0Var, obj));
    }
}
