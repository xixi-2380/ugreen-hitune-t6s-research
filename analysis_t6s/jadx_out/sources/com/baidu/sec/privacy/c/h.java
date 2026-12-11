package com.baidu.sec.privacy.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile h f19146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f19147b;

    public h(Context context) {
        f19147b = context;
    }

    public static h a(Context context) {
        if (f19146a == null) {
            synchronized (h.class) {
                f19146a = new h(context);
            }
        }
        return f19146a;
    }

    @SuppressLint({"MissingPermission"})
    public NetworkInfo a() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) f19147b.getSystemService("connectivity");
            if (com.baidu.sec.privacy.d.g.a(f19147b, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return connectivityManager.getActiveNetworkInfo();
            }
            return null;
        } catch (Throwable th) {
            com.baidu.sec.privacy.d.c.a(th);
            return null;
        }
    }
}
