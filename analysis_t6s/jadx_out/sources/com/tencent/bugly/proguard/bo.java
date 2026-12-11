package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bo extends AbstractC1419m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    static ArrayList<bn> f26610A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    static Map<String, String> f26611B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    static Map<String, String> f26612C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static Map<String, String> f26613v;
    static bm w;
    static bl x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static ArrayList<bl> f26614y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static ArrayList<bl> f26615z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26616a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f26617b = 0;
    public String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f26618d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26619e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26620f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f26621g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, String> f26622h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f26623i = "";
    public bm j = null;
    public int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f26624l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f26625m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public bl f26626n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<bl> f26627o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<bl> f26628p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<bn> f26629q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<String, String> f26630r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<String, String> f26631s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f26632t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f26633u = true;

    static {
        HashMap map = new HashMap();
        f26613v = map;
        map.put("", "");
        w = new bm();
        x = new bl();
        f26614y = new ArrayList<>();
        f26614y.add(new bl());
        f26615z = new ArrayList<>();
        f26615z.add(new bl());
        f26610A = new ArrayList<>();
        f26610A.add(new bn());
        HashMap map2 = new HashMap();
        f26611B = map2;
        map2.put("", "");
        HashMap map3 = new HashMap();
        f26612C = map3;
        map3.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26616a, 0);
        c1418l.a(this.f26617b, 1);
        c1418l.a(this.c, 2);
        String str = this.f26618d;
        if (str != null) {
            c1418l.a(str, 3);
        }
        String str2 = this.f26619e;
        if (str2 != null) {
            c1418l.a(str2, 4);
        }
        String str3 = this.f26620f;
        if (str3 != null) {
            c1418l.a(str3, 5);
        }
        String str4 = this.f26621g;
        if (str4 != null) {
            c1418l.a(str4, 6);
        }
        Map<String, String> map = this.f26622h;
        if (map != null) {
            c1418l.a((Map) map, 7);
        }
        String str5 = this.f26623i;
        if (str5 != null) {
            c1418l.a(str5, 8);
        }
        bm bmVar = this.j;
        if (bmVar != null) {
            c1418l.a((AbstractC1419m) bmVar, 9);
        }
        c1418l.a(this.k, 10);
        String str6 = this.f26624l;
        if (str6 != null) {
            c1418l.a(str6, 11);
        }
        String str7 = this.f26625m;
        if (str7 != null) {
            c1418l.a(str7, 12);
        }
        bl blVar = this.f26626n;
        if (blVar != null) {
            c1418l.a((AbstractC1419m) blVar, 13);
        }
        ArrayList<bl> arrayList = this.f26627o;
        if (arrayList != null) {
            c1418l.a((Collection) arrayList, 14);
        }
        ArrayList<bl> arrayList2 = this.f26628p;
        if (arrayList2 != null) {
            c1418l.a((Collection) arrayList2, 15);
        }
        ArrayList<bn> arrayList3 = this.f26629q;
        if (arrayList3 != null) {
            c1418l.a((Collection) arrayList3, 16);
        }
        Map<String, String> map2 = this.f26630r;
        if (map2 != null) {
            c1418l.a((Map) map2, 17);
        }
        Map<String, String> map3 = this.f26631s;
        if (map3 != null) {
            c1418l.a((Map) map3, 18);
        }
        String str8 = this.f26632t;
        if (str8 != null) {
            c1418l.a(str8, 19);
        }
        c1418l.a(this.f26633u, 20);
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26616a = c1417k.b(0, true);
        this.f26617b = c1417k.a(this.f26617b, 1, true);
        this.c = c1417k.b(2, true);
        this.f26618d = c1417k.b(3, false);
        this.f26619e = c1417k.b(4, false);
        this.f26620f = c1417k.b(5, false);
        this.f26621g = c1417k.b(6, false);
        this.f26622h = (Map) c1417k.a(f26613v, 7, false);
        this.f26623i = c1417k.b(8, false);
        this.j = (bm) c1417k.a((AbstractC1419m) w, 9, false);
        this.k = c1417k.a(this.k, 10, false);
        this.f26624l = c1417k.b(11, false);
        this.f26625m = c1417k.b(12, false);
        this.f26626n = (bl) c1417k.a((AbstractC1419m) x, 13, false);
        this.f26627o = (ArrayList) c1417k.a(f26614y, 14, false);
        this.f26628p = (ArrayList) c1417k.a(f26615z, 15, false);
        this.f26629q = (ArrayList) c1417k.a(f26610A, 16, false);
        this.f26630r = (Map) c1417k.a(f26611B, 17, false);
        this.f26631s = (Map) c1417k.a(f26612C, 18, false);
        this.f26632t = c1417k.b(19, false);
        this.f26633u = c1417k.a(20, false);
    }
}
