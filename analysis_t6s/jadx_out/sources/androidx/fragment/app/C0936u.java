package androidx.fragment.app;

import android.util.Log;
import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0936u implements androidx.p011lifecycle.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0938w f13101a;

    public C0936u(DialogInterfaceOnCancelListenerC0938w dialogInterfaceOnCancelListenerC0938w) {
        this.f13101a = dialogInterfaceOnCancelListenerC0938w;
    }

    @Override // androidx.p011lifecycle.O
    public final void a(Object obj) {
        if (((androidx.p011lifecycle.C) obj) != null) {
            DialogInterfaceOnCancelListenerC0938w dialogInterfaceOnCancelListenerC0938w = this.f13101a;
            if (dialogInterfaceOnCancelListenerC0938w.mShowsDialog) {
                View viewRequireView = dialogInterfaceOnCancelListenerC0938w.requireView();
                if (viewRequireView.getParent() != null) {
                    throw new IllegalStateException("DialogFragment can not be attached to a container view");
                }
                if (dialogInterfaceOnCancelListenerC0938w.mDialog != null) {
                    if (AbstractC0924k0.N(3)) {
                        Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + dialogInterfaceOnCancelListenerC0938w.mDialog);
                    }
                    dialogInterfaceOnCancelListenerC0938w.mDialog.setContentView(viewRequireView);
                }
            }
        }
    }
}
