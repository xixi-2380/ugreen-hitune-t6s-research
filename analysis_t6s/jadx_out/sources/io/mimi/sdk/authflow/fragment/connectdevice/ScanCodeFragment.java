package io.mimi.sdk.authflow.fragment.connectdevice;

import Db.i0;
import Db.j0;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.ugreen.iot.R;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import kotlin.text.Regex;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lio/mimi/sdk/authflow/fragment/connectdevice/ScanCodeFragment;", "Landroidx/fragment/app/H;", "Lcom/journeyapps/barcodescanner/a;", "Lio/mimi/sdk/authflow/fragment/connectdevice/o;", "<init>", "()V", "o6/a", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScanCodeFragment extends H implements com.journeyapps.barcodescanner.a, o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p183o6.a f31187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f31188f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Regex f31189b;
    public final I2.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f31190d;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanCodeFragment.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f31188f = new y[]{lVar.h(propertyReference1Impl), lVar.h(new PropertyReference1Impl(ScanCodeFragment.class, "binding", "getBinding()Lio/mimi/sdk/authflow/databinding/MimiFragmentConnectdeviceScanCodeBinding;", 0))};
        f31187e = new p183o6.a(21);
    }

    public ScanCodeFragment() {
        super(R.layout.mimi_fragment_connectdevice_scan_code);
        p031c5.e eVar = Qa.b.f4319b;
        this.f31189b = new Regex("^[A-Z0-9]{4}-[A-Z0-9]{4}$");
        final p051dc.a aVar = new p051dc.a() { // from class: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final H invoke() {
                return this;
            }
        };
        final Lazy lazyC = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final o0 invoke() {
                return (o0) aVar.invoke();
            }
        });
        final p051dc.a aVar2 = null;
        this.c = new I2.b(kotlin.jvm.internal.k.f33897a.b(n.class), new p051dc.a() { // from class: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                n0 viewModelStore = ((o0) lazyC.getValue()).getViewModelStore();
                kotlin.jvm.internal.h.f(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                k0 defaultViewModelProviderFactory;
                o0 o0Var = (o0) lazyC.getValue();
                InterfaceC0956n interfaceC0956n = o0Var instanceof InterfaceC0956n ? (InterfaceC0956n) o0Var : null;
                if (interfaceC0956n == null || (defaultViewModelProviderFactory = interfaceC0956n.getDefaultViewModelProviderFactory()) == null) {
                    defaultViewModelProviderFactory = this.getDefaultViewModelProviderFactory();
                }
                kotlin.jvm.internal.h.f(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new p051dc.a() { // from class: io.mimi.sdk.authflow.fragment.connectdevice.ScanCodeFragment$special$$inlined$viewModels$default$4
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
                C0.c defaultViewModelCreationExtras = interfaceC0956n != null ? interfaceC0956n.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? C0.a.f521b : defaultViewModelCreationExtras;
            }
        });
        this.f31190d = com.facebook.imagepipeline.nativecode.b.o0(this, ScanCodeFragment$binding$2.INSTANCE);
    }

    public final void i() {
        H parentFragment = getParentFragment();
        kotlin.jvm.internal.h.e(parentFragment, "null cannot be cast to non-null type io.mimi.sdk.authflow.fragment.ConnectDeviceDialogFragment");
        ((io.mimi.sdk.authflow.fragment.a) parentFragment).dismissAllowingStateLoss();
    }

    @Override // com.journeyapps.barcodescanner.a
    public final void j(com.journeyapps.barcodescanner.b bVar) {
        Object systemService = requireActivity().getSystemService("vibrator");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(200L);
        Db.k0 k0Var = l().f31220l;
        k0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) k0Var.f1021a).a(new a(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
        String str = bVar.f23622a.f22152a;
        kotlin.jvm.internal.h.f(str, "result.text");
        if (this.f31189b.matches(str)) {
            kotlin.jvm.internal.h.f(str, "result.text");
            D.A(A.h(this), L.f35055b, null, new ScanCodeFragment$attemptApproveDevice$1(str, this, null), 2);
            Db.k0 k0Var2 = l().f31219i;
            k0Var2.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) k0Var2.f1021a).a(new h(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
            return;
        }
        p031c5.e eVar = Qa.b.f4319b;
        p031c5.e.t(p031c5.e.y(this, f31188f[0]).f4320a, 3, "Invalid scan result: " + str, null);
        m(k.class);
        j0 j0Var = l().j;
        j0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a).a(new g(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
    }

    public final Ka.d k() {
        return (Ka.d) this.f31190d.k(this, f31188f[1]);
    }

    public final n l() {
        return (n) this.c.getValue();
    }

    public final void m(Class cls) {
        if (l().f31225q) {
            return;
        }
        ((DialogInterfaceOnCancelListenerC0938w) cls.newInstance()).show(getChildFragmentManager(), "error_dialog");
        l().f31225q = true;
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        super.onPause();
        k().k.f23611a.g();
    }

    @Override // androidx.fragment.app.H
    public final void onRequestPermissionsResult(int i3, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.h.g(permissions, "permissions");
        kotlin.jvm.internal.h.g(grantResults, "grantResults");
        if (i3 != 1) {
            super.onRequestPermissionsResult(i3, permissions, grantResults);
            return;
        }
        if (grantResults.length == 0) {
            return;
        }
        if (kotlin.jvm.internal.h.b(kotlin.collections.p.v0(permissions), "android.permission.CAMERA")) {
            Integer numValueOf = grantResults.length == 0 ? null : Integer.valueOf(grantResults[0]);
            if (numValueOf != null && numValueOf.intValue() == 0) {
                l().f31223o = false;
                l().f31215e.c(true);
                Na.c cVar = l().f31217g;
                cVar.getClass();
                d dVar = new d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J()));
                io.mimi.sdk.core.internal.analytics.d dVar2 = (io.mimi.sdk.core.internal.analytics.d) cVar.f3825a;
                dVar2.getClass();
                dVar2.a(dVar, dVar.a());
                DecoratedBarcodeView decoratedBarcodeView = k().k;
                decoratedBarcodeView.f23611a.c();
                decoratedBarcodeView.a(this);
                return;
            }
        }
        if (p055e0.b.o(requireActivity(), "android.permission.CAMERA") || l().f31224p) {
            l().f31223o = false;
            l().f31215e.c(false);
            i();
        } else {
            l().f31223o = false;
            Na.a aVar = l().f31216f;
            aVar.getClass();
            ((io.mimi.sdk.core.internal.analytics.d) aVar.f3822a).a(new b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
            m(m.class);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        if (T4.c.a(requireActivity(), "android.permission.CAMERA") != 0) {
            if (!l().f31222n || l().f31223o) {
                return;
            }
            l().f31222n = false;
            l().f31223o = true;
            l().f31224p = p055e0.b.o(requireActivity(), "android.permission.CAMERA");
            requestPermissions(new String[]{"android.permission.CAMERA"}, 1);
            return;
        }
        Na.c cVar = l().f31217g;
        cVar.getClass();
        d dVar = new d(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J()));
        io.mimi.sdk.core.internal.analytics.d dVar2 = (io.mimi.sdk.core.internal.analytics.d) cVar.f3825a;
        dVar2.getClass();
        dVar2.a(dVar, dVar.a());
        DecoratedBarcodeView decoratedBarcodeView = k().k;
        decoratedBarcodeView.f23611a.c();
        decoratedBarcodeView.a(this);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        ImageView imageView = (ImageView) Eb.c.c(k().f3114a).c;
        imageView.setImageResource(R.drawable.mimi_ic_close);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.c(imageView, new ScanCodeFragment$onViewCreated$1$1$1(this));
        l().f31222n = true;
        n nVarL = l();
        j0 j0Var = nVarL.f31213b;
        j0Var.getClass();
        Ja.b bVar = new Ja.b(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.N(new Pair("flow", "deviceAuthorization"))));
        io.mimi.sdk.core.internal.analytics.d dVar = (io.mimi.sdk.core.internal.analytics.d) j0Var.f1018a;
        dVar.getClass();
        dVar.a(bVar, bVar.a());
        i0 i0Var = nVarL.f31214d;
        i0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) i0Var.f1015a).a(new f(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.authflow", E.J())), null);
    }
}
