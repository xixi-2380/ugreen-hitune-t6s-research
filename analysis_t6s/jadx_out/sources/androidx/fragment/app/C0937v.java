package androidx.fragment.app;

import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0937v extends P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P f13105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0938w f13106b;

    public C0937v(DialogInterfaceOnCancelListenerC0938w dialogInterfaceOnCancelListenerC0938w, P p3) {
        this.f13106b = dialogInterfaceOnCancelListenerC0938w;
        this.f13105a = p3;
    }

    @Override // androidx.fragment.app.P
    public final View b(int i3) {
        P p3 = this.f13105a;
        return p3.c() ? p3.b(i3) : this.f13106b.onFindViewById(i3);
    }

    @Override // androidx.fragment.app.P
    public final boolean c() {
        return this.f13105a.c() || this.f13106b.onHasView();
    }
}
