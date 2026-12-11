package D0;

import kotlin.coroutines.h;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements AutoCloseable, B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f790a;

    public a(h coroutineContext) {
        kotlin.jvm.internal.h.g(coroutineContext, "coroutineContext");
        this.f790a = coroutineContext;
    }

    @Override // kotlinx.coroutines.B
    public final h J() {
        return this.f790a;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        D.h(this.f790a, null);
    }
}
