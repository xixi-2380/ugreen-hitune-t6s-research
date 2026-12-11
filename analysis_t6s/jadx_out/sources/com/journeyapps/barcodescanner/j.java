package com.journeyapps.barcodescanner;

import android.content.DialogInterface;
import com.ugreen.common.dialog.BaseDialogFragment;
import com.ugreen.commonui.dialog.BaseDialogFragmentV2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23655b;

    public /* synthetic */ j(Object obj, int i3) {
        this.f23654a = i3;
        this.f23655b = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f23654a) {
            case 0:
                ((k) this.f23655b).f23657a.finish();
                break;
            case 1:
                ((BaseDialogFragment) this.f23655b).r(new com.ugreen.common.dialog.e());
                break;
            case 2:
                ((BaseDialogFragmentV2) this.f23655b).n(com.ugreen.commonui.dialog.b.f27722a);
                break;
            default:
                ((p051dc.a) this.f23655b).invoke();
                break;
        }
    }
}
