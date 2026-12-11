package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f35036a = new ThreadLocal();

    public static W a() {
        ThreadLocal threadLocal = f35036a;
        W w = (W) threadLocal.get();
        if (w != null) {
            return w;
        }
        C2116g c2116g = new C2116g(Thread.currentThread());
        threadLocal.set(c2116g);
        return c2116g;
    }
}
