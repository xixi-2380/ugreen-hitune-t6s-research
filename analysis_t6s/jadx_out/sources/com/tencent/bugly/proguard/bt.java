package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bt extends AbstractC1419m implements Cloneable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static bs f26667m = new bs();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static Map<String, String> f26668n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ boolean f26669o = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26670a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26671b = true;
    public boolean c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f26672d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26673e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bs f26674f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<String, String> f26675g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f26676h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f26677i = "";
    public String j = "";
    public int k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26678l = 0;

    static {
        HashMap map = new HashMap();
        f26668n = map;
        map.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26670a, 0);
        c1418l.a(this.f26671b, 1);
        c1418l.a(this.c, 2);
        String str = this.f26672d;
        if (str != null) {
            c1418l.a(str, 3);
        }
        String str2 = this.f26673e;
        if (str2 != null) {
            c1418l.a(str2, 4);
        }
        bs bsVar = this.f26674f;
        if (bsVar != null) {
            c1418l.a((AbstractC1419m) bsVar, 5);
        }
        Map<String, String> map = this.f26675g;
        if (map != null) {
            c1418l.a((Map) map, 6);
        }
        c1418l.a(this.f26676h, 7);
        String str3 = this.f26677i;
        if (str3 != null) {
            c1418l.a(str3, 8);
        }
        String str4 = this.j;
        if (str4 != null) {
            c1418l.a(str4, 9);
        }
        c1418l.a(this.k, 10);
        c1418l.a(this.f26678l, 11);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (f26669o) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        bt btVar = (bt) obj;
        return C1420n.a(this.f26670a, btVar.f26670a) && C1420n.a(this.f26671b, btVar.f26671b) && C1420n.a(this.c, btVar.c) && C1420n.a(this.f26672d, btVar.f26672d) && C1420n.a(this.f26673e, btVar.f26673e) && C1420n.a(this.f26674f, btVar.f26674f) && C1420n.a(this.f26675g, btVar.f26675g) && C1420n.a(this.f26676h, btVar.f26676h) && C1420n.a(this.f26677i, btVar.f26677i) && C1420n.a(this.j, btVar.j) && C1420n.a(this.k, btVar.k) && C1420n.a(this.f26678l, btVar.f26678l);
    }

    public final int hashCode() {
        try {
            throw new Exception("Need define key first!");
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26670a = c1417k.a(0, true);
        this.f26671b = c1417k.a(1, true);
        this.c = c1417k.a(2, true);
        this.f26672d = c1417k.b(3, false);
        this.f26673e = c1417k.b(4, false);
        this.f26674f = (bs) c1417k.a((AbstractC1419m) f26667m, 5, false);
        this.f26675g = (Map) c1417k.a(f26668n, 6, false);
        this.f26676h = c1417k.a(this.f26676h, 7, false);
        this.f26677i = c1417k.b(8, false);
        this.j = c1417k.b(9, false);
        this.k = c1417k.a(this.k, 10, false);
        this.f26678l = c1417k.a(this.f26678l, 11, false);
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(StringBuilder sb2, int i3) {
        C1415i c1415i = new C1415i(sb2, i3);
        c1415i.a(this.f26670a, "enable");
        c1415i.a(this.f26671b, "enableUserInfo");
        c1415i.a(this.c, "enableQuery");
        c1415i.a(this.f26672d, "url");
        c1415i.a(this.f26673e, "expUrl");
        c1415i.a((AbstractC1419m) this.f26674f, "security");
        c1415i.a((Map) this.f26675g, "valueMap");
        c1415i.a(this.f26676h, "strategylastUpdateTime");
        c1415i.a(this.f26677i, "httpsUrl");
        c1415i.a(this.j, "httpsExpUrl");
        c1415i.a(this.k, "eventRecordCount");
        c1415i.a(this.f26678l, "eventTimeInterval");
    }
}
