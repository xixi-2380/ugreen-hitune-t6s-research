package com.ugreen.rnmodule.rn;

import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.defaults.DefaultReactHostDelegate;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public static ReactHostImpl a(Context context, ArrayList arrayList, String str, String str2, boolean z10) {
        JSBundleLoader jSBundleLoaderCreateAssetLoader;
        EmptyList cxxReactPackageProviders = EmptyList.INSTANCE;
        com.ugreen.rnmodule.ear.controller.e eVar = new com.ugreen.rnmodule.ear.controller.e(2);
        kotlin.jvm.internal.h.g(cxxReactPackageProviders, "cxxReactPackageProviders");
        if (str2 != null) {
            jSBundleLoaderCreateAssetLoader = x.v0(str2, "assets://", false) ? JSBundleLoader.INSTANCE.createAssetLoader(context, str2, true) : JSBundleLoader.INSTANCE.createFileLoader(str2);
        } else {
            jSBundleLoaderCreateAssetLoader = JSBundleLoader.INSTANCE.createAssetLoader(context, "assets://".concat(str), true);
        }
        JSBundleLoader jSBundleLoader = jSBundleLoaderCreateAssetLoader;
        DefaultTurboModuleManagerDelegate.Builder builder = new DefaultTurboModuleManagerDelegate.Builder();
        Iterator<E> it = cxxReactPackageProviders.iterator();
        while (it.hasNext()) {
            builder.addCxxReactPackage((Function1) it.next());
        }
        DefaultReactHostDelegate defaultReactHostDelegate = new DefaultReactHostDelegate(MapBundleKey.MapObjKey.OBJ_SL_INDEX, jSBundleLoader, arrayList, new HermesInstance(), null, eVar, builder);
        ComponentFactory componentFactory = new ComponentFactory();
        DefaultComponentsRegistry.register(componentFactory);
        return new ReactHostImpl(context, defaultReactHostDelegate, componentFactory, true, z10);
    }
}
