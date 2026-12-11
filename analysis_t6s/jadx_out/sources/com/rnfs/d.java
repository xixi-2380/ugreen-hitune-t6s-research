package com.rnfs;

import com.facebook.react.bridge.Promise;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Promise f25857b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RNFSManager f25858d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(RNFSManager rNFSManager, Promise promise, String str) {
        super(rNFSManager);
        this.f25858d = rNFSManager;
        this.f25857b = promise;
        this.c = str;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Exception exc = (Exception) obj;
        Promise promise = this.f25857b;
        if (exc == null) {
            promise.resolve(null);
        } else {
            exc.printStackTrace();
            this.f25858d.reject(promise, this.c, exc);
        }
    }
}
