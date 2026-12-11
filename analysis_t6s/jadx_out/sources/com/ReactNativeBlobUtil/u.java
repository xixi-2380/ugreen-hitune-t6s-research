package com.ReactNativeBlobUtil;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.OutputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f14560d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceEventManagerModule.RCTDeviceEventEmitter f14561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14562b = HttpHeaders.Values.BASE64;
    public OutputStream c = null;

    public u(ReactApplicationContext reactApplicationContext) {
        this.f14561a = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
    }

    public final void a(String str, WritableArray writableArray) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", "data");
        writableMapCreateMap.putArray("detail", writableArray);
        writableMapCreateMap.putString("streamId", str);
        this.f14561a.emit("ReactNativeBlobUtilFilesystem", writableMapCreateMap);
    }

    public final void b(String str, String str2, String str3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", str2);
        writableMapCreateMap.putString("detail", str3);
        writableMapCreateMap.putString("streamId", str);
        this.f14561a.emit("ReactNativeBlobUtilFilesystem", writableMapCreateMap);
    }

    public final void c(String str, String str2, String str3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", com.quick.qt.analytics.pro.j.ai);
        writableMapCreateMap.putString(TmpConstant.PAYLOAD_CODE, str2);
        writableMapCreateMap.putString("detail", str3);
        writableMapCreateMap.putString("streamId", str);
        this.f14561a.emit("ReactNativeBlobUtilFilesystem", writableMapCreateMap);
    }
}
