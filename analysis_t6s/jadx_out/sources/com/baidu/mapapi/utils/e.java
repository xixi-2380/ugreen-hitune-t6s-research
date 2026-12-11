package com.baidu.mapapi.utils;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.baidu.mapframework.open.aidl.IComOpenClient;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class e extends com.baidu.mapframework.open.aidl.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f17979a;

    public e(d dVar) {
        this.f17979a = dVar;
    }

    @Override // com.baidu.mapframework.open.aidl.b
    public void a(IBinder iBinder) throws RemoteException {
        Log.d(b.c, "onClientReady");
        if (b.f17960e != null) {
            IComOpenClient unused = b.f17960e = null;
        }
        IComOpenClient unused2 = b.f17960e = IComOpenClient.a.a(iBinder);
        if (!b.f17975v) {
            b.a(b.f17957a);
        }
        boolean unused3 = b.f17975v = true;
    }
}
