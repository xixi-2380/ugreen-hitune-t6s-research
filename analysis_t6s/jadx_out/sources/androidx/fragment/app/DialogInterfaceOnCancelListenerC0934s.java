package androidx.fragment.app;

import android.content.DialogInterface;

/* JADX INFO: renamed from: androidx.fragment.app.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnCancelListenerC0934s implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0938w f13094a;

    public DialogInterfaceOnCancelListenerC0934s(DialogInterfaceOnCancelListenerC0938w dialogInterfaceOnCancelListenerC0938w) {
        this.f13094a = dialogInterfaceOnCancelListenerC0938w;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterfaceOnCancelListenerC0938w dialogInterfaceOnCancelListenerC0938w = this.f13094a;
        if (dialogInterfaceOnCancelListenerC0938w.mDialog != null) {
            dialogInterfaceOnCancelListenerC0938w.onCancel(dialogInterfaceOnCancelListenerC0938w.mDialog);
        }
    }
}
