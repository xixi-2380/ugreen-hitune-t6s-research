package androidx.fragment.app;

import android.os.Bundle;

/* JADX INFO: renamed from: androidx.fragment.app.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0941z extends F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f13138a;

    public C0941z(H h10) {
        this.f13138a = h10;
    }

    @Override // androidx.fragment.app.F
    public final void a() {
        H h10 = this.f13138a;
        h10.mSavedStateRegistryController.a();
        androidx.p011lifecycle.A.d(h10);
        Bundle bundle = h10.mSavedFragmentState;
        h10.mSavedStateRegistryController.b(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
