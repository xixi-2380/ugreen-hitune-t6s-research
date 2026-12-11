package com.iflytek.sparkchain.core;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class Auth {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f22542h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22544b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f22545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CoreListener f22546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AuthListener f22547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22548g;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Auth f22549a = new Auth();
    }

    static {
        try {
            System.loadLibrary("SparkChain");
        } catch (Exception e10) {
            Log.e("AEE", "loadLibrary:" + e10.toString());
        }
        f22542h = "1.0.0";
    }

    private Auth() {
        this.f22543a = getClass().getSimpleName();
        this.f22544b = -1;
        this.c = -1;
        this.f22546e = null;
        this.f22547f = null;
        this.f22548g = false;
    }

    public static Auth c() {
        return b.f22549a;
    }

    public Context a() {
        return this.f22545d;
    }

    public String b() {
        return getDeviceId(this.f22545d);
    }

    public native String getDeviceId(Context context);

    public native int getOaIdWeightValue();

    public native int getState();

    public native int initAndCheck(Context context, String str, String str2, String str3, int i3, String str4, String str5, boolean z10, boolean z11, int i10, long j, boolean z12, String str6, int i11, String str7, String str8, String str9, String str10, int i12);

    public native int release();

    public native void reset(Context context);

    public void a(int i3, int i10) {
        this.f22544b = i3;
        this.c = i10;
        AuthListener authListener = this.f22547f;
        if (authListener == null && (authListener = this.f22546e) == null) {
            return;
        }
        authListener.onAuthStateChange(ErrType.valueOf(i3), i10);
    }

    public void b(Context context, BaseLibrary.Params params) {
        Log.i(this.f22543a, "require oaid");
        a(context, params);
    }

    public void a(Context context) {
        this.f22545d = context;
        if (context == null) {
            this.f22544b = -1;
            this.c = -1;
        }
    }

    public void a(Context context, BaseLibrary.Params params) {
        this.c = -1;
        int iInitAndCheck = initAndCheck(context, params.getAppId(), params.getApiKey(), params.getApiSecret(), params.getAuthType(), params.getLicenseFile(), params.getWorkDir(), params.isLogOpen(), params.isiLogOpen(), params.getiLogMaxCount(), params.getiLogMaxSize(), params.isRecordOpen(), params.getCustomDeviceId(), params.getAuthInterval(), params.getResDir(), params.getBatchID(), params.getCfgFile(), params.getAbility(), params.getApiType());
        Log.i(this.f22543a, "auth init ret:" + iInitAndCheck);
        a(ErrType.AUTH.getValue(), iInitAndCheck);
        this.f22548g = true;
    }

    public void a(AuthListener authListener) {
        this.f22547f = authListener;
    }

    public void a(CoreListener coreListener) {
        this.f22546e = coreListener;
    }
}
