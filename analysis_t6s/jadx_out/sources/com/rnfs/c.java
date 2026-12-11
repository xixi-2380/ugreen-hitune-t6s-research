package com.rnfs;

import com.facebook.react.bridge.Promise;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f25854b;
    public final /* synthetic */ Promise c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f25855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RNFSManager f25856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(RNFSManager rNFSManager, File file, Promise promise, String str) {
        super(rNFSManager);
        this.f25856e = rNFSManager;
        this.f25854b = file;
        this.c = promise;
        this.f25855d = str;
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        Exception exc = (Exception) obj;
        Promise promise = this.c;
        if (exc == null) {
            this.f25854b.delete();
            promise.resolve(Boolean.TRUE);
        } else {
            exc.printStackTrace();
            this.f25856e.reject(promise, this.f25855d, exc);
        }
    }
}
