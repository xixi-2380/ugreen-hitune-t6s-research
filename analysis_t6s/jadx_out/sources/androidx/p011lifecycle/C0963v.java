package androidx.p011lifecycle;

import kotlin.coroutines.h;
import kotlinx.coroutines.D;

/* JADX INFO: renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0963v extends AbstractC0962u implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0960s f13224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f13225b;

    public C0963v(AbstractC0960s lifecycle, h coroutineContext) {
        kotlin.jvm.internal.h.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.h.g(coroutineContext, "coroutineContext");
        this.f13224a = lifecycle;
        this.f13225b = coroutineContext;
        if (lifecycle.b() == Lifecycle$State.DESTROYED) {
            D.h(coroutineContext, null);
        }
    }

    @Override // kotlinx.coroutines.B
    public final h J() {
        return this.f13225b;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        AbstractC0960s abstractC0960s = this.f13224a;
        if (abstractC0960s.b().compareTo(Lifecycle$State.DESTROYED) <= 0) {
            abstractC0960s.c(this);
            D.h(this.f13225b, null);
        }
    }
}
