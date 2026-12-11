package androidx.fragment.app;

import android.view.View;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f12875a;

    public B(H h10) {
        this.f12875a = h10;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
        View view;
        if (lifecycle$Event != Lifecycle$Event.ON_STOP || (view = this.f12875a.mView) == null) {
            return;
        }
        view.cancelPendingInputEvents();
    }
}
