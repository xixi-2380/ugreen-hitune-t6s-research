package com.ugreen.rnmodule.rn;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactHost;
import com.facebook.react.defaults.DefaultReactActivityDelegate;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.iot.base.s;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends DefaultReactActivityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ReactNativeEarActivity f29638a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ReactNativeEarActivity reactNativeEarActivity, String str, boolean z10) {
        super(reactNativeEarActivity, str, z10);
        this.f29638a = reactNativeEarActivity;
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public final Bundle getLaunchOptions() {
        Intent intent = this.f29638a.getIntent();
        Bundle bundleExtra = intent != null ? intent.getBundleExtra("extra_initial_props") : null;
        Log.d("ReactNativeEarActivity", "Initial props for RN (Ear): " + bundleExtra);
        return bundleExtra;
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public final String getMainComponentName() {
        int i3 = ReactNativeEarActivity.f29624e;
        String strG = this.f29638a.g();
        boolean z10 = com.ugreen.common.l.f27667a;
        com.tencent.mars.xlog.Log.i("ReactNativeEarActivity", "Delegate getMainComponentName: ".concat(strG));
        return strG;
    }

    @Override // com.facebook.react.ReactActivityDelegate
    public final ReactHost getReactHost() {
        String stringExtra;
        ReactNativeEarActivity reactNativeEarActivity = this.f29638a;
        Application application = reactNativeEarActivity.getApplication();
        kotlin.jvm.internal.h.e(application, "null cannot be cast to non-null type android.app.Application");
        ComponentCallbacks2 application2 = reactNativeEarActivity.getApplication();
        kotlin.jvm.internal.h.e(application2, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
        m mVarT = J.c.T((ReactApplication) application2);
        Intent intent = reactNativeEarActivity.getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("extra_js_bundle_file")) == null) {
            stringExtra = p289y3.a.f39307d;
        }
        Intent intent2 = reactNativeEarActivity.getIntent();
        boolean booleanExtra = intent2 != null ? intent2.getBooleanExtra("extra_developer_support", p289y3.a.c) : p289y3.a.c;
        boolean z10 = com.ugreen.common.l.f27667a;
        StringBuilder sbO = androidx.media3.common.d.o("obtain pooled ReactHost with new Surface, component=", reactNativeEarActivity.g(), ", bundle=", stringExtra, ", dev=");
        sbO.append(booleanExtra);
        com.tencent.mars.xlog.Log.d("ReactNativeEarActivity", sbO.toString());
        Object obj = k.f29639a;
        s sVar = ((MyApplication) mVarT).c;
        List packages = sVar.getPackages();
        sVar.getClass();
        return k.b(application, (ArrayList) packages, "index.android.bundle", stringExtra, booleanExtra);
    }
}
