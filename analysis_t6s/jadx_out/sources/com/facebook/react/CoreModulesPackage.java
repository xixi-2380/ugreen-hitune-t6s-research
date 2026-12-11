package com.facebook.react;

import android.os.Trace;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.common.ClassFinder;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import com.facebook.react.modules.core.TimingModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.uimanager.ViewManagerResolver;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/facebook/react/CoreModulesPackage;", "Lcom/facebook/react/BaseReactPackage;", "reactInstanceManager", "Lcom/facebook/react/ReactInstanceManager;", "hardwareBackBtnHandler", "Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", "lazyViewManagersEnabled", "", "minTimeLeftInFrameForNonBatchedOperationMs", "", "<init>", "(Lcom/facebook/react/ReactInstanceManager;Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;ZI)V", "getReactModuleInfoProvider", "Lcom/facebook/react/module/model/ReactModuleInfoProvider;", "fallbackForMissingClass", "getModule", "Lcom/facebook/react/bridge/NativeModule;", "name", "", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "createUIManager", "Lcom/facebook/react/uimanager/UIManagerModule;", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoreModulesPackage extends BaseReactPackage {
    private static final Companion Companion = new Companion(null);
    private final DefaultHardwareBackBtnHandler hardwareBackBtnHandler;
    private final boolean lazyViewManagersEnabled;
    private final int minTimeLeftInFrameForNonBatchedOperationMs;
    private final ReactInstanceManager reactInstanceManager;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/react/CoreModulesPackage$Companion;", "", "<init>", "()V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("CoreModulesPackage", LegacyArchitectureLogLevel.ERROR);
    }

    public CoreModulesPackage(ReactInstanceManager reactInstanceManager, DefaultHardwareBackBtnHandler hardwareBackBtnHandler, boolean z10, int i3) {
        h.g(reactInstanceManager, "reactInstanceManager");
        h.g(hardwareBackBtnHandler, "hardwareBackBtnHandler");
        this.reactInstanceManager = reactInstanceManager;
        this.hardwareBackBtnHandler = hardwareBackBtnHandler;
        this.lazyViewManagersEnabled = z10;
        this.minTimeLeftInFrameForNonBatchedOperationMs = i3;
    }

    private final UIManagerModule createUIManager(ReactApplicationContext reactContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_START);
        com.bumptech.glide.d.g("createUIManagerModule");
        try {
            return this.lazyViewManagersEnabled ? new UIManagerModule(reactContext, new ViewManagerResolver() { // from class: com.facebook.react.CoreModulesPackage$createUIManager$resolver$1
                @Override // com.facebook.react.uimanager.ViewManagerResolver
                public ViewManager<?, ?> getViewManager(String viewManagerName) {
                    h.g(viewManagerName, "viewManagerName");
                    return this.this$0.reactInstanceManager.createViewManager(viewManagerName);
                }

                @Override // com.facebook.react.uimanager.ViewManagerResolver
                public Collection<String> getViewManagerNames() {
                    Collection<String> viewManagerNames = this.this$0.reactInstanceManager.getViewManagerNames();
                    h.f(viewManagerNames, "getViewManagerNames(...)");
                    return viewManagerNames;
                }
            }, this.minTimeLeftInFrameForNonBatchedOperationMs) : new UIManagerModule(reactContext, this.reactInstanceManager.getOrCreateViewManagers(reactContext), this.minTimeLeftInFrameForNonBatchedOperationMs);
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_END);
        }
    }

    private final ReactModuleInfoProvider fallbackForMissingClass() {
        Class<?>[] clsArr = {AndroidInfoModule.class, DeviceEventManagerModule.class, DeviceInfoModule.class, DevMenuModule.class, DevSettingsModule.class, ExceptionsManagerModule.class, LogBoxModule.class, HeadlessJsTaskSupportModule.class, SourceCodeModule.class, TimingModule.class, UIManagerModule.class};
        final HashMap map = new HashMap();
        for (int i3 = 0; i3 < 11; i3++) {
            Class<?> cls = clsArr[i3];
            ReactModule reactModule = (ReactModule) cls.getAnnotation(ReactModule.class);
            if (reactModule != null) {
                map.put(reactModule.name(), new ReactModuleInfo(reactModule.name(), cls.getName(), reactModule.canOverrideExistingModule(), reactModule.needsEagerInit(), reactModule.isCxxModule(), ReactModuleInfo.INSTANCE.classIsTurboModule(cls)));
            }
        }
        return new ReactModuleInfoProvider() { // from class: com.facebook.react.a
            @Override // com.facebook.react.module.model.ReactModuleInfoProvider
            public final Map getReactModuleInfos() {
                return CoreModulesPackage.fallbackForMissingClass$lambda$0(map);
            }
        };
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        h.g(name, "name");
        h.g(reactContext, "reactContext");
        switch (name.hashCode()) {
            case -2013505529:
                if (name.equals("LogBox")) {
                    DevSupportManager devSupportManager = this.reactInstanceManager.getDevSupportManager();
                    h.f(devSupportManager, "getDevSupportManager(...)");
                    return new LogBoxModule(reactContext, devSupportManager);
                }
                break;
            case -1789797270:
                if (name.equals("Timing")) {
                    DevSupportManager devSupportManager2 = this.reactInstanceManager.getDevSupportManager();
                    h.f(devSupportManager2, "getDevSupportManager(...)");
                    return new TimingModule(reactContext, devSupportManager2);
                }
                break;
            case -1633589448:
                if (name.equals("DevSettings")) {
                    DevSupportManager devSupportManager3 = this.reactInstanceManager.getDevSupportManager();
                    h.f(devSupportManager3, "getDevSupportManager(...)");
                    return new DevSettingsModule(reactContext, devSupportManager3);
                }
                break;
            case -1520650172:
                if (name.equals("DeviceInfo")) {
                    return new DeviceInfoModule(reactContext);
                }
                break;
            case -1071344908:
                if (name.equals("DevMenu")) {
                    DevSupportManager devSupportManager4 = this.reactInstanceManager.getDevSupportManager();
                    h.f(devSupportManager4, "getDevSupportManager(...)");
                    return new DevMenuModule(reactContext, devSupportManager4);
                }
                break;
            case -1037217463:
                if (name.equals("DeviceEventManager")) {
                    return new DeviceEventManagerModule(reactContext, this.hardwareBackBtnHandler);
                }
                break;
            case -790603268:
                if (name.equals("PlatformConstants")) {
                    return new AndroidInfoModule(reactContext);
                }
                break;
            case 512434409:
                if (name.equals("ExceptionsManager")) {
                    DevSupportManager devSupportManager5 = this.reactInstanceManager.getDevSupportManager();
                    h.f(devSupportManager5, "getDevSupportManager(...)");
                    return new ExceptionsManagerModule(devSupportManager5);
                }
                break;
            case 881516744:
                if (name.equals("SourceCode")) {
                    return new SourceCodeModule(reactContext);
                }
                break;
            case 1256514152:
                if (name.equals("HeadlessJsTaskSupport")) {
                    return new HeadlessJsTaskSupportModule(reactContext);
                }
                break;
            case 1861242489:
                if (name.equals(UIManagerModule.NAME)) {
                    return createUIManager(reactContext);
                }
                break;
        }
        throw new IllegalArgumentException("In CoreModulesPackage, could not find Native module for ".concat(name));
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() throws InvocationTargetException {
        Constructor<?> declaredConstructor;
        if (!ClassFinder.canLoadClassesFromAnnotationProcessors()) {
            return fallbackForMissingClass();
        }
        try {
            Class<?> clsFindClass = ClassFinder.findClass("com.facebook.react.CoreModulesPackage$$ReactModuleInfoProvider");
            Object objNewInstance = null;
            if (clsFindClass != null && (declaredConstructor = clsFindClass.getDeclaredConstructor(null)) != null) {
                objNewInstance = declaredConstructor.newInstance(null);
            }
            h.e(objNewInstance, "null cannot be cast to non-null type com.facebook.react.module.model.ReactModuleInfoProvider");
            return (ReactModuleInfoProvider) objNewInstance;
        } catch (ClassNotFoundException unused) {
            return fallbackForMissingClass();
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("No ReactModuleInfoProvider for CoreModulesPackage$$ReactModuleInfoProvider", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map fallbackForMissingClass$lambda$0(Map map) {
        return map;
    }
}
