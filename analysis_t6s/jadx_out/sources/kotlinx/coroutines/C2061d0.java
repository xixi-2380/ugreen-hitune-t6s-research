package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlinx.coroutines.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2061d0 implements InterfaceC2063e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f35125a;

    public C2061d0(Function1 function1) {
        this.f35125a = function1;
    }

    @Override // kotlinx.coroutines.InterfaceC2063e0
    public final void a(Throwable th) {
        this.f35125a.invoke(th);
    }

    public final String toString() {
        return "InternalCompletionHandler.UserSupplied[" + this.f35125a.getClass().getSimpleName() + '@' + D.r(this) + ']';
    }
}
