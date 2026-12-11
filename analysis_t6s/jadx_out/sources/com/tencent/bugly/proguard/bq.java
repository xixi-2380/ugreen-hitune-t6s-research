package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bq extends AbstractC1419m {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static byte[] f26636y = {0};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static Map<String, String> f26637z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26638a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26639b = "";
    public String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f26640d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26641e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26642f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26643g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f26644h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f26645i = "";
    public String j = "";
    public Map<String, String> k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f26646l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f26647m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f26648n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f26649o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f26650p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f26651q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f26652r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f26653s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f26654t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f26655u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f26656v = "";
    public String w = "";
    public String x = "";

    static {
        HashMap map = new HashMap();
        f26637z = map;
        map.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26638a, 0);
        c1418l.a(this.f26639b, 1);
        c1418l.a(this.c, 2);
        c1418l.a(this.f26640d, 3);
        String str = this.f26641e;
        if (str != null) {
            c1418l.a(str, 4);
        }
        c1418l.a(this.f26642f, 5);
        c1418l.a(this.f26643g, 6);
        c1418l.a(this.f26644h, 7);
        String str2 = this.f26645i;
        if (str2 != null) {
            c1418l.a(str2, 8);
        }
        String str3 = this.j;
        if (str3 != null) {
            c1418l.a(str3, 9);
        }
        Map<String, String> map = this.k;
        if (map != null) {
            c1418l.a((Map) map, 10);
        }
        String str4 = this.f26646l;
        if (str4 != null) {
            c1418l.a(str4, 11);
        }
        c1418l.a(this.f26647m, 12);
        String str5 = this.f26648n;
        if (str5 != null) {
            c1418l.a(str5, 13);
        }
        String str6 = this.f26649o;
        if (str6 != null) {
            c1418l.a(str6, 14);
        }
        String str7 = this.f26650p;
        if (str7 != null) {
            c1418l.a(str7, 15);
        }
        c1418l.a(this.f26651q, 16);
        String str8 = this.f26652r;
        if (str8 != null) {
            c1418l.a(str8, 17);
        }
        String str9 = this.f26653s;
        if (str9 != null) {
            c1418l.a(str9, 18);
        }
        String str10 = this.f26654t;
        if (str10 != null) {
            c1418l.a(str10, 19);
        }
        String str11 = this.f26655u;
        if (str11 != null) {
            c1418l.a(str11, 20);
        }
        String str12 = this.f26656v;
        if (str12 != null) {
            c1418l.a(str12, 21);
        }
        String str13 = this.w;
        if (str13 != null) {
            c1418l.a(str13, 22);
        }
        String str14 = this.x;
        if (str14 != null) {
            c1418l.a(str14, 23);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26638a = c1417k.a(this.f26638a, 0, true);
        this.f26639b = c1417k.b(1, true);
        this.c = c1417k.b(2, true);
        this.f26640d = c1417k.b(3, true);
        this.f26641e = c1417k.b(4, false);
        this.f26642f = c1417k.b(5, true);
        this.f26643g = c1417k.a(this.f26643g, 6, true);
        this.f26644h = c1417k.c(7, true);
        this.f26645i = c1417k.b(8, false);
        this.j = c1417k.b(9, false);
        this.k = (Map) c1417k.a(f26637z, 10, false);
        this.f26646l = c1417k.b(11, false);
        this.f26647m = c1417k.a(this.f26647m, 12, false);
        this.f26648n = c1417k.b(13, false);
        this.f26649o = c1417k.b(14, false);
        this.f26650p = c1417k.b(15, false);
        this.f26651q = c1417k.a(this.f26651q, 16, false);
        this.f26652r = c1417k.b(17, false);
        this.f26653s = c1417k.b(18, false);
        this.f26654t = c1417k.b(19, false);
        this.f26655u = c1417k.b(20, false);
        this.f26656v = c1417k.b(21, false);
        this.w = c1417k.b(22, false);
        this.x = c1417k.b(23, false);
    }
}
