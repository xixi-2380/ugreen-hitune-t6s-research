package com.baidu.mapsdkplatform.comapi;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.VersionInfo;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObservable;
import com.baidu.mapsdkplatform.comapi.util.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a implements PermissionCheck.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18016a = "a";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f18017e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f18018f = -100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f18019b;
    private NetworkListener c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18020d;

    static {
        NativeLoader.getInstance().loadLibrary("gnustl_shared");
        NativeLoader.getInstance().loadLibrary(VersionInfo.getKitName());
        com.baidu.mapsdkplatform.comjni.tools.a.b();
    }

    private a() {
    }

    public static a a() {
        if (f18017e == null) {
            f18017e = new a();
        }
        return f18017e;
    }

    private void f() {
        NetworkListener networkListener;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        Context context = this.f18019b;
        if (context == null || (networkListener = this.c) == null) {
            return;
        }
        context.registerReceiver(networkListener, intentFilter);
    }

    private void g() {
        Context context;
        NetworkListener networkListener = this.c;
        if (networkListener == null || (context = this.f18019b) == null) {
            return;
        }
        context.unregisterReceiver(networkListener);
    }

    public void b() {
        if (this.f18020d == 0) {
            if (this.f18019b == null) {
                Context cachedContext = JNIInitializer.getCachedContext();
                this.f18019b = cachedContext;
                if (cachedContext == null) {
                    Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                    return;
                }
            }
            this.c = new NetworkListener();
            f();
            SysUpdateObservable.getInstance().updateNetworkInfo(this.f18019b);
        }
        this.f18020d++;
    }

    public boolean c() {
        if (this.f18019b == null) {
            Context cachedContext = JNIInitializer.getCachedContext();
            this.f18019b = cachedContext;
            if (cachedContext == null) {
                Log.e("BDMapSDK", "BDMapSDKException: you have not supplyed the global app context info from SDKInitializer.initialize(Context) function.");
                return false;
            }
        }
        i.b(this.f18019b);
        if (b.c()) {
            PermissionCheck.setPrivacyMode(true);
        } else {
            PermissionCheck.setPrivacyMode(false);
        }
        i.c(this.f18019b);
        com.baidu.mapsdkplatform.comapi.util.c.a().a(this.f18019b);
        i.h();
        PermissionCheck.init(this.f18019b);
        PermissionCheck.setPermissionCheckResultListener(this);
        PermissionCheck.permissionCheck();
        if (b.c()) {
            return true;
        }
        throw new BaiduMapSDKException("not agree privacyMode, please invoke SDKInitializer.setAgreePrivacy(Context, boolean) function");
    }

    public void d() {
        int i3 = this.f18020d - 1;
        this.f18020d = i3;
        if (i3 == 0) {
            g();
            i.b();
        }
    }

    public Context e() {
        if (this.f18019b == null) {
            this.f18019b = JNIInitializer.getCachedContext();
        }
        return this.f18019b;
    }

    public void a(Context context) {
        this.f18019b = context;
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.PermissionCheck.c
    public void a(PermissionCheck.b bVar) {
        if (bVar == null) {
            return;
        }
        if (bVar.f18309a == 0) {
            i.c = bVar.f18312e;
            i.a(bVar.f18310b, bVar.c);
        } else {
            Log.e("baidumapsdk", "Authentication Error\n" + bVar.toString());
        }
        int i3 = bVar.f18309a;
        if (i3 == PermissionCheck.f18301b || i3 == PermissionCheck.f18300a || i3 == PermissionCheck.c) {
            return;
        }
        com.baidu.mapsdkplatform.comapi.util.c.a().a(bVar.f18313f);
    }
}
