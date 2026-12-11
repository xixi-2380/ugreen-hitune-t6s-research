package com.baidu.location.a;

import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a implements LBSAuthManagerListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f16122b = new Object();
    private static a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16124d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f16125e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f16126f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f16127g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16123a = 0;

    public static a a() {
        a aVar;
        synchronized (f16122b) {
            try {
                if (c == null) {
                    c = new a();
                }
                aVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public static String b(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getPublicKey(context);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static String c(Context context) {
        try {
            return LBSAuthManager.getInstance(context).getMCode();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
    public void onAuthResult(int i3, String str) {
        this.f16124d = i3;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("token") && jSONObject.getString("token") != null) {
                    this.f16127g = jSONObject.getString("token");
                }
                if (!jSONObject.has("ak_permission") || jSONObject.getInt("ak_permission") == 0) {
                    return;
                }
                this.f16123a = jSONObject.getInt("ak_permission");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public void a(Context context) {
        this.f16125e = context;
        LBSAuthManager.getInstance(context).authenticate(false, "lbs_locsdk", null, this);
        this.f16126f = System.currentTimeMillis();
    }

    public boolean b() {
        int i3 = this.f16124d;
        boolean z10 = i3 == 0 || i3 == 602 || i3 == 601 || i3 == -10 || i3 == -11;
        if (this.f16125e != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f16126f;
            if (!z10 ? jCurrentTimeMillis < 0 || jCurrentTimeMillis > OkHttpUtils.DEFAULT_MILLISECONDS : jCurrentTimeMillis > 86400000) {
                LBSAuthManager.getInstance(this.f16125e).authenticate(false, "lbs_locsdk", null, this);
                this.f16126f = System.currentTimeMillis();
                return z10;
            }
        }
        return z10;
    }

    public void a(Context context, String str) {
        LBSAuthManager.getInstance(context).setKey(str);
    }
}
