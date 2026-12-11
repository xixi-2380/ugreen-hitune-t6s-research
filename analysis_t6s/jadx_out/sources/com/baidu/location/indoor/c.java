package com.baidu.location.indoor;

import androidx.appcompat.widget.d1;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Arrays;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f16926A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f16927B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f16928C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private int f16929D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private String f16930E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16932b;
    public double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f16933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f16934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f16935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f16937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f16938i;
    public String j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f16939l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f16940m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f16941n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private double f16942o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private double f16943p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f16944q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f16945r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f16946s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f16947t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f16948u = 8;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private double f16949v;
    private boolean w;
    private double x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f16950y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f16951z;

    public enum a {
        UNKNOWN(0),
        NORMAL(1),
        AUTH(2),
        BIG_RECT(4);


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f16956e;

        a(int i3) {
            this.f16956e = i3;
        }

        public int a() {
            return this.f16956e;
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f16958b;
        public String c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f16959d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f16960e;

        public b() {
        }

        public void a(String str) {
            this.f16957a = str;
        }

        public void b(String str) {
            this.f16958b = str;
        }

        public void c(String str) {
            this.c = str;
        }

        public void d(String str) {
            this.f16959d = str;
        }

        public void e(String str) {
            this.f16960e = str;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("OfflineFileInfo{fileUrl='");
            sb2.append(this.f16957a);
            sb2.append("', zipMd5='");
            sb2.append(this.f16958b);
            sb2.append("', modleMd5='");
            sb2.append(this.c);
            sb2.append("', dataMd5='");
            sb2.append(this.f16959d);
            sb2.append("', dictMd5='");
            return d1.p(this.f16960e, "'}", sb2);
        }
    }

    public c(JSONObject jSONObject) {
        String string;
        String[] strArrSplit;
        JSONObject jSONObjectOptJSONObject;
        String string2;
        this.f16944q = 100;
        this.f16945r = "default";
        this.f16946s = "default";
        this.f16947t = "0|0";
        this.f16949v = 1.0d;
        this.w = true;
        this.x = 0.0d;
        this.f16950y = false;
        this.f16951z = false;
        this.f16926A = 2;
        this.f16927B = 0;
        this.f16928C = 0;
        this.f16929D = 0;
        this.f16930E = "";
        if (jSONObject != null) {
            try {
                if (jSONObject.has("rect_type")) {
                    int iOptInt = jSONObject.optInt("rect_type");
                    a aVar = a.AUTH;
                    if ((iOptInt & aVar.a()) == aVar.a()) {
                        this.f16928C = 1;
                    } else {
                        this.f16928C = 0;
                    }
                    a aVar2 = a.BIG_RECT;
                    if ((iOptInt & aVar2.a()) == aVar2.a()) {
                        this.f16929D = 1;
                    } else {
                        this.f16929D = 0;
                    }
                    a aVar3 = a.NORMAL;
                    aVar3.a();
                    aVar3.a();
                }
                if (jSONObject.has("bldg")) {
                    this.f16931a = jSONObject.optString("bldg");
                }
                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                    this.f16932b = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_BID);
                }
                if (jSONObject.has("inout_points")) {
                    this.f16939l = jSONObject.optString("inout_points");
                }
                if (jSONObject.has("off_ble_ver")) {
                    this.f16940m = jSONObject.optString("off_ble_ver");
                }
                if (jSONObject.has("max_scan_num")) {
                    this.f16944q = jSONObject.optInt("max_scan_num");
                }
                if (jSONObject.has("scenario_detector")) {
                    this.f16945r = jSONObject.optString("scenario_detector");
                }
                if (jSONObject.has("passageway_info")) {
                    this.f16946s = jSONObject.optString("passageway_info");
                }
                if (jSONObject.has("offloc_parameter")) {
                    this.f16947t = jSONObject.optString("offloc_parameter");
                }
                if (jSONObject.has(com.quick.qt.analytics.pro.j.f24301Q)) {
                    this.f16936g = jSONObject.getString(com.quick.qt.analytics.pro.j.f24301Q).replace("-", "");
                }
                if (jSONObject.has("uuids") && (string2 = jSONObject.getString("uuids")) != null) {
                    if (string2.contains("|")) {
                        String[] strArrSplit2 = string2.split("\\|");
                        for (int i3 = 0; i3 < strArrSplit2.length; i3++) {
                            strArrSplit2[i3] = strArrSplit2[i3].replace("-", "").toUpperCase();
                        }
                        this.f16937h = strArrSplit2;
                    } else {
                        this.f16937h = new String[]{string2.replace("-", "").toUpperCase()};
                    }
                }
                if (jSONObject.has("support_types")) {
                    this.f16938i = jSONObject.optString("support_types");
                }
                if (jSONObject.has("conf_type")) {
                    this.j = jSONObject.optString("conf_type");
                }
                if (jSONObject.has("offline_data_mode")) {
                    this.f16926A = jSONObject.optInt("offline_data_mode");
                }
                if (jSONObject.has("algo_rects")) {
                    this.f16930E = jSONObject.optString("algo_rects");
                }
                String str = "is_support_off_ble_v2";
                int i10 = this.f16926A;
                String str2 = "indoor_file_info_v2";
                if (i10 == 2) {
                    str = "is_support_off_ble_v2";
                } else if (i10 == 3) {
                    str2 = "indoor_file_info_v3";
                    str = "is_support_off_ble_v3";
                }
                if (jSONObject.has(str)) {
                    this.k = jSONObject.optInt(str);
                }
                if (!jSONObject.has(str2) || (jSONObjectOptJSONObject = jSONObject.optJSONArray(str2).optJSONObject(0)) == null) {
                    this.f16951z = false;
                } else {
                    this.f16941n = new b();
                    this.f16951z = true;
                    if (jSONObjectOptJSONObject.has("file_path")) {
                        this.f16941n.a(jSONObjectOptJSONObject.optString("file_path"));
                    } else {
                        this.f16951z = false;
                    }
                    if (jSONObjectOptJSONObject.has("zip_md5")) {
                        this.f16941n.b(jSONObjectOptJSONObject.optString("zip_md5"));
                    } else {
                        this.f16951z = false;
                    }
                    if (jSONObjectOptJSONObject.has("model_md5")) {
                        this.f16941n.c(jSONObjectOptJSONObject.optString("model_md5"));
                    } else {
                        this.f16951z = false;
                    }
                    if (jSONObjectOptJSONObject.has("data_md5")) {
                        this.f16941n.d(jSONObjectOptJSONObject.optString("data_md5"));
                    } else {
                        this.f16951z = false;
                    }
                    if (jSONObjectOptJSONObject.has("dict_md5")) {
                        this.f16941n.e(jSONObjectOptJSONObject.optString("dict_md5"));
                    } else {
                        this.f16951z = false;
                    }
                }
                if (jSONObject.has("rect") && (string = jSONObject.getString("rect")) != null && string.contains(",") && (strArrSplit = string.split(",")) != null && strArrSplit.length >= 4) {
                    this.c = Double.valueOf(strArrSplit[1]).doubleValue();
                    this.f16934e = Double.valueOf(strArrSplit[0]).doubleValue();
                    this.f16933d = Double.valueOf(strArrSplit[3]).doubleValue();
                    double dDoubleValue = Double.valueOf(strArrSplit[2]).doubleValue();
                    this.f16935f = dDoubleValue;
                    double d10 = this.c;
                    this.f16942o = (this.f16934e + d10) / 2.0d;
                    double d11 = this.f16933d;
                    this.f16943p = (dDoubleValue + d11) / 2.0d;
                    double[] dArrCoorEncrypt = Jni.coorEncrypt(d10, d11, BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    this.c = dArrCoorEncrypt[0];
                    this.f16933d = dArrCoorEncrypt[1];
                    double[] dArrCoorEncrypt2 = Jni.coorEncrypt(this.f16934e, this.f16935f, BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    this.f16934e = dArrCoorEncrypt2[0];
                    this.f16935f = dArrCoorEncrypt2[1];
                }
                if (jSONObject.has("indoor_log_rate")) {
                    this.f16949v = jSONObject.optDouble("indoor_log_rate");
                    if (new Random().nextDouble() <= this.f16949v) {
                        this.w = true;
                    } else {
                        this.w = false;
                    }
                }
                if (jSONObject.has("sensor_log_rate")) {
                    this.x = jSONObject.optDouble("sensor_log_rate");
                    if (new Random().nextDouble() <= this.x) {
                        this.f16950y = true;
                    } else {
                        this.f16950y = false;
                    }
                }
                if (jSONObject.has("is_support_poi_data")) {
                    this.f16927B = jSONObject.optInt("is_support_poi_data");
                }
            } catch (Exception unused) {
            }
        }
    }

    public int a() {
        return this.f16944q;
    }

    public String[] b() {
        return this.f16937h;
    }

    public int c() {
        return this.f16929D;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BlePdrEffectArea{bldg='");
        sb2.append(this.f16931a);
        sb2.append("', bid='");
        sb2.append(this.f16932b);
        sb2.append("', lon0=");
        sb2.append(this.c);
        sb2.append(", lat0=");
        sb2.append(this.f16933d);
        sb2.append(", lon1=");
        sb2.append(this.f16934e);
        sb2.append(", lat1=");
        sb2.append(this.f16935f);
        sb2.append(", uuid='");
        sb2.append(this.f16936g);
        sb2.append("', uuids=");
        sb2.append(Arrays.toString(this.f16937h));
        sb2.append(", supportTypes='");
        sb2.append(this.f16938i);
        sb2.append("', confType='");
        sb2.append(this.j);
        sb2.append("', isSupportOffBle=");
        sb2.append(this.k);
        sb2.append(", inoutPoints='");
        sb2.append(this.f16939l);
        sb2.append("', offBleVer='");
        sb2.append(this.f16940m);
        sb2.append("', offline_data_mode=");
        sb2.append(this.f16926A);
        sb2.append(", offlineFileInfo=");
        sb2.append(this.f16941n);
        sb2.append(", middlelon=");
        sb2.append(this.f16942o);
        sb2.append(", middlelat=");
        sb2.append(this.f16943p);
        sb2.append(", bleNumlimit=");
        sb2.append(this.f16944q);
        sb2.append(", conf='");
        sb2.append(this.f16945r);
        sb2.append("', passageWayInfo='");
        sb2.append(this.f16946s);
        sb2.append("', offLocParameter='");
        sb2.append(this.f16947t);
        sb2.append("', mThrYaw=");
        sb2.append(this.f16948u);
        sb2.append(", mIndoorLogRate=");
        sb2.append(this.f16949v);
        sb2.append(", isIndoorLogReport=");
        sb2.append(this.w);
        sb2.append(", mIndoorSensorLogRate=");
        sb2.append(this.x);
        sb2.append(", isIndoorSensorLogReport=");
        sb2.append(this.f16950y);
        sb2.append(", isOfflineServerDataValid=");
        sb2.append(this.f16951z);
        sb2.append(", isNeedCompanyAuth=");
        sb2.append(this.f16928C);
        sb2.append(", isBigRect=");
        sb2.append(this.f16929D);
        sb2.append(", isSupportPoiData=");
        sb2.append(this.f16927B);
        sb2.append(", algoRects=");
        return androidx.compose.foundation.text.o.t(sb2, this.f16930E, '}');
    }
}
