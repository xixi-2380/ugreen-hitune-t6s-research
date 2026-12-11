package Zc;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.X;
import kotlinx.coroutines.internal.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends X implements Executor {
    public static final d c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AbstractC2133w f6820d;

    static {
        l lVar = l.c;
        int i3 = t.f35307a;
        if (64 >= i3) {
            i3 = 64;
        }
        f6820d = lVar.f0(kotlinx.coroutines.internal.a.k(i3, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void c0(kotlin.coroutines.h hVar, Runnable runnable) {
        f6820d.c0(hVar, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final void d0(kotlin.coroutines.h hVar, Runnable runnable) {
        f6820d.d0(hVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c0(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final AbstractC2133w f0(int i3) {
        return l.c.f0(1);
    }

    @Override // kotlinx.coroutines.AbstractC2133w
    public final String toString() {
        return "Dispatchers.IO";
    }
}
