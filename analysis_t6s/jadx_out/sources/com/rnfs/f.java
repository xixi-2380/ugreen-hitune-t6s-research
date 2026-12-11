package com.rnfs;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RNFSManager f25863b;

    public /* synthetic */ f(RNFSManager rNFSManager, int i3) {
        this.f25863b = rNFSManager;
        this.f25862a = i3;
    }

    public void a(int i3, long j, HashMap map) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry entry : map.entrySet()) {
            writableMapCreateMap.putString((String) entry.getKey(), (String) entry.getValue());
        }
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("jobId", this.f25862a);
        writableMapCreateMap2.putInt("statusCode", i3);
        writableMapCreateMap2.putDouble("contentLength", j);
        writableMapCreateMap2.putMap("headers", writableMapCreateMap);
        RNFSManager rNFSManager = this.f25863b;
        rNFSManager.sendEvent(rNFSManager.getReactApplicationContext(), "DownloadBegin", writableMapCreateMap2);
    }
}
