package com.aliyun.alink.dm.d;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static String f14828A = "{remainTime}";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static String f14829B = "control";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static String f14830C = "reply";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static String f14831D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static String f14832E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static String f14833F = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14834a = "/sys/{productKey}/{deviceName}/thing/config/push";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f14835b = "/sys/{productKey}/{deviceName}/thing/config/get";
    public static String c = "/sys/{productKey}/{deviceName}/thing/deviceinfo/update";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f14836d = "/sys/{productKey}/{deviceName}/thing/deviceinfo/delete";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f14837e = "/sys/{productKey}/{deviceName}/thing/config/log/push";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static String f14838f = "/sys/{productKey}/{deviceName}/thing/config/log/get";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f14839g = "/sys/{productKey}/{deviceName}/thing/config/get";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f14840h = "/sys/{productKey}/{deviceName}/thing/log/post";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f14841i = "/sys/{productKey}/{deviceName}/thing/enable";
    public static String j = "/sys/{productKey}/{deviceName}/thing/disable";
    public static String k = "/sys/{productKey}/{deviceName}/thing/delete";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f14842l = "/shadow/update/{productKey}/{deviceName}";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f14843m = "/shadow/get/{productKey}/{deviceName}";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f14844n = "/sys/{productKey}/{deviceName}/thing/dsltemplate/get";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f14845o = "/sys/{productKey}/{deviceName}/thing/dsltemplate/get_reply";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f14846p = "/sys/{productKey}/{deviceName}/thing/awss/enrollee/match";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f14847q = "thing.awss.enrollee.match";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f14848r = "thing.dsltemplate.get";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f14849s = "/sys/{productKey}/{deviceName}/thing/reset";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static String f14850t = "thing.reset";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static String f14851u = "{id}";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static String f14852v = "{productKey}";
    public static String w = "{deviceName}";
    public static String x = "{mac}";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static String f14853y = "{ip}";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static String f14854z = "{token}";

    static {
        StringBuilder sb2 = new StringBuilder("{\"id\":\"");
        sb2.append(f14851u);
        sb2.append("\",\"version\":\"1.0\",\"method\":\"device.info.notify\",\"params\":{\"awssVer\":{\"smartconfig\":\"2.0\",\"zconfig\":\"2.0\",\"router\":\"2.0\",\"ap\":\"2.0\"},\"productKey\":\"");
        sb2.append(f14852v);
        sb2.append("\",\"deviceName\":\"");
        sb2.append(w);
        sb2.append("\",\"mac\":\"");
        sb2.append(x);
        sb2.append("\",\"ip\":\"");
        sb2.append(f14853y);
        sb2.append("\",\"cipherType\":4,\"token\":\"");
        sb2.append(f14854z);
        sb2.append("\",\"remainTime\":");
        f14831D = d1.p(f14828A, ",\"type\":0}}", sb2);
        StringBuilder sb3 = new StringBuilder("{\"id\":\"");
        sb3.append(f14851u);
        sb3.append("\",\"code\":\"200\",\"data\":{\"awssVer\":{\"smartconfig\":\"2.0\",\"zconfig\":\"2.0\",\"router\":\"2.0\",\"ap\":\"2.0\"},\"productKey\":\"");
        sb3.append(f14852v);
        sb3.append("\",\"deviceName\":\"");
        sb3.append(w);
        sb3.append("\",\"mac\":\"");
        sb3.append(x);
        sb3.append("\",\"ip\":\"");
        sb3.append(f14853y);
        sb3.append("\",\"cipherType\":4,\"token\":\"");
        sb3.append(f14854z);
        sb3.append("\",\"remainTime\":");
        f14832E = d1.p(f14828A, ",\"type\":0}}", sb3);
        f14833F = "/sys/{productKey}/{deviceName}/device/info/get";
    }
}
