package M4;

import android.app.Dialog;
import android.os.Bundle;
import p107i.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class j extends B {
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismiss() {
        Dialog dialog = getDialog();
        if (dialog instanceof i) {
            i iVar = (i) dialog;
            if (iVar.f3378f == null) {
                iVar.f();
            }
            boolean z10 = iVar.f3378f.f21068I;
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismissAllowingStateLoss() {
        Dialog dialog = getDialog();
        if (dialog instanceof i) {
            i iVar = (i) dialog;
            if (iVar.f3378f == null) {
                iVar.f();
            }
            boolean z10 = iVar.f3378f.f21068I;
        }
        super.dismissAllowingStateLoss();
    }

    @Override // p107i.B, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public Dialog onCreateDialog(Bundle bundle) {
        return new i(getContext(), getTheme());
    }
}
