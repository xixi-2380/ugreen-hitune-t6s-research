package com.ugreen.iot.ui.fragment.home;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactFragment;
import com.facebook.react.ReactHost;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.aiutils.recorder.RecordingResourceHelper;
import com.ugreen.iot.base.MyApplication;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/fragment/home/s;", "Lcom/facebook/react/ReactFragment;", "<init>", "()V", "com/facebook/imagepipeline/nativecode/b", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s extends ReactFragment {
    public static volatile boolean c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RecordingResourceHelper f28783b;

    public s() {
        MyApplication myApplication = F0.a.f1568a;
        if (myApplication == null) {
            kotlin.jvm.internal.h.n("app");
            throw null;
        }
        Context applicationContext = myApplication.getApplicationContext();
        kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
        this.f28783b = new RecordingResourceHelper(applicationContext);
    }

    @Override // com.facebook.react.ReactFragment
    public final ReactHost getReactHost() {
        Application application = requireActivity().getApplication();
        kotlin.jvm.internal.h.e(application, "null cannot be cast to non-null type android.app.Application");
        ComponentCallbacks2 application2 = requireActivity().getApplication();
        kotlin.jvm.internal.h.e(application2, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        com.ugreen.rnmodule.rn.m mVarT = J.c.T((ReactApplication) application2);
        Object obj = com.ugreen.rnmodule.rn.k.f29639a;
        com.ugreen.iot.base.s sVar = ((MyApplication) mVarT).c;
        List packages = sVar.getPackages();
        sVar.getClass();
        return com.ugreen.rnmodule.rn.k.b(application, (ArrayList) packages, "", "assets://white-noise.bundle", false);
    }

    @Override // com.facebook.react.ReactFragment, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        if (getArguments() == null) {
            setArguments(com.facebook.imagepipeline.nativecode.b.u());
        }
        com.th3rdwave.safeareacontext.g.s();
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WhiteNoiseReactFragment", "WhiteNoiseReactFragment.onCreate load, bundle=assets://white-noise.bundle, component=WhiteNoise");
        this.f28783b.setAudioFocusLostCallback(true, true, new com.ugreen.iot.ui.fragment.datamanager.j(2));
        super.onCreate(bundle);
    }

    @Override // com.facebook.react.ReactFragment, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WhiteNoiseReactFragment", "WhiteNoiseReactFragment.onCreateView");
        return viewOnCreateView;
    }

    @Override // com.facebook.react.ReactFragment, androidx.fragment.app.H
    public final void onDestroy() {
        super.onDestroy();
        this.f28783b.stopExternalRecordingDetection();
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WhiteNoiseReactFragment", "WhiteNoiseReactFragment.onDestroy");
    }

    @Override // androidx.fragment.app.H
    public final void onDestroyView() {
        super.onDestroyView();
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WhiteNoiseReactFragment", "WhiteNoiseReactFragment.onDestroyView");
    }

    @Override // com.facebook.react.ReactFragment, androidx.fragment.app.H
    public final void onPause() {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WhiteNoiseReactFragment", "WhiteNoiseReactFragment.onPause");
        super.onPause();
    }

    @Override // com.facebook.react.ReactFragment, androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WhiteNoiseReactFragment", "WhiteNoiseReactFragment.onResume");
    }

    @Override // androidx.fragment.app.H
    public final void onStop() {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("WhiteNoiseReactFragment", "WhiteNoiseReactFragment.onStop");
        super.onStop();
    }
}
