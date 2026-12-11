package com.quick.qt.analytics.autotrack;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f23749a = "$ap";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f23750b = "$id";
    public static final String c = "$track_type";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f23751d = "$event_type_id";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f23752e = "$element_id";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f23753f = "$element_type";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f23754g = "$element_content";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f23755h = "$element_position";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f23756i = "$element_selector";
    public static final String j = "$element_path";
    public static final String k = "$element_name";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f23757l = "$element_class_name";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f23758m = "$screen_name";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f23759n = "$ref_screen_name";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f23760o = "$url";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f23761p = "$ref_url";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f23762q = "$title";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f23763r = "$$item_reused_id";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f23764s = "2101";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f23765t = "2201";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Map<String, String> f23766u;

    static {
        HashMap map = new HashMap();
        f23766u = map;
        map.put(f23749a, com.quick.qt.analytics.pro.j.aq);
        f23766u.put(f23750b, "id");
        f23766u.put(c, "track_type");
        f23766u.put(f23751d, com.quick.qt.analytics.pro.j.ar);
        f23766u.put(f23752e, com.quick.qt.analytics.pro.j.as);
        f23766u.put(f23753f, com.quick.qt.analytics.pro.j.f24297M);
        f23766u.put(f23754g, com.quick.qt.analytics.pro.j.at);
        f23766u.put(f23755h, "element_position");
        f23766u.put(f23756i, com.quick.qt.analytics.pro.j.aw);
        f23766u.put(j, com.quick.qt.analytics.pro.j.av);
        f23766u.put(k, com.quick.qt.analytics.pro.j.ax);
        f23766u.put(f23757l, com.quick.qt.analytics.pro.j.au);
        f23766u.put(f23758m, "page_name");
        f23766u.put(f23759n, com.quick.qt.analytics.pro.j.f24291G);
        f23766u.put(f23760o, "url");
        f23766u.put(f23761p, com.quick.qt.analytics.pro.j.f24293I);
        f23766u.put(f23762q, com.quick.qt.analytics.pro.j.f24296L);
    }

    public static String a(String str) {
        return f23766u.containsKey(str) ? f23766u.get(str) : str;
    }
}
