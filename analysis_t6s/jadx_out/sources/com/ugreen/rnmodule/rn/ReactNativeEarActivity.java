package com.ugreen.rnmodule.rn;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.view.AbstractC0880j0;
import androidx.fragment.app.AbstractC0924k0;
import com.facebook.react.ReactActivity;
import com.facebook.react.ReactActivityDelegate;
import com.facebook.react.ReactApplication;
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.utils.n;
import com.ugreen.common.utils.s;
import com.ugreen.iot.R;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.uikit.dialog.C1713l;
import com.ugreen.uikit.dialog.P;
import com.ugreen.uikit.dialog.e0;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/rnmodule/rn/ReactNativeEarActivity;", "Lcom/facebook/react/ReactActivity;", "<init>", "()V", "F0/a", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactNativeEarActivity extends ReactActivity {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f29624e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MMKV f29625b = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29626d;

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object f(ReactNativeEarActivity reactNativeEarActivity, ContinuationImpl continuationImpl) {
        ReactNativeEarActivity$requestLocationForMap$1 reactNativeEarActivity$requestLocationForMap$1;
        reactNativeEarActivity.getClass();
        if (continuationImpl instanceof ReactNativeEarActivity$requestLocationForMap$1) {
            reactNativeEarActivity$requestLocationForMap$1 = (ReactNativeEarActivity$requestLocationForMap$1) continuationImpl;
            int i3 = reactNativeEarActivity$requestLocationForMap$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                reactNativeEarActivity$requestLocationForMap$1.label = i3 - Integer.MIN_VALUE;
            } else {
                reactNativeEarActivity$requestLocationForMap$1 = new ReactNativeEarActivity$requestLocationForMap$1(reactNativeEarActivity, continuationImpl);
            }
        } else {
            reactNativeEarActivity$requestLocationForMap$1 = new ReactNativeEarActivity$requestLocationForMap$1(reactNativeEarActivity, continuationImpl);
        }
        Object objC = reactNativeEarActivity$requestLocationForMap$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = reactNativeEarActivity$requestLocationForMap$1.label;
        boolean z10 = false;
        if (i10 == 0) {
            kotlin.f.b(objC);
            com.ugreen.commonui.utils.g[] gVarArr = {com.ugreen.commonui.utils.d.f27746f};
            reactNativeEarActivity$requestLocationForMap$1.label = 1;
            objC = com.ugreen.commonui.utils.k.c(reactNativeEarActivity, gVarArr, false, reactNativeEarActivity$requestLocationForMap$1, 4);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objC);
        }
        com.ugreen.commonui.utils.j jVar = (com.ugreen.commonui.utils.j) objC;
        jVar.getClass();
        if (jVar instanceof com.ugreen.commonui.utils.i) {
            if (com.th3rdwave.safeareacontext.g.f26797d == null) {
                com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
            }
            S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar != null) {
                com.ugreen.iot.ui.fragment.datamanager.j jVar2 = bVar.f4708h;
                if (jVar2 != null) {
                    jVar2.invoke();
                }
                bVar.f4708h = null;
            }
        } else {
            if (!n.b(reactNativeEarActivity)) {
                z10 = !(p055e0.b.o(reactNativeEarActivity, "android.permission.ACCESS_FINE_LOCATION") || p055e0.b.o(reactNativeEarActivity, "android.permission.ACCESS_COARSE_LOCATION"));
            }
            if (z10) {
                String string = reactNativeEarActivity.getString(R.string.map_location_permission_title);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                String string2 = reactNativeEarActivity.getString(R.string.map_location_permission_content);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                reactNativeEarActivity.h(string, string2);
            }
        }
        return kotlin.m.f33901a;
    }

    @Override // com.facebook.react.ReactActivity
    public final ReactActivityDelegate createReactActivityDelegate() {
        return new j(this, getMainComponentName(), DefaultNewArchitectureEntryPoint.getFabricEnabled());
    }

    public final String g() {
        String stringExtra;
        Intent intent = getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("extra_js_component_name")) == null) ? p289y3.a.f39309f : stringExtra;
    }

    @Override // com.facebook.react.ReactActivity
    public final String getMainComponentName() {
        String strG = g();
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("ReactNativeEarActivity", "ReactNativeEarActivity test getMainComponentName: ".concat(strG));
        return strG;
    }

    public final void h(String str, String str2) {
        P pA = e0.a(str, 0, false, 0, 0, str2, 0, getString(R.string.permission_rationale_allow), 0, getString(R.string.cancel), null, 4183482);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        P.H(pA, supportFragmentManager, null, this, new Function1() { // from class: com.ugreen.rnmodule.rn.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1713l show = (C1713l) obj;
                int i3 = ReactNativeEarActivity.f29624e;
                kotlin.jvm.internal.h.g(show, "$this$show");
                show.f29763a = new h(this.f29634a, 2);
                return kotlin.m.f33901a;
            }
        }, 10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        Bundle bundle2;
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("extra_js_component_name") : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("extra_js_bundle_file") : null;
        boolean z10 = false;
        Object[] objArr = 0;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("extra_developer_support", false) : false;
        if (stringExtra == null || q.N0(stringExtra)) {
            Bundle bundleExtra = intent != null ? intent.getBundleExtra("extra_initial_props") : null;
            Bundle bundle3 = bundleExtra != null ? bundleExtra.getBundle("deviceInfo") : null;
            if (bundle3 == null || (string = bundle3.getString("productName")) == null) {
                string = bundle3 != null ? bundle3.getString("deviceType") : null;
            }
            if (string == null || q.N0(string)) {
                String string2 = (bundleExtra == null || (bundle2 = bundleExtra.getBundle("initialRoute")) == null) ? null : bundle2.getString("name");
                if (kotlin.jvm.internal.h.b(string2, "RecordingDetail")) {
                    p289y3.a.E();
                    boolean z11 = com.ugreen.common.l.f27667a;
                    Log.d("ReactNativeEarActivity", "Restore RN config from initial route: " + string2);
                } else {
                    p289y3.a.f(intent != null ? intent.getStringExtra("extra_main_component") : null, "restore from intent failed");
                    boolean z12 = com.ugreen.common.l.f27667a;
                    Log.w("ReactNativeEarActivity", "Restore RN config fallback to headphones bundle");
                }
            } else {
                p289y3.a.D(string);
                boolean z13 = com.ugreen.common.l.f27667a;
                Log.d("ReactNativeEarActivity", "Restore RN config from device info, device name: ".concat(string));
            }
        } else {
            if (stringExtra2 != null && !q.N0(stringExtra2)) {
                boolean booleanExtra2 = intent.getBooleanExtra("extra_developer_support", false);
                if (stringExtra.equals(p289y3.a.f39309f) && stringExtra2.equals(p289y3.a.f39307d)) {
                    boolean z14 = p289y3.a.c;
                }
                p289y3.a.f39309f = stringExtra;
                p289y3.a.f39307d = stringExtra2;
                p289y3.a.c = booleanExtra2;
            } else if (!booleanExtra) {
                p289y3.a.f(stringExtra, "restore from intent extras missing bundle");
            }
            boolean z15 = com.ugreen.common.l.f27667a;
            Log.d("ReactNativeEarActivity", "Restore RN config from intent extras, component: " + stringExtra + ", bundle: " + p289y3.a.f39307d);
        }
        super.onCreate(null);
        android.util.Log.d("ReactNativeEarActivity", "onCreate...");
        AbstractC0880j0.k(getWindow(), false);
        int i3 = 1;
        this.f29625b.n(com.ugreen.common.g.f27627G, true);
        if (com.th3rdwave.safeareacontext.g.c == null) {
            com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, z10);
        }
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = com.th3rdwave.safeareacontext.g.c;
        if (cVar != null) {
            cVar.c = new h(this, objArr == true ? 1 : 0);
        }
        if (com.th3rdwave.safeareacontext.g.f26797d == null) {
            com.th3rdwave.safeareacontext.g.f26797d = new S9.b();
        }
        S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
        if (bVar != null) {
            bVar.f4707g = new h(this, i3);
        }
    }

    @Override // com.facebook.react.ReactActivity, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        Object objM708constructorimpl;
        Intent intent;
        Bundle bundleExtra;
        Bundle bundle;
        String string;
        boolean z10 = this.f29626d;
        if (!z10 && (intent = getIntent()) != null && (bundleExtra = intent.getBundleExtra("extra_initial_props")) != null && (bundle = bundleExtra.getBundle("deviceInfo")) != null && (string = bundle.getString("deviceUniqueCode")) != null) {
            if (q.N0(string)) {
                string = null;
            }
            if (string != null) {
                we.d.b().e(new com.ugreen.common.d(string));
            }
        }
        super.onDestroy();
        android.util.Log.d("ReactNativeEarActivity", "onDestroy...");
        getWindow().clearFlags(131072);
        if (z10) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.d("ReactNativeEarActivity", "Preserve device RN callbacks during user session refresh");
        } else {
            this.f29625b.n(com.ugreen.common.g.f27627G, false);
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.d("ReactNativeEarActivity", "clear device RN callbacks: activity destroy");
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar != null) {
                aVar.c = null;
                aVar.f4694d = null;
                aVar.f4695e = null;
                aVar.f4696f = null;
                aVar.f4697g = null;
                aVar.f4698h = null;
                aVar.f4699i = null;
            }
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = com.th3rdwave.safeareacontext.g.c;
            if (cVar != null) {
                cVar.f29910b = null;
                cVar.c = null;
                cVar.f29911d = null;
            }
            S9.b bVar = com.th3rdwave.safeareacontext.g.f26797d;
            if (bVar != null) {
                bVar.f4702a = null;
                bVar.f4703b = null;
                bVar.c = null;
                bVar.f4704d = null;
                bVar.f4705e = null;
                bVar.f4706f = null;
                bVar.f4707g = null;
                bVar.f4708h = null;
                bVar.f4709i = null;
                bVar.j = null;
            }
        }
        try {
            ComponentCallbacks2 application = getApplication();
            kotlin.jvm.internal.h.e(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
            G2.a.g((ArrayList) ((MyApplication) J.c.T((ReactApplication) application)).c.getPackages());
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            boolean z13 = com.ugreen.common.l.f27667a;
            AbstractC1141j.z("clear RN screens dummy layout helper failed: ", thM711exceptionOrNullimpl.getMessage(), "ReactNativeEarActivity");
        }
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        Intent intent;
        Bundle bundleExtra;
        Bundle bundle;
        super.onResume();
        android.util.Log.d("ReactNativeEarActivity", "onResume...");
        if (this.c || (intent = getIntent()) == null || (bundleExtra = intent.getBundleExtra("extra_initial_props")) == null || (bundle = bundleExtra.getBundle("userInfo")) == null) {
            return;
        }
        Lazy lazy = com.ugreen.common.session.c.f27675e;
        com.ugreen.common.session.c cVarM = p000a.a.M();
        boolean z10 = bundle.getBoolean("isGuest", false);
        boolean z11 = cVarM.b() && !cVarM.c();
        String strA = cVarM.a();
        if (!z10 || !z11 || strA == null || q.N0(strA)) {
            strA = null;
        }
        if (strA == null) {
            return;
        }
        bundle.putBoolean("isGuest", false);
        bundle.putString("userId", strA);
        bundleExtra.putBundle("userInfo", bundle);
        getIntent().putExtra("extra_initial_props", bundleExtra);
        this.c = true;
        boolean z12 = com.ugreen.common.l.f27667a;
        Log.i("ReactNativeEarActivity", "User session changed from guest to authenticated, refresh RN Surface");
        getWindow().getDecorView().post(new Runnable() { // from class: com.ugreen.rnmodule.rn.f
            @Override // java.lang.Runnable
            public final void run() {
                int i3 = ReactNativeEarActivity.f29624e;
                ReactNativeEarActivity reactNativeEarActivity = this.f29633a;
                if (reactNativeEarActivity.isFinishing() || reactNativeEarActivity.isDestroyed()) {
                    return;
                }
                reactNativeEarActivity.f29626d = true;
                reactNativeEarActivity.recreate();
            }
        });
    }

    @Override // com.facebook.react.ReactActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z10) {
        try {
            super.onWindowFocusChanged(z10);
        } catch (Exception e10) {
            android.util.Log.e("ReactNativeEarActivity", "onWindowFocusChanged error: " + e10.getMessage());
            s.a(this, "Window Focus Changed Error:" + e10.getMessage());
            finish();
        }
    }
}
