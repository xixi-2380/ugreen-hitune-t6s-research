package com.quick.qt.analytics.pro;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23976a = "env";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f23977b = "exp";
    public static final String c = "imp";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23978d = "ua";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f23979e = "zc";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f23980f = "id";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f23981g = "zf";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f23982h = "fl";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f23983i = "exid";
    public static final String j = "ucc";
    public static final String k = "ugc";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f23984l = "usi";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f23985m = "uso";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f23986n = "user";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f23987o = "uspi";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f23988p = "dtfn";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f23989q = "qtm";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f23990r = "qts";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f23991s = "sta";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f23992t = "emi";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f23993u = "bl";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f23994v = "wl";
    private static Map<String, String> w;
    private static String x;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ak f23995a = new ak();

        private a() {
        }
    }

    static {
        HashMap map = new HashMap();
        w = map;
        x = "";
        map.put(f23976a, "envelope");
        w.put(f23977b, ".umeng");
        w.put(c, ".imprint");
        w.put(f23978d, "ua.db");
        w.put(f23979e, "umeng_zero_cache.db");
        w.put("id", "umeng_it.cache");
        w.put(f23981g, "umeng_zcfg_flag");
        w.put(f23982h, "qt_first_launch");
        w.put(f23983i, "exid.dat");
        w.put(j, "umeng_common_config");
        w.put(k, "umeng_general_config");
        w.put(f23984l, "um_session_id");
        w.put(f23985m, "umeng_sp_oaid");
        w.put(f23986n, "mobclick_agent_user_");
        w.put(f23987o, "umeng_subprocess_info");
        w.put(f23988p, "delayed_transmission_flag_new");
        w.put(f23989q, "_qtm_");
        w.put(f23990r, "_qtsbp_");
        w.put(f23991s, "stateless");
        w.put(f23992t, ".emitter");
        w.put(f23993u, "ekv_bl");
        w.put(f23994v, "ekv_wl");
    }

    private ak() {
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(x)) {
            if (str.length() <= 3) {
                x = str.concat("_");
                return;
            }
            x = str.substring(0, 3) + "_";
        }
    }

    public String b(String str) {
        if (!w.containsKey(str)) {
            return "";
        }
        String str2 = w.get(str);
        if (!f23977b.equalsIgnoreCase(str) && !c.equalsIgnoreCase(str) && !f23992t.equalsIgnoreCase(str)) {
            return d1.p(x, str2, new StringBuilder());
        }
        return "." + x + str2.substring(1);
    }

    public void a() {
        x = "";
    }

    public static ak b() {
        return a.f23995a;
    }
}
