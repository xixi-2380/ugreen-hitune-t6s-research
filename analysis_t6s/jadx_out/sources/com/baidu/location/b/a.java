package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f16129u = "BDLocConfigManager";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f16130A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f16131B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private String f16132C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16134b;
    public double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f16137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16140i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double[] f16142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f16148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f16149t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SharedPreferences f16150v;
    private long w;
    private String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private C0083a f16151y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f16152z;

    /* JADX INFO: renamed from: com.baidu.location.b.a$a, reason: collision with other inner class name */
    public class C0083a extends com.baidu.location.e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f16153a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f16154b = false;

        public C0083a() {
            this.k = new HashMap();
        }

        public void a(String str) {
            if (this.f16154b) {
                return;
            }
            this.f16154b = true;
            this.f16153a = str;
            e(com.baidu.location.e.d.f16818d);
        }

        @Override // com.baidu.location.e.g
        public void b() {
            this.f16843i = 2;
            String strEncode = Jni.encode(this.f16153a);
            this.f16153a = null;
            this.k.put("qt", "conf");
            this.k.put(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ, strEncode);
        }

        @Override // com.baidu.location.e.g
        public void a(boolean z10) {
            if (z10 && this.j != null) {
                try {
                    new JSONObject(this.j);
                    if (a.this.f16150v != null) {
                        SharedPreferences.Editor editorEdit = a.this.f16150v.edit();
                        editorEdit.putString(a.f16129u + "_newConfig", Base64.encodeToString(com.baidu.location.e.o.a(this.j.getBytes()), 0));
                        editorEdit.apply();
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            Map<String, Object> map = this.k;
            if (map != null) {
                map.clear();
            }
            this.f16154b = false;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16155a = new a();
    }

    private a() {
        this.f16150v = null;
        this.f16133a = false;
        this.f16134b = 16;
        this.w = 300L;
        this.c = 0.75d;
        this.f16135d = 0;
        this.f16136e = 1;
        this.f16137f = -0.10000000149011612d;
        this.f16138g = 0;
        this.f16139h = 1;
        this.f16140i = 1;
        this.j = 10;
        this.k = 3;
        this.f16141l = 40;
        this.f16143n = 1;
        this.f16144o = 0;
        this.f16145p = 1;
        this.f16146q = 1;
        this.f16147r = 0;
        this.f16148s = 0.2f;
        this.f16149t = 0.8f;
        this.x = null;
        this.f16151y = null;
        this.f16152z = false;
        this.f16130A = null;
        this.f16131B = null;
        this.f16132C = null;
    }

    private String c() {
        StringBuilder sb2 = new StringBuilder("v9.401|");
        sb2.append(this.f16131B);
        sb2.append("|");
        String str = Build.MODEL;
        sb2.append(str);
        sb2.append("&cu=");
        return androidx.compose.foundation.text.o.u(sb2, this.f16131B, "&mb=", str);
    }

    public static a a() {
        return b.f16155a;
    }

    public synchronized void a(double d10, double d11, String str) {
        SharedPreferences sharedPreferences;
        try {
            if (this.f16132C == null && str != null) {
                try {
                    if (str.equals("bd09") || str.equals("wgs84mc")) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(d11, d10, BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        double d12 = dArrCoorEncrypt[1];
                        double d13 = dArrCoorEncrypt[0];
                        d10 = d12;
                        d11 = d13;
                    }
                    String str2 = String.format(Locale.US, "%.5f|%.5f", Double.valueOf(d11), Double.valueOf(d10));
                    this.f16132C = str2;
                    String strEncodeToString = Base64.encodeToString(str2.getBytes("UTF-8"), 0);
                    if (strEncodeToString != null && (sharedPreferences = this.f16150v) != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(f16129u + "_loc", strEncodeToString);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                    this.f16132C = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(Context context, LocationClientOption locationClientOption, String str) {
        try {
            if (!this.f16152z && context != null) {
                this.f16152z = true;
                if (locationClientOption == null) {
                    locationClientOption = new LocationClientOption();
                }
                this.f16130A = context.getPackageName();
                try {
                    this.f16131B = LBSAuthManager.getInstance(context).getCUID();
                } catch (Throwable unused) {
                    this.f16131B = null;
                }
                if (this.f16150v == null) {
                    this.f16150v = context.getSharedPreferences(f16129u + "BDLocConfig", 0);
                }
                SharedPreferences sharedPreferences = this.f16150v;
                if (sharedPreferences != null) {
                    long j = sharedPreferences.getLong(f16129u + "_lastCheckTime", 0L);
                    String string = this.f16150v.getString(f16129u + "_config", "");
                    String string2 = this.f16150v.getString(f16129u + "_newConfig", "");
                    if (!TextUtils.isEmpty(string2)) {
                        a(new String(com.baidu.location.e.o.b(Base64.decode(string2, 0))));
                    } else if (!TextUtils.isEmpty(string)) {
                        a(string);
                        SharedPreferences.Editor editorEdit = this.f16150v.edit();
                        editorEdit.remove(f16129u + "_config");
                        editorEdit.apply();
                    }
                    if (Math.abs((System.currentTimeMillis() / 1000) - j) > this.w) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences.Editor editorEdit2 = this.f16150v.edit();
                        editorEdit2.putLong(f16129u + "_lastCheckTime", jCurrentTimeMillis);
                        editorEdit2.apply();
                        a(locationClientOption);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(LocationClientOption locationClientOption) throws Throwable {
        StringBuilder sb2 = new StringBuilder("&ver=");
        sb2.append(com.baidu.location.e.o.x);
        sb2.append("&usr=");
        sb2.append(c());
        sb2.append("&app=");
        sb2.append(this.f16130A);
        sb2.append("&prod=");
        String strP = d1.p(locationClientOption.prodName, "&newwf=1", sb2);
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 6) {
            strSubstring = strSubstring.substring(0, 6);
        }
        String strO = androidx.compose.foundation.text.o.o(strP, "&sv=", strSubstring);
        String strC = com.baidu.location.e.o.c("ro.miui.ui.version.name");
        if (!TextUtils.isEmpty(strC)) {
            strO = androidx.compose.foundation.text.o.o(strO, "&miui=", strC);
        }
        String strJ = com.baidu.location.e.o.j();
        if (!TextUtils.isEmpty(strJ)) {
            strO = androidx.compose.foundation.text.o.o(strO, "&mtk=", strJ);
        }
        String string = this.f16150v.getString(f16129u + "_loc", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                strO = strO + "&loc=" + new String(Base64.decode(string, 0), "UTF-8");
            } catch (Exception unused) {
            }
        }
        if (this.f16151y == null) {
            this.f16151y = new C0083a();
        }
        this.f16151y.a(strO);
    }

    private void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("is_check_Per") && jSONObject.getInt("is_check_Per") > 0) {
                this.f16133a = true;
            }
            if (jSONObject.has("wfnum")) {
                this.f16134b = jSONObject.getInt("wfnum");
            }
            if (jSONObject.has("freq")) {
                this.w = jSONObject.getLong("freq");
            }
            if (jSONObject.has("wfsm")) {
                this.c = jSONObject.getDouble("wfsm");
            }
            if (jSONObject.has("idmoc")) {
                this.f16135d = jSONObject.getInt("idmoc");
            }
            if (jSONObject.has("gnmcrm")) {
                this.f16137f = jSONObject.getDouble("gnmcrm");
            }
            if (jSONObject.has("gnmcon")) {
                this.f16138g = jSONObject.getInt("gnmcon");
            }
            if (jSONObject.has("lpcs")) {
                this.f16136e = jSONObject.getInt("lpcs");
            }
            if (jSONObject.has("iupl")) {
                this.f16139h = jSONObject.getInt("iupl");
            }
            if (jSONObject.has("opetco")) {
                this.f16140i = jSONObject.getInt("opetco");
            }
            if (jSONObject.has(LinkFormat.CONTENT_TYPE)) {
                this.j = jSONObject.getInt(LinkFormat.CONTENT_TYPE);
            }
            if (jSONObject.has("suci")) {
                this.k = jSONObject.getInt("suci");
            }
            if (jSONObject.has("smn")) {
                this.f16141l = jSONObject.getInt("smn");
            }
            if (jSONObject.has("bcar")) {
                a(jSONObject);
            }
            if (jSONObject.has("ums")) {
                this.f16143n = jSONObject.getInt("ums");
            }
            if (jSONObject.has("hpdts")) {
                this.f16144o = jSONObject.getInt("hpdts");
            }
            if (jSONObject.has("oldts")) {
                this.f16145p = jSONObject.getInt("oldts");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.f16146q = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.f16147r = jSONObject.optInt("new_loc_cache_switch");
            }
            if (jSONObject.has("nc_same_rate")) {
                this.f16148s = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.f16149t = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            this.x = str;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void a(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            double[] dArr = this.f16142m;
            if (dArr != null && dArr.length > 0) {
                this.f16142m = null;
            }
            try {
                if (!jSONObject.has("bcar") || (jSONArray = jSONObject.getJSONArray("bcar")) == null || jSONArray.length() <= 0) {
                    return;
                }
                if (this.f16142m == null) {
                    this.f16142m = new double[jSONArray.length() * 4];
                }
                int i3 = 0;
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    this.f16142m[i3] = jSONArray.getJSONObject(i10).getDouble("x1");
                    this.f16142m[i3 + 1] = jSONArray.getJSONObject(i10).getDouble("y1");
                    int i11 = i3 + 3;
                    this.f16142m[i3 + 2] = jSONArray.getJSONObject(i10).getDouble("x2");
                    i3 += 4;
                    this.f16142m[i11] = jSONArray.getJSONObject(i10).getDouble("y2");
                }
            } catch (Exception unused) {
            }
        }
    }
}
