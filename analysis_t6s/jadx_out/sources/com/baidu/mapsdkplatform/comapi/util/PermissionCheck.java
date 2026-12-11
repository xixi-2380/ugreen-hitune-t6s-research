package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.mshield.x6.EngineImpl;
import com.quick.qt.analytics.pro.az;
import java.util.Hashtable;
import org.json.JSONException;
import org.json.JSONObject;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PermissionCheck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f18300a = 200;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f18301b = 202;
    public static int c = 252;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f18302d = "PermissionCheck";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Context f18303e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f18304f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Hashtable<String, String> f18305g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static LBSAuthManager f18306h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static LBSAuthManagerListener f18307i = null;
    private static c j = null;
    private static int k = 601;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f18308l = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a implements LBSAuthManagerListener {
        private a() {
        }

        @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
        public void onAuthResult(int i3, String str) {
            if (str == null) {
                Log.e(PermissionCheck.f18302d, "The result is null");
                B.i(PermissionCheck.permissionCheck(), "onAuthResult try permissionCheck result is: ", PermissionCheck.f18302d);
                return;
            }
            b bVar = new b();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    bVar.f18309a = jSONObject.optInt("status");
                }
                if (jSONObject.has("appid")) {
                    bVar.c = jSONObject.optString("appid");
                }
                if (jSONObject.has("uid")) {
                    bVar.f18310b = jSONObject.optString("uid");
                }
                if (jSONObject.has("message")) {
                    bVar.f18311d = jSONObject.optString("message");
                }
                if (jSONObject.has("token")) {
                    bVar.f18312e = jSONObject.optString("token");
                }
                if (jSONObject.has("ak_permission")) {
                    bVar.f18313f = jSONObject.optInt("ak_permission");
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            int unused = PermissionCheck.k = bVar.f18309a;
            if (PermissionCheck.j == null || !PermissionCheck.f18308l) {
                return;
            }
            PermissionCheck.j.a(bVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18309a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f18310b = "-1";
        public String c = "-1";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f18311d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f18312e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f18313f;

        public String toString() {
            return String.format("=============================================\n----------------- 鉴权错误信息 ------------\nsha1;package:%s\nkey:%s\nerrorcode: %d uid: %s appid %s msg: %s\n请仔细核查 SHA1、package与key申请信息是否对应，key是否删除，平台是否匹配\n=============================================\n", com.baidu.mapsdkplatform.comapi.util.a.a(PermissionCheck.f18303e), PermissionCheck.f18304f, Integer.valueOf(this.f18309a), this.f18310b, this.c, this.f18311d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface c {
        void a(b bVar);
    }

    public static void destory() {
        j = null;
        f18303e = null;
        f18307i = null;
    }

    public static int getPermissionResult() {
        return k;
    }

    public static void init(Context context) {
        ApplicationInfo applicationInfo;
        String string;
        f18303e = context;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(f18303e.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo != null && TextUtils.isEmpty(f18304f)) {
            f18304f = applicationInfo.metaData.getString("com.baidu.lbsapi.API_KEY");
        }
        if (f18305g == null) {
            f18305g = new Hashtable<>();
        }
        if (f18306h == null) {
            f18306h = LBSAuthManager.getInstance(f18303e);
        }
        if (f18307i == null) {
            f18307i = new a();
        }
        try {
            string = context.getPackageManager().getPackageInfo(f18303e.getPackageName(), 0).applicationInfo.loadLabel(f18303e.getPackageManager()).toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            string = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(i.c());
            f18305g.put("mb", jSONObject.optString("mb"));
            f18305g.put(az.x, jSONObject.optString(az.x));
            f18305g.put("sv", jSONObject.optString("sv"));
            f18305g.put("imt", "1");
            f18305g.put("net", jSONObject.optString("net"));
            f18305g.put(az.w, jSONObject.optString(az.w));
            f18305g.put("glr", jSONObject.optString("glr"));
            f18305g.put("glv", jSONObject.optString("glv"));
            f18305g.put("resid", jSONObject.optString("resid"));
            f18305g.put("appid", "-1");
            f18305g.put("ver", "1");
            f18305g.put("screen", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("screen_x")), Integer.valueOf(jSONObject.optInt("screen_y"))));
            f18305g.put("dpi", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("dpi_x")), Integer.valueOf(jSONObject.optInt("dpi_y"))));
            f18305g.put("pcn", jSONObject.optString("pcn"));
            f18305g.put(EngineImpl.KEY_CUID, jSONObject.optString(EngineImpl.KEY_CUID));
            f18305g.put("name", string);
        } catch (Exception unused) {
        }
    }

    public static synchronized int permissionCheck() {
        LBSAuthManager lBSAuthManager = f18306h;
        if (lBSAuthManager != null && f18307i != null && f18303e != null) {
            lBSAuthManager.setKey(f18304f);
            int iAuthenticate = f18306h.authenticate(false, "lbs_androidmapsdk", f18305g, f18307i);
            if (iAuthenticate != 0) {
                Log.e(f18302d, "permission check result is: " + iAuthenticate);
            }
            return iAuthenticate;
        }
        Log.e(f18302d, "The authManager is: " + f18306h + "; the authCallback is: " + f18307i + "; the mContext is: " + f18303e);
        return 0;
    }

    public static void setApiKey(String str) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        f18304f = str;
    }

    public static void setPermissionCheckResultListener(c cVar) {
        j = cVar;
    }

    public static void setPrivacyMode(boolean z10) {
        f18308l = z10;
        if (z10) {
            permissionCheck();
        } else {
            i.a();
        }
    }
}
