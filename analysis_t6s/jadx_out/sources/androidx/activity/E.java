package androidx.activity;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC0300c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f7425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F f7426b;

    public E(F f10, A onBackPressedCallback) {
        kotlin.jvm.internal.h.g(onBackPressedCallback, "onBackPressedCallback");
        this.f7426b = f10;
        this.f7425a = onBackPressedCallback;
    }

    @Override // androidx.activity.InterfaceC0300c
    public final void cancel() {
        F f10 = this.f7426b;
        kotlin.collections.o oVar = f10.f7428b;
        A a2 = this.f7425a;
        oVar.remove(a2);
        if (kotlin.jvm.internal.h.b(f10.c, a2)) {
            a2.handleOnBackCancelled();
            f10.c = null;
        }
        a2.removeCancellable(this);
        p051dc.a enabledChangedCallback$activity_release = a2.getEnabledChangedCallback$activity_release();
        if (enabledChangedCallback$activity_release != null) {
            enabledChangedCallback$activity_release.invoke();
        }
        a2.setEnabledChangedCallback$activity_release(null);
    }
}
