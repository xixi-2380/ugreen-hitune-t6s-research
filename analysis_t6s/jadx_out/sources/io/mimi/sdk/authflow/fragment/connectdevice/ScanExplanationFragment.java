package io.mimi.sdk.authflow.fragment.connectdevice;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import com.ugreen.iot.R;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lio/mimi/sdk/authflow/fragment/connectdevice/ScanExplanationFragment;", "Landroidx/fragment/app/H;", "<init>", "()V", "p2/c", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScanExplanationFragment extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f31192b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f31191d = {kotlin.jvm.internal.k.f33897a.h(new PropertyReference1Impl(ScanExplanationFragment.class, "binding", "getBinding()Lio/mimi/sdk/authflow/databinding/MimiFragmentConnectdeviceExplanationBinding;", 0))};
    public static final p192p2.c c = new p192p2.c();

    /* JADX INFO: renamed from: io.mimi.sdk.authflow.fragment.connectdevice.ScanExplanationFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements p051dc.a {
        public AnonymousClass2(Object obj) {
            super(0, obj, ScanExplanationFragment.class, "continueScan", "continueScan()V", 0);
        }

        @Override // p051dc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m541invoke();
            return kotlin.m.f33901a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m541invoke() {
            ScanExplanationFragment scanExplanationFragment = (ScanExplanationFragment) this.receiver;
            p192p2.c cVar = ScanExplanationFragment.c;
            H parentFragment = scanExplanationFragment.getParentFragment();
            kotlin.jvm.internal.h.e(parentFragment, "null cannot be cast to non-null type io.mimi.sdk.authflow.fragment.ConnectDeviceDialogFragment");
            ScanCodeFragment.f31187e.getClass();
            ScanCodeFragment scanCodeFragment = new ScanCodeFragment();
            AbstractC0924k0 childFragmentManager = ((io.mimi.sdk.authflow.fragment.a) parentFragment).getChildFragmentManager();
            childFragmentManager.getClass();
            C0903a c0903a = new C0903a(childFragmentManager);
            c0903a.e(R.id.frameContainer, scanCodeFragment, null);
            c0903a.i();
        }
    }

    public ScanExplanationFragment() {
        super(R.layout.mimi_fragment_connectdevice_explanation);
        this.f31192b = com.facebook.imagepipeline.nativecode.b.o0(this, ScanExplanationFragment$binding$2.INSTANCE);
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        y[] yVarArr = f31191d;
        y yVar = yVarArr[0];
        J j = this.f31192b;
        Eb.f fVarA = Eb.f.a(((Ka.c) j.k(this, yVar)).f3112a);
        ImageView imageView = (ImageView) Eb.c.c(fVarA.f1379b).c;
        imageView.setImageResource(R.drawable.mimi_ic_close);
        Pattern pattern = io.mimi.sdk.ux.util.e.f32615a;
        io.mimi.sdk.ux.util.e.c(imageView, new ScanExplanationFragment$onViewCreated$1$1$1(this));
        ((ImageView) fVarA.f1382f).setVisibility(8);
        ((TextView) fVarA.f1380d).setVisibility(8);
        TextView textView = (TextView) fVarA.f1381e;
        textView.setText(R.string.mimi_device_auth_tv_landing_prompt);
        textView.setGravity(17);
        io.mimi.sdk.ux.util.e.c(((Ka.c) j.k(this, yVarArr[0])).f3113b, new AnonymousClass2(this));
    }
}
