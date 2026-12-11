package com.ugreen.rnmodule.ear;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.android.exoplayer2.AbstractC1141j;
import com.swmansion.rnscreens.Y;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.BluetoothConnectionState;
import com.ugreen.rnmodule.ear.model.BtConnectParams;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.MtuData;
import com.ugreen.rnmodule.ear.model.ParamParsersKt;
import com.ugreen.rnmodule.ear.model.PhoneBluetoothEnableData;
import com.ugreen.rnmodule.ear.model.PhoneBluetoothName;
import com.ugreen.rnmodule.ear.model.SendDataParams;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 E2\u00020\u0001:\u0001FB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0013\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0011J!\u0010\u0014\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0015\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0011J!\u0010\u0017\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0017\u0010\u0011J!\u0010\u0018\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0011J!\u0010\u0019\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u0011J!\u0010\u001a\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ!\u0010\u001e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u0011J\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001f\u0010\u001cJ\u0019\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b$\u0010#J\u0019\u0010%\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b%\u0010#J\u0017\u0010&\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b&\u0010#J\u0019\u0010'\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b'\u0010#J\u0017\u0010(\u001a\u00020\t2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b(\u0010#J\u0019\u0010)\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 H\u0007¢\u0006\u0004\b)\u0010#J\u000f\u0010*\u001a\u00020\tH\u0014¢\u0006\u0004\b*\u0010\u000bJ\u000f\u0010+\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010\u000bJ,\u0010/\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\t0,H\u0082\b¢\u0006\u0004\b/\u00100R\u0018\u00101\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020 098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020 098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020 098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020 098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010;R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010;R\u0014\u0010D\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006G"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNBluetoothBridge;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "getName", "()Ljava/lang/String;", "Lkotlin/m;", "onModuleResume", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "params", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "connect", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "disconnect", "disconnectBt", "unpair", "startScan", "stopScan", "sendHexData", "getConnectionStatus", "getBtConnectionStatus", "getBleConnectionStatus", "getPhoneBluetoothEnable", "(Lcom/facebook/react/bridge/Promise;)V", "getPhoneBluetoothName", "getMtu", "registerDataReceived", "Lcom/facebook/react/bridge/Callback;", "callback", "unregisterDataReceived", "(Lcom/facebook/react/bridge/Callback;)V", "registerConnectionState", "unregisterConnectionState", "registerDeviceDiscoveredListener", "unregisterDeviceDiscoveredListener", "registerPhoneBluetoothEnableChanged", "unRegisterPhoneBluetoothEnableChanged", "onModuleCleanup", "initListener", "Lkotlin/Function1;", "Lcom/ugreen/rnmodule/ear/controller/m;", "block", "withEarConnectionController", "(Lcom/facebook/react/bridge/Promise;Lkotlin/jvm/functions/Function1;)V", "earConnectionController", "Lcom/ugreen/rnmodule/ear/controller/m;", "LV9/c;", "scannerManager", "LV9/c;", "", "isInitListener", "Z", "", "dataReceivedCallbacks", "Ljava/util/Set;", "connectionStateCallbacks", "deviceDiscoveredCallbacks", "phoneBluetoothEnableCallbacks", "Lkotlinx/coroutines/g0;", "timeoutJobs", "Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "getEventEmitter", "()Lcom/facebook/react/modules/core/DeviceEventManagerModule$RCTDeviceEventEmitter;", "eventEmitter", "Companion", "com/ugreen/rnmodule/ear/v", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNBluetoothBridge extends BaseRNBridge {
    public static final v Companion = new v();
    public static final String MODULE_NAME = "UGRNBluetoothBridge";
    private static final String TAG = "UGRNBluetoothBridge";
    private final Set<Callback> connectionStateCallbacks;
    private final Set<Callback> dataReceivedCallbacks;
    private final Set<Callback> deviceDiscoveredCallbacks;
    private com.ugreen.rnmodule.ear.controller.m earConnectionController;
    private boolean isInitListener;
    private final Set<Callback> phoneBluetoothEnableCallbacks;
    private V9.c scannerManager;
    private final Set<InterfaceC2117g0> timeoutJobs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNBluetoothBridge(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
        this.dataReceivedCallbacks = new LinkedHashSet();
        this.connectionStateCallbacks = new LinkedHashSet();
        this.deviceDiscoveredCallbacks = new LinkedHashSet();
        this.phoneBluetoothEnableCallbacks = new LinkedHashSet();
        this.timeoutJobs = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap connect$lambda$0(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap disconnect$lambda$1(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap disconnectBt$lambda$2(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    private static final kotlin.m getBleConnectionStatus$lambda$19$lambda$18(Promise promise, BluetoothConnectionState bleState) {
        kotlin.jvm.internal.h.g(bleState, "bleState");
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(Integer.valueOf(bleState.ordinal()), 0, "getBleConnectionStatus ok"), new t(bleState, 1)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap getBleConnectionStatus$lambda$19$lambda$18$lambda$17(BluetoothConnectionState bluetoothConnectionState, int i3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("bleConnectState", bluetoothConnectionState.ordinal());
        return writableMapCreateMap;
    }

    private static final kotlin.m getBtConnectionStatus$lambda$15$lambda$14(Promise promise, BluetoothConnectionState btState) {
        kotlin.jvm.internal.h.g(btState, "btState");
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(Integer.valueOf(btState.ordinal()), 0, "getBtConnectionStatus ok"), new t(btState, 0)));
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap getBtConnectionStatus$lambda$15$lambda$14$lambda$13(BluetoothConnectionState bluetoothConnectionState, int i3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("btConnectState", bluetoothConnectionState.ordinal());
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m getConnectionStatus$lambda$11$lambda$10(Promise promise, BluetoothConnectionState btState, BluetoothConnectionState bleState, boolean z10) {
        kotlin.jvm.internal.h.g(btState, "btState");
        kotlin.jvm.internal.h.g(bleState, "bleState");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("bleConnectState", bleState.ordinal());
        writableMapCreateMap.putInt("btConnectState", btState.ordinal());
        promise.resolve(writableMapCreateMap);
        return kotlin.m.f33901a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceEventManagerModule.RCTDeviceEventEmitter getEventEmitter() {
        JavaScriptModule jSModule = getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        kotlin.jvm.internal.h.f(jSModule, "getJSModule(...)");
        return (DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap getPhoneBluetoothEnable$lambda$21(PhoneBluetoothEnableData data) {
        kotlin.jvm.internal.h.g(data, "data");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("phoneBluetoothEnable", data.getPhoneBluetoothEnable());
        return writableMapCreateMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap getPhoneBluetoothName$lambda$23(PhoneBluetoothName data) {
        kotlin.jvm.internal.h.g(data, "data");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("phoneBluetoothName", data.getPhoneBluetoothName());
        return writableMapCreateMap;
    }

    private final void initListener() {
        String str;
        if (this.isInitListener) {
            return;
        }
        int i3 = 1;
        this.isInitListener = true;
        if (this.earConnectionController == null) {
            this.earConnectionController = new com.ugreen.rnmodule.ear.controller.m();
        }
        com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
        int i10 = 2;
        if (mVar != null) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            mVar.f29542a = reactApplicationContext.getApplicationContext();
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar != null) {
                String str2 = p128ja.k.f33531a;
                boolean zO = p128ja.k.o(reactApplicationContext);
                com.ugreen.rnmodule.ear.controller.c cVar = aVar.f4698h;
                if (cVar != null) {
                    cVar.invoke(Boolean.valueOf(zO));
                }
            }
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar2 != null) {
                com.ugreen.rnmodule.ear.controller.k kVar = new com.ugreen.rnmodule.ear.controller.k(mVar, 0);
                aVar2.f4697g = null;
                aVar2.f4697g = kVar;
            }
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar3 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar3 != null) {
                com.ugreen.rnmodule.ear.controller.k kVar2 = new com.ugreen.rnmodule.ear.controller.k(mVar, i3);
                aVar3.f4696f = null;
                aVar3.f4696f = kVar2;
            }
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar4 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar4 != null) {
                com.ugreen.rnmodule.ear.controller.k kVar3 = new com.ugreen.rnmodule.ear.controller.k(mVar, i10);
                aVar4.f4694d = null;
                aVar4.f4694d = kVar3;
            }
        }
        com.ugreen.rnmodule.ear.controller.m mVar2 = this.earConnectionController;
        if (mVar2 != null) {
            DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter = getEventEmitter();
            kotlin.jvm.internal.h.g(eventEmitter, "eventEmitter");
            mVar2.c = eventEmitter;
            com.ugreen.rnmodule.ear.controller.j jVar = new com.ugreen.rnmodule.ear.controller.j(mVar2, eventEmitter);
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar5 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar5 != null) {
                aVar5.c = null;
                aVar5.c = jVar;
            }
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar6 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar6 == null || (str = aVar6.f4692a) == null) {
                str = "";
            }
            mVar2.l(str);
        }
        com.ugreen.rnmodule.ear.controller.m mVar3 = this.earConnectionController;
        if (mVar3 != null) {
            DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter2 = getEventEmitter();
            kotlin.jvm.internal.h.g(eventEmitter2, "eventEmitter");
            mVar3.f29543b = new com.ugreen.rnmodule.ear.controller.i(mVar3, eventEmitter2, i10);
        }
        com.ugreen.rnmodule.ear.controller.m mVar4 = this.earConnectionController;
        if (mVar4 != null) {
            DeviceEventManagerModule.RCTDeviceEventEmitter eventEmitter3 = getEventEmitter();
            kotlin.jvm.internal.h.g(eventEmitter3, "eventEmitter");
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar7 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar7 != null) {
                com.ugreen.rnmodule.ear.controller.c cVar2 = new com.ugreen.rnmodule.ear.controller.c(i3, mVar4, eventEmitter3);
                aVar7.f4698h = null;
                aVar7.f4698h = cVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap sendHexData$lambda$8(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startScan$lambda$4(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap startScan$lambda$5(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap stopScan$lambda$6(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap stopScan$lambda$7(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    private final void withEarConnectionController(Promise promise, Function1 block) {
        com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
        if (mVar == null) {
            promise.reject("EAR_CONNECTION_CONTROLLER_NULL", "earConnectionController is null");
        } else {
            block.invoke(mVar);
        }
    }

    @ReactMethod
    public final void connect(ReadableMap params, Promise promise) {
        String str;
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNBluetoothBridge", "connect 连接蓝牙...");
        initListener();
        BtConnectParams btConnectParams = ParamParsersKt.toBtConnectParams(params);
        int i3 = 0;
        if (kotlin.jvm.internal.h.b(btConnectParams.isBtConnect(), Boolean.FALSE)) {
            com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
            if (mVar != null) {
                String deviceUniqueCode = btConnectParams.getDeviceUniqueCode();
                str = deviceUniqueCode != null ? deviceUniqueCode : "";
                String serviceId = mVar.f29549i;
                mVar.k = serviceId;
                String characteristicId = mVar.j;
                mVar.f29550l = characteristicId;
                com.ugreen.rnmodule.ear.controller.m.m("connectSalverBle via UGREENBleConnect mac: ".concat(str));
                com.ugreen.track.d.j(str);
                Qd.m mVar2 = mVar.f29551m;
                mVar2.c = new Y(mVar, 3);
                kotlin.jvm.internal.h.g(serviceId, "serviceId");
                kotlin.jvm.internal.h.g(characteristicId, "characteristicId");
                StringBuilder sb2 = new StringBuilder("connect mac: ");
                D0.c.C(sb2, str, ", service: ", serviceId, ", char: ");
                sb2.append(characteristicId);
                Qd.m.i(sb2.toString());
                HashMap map = I5.f.f2672a;
                if (I5.f.e(str)) {
                    Qd.m.i("connect: 复用已有 GATT，避免 connectBle 仅替换回调且不触发 onConnectSuccess");
                    if (mVar2.f4347a && I5.i.c(str)) {
                        mVar2.f4348b = true;
                        Y y6 = (Y) mVar2.c;
                        if (y6 != null) {
                            ((com.ugreen.rnmodule.ear.controller.m) y6.f26121b).getClass();
                            com.ugreen.rnmodule.ear.controller.m.m("salver onConnectStart");
                        }
                        Y y10 = (Y) mVar2.c;
                        if (y10 != null) {
                            y10.g(str, true);
                        }
                    } else {
                        mVar2.f4348b = false;
                        Y y11 = (Y) mVar2.c;
                        if (y11 != null) {
                            ((com.ugreen.rnmodule.ear.controller.m) y11.f26121b).getClass();
                            com.ugreen.rnmodule.ear.controller.m.m("salver onConnectStart");
                        }
                        I5.f.f(str, serviceId, characteristicId, new com.ugreen.rnmodule.ear.controller.c(i3, mVar2, str), new com.ugreen.rnmodule.ear.controller.d(mVar2));
                    }
                } else {
                    mVar2.f4348b = false;
                    I5.f.a(str, new com.ugreen.rnmodule.ear.controller.f(mVar2, str, serviceId, characteristicId));
                }
            }
        } else {
            com.ugreen.rnmodule.ear.controller.m mVar3 = this.earConnectionController;
            if (mVar3 != null) {
                String deviceUniqueCode2 = btConnectParams.getDeviceUniqueCode();
                str = deviceUniqueCode2 != null ? deviceUniqueCode2 : "";
                mVar3.k = mVar3.f29547g;
                mVar3.f29550l = mVar3.f29548h;
                String str2 = p128ja.k.f33531a;
                if (!p128ja.k.o(mVar3.d())) {
                    mVar3.e(str);
                } else if (p128ja.k.k(mVar3.d(), str)) {
                    Context context = mVar3.f29542a;
                    if (context == null) {
                        kotlin.jvm.internal.h.n("appContext");
                        throw null;
                    }
                    boolean zM = p128ja.k.m(context, str);
                    com.ugreen.rnmodule.ear.controller.m.m("connected: " + zM);
                    if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                        com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                    }
                    S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                    if ((aVar != null ? aVar.a(str) : null) == BluetoothConnectionState.CONNECTED || zM) {
                        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                        }
                        S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
                        if (aVar2 == null || !aVar2.f4700l) {
                            com.ugreen.track.d.k(str);
                        } else {
                            com.ugreen.track.d.j(str);
                        }
                        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                        }
                        S9.a aVar3 = com.th3rdwave.safeareacontext.g.f26796b;
                        com.ugreen.rnmodule.ear.controller.m.m("performBleOrSppConnect mac=" + str + " currentMac=" + (aVar3 != null ? aVar3.f4692a : null));
                        if (aVar3 == null || !aVar3.f4700l) {
                            mVar3.c(str, false);
                        } else {
                            mVar3.b(str);
                        }
                    } else {
                        com.ugreen.rnmodule.ear.controller.m.m("去连接经典蓝牙...");
                        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                        }
                        S9.a aVar4 = com.th3rdwave.safeareacontext.g.f26796b;
                        if (aVar4 == null || !aVar4.f4700l) {
                            com.ugreen.track.d.k(str);
                        } else {
                            com.ugreen.track.d.j(str);
                        }
                        com.ugreen.track.d.h(str);
                        Context context2 = mVar3.f29542a;
                        if (context2 == null) {
                            kotlin.jvm.internal.h.n("appContext");
                            throw null;
                        }
                        p128ja.k.e(context2, str);
                    }
                } else {
                    p128ja.k.g(mVar3.d(), str, new com.ugreen.common.dbmigr.e(14));
                }
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "receive connect ok"), new C1689d(25)));
    }

    @ReactMethod
    public final void disconnect(ReadableMap params, Promise promise) {
        He.d dVar;
        Object objM708constructorimpl;
        String deviceUniqueCode;
        kotlin.jvm.internal.h.g(promise, "promise");
        BtConnectParams btConnectParams = params != null ? ParamParsersKt.toBtConnectParams(params) : null;
        String str = "";
        if (btConnectParams != null ? kotlin.jvm.internal.h.b(btConnectParams.isBtConnect(), Boolean.FALSE) : false) {
            com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
            if (mVar != null) {
                String deviceUniqueCode2 = btConnectParams.getDeviceUniqueCode();
                str = deviceUniqueCode2 != null ? deviceUniqueCode2 : "";
                mVar.k = mVar.f29547g;
                mVar.f29550l = mVar.f29548h;
                mVar.f29551m.c(str);
            }
        } else {
            com.ugreen.rnmodule.ear.controller.m mVar2 = this.earConnectionController;
            if (mVar2 != null) {
                if (btConnectParams != null && (deviceUniqueCode = btConnectParams.getDeviceUniqueCode()) != null) {
                    str = deviceUniqueCode;
                }
                x0 x0Var = mVar2.f29546f;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                if (aVar == null || !aVar.f4700l) {
                    x0 x0Var2 = mVar2.f29546f;
                    if (x0Var2 != null) {
                        x0Var2.a(null);
                    }
                    V8.b bVar = J.c.f2842f;
                    if (bVar != null && (dVar = bVar.f5357b) != null) {
                        String address = ((BluetoothDevice) dVar.f2552a).getAddress();
                        kotlin.jvm.internal.h.f(address, "getAddress(...)");
                        J.c.s(address, (String) dVar.f2553b);
                    }
                    mVar2.f(str);
                } else {
                    try {
                        com.ugreen.aiisolate.d dVar2 = com.th3rdwave.safeareacontext.g.f26800g;
                        if (dVar2 != null) {
                            dVar2.a(str);
                        }
                        mVar2.f29552n.c(str);
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
                    } catch (Throwable th) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                    }
                    Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        com.ugreen.rnmodule.ear.controller.m.m("disconnectBle error: " + thM711exceptionOrNullimpl.getMessage());
                    }
                    mVar2.f(str);
                }
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "disconnect ok"), new C1689d(27)));
    }

    @ReactMethod
    public final void disconnectBt(ReadableMap params, Promise promise) {
        String deviceUniqueCode;
        kotlin.jvm.internal.h.g(promise, "promise");
        BtConnectParams btConnectParams = params != null ? ParamParsersKt.toBtConnectParams(params) : null;
        com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
        if (mVar != null) {
            if (btConnectParams == null || (deviceUniqueCode = btConnectParams.getDeviceUniqueCode()) == null) {
                deviceUniqueCode = "";
            }
            String str = p128ja.k.f33531a;
            Context context = mVar.f29542a;
            if (context == null) {
                kotlin.jvm.internal.h.n("appContext");
                throw null;
            }
            p128ja.k.h(context, deviceUniqueCode);
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "disconnectBt ok"), new u(1)));
    }

    @ReactMethod
    public final void getBleConnectionStatus(ReadableMap params, Promise promise) {
        String string;
        BluetoothConnectionState bluetoothConnectionState;
        String str;
        kotlin.jvm.internal.h.g(promise, "promise");
        String str2 = "";
        if (params == null || (string = params.getString("deviceUniqueCode")) == null) {
            string = "";
        }
        com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
        if (mVar == null) {
            promise.reject("EAR_CONNECTION_CONTROLLER_NULL", "earConnectionController is null");
            return;
        }
        if (kotlin.jvm.internal.h.b(mVar.f29550l, mVar.j)) {
            getBleConnectionStatus$lambda$19$lambda$18(promise, mVar.f29551m.d(string) ? BluetoothConnectionState.CONNECTED : BluetoothConnectionState.DISCONNECTED);
            return;
        }
        BluetoothConnectionState bluetoothConnectionState2 = BluetoothConnectionState.DISCONNECTED;
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        if (aVar == null || !aVar.f4700l) {
            if (aVar == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar2 != null && (str = aVar2.f4701m) != null) {
                str2 = str;
            }
            bluetoothConnectionState = com.ugreen.rnmodule.ear.controller.m.i(string, str2) ? BluetoothConnectionState.CONNECTED : BluetoothConnectionState.DISCONNECTED;
        } else {
            bluetoothConnectionState = mVar.h(string) ? BluetoothConnectionState.CONNECTED : BluetoothConnectionState.DISCONNECTED;
        }
        getBleConnectionStatus$lambda$19$lambda$18(promise, bluetoothConnectionState);
    }

    @ReactMethod
    public final void getBtConnectionStatus(ReadableMap params, Promise promise) {
        String string;
        kotlin.jvm.internal.h.g(promise, "promise");
        if (params == null || (string = params.getString("deviceUniqueCode")) == null) {
            string = "";
        }
        if (this.earConnectionController == null) {
            promise.reject("EAR_CONNECTION_CONTROLLER_NULL", "earConnectionController is null");
            return;
        }
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        BluetoothConnectionState bluetoothConnectionStateA = aVar != null ? aVar.a(string) : null;
        if (bluetoothConnectionStateA != null) {
            getBtConnectionStatus$lambda$15$lambda$14(promise, bluetoothConnectionStateA);
        }
    }

    @ReactMethod
    public final void getConnectionStatus(ReadableMap params, Promise promise) {
        String string;
        kotlin.jvm.internal.h.g(promise, "promise");
        if (params == null || (string = params.getString("deviceUniqueCode")) == null) {
            string = "";
        }
        com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
        if (mVar == null) {
            promise.reject("EAR_CONNECTION_CONTROLLER_NULL", "earConnectionController is null");
        } else {
            mVar.g(string, new s(promise, 0));
        }
    }

    @ReactMethod
    public final void getMtu(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        ParamParsersKt.toBtGetMtuParams(params);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(TmpConstant.PAYLOAD_CODE, 0);
        writableMapCreateMap.putString("message", "ok");
        writableMapCreateMap.putMap("data", EarMappersKt.toWritableMap(new MtuData(512)));
        promise.resolve(writableMapCreateMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNBluetoothBridge";
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    @ReactMethod
    public final void getPhoneBluetoothEnable(Promise promise) {
        boolean z10;
        kotlin.jvm.internal.h.g(promise, "promise");
        com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
        if (mVar != null) {
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            if (com.th3rdwave.safeareacontext.g.f26796b != null) {
                Context context = mVar.f29542a;
                if (context == null) {
                    kotlin.jvm.internal.h.n("appContext");
                    throw null;
                }
                String str = p128ja.k.f33531a;
                z10 = p128ja.k.o(context);
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(new PhoneBluetoothEnableData(z10), 0, "getPhoneBluetoothEnable ok"), new C1689d(23)));
    }

    @ReactMethod
    public final void getPhoneBluetoothName(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
        String str = null;
        if (mVar != null) {
            String str2 = p128ja.k.f33531a;
            Context context = mVar.f29542a;
            if (context == null) {
                kotlin.jvm.internal.h.n("appContext");
                throw null;
            }
            String strJ = p128ja.k.j(context);
            str = strJ == null ? "" : strJ;
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(new PhoneBluetoothName(str != null ? str : ""), 0, "getPhoneBluetoothName ok"), new C1689d(28)));
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
        this.isInitListener = false;
        Iterator<T> it = this.timeoutJobs.iterator();
        while (it.hasNext()) {
            ((InterfaceC2117g0) it.next()).a(null);
        }
        this.timeoutJobs.clear();
        this.dataReceivedCallbacks.clear();
        this.connectionStateCallbacks.clear();
        this.deviceDiscoveredCallbacks.clear();
        this.phoneBluetoothEnableCallbacks.clear();
        com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
        if (mVar != null) {
            mVar.f29543b = null;
            x0 x0Var = mVar.f29546f;
            if (x0Var != null) {
                x0Var.a(null);
            }
            mVar.f29546f = null;
            kotlinx.coroutines.D.i(mVar.f29544d, null);
            kotlinx.coroutines.D.i(mVar.f29545e, null);
            Qd.m mVar2 = mVar.f29551m;
            mVar2.c = null;
            mVar2.f4348b = false;
            Qd.m mVar3 = mVar.f29552n;
            mVar3.c = null;
            mVar3.f4348b = false;
            S9.a aVarY = com.th3rdwave.safeareacontext.g.y();
            if (aVarY != null) {
                aVarY.f4697g = null;
            }
            S9.a aVarY2 = com.th3rdwave.safeareacontext.g.y();
            if (aVarY2 != null) {
                aVarY2.f4696f = null;
            }
            S9.a aVarY3 = com.th3rdwave.safeareacontext.g.y();
            if (aVarY3 != null) {
                aVarY3.f4694d = null;
            }
            S9.a aVarY4 = com.th3rdwave.safeareacontext.g.y();
            if (aVarY4 != null) {
                aVarY4.c = null;
            }
            S9.a aVarY5 = com.th3rdwave.safeareacontext.g.y();
            if (aVarY5 != null) {
                aVarY5.f4698h = null;
            }
            S9.a aVarY6 = com.th3rdwave.safeareacontext.g.y();
            if (aVarY6 != null) {
                aVarY6.f4695e = null;
            }
        }
        this.earConnectionController = null;
        V9.c cVar = this.scannerManager;
        if (cVar != null) {
            cVar.a();
            cVar.f5371d = null;
            cVar.f5369a = null;
        }
        this.scannerManager = null;
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleResume() {
        super.onModuleResume();
        initListener();
    }

    @ReactMethod
    public final void registerConnectionState(Callback callback) {
        kotlin.jvm.internal.h.g(callback, "callback");
    }

    @ReactMethod
    public final void registerDataReceived(Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        showLog("UGRNBluetoothBridge", "注册数据回调监听...");
        promise.reject("NOT_IMPLEMENTED", "registerDataReceived: 待实现");
    }

    @ReactMethod
    public final void registerDeviceDiscoveredListener(Callback callback) {
        kotlin.jvm.internal.h.g(callback, "callback");
        this.deviceDiscoveredCallbacks.add(callback);
    }

    @ReactMethod
    public final void registerPhoneBluetoothEnableChanged(Callback callback) {
        kotlin.jvm.internal.h.g(callback, "callback");
        this.phoneBluetoothEnableCallbacks.add(callback);
    }

    @ReactMethod
    public final void sendHexData(ReadableMap params, Promise promise) {
        String data;
        String deviceUniqueCode;
        String str;
        Object objM708constructorimpl;
        Boolean boolIsBtConnect;
        kotlin.jvm.internal.h.g(promise, "promise");
        SendDataParams sendDataParams = params != null ? ParamParsersKt.toSendDataParams(params) : null;
        boolean zBooleanValue = (sendDataParams == null || (boolIsBtConnect = sendDataParams.isBtConnect()) == null) ? true : boolIsBtConnect.booleanValue();
        String str2 = "";
        if (sendDataParams == null || (data = sendDataParams.getData()) == null) {
            data = "";
        }
        if (sendDataParams == null || (deviceUniqueCode = sendDataParams.getDeviceUniqueCode()) == null) {
            deviceUniqueCode = "";
        }
        showLog("UGRNBluetoothBridge", "发送 ble 数据 data: ".concat(data));
        if (zBooleanValue) {
            com.ugreen.rnmodule.ear.controller.m mVar = this.earConnectionController;
            if (mVar != null) {
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                if (aVar == null || !aVar.f4700l) {
                    if (aVar == null) {
                        try {
                            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                        } catch (Throwable th) {
                            Result.m708constructorimpl(kotlin.f.a(th));
                        }
                    }
                    S9.a aVar2 = com.th3rdwave.safeareacontext.g.f26796b;
                    if (aVar2 != null && (str = aVar2.f4701m) != null) {
                        str2 = str;
                    }
                    int length = data.length() / 2;
                    byte[] bArr = new byte[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        int i10 = i3 * 2;
                        String strSubstring = data.substring(i10, i10 + 2);
                        kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
                        F0.a.l(16);
                        int i11 = Integer.parseInt(strSubstring, 16);
                        if (i11 >= 128) {
                            i11 -= 256;
                        }
                        bArr[i3] = (byte) i11;
                    }
                    Result.m708constructorimpl(Boolean.valueOf(J.c.h0(deviceUniqueCode, str2, bArr)));
                } else {
                    try {
                        mVar.f29552n.j(deviceUniqueCode, data, mVar.k, mVar.f29550l);
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
                    } catch (Throwable th2) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th2));
                    }
                    Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        com.ugreen.rnmodule.ear.controller.m.m("writeBle error: " + thM711exceptionOrNullimpl.getMessage());
                    }
                }
            }
        } else {
            com.ugreen.rnmodule.ear.controller.m mVar2 = this.earConnectionController;
            if (mVar2 != null) {
                com.ugreen.rnmodule.ear.controller.m.m("writeSalverBle data: ".concat(data));
                mVar2.f29551m.j(deviceUniqueCode, data, mVar2.k, mVar2.f29550l);
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "sendHexData ok"), new C1689d(26)));
    }

    @ReactMethod
    public final void startScan(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        String string = params.getString("deviceType");
        if (string == null) {
            string = "";
        }
        showLog("UGRNBluetoothBridge", "startScan 开始扫描蓝牙设备, deviceType=".concat(string));
        if (this.scannerManager == null) {
            this.scannerManager = new V9.c();
        }
        V9.c cVar = this.scannerManager;
        if (cVar != null) {
            cVar.f5371d = new w(this);
        }
        int i3 = 0;
        if (cVar != null) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            if (cVar.c) {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.w("BtScannerManager", "扫描进行中，先停止当前扫描");
                cVar.a();
            }
            Object systemService = reactApplicationContext.getSystemService("bluetooth");
            BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
            BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
            if (adapter == null || !adapter.isEnabled()) {
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.e("BtScannerManager", "蓝牙不可用或未开启");
            } else {
                BluetoothLeScanner bluetoothLeScanner = adapter.getBluetoothLeScanner();
                cVar.f5369a = bluetoothLeScanner;
                if (bluetoothLeScanner == null) {
                    boolean z12 = com.ugreen.common.l.f27667a;
                    Log.e("BtScannerManager", "BluetoothLeScanner 不可用");
                } else {
                    cVar.f5370b = new V9.b(cVar, i3);
                    ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(2).build();
                    try {
                        BluetoothLeScanner bluetoothLeScanner2 = cVar.f5369a;
                        if (bluetoothLeScanner2 != null) {
                            bluetoothLeScanner2.startScan((List<ScanFilter>) null, scanSettingsBuild, cVar.f5370b);
                        }
                        cVar.c = true;
                        boolean z13 = com.ugreen.common.l.f27667a;
                        Log.i("BtScannerManager", "BLE 扫描已启动, deviceType=".concat(string));
                        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "startScan ok"), new C1689d(29)));
                        return;
                    } catch (Exception e10) {
                        boolean z14 = com.ugreen.common.l.f27667a;
                        AbstractC1141j.z("启动扫描失败: ", e10.getMessage(), "BtScannerManager");
                        cVar.c = false;
                    }
                }
            }
        }
        promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "蓝牙不可用或扫描启动失败"), new u(i3)));
    }

    @ReactMethod
    public final void stopScan(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(params, "params");
        kotlin.jvm.internal.h.g(promise, "promise");
        String string = params.getString("deviceType");
        if (string == null) {
            string = "";
        }
        showLog("UGRNBluetoothBridge", "stopScan 停止扫描蓝牙设备, deviceType=".concat(string));
        V9.c cVar = this.scannerManager;
        if (cVar != null ? cVar.a() : true) {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, 0, "stopScan ok"), new u(2)));
        } else {
            promise.resolve(EarMappersKt.toWritableMap(new StandardResponse(null, -1, "停止扫描失败"), new C1689d(24)));
        }
    }

    @ReactMethod
    public final void unRegisterPhoneBluetoothEnableChanged(Callback callback) {
        if (callback != null) {
            this.phoneBluetoothEnableCallbacks.remove(callback);
        } else {
            this.phoneBluetoothEnableCallbacks.clear();
        }
    }

    @ReactMethod
    public final void unpair(ReadableMap params, Promise promise) {
        String string;
        kotlin.jvm.internal.h.g(promise, "promise");
        if (params == null || (string = params.getString("deviceUniqueCode")) == null) {
            string = "";
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("success", true);
        writableMapCreateMap.putString("deviceUniqueCode", string);
        writableMapCreateMap.putString("deviceName", "");
        promise.resolve(writableMapCreateMap);
    }

    @ReactMethod
    public final void unregisterConnectionState(Callback callback) {
        if (callback != null) {
            this.connectionStateCallbacks.remove(callback);
        } else {
            this.connectionStateCallbacks.clear();
        }
    }

    @ReactMethod
    public final void unregisterDataReceived(Callback callback) {
        if (callback != null) {
            this.dataReceivedCallbacks.remove(callback);
        } else {
            this.dataReceivedCallbacks.clear();
        }
    }

    @ReactMethod
    public final void unregisterDeviceDiscoveredListener(Callback callback) {
        if (callback != null) {
            this.deviceDiscoveredCallbacks.remove(callback);
        } else {
            this.deviceDiscoveredCallbacks.clear();
        }
    }
}
