package io.mimi.sdk.ux.flow.view;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.facebook.imagepipeline.cache.m;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.e;
import io.mimi.sdk.ux.flow.f;
import io.mimi.sdk.ux.flow.p;
import io.mimi.sdk.ux.flow.q;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.y;
import p107i.AbstractActivityC1757j;
import p107i.AbstractC1748a;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/mimi/sdk/ux/flow/view/StepFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "com/facebook/imagepipeline/cache/m", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StepFragment extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f32600b;
    public final Lazy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f32601d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ y[] f32599f = {k.f33897a.h(new PropertyReference1Impl(StepFragment.class, "binding", "getBinding()Lio/mimi/sdk/ux/databinding/MimiFragmentStepBinding;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f32598e = new m(23);

    public StepFragment() {
        super(R.layout.mimi_fragment_step);
        this.c = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.ux.flow.view.StepFragment$stepOfActivity$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.requireArguments().getBoolean("STEP_OF_ACTIVITY"));
            }
        });
        this.f32601d = com.facebook.imagepipeline.nativecode.b.o0(this, StepFragment$binding$2.INSTANCE);
    }

    public final p i() {
        p pVar = this.f32600b;
        if (pVar != null) {
            return pVar;
        }
        h.n("step");
        throw null;
    }

    @Override // androidx.fragment.app.H
    public final void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        h.g(menu, "menu");
        h.g(inflater, "inflater");
        int iG = i().g();
        Integer numValueOf = Integer.valueOf(iG);
        if (iG == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            inflater.inflate(numValueOf.intValue(), menu);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onDestroyView() {
        super.onDestroyView();
        i().i();
    }

    @Override // androidx.fragment.app.H
    public final boolean onOptionsItemSelected(MenuItem item) {
        p pVarC;
        h.g(item, "item");
        HashMap map = f.f32572a;
        M mRequireActivity = requireActivity();
        h.f(mRequireActivity, "requireActivity()");
        e eVarA = f.a(mRequireActivity);
        if (eVarA == null || (pVarC = eVarA.c()) == null) {
            throw new IllegalStateException();
        }
        return pVarC.l(item);
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        super.onPause();
        i().m();
    }

    @Override // androidx.fragment.app.H
    public final void onRequestPermissionsResult(int i3, String[] permissions, int[] grantResults) {
        h.g(permissions, "permissions");
        h.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i3, permissions, grantResults);
        i().n(i3, permissions, grantResults);
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        if (((Boolean) this.c.getValue()).booleanValue()) {
            M mRequireActivity = requireActivity();
            AbstractActivityC1757j abstractActivityC1757j = mRequireActivity instanceof AbstractActivityC1757j ? (AbstractActivityC1757j) mRequireActivity : null;
            AbstractC1748a supportActionBar = abstractActivityC1757j != null ? abstractActivityC1757j.getSupportActionBar() : null;
            if (supportActionBar != null) {
                q qVar = i().f32591a;
                if (qVar == null) {
                    qVar = new q(null, 7);
                }
                String str = qVar.f32596a;
                supportActionBar.m(qVar.f32597b);
                supportActionBar.q(str);
            }
        }
        i().o();
    }

    @Override // androidx.fragment.app.H
    public final void onStop() {
        super.onStop();
        if (isRemoving()) {
            i().j();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        h.g(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f32600b == null) {
            throw new IllegalStateException("StepFragment has no associated step.");
        }
        setHasOptionsMenu(i().g() != 0);
        InterfaceC1944d interfaceC1944dF = i().f();
        y[] yVarArr = f32599f;
        J j = this.f32601d;
        a aVarI = interfaceC1944dF != null ? p000a.b.i(interfaceC1944dF, ((Lb.a) j.k(this, yVarArr[0])).f3229d) : null;
        InterfaceC1944d interfaceC1944dB = i().b();
        a aVarI2 = interfaceC1944dB != null ? p000a.b.i(interfaceC1944dB, ((Lb.a) j.k(this, yVarArr[0])).f3228b) : null;
        InterfaceC1944d interfaceC1944dE = i().e();
        a aVarI3 = interfaceC1944dE != null ? p000a.b.i(interfaceC1944dE, ((Lb.a) j.k(this, yVarArr[0])).c) : null;
        p pVarI = i();
        M mRequireActivity = requireActivity();
        h.f(mRequireActivity, "requireActivity()");
        pVarI.h(mRequireActivity, aVarI, aVarI2, aVarI3);
        i().k(this);
    }
}
