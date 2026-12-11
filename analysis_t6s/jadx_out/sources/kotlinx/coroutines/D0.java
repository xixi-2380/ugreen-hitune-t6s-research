package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class D0 extends AbstractC2133w {
    public static final /* synthetic */ int c = 0;

    static {
        new D0();
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(kotlin.coroutines.h hVar, Runnable runnable) {
        H0 h10 = (H0) hVar.get(H0.c);
        if (h10 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        h10.f35052b = true;
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final AbstractC2133w f0(int i3) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
