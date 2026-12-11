package com.baidu.mapapi.utils;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
final class d implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (b.x != null) {
            b.x.interrupt();
        }
        Log.d(b.c, "onServiceConnected " + componentName);
        try {
            if (b.f17959d != null) {
                com.baidu.mapframework.open.aidl.a unused = b.f17959d = null;
            }
            com.baidu.mapframework.open.aidl.a unused2 = b.f17959d = com.baidu.mapframework.open.aidl.a.AbstractBinderC0094a.a(iBinder);
            b.f17959d.a(new e(this));
        } catch (RemoteException e10) {
            Log.d(b.c, "getComOpenClient ", e10);
            if (b.f17959d != null) {
                com.baidu.mapframework.open.aidl.a unused3 = b.f17959d = null;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.d(b.c, "onServiceDisconnected " + componentName);
        if (b.f17959d != null) {
            com.baidu.mapframework.open.aidl.a unused = b.f17959d = null;
            boolean unused2 = b.w = false;
        }
    }
}
