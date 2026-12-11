package com.ugreen.commonui.dialog.permission;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractC0924k0;
import androidx.p011lifecycle.A;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends X5.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f27739b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f27740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f27741e;

    public f(c cVar, ArrayList arrayList) {
        this.f27739b = cVar;
        this.c = arrayList;
        final int i3 = 0;
        this.f27740d = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.commonui.dialog.permission.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f27736b;

            {
                this.f27736b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        break;
                }
                return new View(this.f27736b.requireContext());
            }
        });
        final int i10 = 1;
        this.f27741e = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.commonui.dialog.permission.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f27736b;

            {
                this.f27736b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        break;
                }
                return new View(this.f27736b.requireContext());
            }
        });
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismiss() {
        super.dismiss();
        this.f27739b.dismiss();
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        h.g(inflater, "inflater");
        return new View(requireContext());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -2);
            }
            dialog.setCanceledOnTouchOutside(false);
            Window window3 = dialog.getWindow();
            WindowManager.LayoutParams attributes = window3 != null ? window3.getAttributes() : null;
            Window window4 = dialog.getWindow();
            if (window4 != null) {
                window4.setAttributes(attributes);
            }
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        super.onViewCreated(view, bundle);
        D.A(A.h(this), null, null, new PermissionRationaleDialog$onViewCreated$1(this, null), 3);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void setCancelable(boolean z10) {
        super.setCancelable(z10);
        this.f27739b.setCancelable(z10);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void showNow(AbstractC0924k0 manager, String str) {
        h.g(manager, "manager");
        super.showNow(manager, str);
    }
}
