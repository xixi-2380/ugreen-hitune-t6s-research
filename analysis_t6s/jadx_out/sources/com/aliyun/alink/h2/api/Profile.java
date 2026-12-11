package com.aliyun.alink.h2.api;

import android.text.TextUtils;
import com.aliyun.alink.h2.b.a;
import com.aliyun.alink.linksdk.alcs.api.utils.AlcsConstUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Profile {
    public static final int DEFAULT_PORT = 443;
    public static final boolean ENABLE_SSL = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14975b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14976d = 30000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14977e = AlcsConstUtils.HEARTBEAT_DEFAULT_TIME;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14978f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14979g = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f14980h = Runtime.getRuntime().availableProcessors() * 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f14981i = 1024;
    private IAuthSign j = null;
    private IAuthCallback k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private URL f14983m = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Map<String, String> f14982l = new HashMap();

    private Profile(String str) {
        this.f14974a = str;
        a();
    }

    private URL a() {
        try {
            URL url = new URL(this.f14974a);
            this.f14983m = url;
            return url;
        } catch (MalformedURLException e10) {
            a.d("Profile", "fail to parse url " + this.f14974a + "," + e10.getMessage());
            this.f14983m = null;
            return null;
        }
    }

    public static Profile getAppKeyProfile(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("appSecret param error.");
        }
        Profile profile = new Profile(str);
        profile.f14982l.put("name", "appkey");
        profile.f14982l.put(Constraint.PARAM_APP_KEY, str2);
        profile.f14982l.put(Constraint.PARAM_APP_SECRET, str3);
        profile.f14978f = true;
        return profile;
    }

    public static Profile getDeviceProfile(String str, String str2, String str3, String str4, String str5) {
        Profile profile = new Profile(str);
        profile.f14982l.put("name", Constraint.AUTH_TYPE_DEVICE_NAME);
        profile.f14982l.put(Constraint.PARAM_PRODUCT_KEY, str2);
        profile.f14982l.put(Constraint.PARAM_DEVICE_NAME, str3);
        profile.f14982l.put(Constraint.PARAM_DEVICE_SECRET, str4);
        profile.f14982l.put(Constraint.PARAM_CLIENT_ID, str5);
        profile.f14978f = false;
        return profile;
    }

    public IAuthCallback getAuthCallback() {
        return this.k;
    }

    public Map<String, String> getAuthParams() {
        return this.f14982l;
    }

    public IAuthSign getAuthSign() {
        return this.j;
    }

    public int getHeartBeatInterval() {
        return this.f14976d;
    }

    public int getHeartBeatTimeOut() {
        return this.f14977e;
    }

    public String getHost() {
        URL url = this.f14983m;
        return url != null ? url.getHost() : this.f14975b;
    }

    public int getPort() {
        URL url = this.f14983m;
        if (url != null) {
            return url.getPort();
        }
        int i3 = this.c;
        return i3 == -1 ? DEFAULT_PORT : i3;
    }

    public static Profile getAppKeyProfile(String str, String str2, IAuthSign iAuthSign) {
        if (iAuthSign != null && !TextUtils.isEmpty(iAuthSign.getSignMethod())) {
            Profile profile = new Profile(str);
            profile.f14982l.put("name", "appkey");
            profile.f14982l.put(Constraint.PARAM_SIGN_METHOD, iAuthSign.getSignMethod());
            profile.f14982l.put(Constraint.PARAM_APP_KEY, str2);
            profile.f14978f = true;
            profile.j = iAuthSign;
            return profile;
        }
        throw new IllegalArgumentException("authSign param error.");
    }

    public static Profile getDeviceProfile(String str, Map<String, String> map, IAuthCallback iAuthCallback) {
        Profile profile = new Profile(str);
        profile.f14982l.putAll(map);
        if (iAuthCallback != null) {
            profile.k = iAuthCallback;
        }
        profile.f14978f = false;
        return profile;
    }
}
