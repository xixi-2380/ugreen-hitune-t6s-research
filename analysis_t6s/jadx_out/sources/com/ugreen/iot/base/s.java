package com.ugreen.iot.base;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.PackageList;
import com.facebook.react.ReactPackage;
import com.facebook.react.defaults.DefaultReactNativeHost;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.communication.UgreenCommunicationPackage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends DefaultReactNativeHost {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28381b;

    public s(MyApplication myApplication) {
        super(myApplication);
        this.f28380a = true;
        this.f28381b = true;
    }

    @Override // com.facebook.react.ReactNativeHost
    public final String getJSBundleFile() {
        String str = p289y3.a.f39307d;
        boolean z10 = com.ugreen.common.l.f27667a;
        D0.c.B("ReactNativeEarActivity test jsBundleFileString: ", str, "MyApplication");
        return str;
    }

    @Override // com.facebook.react.ReactNativeHost
    public final String getJSMainModuleName() {
        return MapBundleKey.MapObjKey.OBJ_SL_INDEX;
    }

    @Override // com.facebook.react.ReactNativeHost
    public final List getPackages() {
        ArrayList<ReactPackage> packages = new PackageList(this).getPackages();
        packages.add(new UgreenCommunicationPackage());
        return packages;
    }

    @Override // com.facebook.react.ReactNativeHost
    public final boolean getUseDeveloperSupport() {
        boolean z10 = p289y3.a.c;
        boolean z11 = com.ugreen.common.l.f27667a;
        Log.i("MyApplication", "ReactNativeEarActivity test getUseDeveloperSupport: " + z10);
        return z10;
    }

    @Override // com.facebook.react.defaults.DefaultReactNativeHost
    public final boolean isHermesEnabled() {
        return this.f28381b;
    }

    @Override // com.facebook.react.defaults.DefaultReactNativeHost
    public final boolean isNewArchEnabled() {
        return this.f28380a;
    }
}
