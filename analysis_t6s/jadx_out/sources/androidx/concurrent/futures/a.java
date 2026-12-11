package androidx.concurrent.futures;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f12549b;
    public static final a c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f12550a;

    static {
        if (g.f12561d) {
            c = null;
            f12549b = null;
        } else {
            c = new a(null, false);
            f12549b = new a(null, true);
        }
    }

    public a(Throwable th, boolean z10) {
        this.f12550a = th;
    }
}
