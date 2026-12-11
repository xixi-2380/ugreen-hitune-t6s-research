package com.ugreen.rnmodule.ear;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.ugreen.rnmodule.communication.BaseRNBridge;
import com.ugreen.rnmodule.ear.model.EarMappersKt;
import com.ugreen.rnmodule.ear.model.StandardResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 /2\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J5\u0010%\u001a\u00020$2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b%\u0010&J5\u0010(\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b(\u0010&J5\u0010)\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b)\u0010&J!\u0010+\u001a\u00020$2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020$H\u0014¢\u0006\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/ugreen/rnmodule/ear/UGRNTrackingModule;", "Lcom/ugreen/rnmodule/communication/BaseRNBridge;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", AUserTrack.UTKEY_EVENT_NAME, "", "", TmpConstant.DEVICE_MODEL_PROPERTIES, "options", "", "reportTrackEvent", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Z", "Lcom/facebook/react/bridge/ReadableMap;", "map", "readableMapToMap", "(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;", "Lcom/facebook/react/bridge/ReadableArray;", TmpConstant.TYPE_VALUE_ARRAY, "", "readableArrayToList", "(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;", "message", "Lcom/facebook/react/bridge/WritableMap;", "successResponse", "(Ljava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "", TmpConstant.PAYLOAD_CODE, "errorResponse", "(ILjava/lang/String;)Lcom/facebook/react/bridge/WritableMap;", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "Lkotlin/m;", "track", "(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", AUserTrack.UTKEY_PAGE_NAME, "trackPageEnter", "trackPageLeave", "params", "notifyConnectionTimeout", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "onModuleCleanup", "()V", "Companion", "com/ugreen/rnmodule/ear/L", "rnmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UGRNTrackingModule extends BaseRNBridge {
    public static final L Companion = new L();
    public static final String MODULE_NAME = "UGRNTrackingModule";
    private static final String TAG = "UGRNTrackingModule";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNTrackingModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.h.g(reactContext, "reactContext");
    }

    private final WritableMap errorResponse(int code, String message) {
        return EarMappersKt.toWritableMap(new StandardResponse(null, code, message), new u(25));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap errorResponse$lambda$3(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    private final List<Object> readableArrayToList(ReadableArray array) {
        Object objValueOf;
        if (array == null) {
            return EmptyList.INSTANCE;
        }
        int size = array.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            switch (M.f29437a[array.getType(i3).ordinal()]) {
                case 1:
                    objValueOf = null;
                    break;
                case 2:
                    objValueOf = Boolean.valueOf(array.getBoolean(i3));
                    break;
                case 3:
                    objValueOf = Double.valueOf(array.getDouble(i3));
                    break;
                case 4:
                    objValueOf = array.getString(i3);
                    break;
                case 5:
                    objValueOf = readableMapToMap(array.getMap(i3));
                    break;
                case 6:
                    objValueOf = readableArrayToList(array.getArray(i3));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(objValueOf);
        }
        return arrayList;
    }

    private final Map<String, Object> readableMapToMap(ReadableMap map) {
        Object objValueOf;
        if (map == null) {
            return kotlin.collections.E.J();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (M.f29437a[map.getType(strNextKey).ordinal()]) {
                case 1:
                    objValueOf = null;
                    break;
                case 2:
                    objValueOf = Boolean.valueOf(map.getBoolean(strNextKey));
                    break;
                case 3:
                    objValueOf = Double.valueOf(map.getDouble(strNextKey));
                    break;
                case 4:
                    objValueOf = map.getString(strNextKey);
                    break;
                case 5:
                    objValueOf = readableMapToMap(map.getMap(strNextKey));
                    break;
                case 6:
                    objValueOf = readableArrayToList(map.getArray(strNextKey));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            linkedHashMap.put(strNextKey, objValueOf);
        }
        return linkedHashMap;
    }

    private final boolean reportTrackEvent(String eventName, Map<String, ? extends Object> properties, Map<String, ? extends Object> options) {
        showLog("UGRNTrackingModule", "track eventName=" + eventName + ", properties=" + properties + ", options=" + options);
        return true;
    }

    private final WritableMap successResponse(String message) {
        return EarMappersKt.toWritableMap(new StandardResponse(null, 0, message), new u(24));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WritableMap successResponse$lambda$2(kotlin.m it) {
        kotlin.jvm.internal.h.g(it, "it");
        return null;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UGRNTrackingModule";
    }

    @ReactMethod
    public final void notifyConnectionTimeout(ReadableMap params, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        Map<String, Object> map = readableMapToMap(params);
        Object obj = map.get("durationMs");
        if ((obj instanceof Number) && ((Number) obj).doubleValue() < 0.0d) {
            promise.resolve(errorResponse(101, "durationMs must be non-negative"));
            return;
        }
        Object obj2 = map.get("connectionChannel");
        if (obj2 == null) {
            obj2 = "ble";
        }
        Map mapO = kotlin.collections.E.O(new Pair("connectionChannel", obj2), new Pair("durationMs", obj), new Pair(AUserTrack.UTKEY_PAGE_NAME, map.get(AUserTrack.UTKEY_PAGE_NAME)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapO.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (reportTrackEvent("connection_timeout", linkedHashMap, kotlin.collections.E.J())) {
            promise.resolve(successResponse("receive notifyConnectionTimeout ok"));
        } else {
            promise.resolve(errorResponse(2, "UGTrackingKit API is missing"));
        }
    }

    @ReactMethod
    public final void track(String eventName, ReadableMap properties, ReadableMap options, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        String string = eventName != null ? kotlin.text.q.l1(eventName).toString() : null;
        if (string == null || string.length() == 0) {
            promise.resolve(errorResponse(100, "eventName is required"));
            return;
        }
        Map<String, Object> map = readableMapToMap(properties);
        reportTrackEvent(string, map, readableMapToMap(options));
        if (map.isEmpty()) {
            LinkedHashMap linkedHashMapS = androidx.media3.common.d.s("default", "default");
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext, "getReactApplicationContext(...)");
            R5.a.q(reactApplicationContext, eventName, linkedHashMapS);
        } else {
            ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
            kotlin.jvm.internal.h.f(reactApplicationContext2, "getReactApplicationContext(...)");
            R5.a.q(reactApplicationContext2, eventName, map);
        }
        promise.resolve(successResponse("receive track ok"));
    }

    @ReactMethod
    public final void trackPageEnter(String pageName, ReadableMap properties, ReadableMap options, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.resolve(errorResponse(2, "trackPageEnter is not implemented"));
    }

    @ReactMethod
    public final void trackPageLeave(String pageName, ReadableMap properties, ReadableMap options, Promise promise) {
        kotlin.jvm.internal.h.g(promise, "promise");
        promise.resolve(errorResponse(2, "trackPageLeave is not implemented"));
    }

    @Override // com.ugreen.rnmodule.communication.BaseRNBridge
    public void onModuleCleanup() {
    }
}
