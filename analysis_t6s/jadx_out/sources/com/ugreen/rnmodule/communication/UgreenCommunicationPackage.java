package com.ugreen.rnmodule.communication;

import android.util.Log;
import com.facebook.react.BaseReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.facebook.react.uimanager.ViewManager;
import com.ugreen.rnmodule.ear.UGRNAIAssistantModule;
import com.ugreen.rnmodule.ear.UGRNAIShareModule;
import com.ugreen.rnmodule.ear.UGRNAiBridge;
import com.ugreen.rnmodule.ear.UGRNAppUiModule;
import com.ugreen.rnmodule.ear.UGRNBluetoothBridge;
import com.ugreen.rnmodule.ear.UGRNChargerCaseModule;
import com.ugreen.rnmodule.ear.UGRNDataManagerModule;
import com.ugreen.rnmodule.ear.UGRNDeviceModule;
import com.ugreen.rnmodule.ear.UGRNDownloadModule;
import com.ugreen.rnmodule.ear.UGRNEarphoneOtaModule;
import com.ugreen.rnmodule.ear.UGRNFileModule;
import com.ugreen.rnmodule.ear.UGRNInstanceMessageModule;
import com.ugreen.rnmodule.ear.UGRNLogModule;
import com.ugreen.rnmodule.ear.UGRNMimiModule;
import com.ugreen.rnmodule.ear.UGRNPermissionModule;
import com.ugreen.rnmodule.ear.UGRNTrackingModule;
import com.ugreen.rnmodule.ear.UGRNUniversalModule;
import com.ugreen.rnmodule.ear.UGRNWhiteNoiseModule;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.E;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/ugreen/rnmodule/communication/UgreenCommunicationPackage;", "Lcom/facebook/react/BaseReactPackage;", "<init>", "()V", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "Lcom/facebook/react/uimanager/ViewManager;", "createViewManagers", "(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;", "", "name", "Lcom/facebook/react/bridge/NativeModule;", "getModule", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/bridge/NativeModule;", "Lcom/facebook/react/module/model/ReactModuleInfoProvider;", "getReactModuleInfoProvider", "()Lcom/facebook/react/module/model/ReactModuleInfoProvider;", "Companion", "com/ugreen/rnmodule/communication/g", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UgreenCommunicationPackage extends BaseReactPackage {
    public static final g Companion = new g();
    private static final String TAG = "UgreenCommunicationPackage";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map getReactModuleInfoProvider$lambda$0() {
        return E.O(new Pair(UgreenNativeModule.MODULE_NAME, new ReactModuleInfo(UgreenNativeModule.MODULE_NAME, UgreenNativeModule.MODULE_NAME, false, false, false, false)), new Pair(com.ugreen.rnmodule.ear.UGRNNavigationBridge.MODULE_NAME, new ReactModuleInfo(com.ugreen.rnmodule.ear.UGRNNavigationBridge.MODULE_NAME, com.ugreen.rnmodule.ear.UGRNNavigationBridge.MODULE_NAME, false, false, false, false)), new Pair(UGRNHttpBridge.MODULE_NAME, new ReactModuleInfo(UGRNHttpBridge.MODULE_NAME, UGRNHttpBridge.MODULE_NAME, false, false, false, false)), new Pair(UGRNDeviceModule.MODULE_NAME, new ReactModuleInfo(UGRNDeviceModule.MODULE_NAME, UGRNDeviceModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNEarphoneOtaModule.MODULE_NAME, new ReactModuleInfo(UGRNEarphoneOtaModule.MODULE_NAME, UGRNEarphoneOtaModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNAIAssistantModule.MODULE_NAME, new ReactModuleInfo(UGRNAIAssistantModule.MODULE_NAME, UGRNAIAssistantModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNChargerCaseModule.MODULE_NAME, new ReactModuleInfo(UGRNChargerCaseModule.MODULE_NAME, UGRNChargerCaseModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNPermissionModule.MODULE_NAME, new ReactModuleInfo(UGRNPermissionModule.MODULE_NAME, UGRNPermissionModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNLogModule.MODULE_NAME, new ReactModuleInfo(UGRNLogModule.MODULE_NAME, UGRNLogModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNMimiModule.MODULE_NAME, new ReactModuleInfo(UGRNMimiModule.MODULE_NAME, UGRNMimiModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNAIShareModule.MODULE_NAME, new ReactModuleInfo(UGRNAIShareModule.MODULE_NAME, UGRNAIShareModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNFileModule.MODULE_NAME, new ReactModuleInfo(UGRNFileModule.MODULE_NAME, UGRNFileModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNBluetoothBridge.MODULE_NAME, new ReactModuleInfo(UGRNBluetoothBridge.MODULE_NAME, UGRNBluetoothBridge.MODULE_NAME, false, false, false, false)), new Pair(UGRNDataManagerModule.MODULE_NAME, new ReactModuleInfo(UGRNDataManagerModule.MODULE_NAME, UGRNDataManagerModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNUniversalModule.MODULE_NAME, new ReactModuleInfo(UGRNUniversalModule.MODULE_NAME, UGRNUniversalModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNAiBridge.MODULE_NAME, new ReactModuleInfo(UGRNAiBridge.MODULE_NAME, UGRNAiBridge.MODULE_NAME, false, false, false, false)), new Pair("UGRNAppUiModule", new ReactModuleInfo("UGRNAppUiModule", "UGRNAppUiModule", false, false, false, true)), new Pair(UGRNInstanceMessageModule.MODULE_NAME, new ReactModuleInfo(UGRNInstanceMessageModule.MODULE_NAME, UGRNInstanceMessageModule.MODULE_NAME, false, false, false, true)), new Pair(UGRNDownloadModule.MODULE_NAME, new ReactModuleInfo(UGRNDownloadModule.MODULE_NAME, UGRNDownloadModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNWhiteNoiseModule.MODULE_NAME, new ReactModuleInfo(UGRNWhiteNoiseModule.MODULE_NAME, UGRNWhiteNoiseModule.MODULE_NAME, false, false, false, false)), new Pair(UGRNTrackingModule.MODULE_NAME, new ReactModuleInfo(UGRNTrackingModule.MODULE_NAME, UGRNTrackingModule.MODULE_NAME, false, false, false, false)));
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public List<ViewManager<?, ?>> createViewManagers(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        Log.d(TAG, "Creating Ugreen view managers");
        return kotlin.reflect.full.a.H(new UgreenNativeComponentManager());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String name, ReactApplicationContext reactContext) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        switch (name.hashCode()) {
            case -1961616097:
                if (name.equals(UGRNHttpBridge.MODULE_NAME)) {
                    return new UGRNHttpBridge(reactContext);
                }
                return null;
            case -1848987223:
                if (name.equals(UGRNBluetoothBridge.MODULE_NAME)) {
                    return new UGRNBluetoothBridge(reactContext);
                }
                return null;
            case -1840797118:
                if (name.equals(UGRNDataManagerModule.MODULE_NAME)) {
                    return new UGRNDataManagerModule(reactContext);
                }
                return null;
            case -1813973333:
                if (name.equals(UGRNWhiteNoiseModule.MODULE_NAME)) {
                    return new UGRNWhiteNoiseModule(reactContext);
                }
                return null;
            case -1641013296:
                if (name.equals(UGRNDeviceModule.MODULE_NAME)) {
                    return new UGRNDeviceModule(reactContext);
                }
                return null;
            case -1162365006:
                if (name.equals(UGRNMimiModule.MODULE_NAME)) {
                    return new UGRNMimiModule(reactContext);
                }
                return null;
            case -963837871:
                if (name.equals(UgreenNativeModule.MODULE_NAME)) {
                    return new UgreenNativeModule(reactContext);
                }
                return null;
            case -813970369:
                if (name.equals(UGRNAiBridge.MODULE_NAME)) {
                    return new UGRNAiBridge(reactContext);
                }
                return null;
            case -784628234:
                if (name.equals(UGRNFileModule.MODULE_NAME)) {
                    return new UGRNFileModule(reactContext);
                }
                return null;
            case -92666263:
                if (name.equals(UGRNUniversalModule.MODULE_NAME)) {
                    return new UGRNUniversalModule(reactContext);
                }
                return null;
            case 257518677:
                if (name.equals(UGRNAIShareModule.MODULE_NAME)) {
                    return new UGRNAIShareModule(reactContext);
                }
                return null;
            case 264876524:
                if (name.equals(UGRNChargerCaseModule.MODULE_NAME)) {
                    return new UGRNChargerCaseModule(reactContext);
                }
                return null;
            case 625719554:
                if (name.equals(UGRNDownloadModule.MODULE_NAME)) {
                    return new UGRNDownloadModule(reactContext);
                }
                return null;
            case 990970114:
                if (name.equals(UGRNEarphoneOtaModule.MODULE_NAME)) {
                    return new UGRNEarphoneOtaModule(reactContext);
                }
                return null;
            case 1066539792:
                if (name.equals(UGRNInstanceMessageModule.MODULE_NAME)) {
                    return new UGRNInstanceMessageModule(reactContext);
                }
                return null;
            case 1420661282:
                if (name.equals(UGRNLogModule.MODULE_NAME)) {
                    return new UGRNLogModule(reactContext);
                }
                return null;
            case 1965579051:
                if (name.equals(com.ugreen.rnmodule.ear.UGRNNavigationBridge.MODULE_NAME)) {
                    return new com.ugreen.rnmodule.ear.UGRNNavigationBridge(reactContext);
                }
                return null;
            case 1993830385:
                if (name.equals(UGRNTrackingModule.MODULE_NAME)) {
                    return new UGRNTrackingModule(reactContext);
                }
                return null;
            case 2014716297:
                if (name.equals(UGRNPermissionModule.MODULE_NAME)) {
                    return new UGRNPermissionModule(reactContext);
                }
                return null;
            case 2050125588:
                if (name.equals(UGRNAIAssistantModule.MODULE_NAME)) {
                    return new UGRNAIAssistantModule(reactContext);
                }
                return null;
            case 2122048051:
                if (name.equals("UGRNAppUiModule")) {
                    return new UGRNAppUiModule(reactContext);
                }
                return null;
            default:
                return null;
        }
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new F7.a(8);
    }
}
