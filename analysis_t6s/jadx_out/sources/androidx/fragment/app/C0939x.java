package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0939x extends androidx.activity.result.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f13131a;

    public C0939x(AtomicReference atomicReference) {
        this.f13131a = atomicReference;
    }

    @Override // androidx.activity.result.f
    public final void a(Object obj) {
        androidx.activity.result.f fVar = (androidx.activity.result.f) this.f13131a.get();
        if (fVar == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        fVar.a(obj);
    }

    @Override // androidx.activity.result.f
    public final void b() {
        androidx.activity.result.f fVar = (androidx.activity.result.f) this.f13131a.getAndSet(null);
        if (fVar != null) {
            fVar.b();
        }
    }
}
