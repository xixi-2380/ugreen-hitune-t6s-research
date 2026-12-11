package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: kotlinx.coroutines.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2065f0 extends AbstractC2119h0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35152f = AtomicIntegerFieldUpdater.newUpdater(C2065f0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC2063e0 f35153e;

    public C2065f0(InterfaceC2063e0 interfaceC2063e0) {
        this.f35153e = interfaceC2063e0;
    }

    @Override // kotlinx.coroutines.InterfaceC2063e0
    public final void a(Throwable th) {
        if (f35152f.compareAndSet(this, 0, 1)) {
            this.f35153e.a(th);
        }
    }
}
