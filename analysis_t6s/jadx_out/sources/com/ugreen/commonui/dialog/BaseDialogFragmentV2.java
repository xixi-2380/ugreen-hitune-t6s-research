package com.ugreen.commonui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import androidx.fragment.app.H;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.journeyapps.barcodescanner.j;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/commonui/dialog/BaseDialogFragmentV2;", "Lb1/a;", "VB", "Landroidx/fragment/app/w;", "<init>", "()V", "commonUi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseDialogFragmentV2<VB extends p015b1.a> extends DialogInterfaceOnCancelListenerC0938w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27719b = 80;
    public final boolean c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27720d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ColorDrawable f27721e = new ColorDrawable(0);

    public BaseDialogFragmentV2() {
        final p051dc.a aVar = new p051dc.a() { // from class: com.ugreen.commonui.dialog.BaseDialogFragmentV2$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: com.ugreen.commonui.dialog.BaseDialogFragmentV2$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        k.f33897a.b(a.class);
        new p051dc.a() { // from class: com.ugreen.commonui.dialog.BaseDialogFragmentV2$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return ((o0) lazyC.getValue()).getViewModelStore();
            }
        };
        final p051dc.a aVar2 = null;
        new p051dc.a() { // from class: com.ugreen.commonui.dialog.BaseDialogFragmentV2$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                if (aVar3 != null && (cVar = (C0.c) aVar3.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                return interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : C0.a.f521b;
            }
        };
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismiss() {
        if (isAdded()) {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismissAllowingStateLoss() {
        if (isAdded()) {
            super.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismissNow() {
        if (isAdded()) {
            super.dismissNow();
        }
    }

    public abstract Function1 k();

    public abstract void l(View view, Bundle bundle);

    public abstract int m();

    public final void n(e eVar) {
        String string;
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY_ACTION", eVar);
        AbstractC0924k0 parentFragmentManager = getParentFragmentManager();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("BaseDialogFragment_REQUEST")) == null) {
            string = "";
        }
        parentFragmentManager.f0(string, bundle);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        h.g(inflater, "inflater");
        View viewInflate = inflater.inflate(m(), viewGroup, false);
        Function1 function1K = k();
        h.d(viewInflate);
        h.g((p015b1.a) function1K.invoke(viewInflate), "<set-?>");
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        h.g(dialog, "dialog");
        super.onDismiss(dialog);
        n(c.f27723a);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(this.f27721e);
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -2);
            }
            dialog.setCancelable(this.c);
            dialog.setCanceledOnTouchOutside(this.f27720d);
            Window window3 = dialog.getWindow();
            WindowManager.LayoutParams attributes = window3 != null ? window3.getAttributes() : null;
            if (attributes != null) {
                attributes.gravity = this.f27719b;
            }
            Window window4 = dialog.getWindow();
            if (window4 != null) {
                window4.setAttributes(attributes);
            }
            dialog.setOnCancelListener(new j(this, 2));
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        super.onViewCreated(view, bundle);
        l(view, bundle);
        n(d.f27724a);
    }
}
