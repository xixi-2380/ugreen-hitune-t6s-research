package androidx.p011lifecycle;

import androidx.p012savedstate.f;
import java.io.Closeable;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements InterfaceC0966y, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f13194b;
    public boolean c;

    public c0(String str, b0 b0Var) {
        this.f13193a = str;
        this.f13194b = b0Var;
    }

    public final void m(AbstractC0960s lifecycle, f registry) {
        h.g(registry, "registry");
        h.g(lifecycle, "lifecycle");
        if (this.c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.c = true;
        lifecycle.a(this);
        registry.c(this.f13193a, this.f13194b.f13190e);
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.c = false;
            c.getLifecycle().c(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
