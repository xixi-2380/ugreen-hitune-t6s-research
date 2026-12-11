package com.ugreen.common.dialog;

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
import androidx.p011lifecycle.C0963v;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.az;
import com.ugreen.common.l;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlinx.coroutines.D;
import kotlinx.coroutines.x0;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u00052\u00020\u0003:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/ugreen/common/dialog/BaseDialogFragment;", "Lb1/a;", "VB", "", "D", "Landroidx/fragment/app/w;", "<init>", "()V", az.av, "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseDialogFragment<VB extends p015b1.a, D> extends DialogInterfaceOnCancelListenerC0938w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p015b1.a f27609b;
    public final int c = 80;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27610d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27611e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ColorDrawable f27612f = new ColorDrawable(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x0 f27613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final I2.b f27614h;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/common/dialog/BaseDialogFragment$a;", "Landroidx/fragment/app/H;", "<init>", "()V", "common_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends H {
        @Override // androidx.fragment.app.H
        public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
            kotlin.jvm.internal.h.g(inflater, "inflater");
            return null;
        }
    }

    public BaseDialogFragment() {
        S8.a aVar = new S8.a(this, 7);
        final p051dc.a aVar2 = new p051dc.a() { // from class: com.ugreen.common.dialog.BaseDialogFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: com.ugreen.common.dialog.BaseDialogFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar2.invoke();
            }
        });
        final p051dc.a aVar3 = null;
        this.f27614h = new I2.b(k.f33897a.b(c.class), new p051dc.a() { // from class: com.ugreen.common.dialog.BaseDialogFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return ((o0) lazyC.getValue()).getViewModelStore();
            }
        }, aVar, new p051dc.a() { // from class: com.ugreen.common.dialog.BaseDialogFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar4 = aVar3;
                if (aVar4 != null && (cVar = (C0.c) aVar4.invoke()) != null) {
                    return cVar;
                }
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                return interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : C0.a.f521b;
            }
        });
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismiss() {
        if (isAdded()) {
            super.dismiss();
        }
        x0 x0Var = this.f27613g;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f27613g = null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismissAllowingStateLoss() {
        if (isAdded()) {
            super.dismissAllowingStateLoss();
        }
        x0 x0Var = this.f27613g;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f27613g = null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismissNow() {
        if (isAdded()) {
            super.dismissNow();
        }
        x0 x0Var = this.f27613g;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f27613g = null;
    }

    public abstract Function1 k();

    public final p015b1.a l() {
        p015b1.a aVar = this.f27609b;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.h.n("binding");
        throw null;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public boolean getF27611e() {
        return this.f27611e;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public boolean getF27610d() {
        return this.f27610d;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public int getC() {
        return this.c;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismiss();
        }
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        View viewInflate = inflater.inflate(q(), viewGroup, false);
        Function1 function1K = k();
        kotlin.jvm.internal.h.d(viewInflate);
        p015b1.a aVar = (p015b1.a) function1K.invoke(viewInflate);
        kotlin.jvm.internal.h.g(aVar, "<set-?>");
        this.f27609b = aVar;
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.h.g(dialog, "dialog");
        super.onDismiss(dialog);
        r(new g());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(this.f27612f);
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                window2.setLayout(-1, -2);
            }
            dialog.setCancelable(getF27610d());
            dialog.setCanceledOnTouchOutside(getF27611e());
            Window window3 = dialog.getWindow();
            WindowManager.LayoutParams attributes = window3 != null ? window3.getAttributes() : null;
            if (attributes != null) {
                attributes.gravity = getC();
            }
            Window window4 = dialog.getWindow();
            if (window4 != null) {
                window4.setAttributes(attributes);
            }
            dialog.setOnCancelListener(new com.journeyapps.barcodescanner.j(this, 1));
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        p(view, bundle);
        r(new i());
    }

    public abstract void p(View view, Bundle bundle);

    public abstract int q();

    public final void r(j jVar) {
        Object objM708constructorimpl;
        String string;
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY_ACTION", jVar);
        try {
            AbstractC0924k0 parentFragmentManager = getParentFragmentManager();
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("BaseDialogFragment_REQUEST")) == null) {
                string = "";
            }
            parentFragmentManager.f0(string, bundle);
            objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            thM711exceptionOrNullimpl.printStackTrace();
            boolean z10 = l.f27667a;
            AbstractC1141j.z("setFragmentResult error: ", thM711exceptionOrNullimpl.getMessage(), "BaseDialogFragment");
        }
    }

    public final void s(C0963v c0963v, AbstractC0924k0 manager) {
        kotlin.jvm.internal.h.g(manager, "manager");
        this.f27613g = D.A(c0963v, null, null, new BaseDialogFragment$showDelay$1(200L, manager, this, "", null), 3);
    }
}
