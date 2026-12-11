package p107i;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class B extends DialogInterfaceOnCancelListenerC0938w {
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public Dialog onCreateDialog(Bundle bundle) {
        return new A(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void setupDialog(Dialog dialog, int i3) {
        if (!(dialog instanceof A)) {
            super.setupDialog(dialog, i3);
            return;
        }
        A a2 = (A) dialog;
        if (i3 != 1 && i3 != 2) {
            if (i3 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        a2.c().k(1);
    }
}
