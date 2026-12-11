package com.rnfs;

import C4.u;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Promise f25860b;
    public final /* synthetic */ ReadableMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RNFSManager f25861d;

    public /* synthetic */ e(RNFSManager rNFSManager, int i3, Promise promise, ReadableMap readableMap) {
        this.f25861d = rNFSManager;
        this.f25859a = i3;
        this.f25860b = promise;
        this.c = readableMap;
    }

    public void a(He.b bVar) {
        Exception exc = (Exception) bVar.f2549d;
        Promise promise = this.f25860b;
        if (exc != null) {
            this.f25861d.reject(promise, this.c.getString("toFile"), (Exception) bVar.f2549d);
        } else {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("jobId", this.f25859a);
            writableMapCreateMap.putInt("statusCode", bVar.f2548b);
            writableMapCreateMap.putDouble("bytesWritten", bVar.c);
            promise.resolve(writableMapCreateMap);
        }
    }

    public void b(u uVar) {
        Exception exc = (Exception) uVar.f640e;
        Promise promise = this.f25860b;
        if (exc != null) {
            this.f25861d.reject(promise, this.c.getString("toUrl"), (Exception) uVar.f640e);
        } else {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("jobId", this.f25859a);
            writableMapCreateMap.putInt("statusCode", uVar.c);
            writableMapCreateMap.putMap("headers", (WritableMap) uVar.f638b);
            writableMapCreateMap.putString("body", (String) uVar.f639d);
            promise.resolve(writableMapCreateMap);
        }
    }
}
