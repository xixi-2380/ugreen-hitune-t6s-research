package com.baidu.location.e;

import android.content.Context;
import android.os.Build;
import com.baidu.lbsapi.auth.LBSAuthManager;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f16805e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f16806f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f16807g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f16808h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f16809i = null;
    public static int j = 0;
    public static int k = -2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static long f16810l = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16812b;
    public String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16813d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16814m;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16815a = new b();
    }

    private b() {
        this.f16811a = null;
        this.f16812b = null;
        this.c = null;
        this.f16813d = null;
        this.f16814m = false;
        if (com.baidu.location.f.getServiceContext() != null) {
            a(com.baidu.location.f.getServiceContext());
        }
    }

    public static b a() {
        return a.f16815a;
    }

    public String b() {
        StringBuilder sb2;
        String str;
        if (this.c != null) {
            sb2 = new StringBuilder("v9.401|");
            str = this.c;
        } else {
            sb2 = new StringBuilder("v9.401|");
            str = this.f16811a;
        }
        sb2.append(str);
        sb2.append("|");
        sb2.append(Build.MODEL);
        return sb2.toString();
    }

    public String c() {
        String str;
        StringBuffer stringBuffer = new StringBuffer(200);
        if (this.c != null) {
            stringBuffer.append("&cu=");
            str = this.c;
        } else {
            stringBuffer.append("&im=");
            str = this.f16811a;
        }
        stringBuffer.append(str);
        try {
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
        } catch (Exception unused) {
        }
        stringBuffer.append("&pack=");
        try {
            stringBuffer.append(f16805e);
        } catch (Exception unused2) {
        }
        stringBuffer.append("&sdk=9.401");
        return stringBuffer.toString();
    }

    public String d() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.c == null) {
            stringBuffer.append("&im=");
            str = this.f16811a;
        } else {
            stringBuffer.append("&cu=");
            str = this.c;
        }
        stringBuffer.append(str);
        stringBuffer.append("&sdk=9.401&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&stp=1&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        stringBuffer.append("&prod=");
        stringBuffer.append(f16806f + ":" + f16805e);
        stringBuffer.append(o.f(com.baidu.location.f.getServiceContext()));
        stringBuffer.append("&resid=12");
        return stringBuffer.toString();
    }

    public String a(boolean z10) {
        return a(z10, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    public String a(boolean z10, String str) {
        String strSubstring;
        String str2;
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&sdk=9.401");
        if (z10) {
            if (o.f16894e.equals("all")) {
                stringBuffer.append("&addr=allj2");
            }
            if (o.f16897h) {
                stringBuffer.append("&adtp=n2");
            }
            if (o.f16896g || o.j || o.k || o.f16898i) {
                stringBuffer.append("&sema=");
                if (o.f16896g) {
                    stringBuffer.append("aptag|");
                }
                if (o.f16898i) {
                    stringBuffer.append("aptagd2|");
                }
                if (o.j) {
                    stringBuffer.append("poiregion|");
                }
                if (o.k) {
                    stringBuffer.append("regular");
                }
            }
        }
        if (z10) {
            if (str == null) {
                str = "&coor=gcj02";
            } else {
                stringBuffer.append("&coor=");
            }
            stringBuffer.append(str);
            String strL = com.baidu.location.d.g.l();
            if (strL != null) {
                stringBuffer.append(strL);
            }
        }
        if (this.c != null) {
            stringBuffer.append("&cu=");
            stringBuffer.append(this.c);
            String str3 = this.f16811a;
            str2 = (str3 == null || str3.equals("NULL") || this.c.contains(new StringBuffer(this.f16811a).reverse().toString())) ? "&im=" : "&Aim=";
            if (this.f16812b != null) {
                stringBuffer.append("&snd=");
                stringBuffer.append(this.f16812b);
            }
            if (this.f16813d != null) {
                stringBuffer.append("&Aid=");
                stringBuffer.append(this.f16813d);
            }
            stringBuffer.append("&fw=");
            stringBuffer.append(com.baidu.location.f.getFrameVersion());
            stringBuffer.append("&lt=1&mb=");
            stringBuffer.append(Build.MODEL);
            stringBuffer.append("&resid=12&os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            if (z10) {
                stringBuffer.append("&sv=");
                strSubstring = Build.VERSION.RELEASE;
                if (strSubstring != null && strSubstring.length() > 6) {
                    strSubstring = strSubstring.substring(0, 6);
                }
                stringBuffer.append(strSubstring);
            }
            return stringBuffer.toString();
        }
        stringBuffer.append(str2);
        stringBuffer.append(this.f16811a);
        if (this.f16812b != null) {
            stringBuffer.append("&snd=");
            stringBuffer.append(this.f16812b);
        }
        if (this.f16813d != null) {
            stringBuffer.append("&Aid=");
            stringBuffer.append(this.f16813d);
        }
        stringBuffer.append("&fw=");
        stringBuffer.append(com.baidu.location.f.getFrameVersion());
        stringBuffer.append("&lt=1&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=12&os=A");
        stringBuffer.append(Build.VERSION.SDK_INT);
        if (z10) {
            stringBuffer.append("&sv=");
            strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null) {
                strSubstring = strSubstring.substring(0, 6);
            }
            stringBuffer.append(strSubstring);
        }
        return stringBuffer.toString();
    }

    public void a(Context context) {
        if (context == null || this.f16814m) {
            return;
        }
        try {
            this.c = LBSAuthManager.getInstance(context).getCUID();
        } catch (Exception unused) {
            this.c = null;
        }
        try {
            f16805e = context.getPackageName();
        } catch (Exception unused2) {
            f16805e = null;
        }
        try {
            f16809i = o.g(context);
        } catch (Exception unused3) {
            f16809i = null;
        }
        o.f16901n = "" + this.c;
        this.f16814m = true;
    }

    public void a(String str, String str2) {
        f16806f = str;
        f16805e = str2;
    }
}
