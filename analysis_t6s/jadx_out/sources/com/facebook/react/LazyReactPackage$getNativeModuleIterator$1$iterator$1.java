package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0003\u001a\u00020\u0004H\u0096\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0096\u0002¨\u0006\u0006"}, d2 = {"com/facebook/react/LazyReactPackage$getNativeModuleIterator$1$iterator$1", "", "Lcom/facebook/react/bridge/ModuleHolder;", "hasNext", "", "next", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LazyReactPackage$getNativeModuleIterator$1$iterator$1 implements Iterator<ModuleHolder>, p065ec.a {
    final /* synthetic */ List<ModuleSpec> $nativeModules;
    final /* synthetic */ Ref$IntRef $position;
    final /* synthetic */ Map<String, ReactModuleInfo> $reactModuleInfoMap;

    public LazyReactPackage$getNativeModuleIterator$1$iterator$1(Ref$IntRef ref$IntRef, List<ModuleSpec> list, Map<String, ReactModuleInfo> map) {
        this.$position = ref$IntRef;
        this.$nativeModules = list;
        this.$reactModuleInfoMap = map;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.$position.element < this.$nativeModules.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public ModuleHolder next() {
        List<ModuleSpec> list = this.$nativeModules;
        Ref$IntRef ref$IntRef = this.$position;
        int i3 = ref$IntRef.element;
        ref$IntRef.element = i3 + 1;
        ModuleSpec moduleSpec = list.get(i3);
        String strModuleName = moduleSpec.moduleName();
        ReactModuleInfo reactModuleInfo = this.$reactModuleInfoMap.get(strModuleName);
        if (reactModuleInfo != null) {
            return new ModuleHolder(reactModuleInfo, moduleSpec.provider());
        }
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_START, strModuleName);
        try {
            Object obj = moduleSpec.provider().get();
            h.f(obj, "get(...)");
            return new ModuleHolder((NativeModule) obj);
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_MODULE_END);
        }
    }
}
