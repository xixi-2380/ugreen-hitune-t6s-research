package com.margelo.nitro.mmkv;

import J.c;
import android.util.Log;
import com.facebook.react.TurboReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class NitroMmkvPackage extends TurboReactPackage {
    static {
        if (c.c) {
            return;
        }
        try {
            Log.i("NitroMmkvOnLoad", "Loading NitroMmkv C++ library...");
            System.loadLibrary("NitroMmkv");
            Log.i("NitroMmkvOnLoad", "Successfully loaded NitroMmkv C++ library!");
            c.c = true;
        } catch (Error e10) {
            Log.e("NitroMmkvOnLoad", "Failed to load NitroMmkv C++ library! Is it properly installed and linked? Is the name correct? (see `CMakeLists.txt`, at `add_library(...)`)", e10);
            throw e10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0() {
        return new HashMap();
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        return null;
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new F7.a(5);
    }
}
