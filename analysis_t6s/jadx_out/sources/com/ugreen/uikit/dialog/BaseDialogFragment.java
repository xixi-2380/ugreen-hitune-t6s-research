package com.ugreen.uikit.dialog;

import C4.C0171f;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import androidx.core.view.RunnableC0892p0;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import androidx.fragment.app.p0;
import androidx.p011lifecycle.C0963v;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C2134x;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.D0;
import kotlinx.coroutines.flow.F0;
import kotlinx.coroutines.flow.H0;
import kotlinx.coroutines.flow.InterfaceC2082i;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005:\u0002\b\tB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/ugreen/uikit/dialog/BaseDialogFragment;", "Lb1/a;", "VB", "", "D", "Landroidx/fragment/app/w;", "<init>", "()V", az.av, "DismissMode", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseDialogFragment<VB extends p015b1.a, D> extends DialogInterfaceOnCancelListenerC0938w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p015b1.a f29657b;
    public final int c = 80;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29658d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29659e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ColorDrawable f29660f = new ColorDrawable(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f29661g = R.style.UikitDialogAnimationBottom;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0171f f29663i;
    public boolean j;
    public final I2.b k;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/uikit/dialog/BaseDialogFragment$DismissMode;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "ALLOWING_STATE_LOSS", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum DismissMode {
        NORMAL,
        ALLOWING_STATE_LOSS;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/uikit/dialog/BaseDialogFragment$a;", "Landroidx/fragment/app/H;", "<init>", "()V", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends androidx.fragment.app.H {
        @Override // androidx.fragment.app.H
        public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
            kotlin.jvm.internal.h.g(inflater, "inflater");
            return null;
        }
    }

    public BaseDialogFragment() {
        final p051dc.a aVar = new p051dc.a() { // from class: com.ugreen.uikit.dialog.BaseDialogFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.fragment.app.H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: com.ugreen.uikit.dialog.BaseDialogFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        final p051dc.a aVar2 = null;
        this.k = new I2.b(kotlin.jvm.internal.k.f33897a.b(C1712k.class), new p051dc.a() { // from class: com.ugreen.uikit.dialog.BaseDialogFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return ((o0) lazyC.getValue()).getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.uikit.dialog.BaseDialogFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                k0 defaultViewModelProviderFactory;
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                return (interfaceC0956n == null || (defaultViewModelProviderFactory = interfaceC0956n.getDefaultViewModelProviderFactory()) == null) ? this.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new p051dc.a() { // from class: com.ugreen.uikit.dialog.BaseDialogFragment$special$$inlined$viewModels$default$4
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
        });
    }

    public static H0 w(S s10, final AbstractC0924k0 abstractC0924k0, String str, C0963v c0963v) {
        WeakHashMap weakHashMap = C1718q.f29777i;
        final C1718q c1718qH = com.bumptech.glide.c.H(abstractC0924k0);
        Integer num = s10.f29686l;
        int iIntValue = num != null ? num.intValue() : 0;
        final InterfaceC2117g0 interfaceC2117g0 = (InterfaceC2117g0) c0963v.f13225b.get(C2134x.f35418b);
        if (interfaceC2117g0 != null) {
            synchronized (c1718qH.c) {
                if (c1718qH.c.add(interfaceC2117g0)) {
                    interfaceC2117g0.C(new Function1() { // from class: com.ugreen.uikit.dialog.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            AbstractC0924k0 abstractC0924k1 = abstractC0924k0;
                            C1718q c1718q = c1718qH;
                            InterfaceC2117g0 interfaceC2117g1 = interfaceC2117g0;
                            WeakHashMap weakHashMap2 = C1718q.f29777i;
                            synchronized (weakHashMap2) {
                                try {
                                    WeakReference weakReference = (WeakReference) weakHashMap2.get(abstractC0924k1);
                                    if ((weakReference != null ? (C1718q) weakReference.get() : null) == c1718q) {
                                        C1718q.a(c1718q);
                                        weakHashMap2.remove(abstractC0924k1);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            synchronized (c1718q.c) {
                                c1718q.c.remove(interfaceC2117g1);
                            }
                            return kotlin.m.f33901a;
                        }
                    });
                }
            }
        }
        ConcurrentHashMap concurrentHashMap = c1718qH.f29784h;
        final C1711j c1711j = new C1711j(2);
        Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(str, new Function() { // from class: com.ugreen.uikit.dialog.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (D0) c1711j.invoke(obj);
            }
        });
        kotlin.jvm.internal.h.f(objComputeIfAbsent, "computeIfAbsent(...)");
        kotlin.reflect.full.a.U(c0963v, new BaseDialogFragment$showFlowWithPriority$2(c1718qH, str, iIntValue, s10, abstractC0924k0, null));
        return AbstractC2086k.s((InterfaceC2082i) objComputeIfAbsent, new BaseDialogFragmentKt$completeAfterDismiss$1(null));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismiss() {
        t(DismissMode.NORMAL);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismissAllowingStateLoss() {
        t(DismissMode.ALLOWING_STATE_LOSS);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final void dismissNow() {
        C0171f c0171f = this.f29663i;
        if (c0171f != null) {
            View view = getView();
            c0171f.c = null;
            c0171f.f600b = false;
            if (view != null) {
                view.clearAnimation();
            }
        }
        if (isAdded()) {
            super.dismissNow();
        }
    }

    public abstract p015b1.a k(View view);

    public final void l(DismissMode dismissMode) {
        if (isAdded()) {
            int i3 = AbstractC1706e.f29736a[dismissMode.ordinal()];
            if (i3 == 1) {
                super.dismiss();
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                super.dismissAllowingStateLoss();
            }
        }
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public ColorDrawable getF29660f() {
        return this.f29660f;
    }

    public final p015b1.a n() {
        p015b1.a aVar = this.f29657b;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.h.n("binding");
        throw null;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public boolean getF29659e() {
        return this.f29659e;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismiss();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002a  */
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w
    public final Dialog onCreateDialog(Bundle bundle) throws Throwable {
        boolean zZ0;
        boolean z10;
        Dialog dialogOnCreateDialog;
        int c = getC();
        try {
            String strJ0 = p000a.a.j0();
            zZ0 = strJ0 != null ? kotlin.text.q.z0(strJ0, "isulad", true) : false;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (zZ0) {
            if ((c & 112) == 80) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f29662h = z10;
        this.f29663i = z10 ? new C0171f(8, false) : null;
        if (z10) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
            dialogOnCreateDialog = new h0(contextRequireContext, getTheme(), new BaseDialogFragment$onCreateDialog$dialog$1(this));
        } else {
            dialogOnCreateDialog = super.onCreateDialog(bundle);
        }
        kotlin.jvm.internal.h.d(dialogOnCreateDialog);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(c);
            if (this.f29662h) {
                h0 h0Var = (h0) dialogOnCreateDialog;
                TypedArray typedArrayObtainStyledAttributes = h0Var.getContext().obtainStyledAttributes(h0.f29748i);
                kotlin.jvm.internal.h.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                try {
                    boolean z11 = typedArrayObtainStyledAttributes.getBoolean(0, false);
                    if (typedArrayObtainStyledAttributes.hasValue(1)) {
                        z11 = typedArrayObtainStyledAttributes.getBoolean(1, z11);
                    }
                    float fO = CropImageView.DEFAULT_ASPECT_RATIO;
                    if (z11) {
                        fO = p000a.a.o(typedArrayObtainStyledAttributes.getFloat(2, 0.5f), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    h0Var.f29751f = fO;
                    Window window2 = h0Var.getWindow();
                    if (window2 != null) {
                        window2.setBackgroundDrawable(new ColorDrawable(0));
                    }
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } else {
                if ((c & 112) == 80) {
                    window.setWindowAnimations(this.f29661g);
                }
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        View viewInflate = inflater.inflate(s(), viewGroup, false);
        kotlin.jvm.internal.h.d(viewInflate);
        this.f29657b = k(viewInflate);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public void onDestroyView() {
        C0171f c0171f = this.f29663i;
        if (c0171f != null) {
            View view = getView();
            c0171f.c = null;
            c0171f.f600b = false;
            if (view != null) {
                view.clearAnimation();
            }
        }
        this.j = false;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.h.g(dialog, "dialog");
        super.onDismiss(dialog);
        u(new C1723w());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public void onStart() {
        j0 j0Var;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            if (!this.f29662h) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(getF29660f());
                }
                Window window2 = dialog.getWindow();
                if (window2 != null) {
                    window2.setLayout(-1, -2);
                }
            }
            dialog.setCancelable(getF29658d());
            if (!this.f29662h) {
                dialog.setCanceledOnTouchOutside(getF29659e());
                dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.ugreen.uikit.dialog.a
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        this.f29719a.u(new C1720t());
                    }
                });
                return;
            }
            h0 h0Var = dialog instanceof h0 ? (h0) dialog : null;
            if (h0Var != null) {
                boolean f29659e = getF29659e();
                h0Var.f29752g = f29659e;
                if (h0Var.f29753h || (j0Var = h0Var.f29750e) == null) {
                    return;
                }
                ZytComponentDialog$configureOutsideTouchHandler$1 zytComponentDialog$configureOutsideTouchHandler$1 = new ZytComponentDialog$configureOutsideTouchHandler$1(h0Var);
                j0Var.c = f29659e;
                j0Var.f29761e = zytComponentDialog$configureOutsideTouchHandler$1;
                if (f29659e) {
                    return;
                }
                j0Var.f29760d = false;
            }
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        r(view, bundle);
        C0171f c0171f = this.f29663i;
        if (c0171f != null) {
            androidx.core.view.D.a(view, new RunnableC0892p0(view, new C1703b(2, this, view), c0171f, view, 3));
        }
        u(new C1725y());
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public boolean getF29658d() {
        return this.f29658d;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public int getC() {
        return this.c;
    }

    public abstract void r(View view, Bundle bundle);

    public abstract int s();

    public final void t(DismissMode dismissMode) {
        if (isAdded()) {
            View view = getView();
            Dialog dialog = getDialog();
            h0 h0Var = dialog instanceof h0 ? (h0) dialog : null;
            C0171f c0171f = this.f29663i;
            if (!this.f29662h || view == null || h0Var == null || c0171f == null) {
                l(dismissMode);
                return;
            }
            boolean z10 = dismissMode == DismissMode.ALLOWING_STATE_LOSS;
            BaseDialogFragment$requestDismiss$1 baseDialogFragment$requestDismiss$1 = new BaseDialogFragment$requestDismiss$1(h0Var);
            C1703b c1703b = new C1703b(0, this, dismissMode);
            if (c0171f.f600b) {
                if (z10) {
                    c0171f.c = c1703b;
                    return;
                }
                return;
            }
            baseDialogFragment$requestDismiss$1.invoke();
            Context context = view.getContext();
            kotlin.jvm.internal.h.f(context, "getContext(...)");
            Animation animationJ = C0171f.j(R.anim.uikit_anim_bottom_exit, context);
            if (animationJ == null) {
                c1703b.invoke();
                return;
            }
            c0171f.f600b = true;
            c0171f.c = c1703b;
            view.clearAnimation();
            animationJ.setAnimationListener(new g0(c0171f, view));
            view.startAnimation(animationJ);
        }
    }

    public final void u(AbstractC1726z abstractC1726z) {
        Object objM708constructorimpl;
        String string;
        Bundle bundle = new Bundle();
        bundle.putParcelable("KEY_ACTION", abstractC1726z);
        try {
            AbstractC0924k0 parentFragmentManager = getParentFragmentManager();
            Bundle arguments = getArguments();
            if (arguments == null || (string = arguments.getString("BaseDialogFragment_REQUEST")) == null) {
                string = "";
            }
            parentFragmentManager.f0(string, bundle);
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            Log.e("BaseDialogFragment", "setFragmentResult error: " + thM711exceptionOrNullimpl.getMessage(), thM711exceptionOrNullimpl);
        }
    }

    public final H0 v(AbstractC0924k0 fragmentManager, String tag) {
        kotlin.jvm.internal.h.g(fragmentManager, "fragmentManager");
        kotlin.jvm.internal.h.g(tag, "tag");
        String strI = androidx.compose.foundation.text.o.i(System.currentTimeMillis(), "GhostFragment_");
        androidx.fragment.app.H hE = fragmentManager.E(strI);
        final a aVar = hE instanceof a ? (a) hE : null;
        if (aVar == null) {
            aVar = new a();
            C0903a c0903a = new C0903a(fragmentManager);
            c0903a.d(0, aVar, strI, 1);
            c0903a.k();
        }
        final C1704c c1704c = new C1704c(this, 0);
        C1704c c1704c2 = new C1704c(this, 1);
        String str = "BaseDialogFragment_RESULT_" + c1704c2.hashCode() + "_" + System.currentTimeMillis();
        aVar.getChildFragmentManager().g0(str, aVar, new p0() { // from class: com.ugreen.uikit.dialog.d
            @Override // androidx.fragment.app.p0
            public final void a(String str2, Bundle bundle) {
                kotlin.jvm.internal.h.g(str2, "<unused var>");
                Object c1723w = (AbstractC1726z) p000a.b.G(bundle, "KEY_ACTION", AbstractC1726z.class);
                if (c1723w == null) {
                    c1723w = new C1723w();
                }
                c1704c.invoke(c1723w);
                if (c1723w instanceof C1723w) {
                    BaseDialogFragment.a aVar2 = aVar;
                    if (aVar2.isAdded()) {
                        AbstractC0924k0 parentFragmentManager = aVar2.getParentFragmentManager();
                        parentFragmentManager.getClass();
                        C0903a c0903a2 = new C0903a(parentFragmentManager);
                        c0903a2.o(aVar2);
                        c0903a2.j(true, true);
                    }
                }
            }
        });
        DialogInterfaceOnCancelListenerC0938w dialogInterfaceOnCancelListenerC0938w = (DialogInterfaceOnCancelListenerC0938w) c1704c2.invoke(str);
        dialogInterfaceOnCancelListenerC0938w.dismiss();
        AbstractC0924k0 childFragmentManager = aVar.getChildFragmentManager();
        childFragmentManager.getClass();
        C0903a c0903a2 = new C0903a(childFragmentManager);
        c0903a2.d(0, dialogInterfaceOnCancelListenerC0938w, aVar.getTag(), 1);
        c0903a2.k();
        F0 f10 = ((C1712k) this.k.getValue()).c;
        kotlin.jvm.internal.h.g(f10, "<this>");
        return AbstractC2086k.s(f10, new BaseDialogFragmentKt$completeAfterDismiss$1(null));
    }
}
