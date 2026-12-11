package com.ugreen.iot.ui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.U0;
import p015b1.a;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dialog.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/iot/ui/dialog/c;", "Lb1/a;", "VB", "LM4/j;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC1577c<VB extends p015b1.a> extends M4.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p015b1.a f28583b;
    public boolean c = true;

    public static void k(AbstractC1577c abstractC1577c, U0 u3, Function2 function2) {
        com.facebook.react.bridge.b bVar = new com.facebook.react.bridge.b(17);
        kotlin.jvm.internal.h.g(u3, "<this>");
        androidx.p011lifecycle.C viewLifecycleOwner = abstractC1577c.getViewLifecycleOwner();
        kotlin.jvm.internal.h.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(viewLifecycleOwner), null, null, new BaseBindingBottomSheetDialogFragment$collectInStart$2(abstractC1577c, u3, bVar, function2, null), 3);
    }

    public abstract p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup);

    @Override // M4.j, p107i.B, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final Dialog onCreateDialog(Bundle bundle) {
        M4.i iVar = (M4.i) super.onCreateDialog(bundle);
        iVar.setOnShowListener(new DialogInterfaceOnShowListenerC1576b(this, 0));
        Window window = iVar.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        return iVar;
    }

    @Override // androidx.fragment.app.H
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        p015b1.a aVarL = l(inflater, viewGroup);
        this.f28583b = aVarL;
        View root = aVarL.getRoot();
        kotlin.jvm.internal.h.f(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onDestroyView() {
        super.onDestroyView();
        this.f28583b = null;
    }

    @Override // androidx.fragment.app.H
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        boolean z10 = this.c;
        this.c = z10;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(z10 ? 0.4f : CropImageView.DEFAULT_ASPECT_RATIO);
        }
        n();
        m();
    }

    public void m() {
    }

    public void n() {
    }
}
