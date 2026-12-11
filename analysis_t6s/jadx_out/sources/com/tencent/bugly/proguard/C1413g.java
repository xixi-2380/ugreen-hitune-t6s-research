package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.tencent.bugly.proguard.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1413g extends AbstractC1419m {
    static byte[] k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static Map<String, String> f26709l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ boolean f26710m = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f26716g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<String, String> f26718i;
    public Map<String, String> j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f26711a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f26712b = 0;
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26713d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26714e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26715f = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26717h = 0;

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26711a, 1);
        c1418l.a(this.f26712b, 2);
        c1418l.a(this.c, 3);
        c1418l.a(this.f26713d, 4);
        c1418l.a(this.f26714e, 5);
        c1418l.a(this.f26715f, 6);
        c1418l.a(this.f26716g, 7);
        c1418l.a(this.f26717h, 8);
        c1418l.a((Map) this.f26718i, 9);
        c1418l.a((Map) this.j, 10);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (f26710m) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public final boolean equals(Object obj) {
        C1413g c1413g = (C1413g) obj;
        return C1420n.a(1, (int) c1413g.f26711a) && C1420n.a(1, (int) c1413g.f26712b) && C1420n.a(1, c1413g.c) && C1420n.a(1, c1413g.f26713d) && C1420n.a((Object) 1, (Object) c1413g.f26714e) && C1420n.a((Object) 1, (Object) c1413g.f26715f) && C1420n.a((Object) 1, (Object) c1413g.f26716g) && C1420n.a(1, c1413g.f26717h) && C1420n.a((Object) 1, (Object) c1413g.f26718i) && C1420n.a((Object) 1, (Object) c1413g.j);
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        try {
            this.f26711a = c1417k.a(this.f26711a, 1, true);
            this.f26712b = c1417k.a(this.f26712b, 2, true);
            this.c = c1417k.a(this.c, 3, true);
            this.f26713d = c1417k.a(this.f26713d, 4, true);
            this.f26714e = c1417k.b(5, true);
            this.f26715f = c1417k.b(6, true);
            if (k == null) {
                k = new byte[]{0};
            }
            this.f26716g = c1417k.c(7, true);
            this.f26717h = c1417k.a(this.f26717h, 8, true);
            if (f26709l == null) {
                HashMap map = new HashMap();
                f26709l = map;
                map.put("", "");
            }
            this.f26718i = (Map) c1417k.a(f26709l, 9, true);
            if (f26709l == null) {
                HashMap map2 = new HashMap();
                f26709l = map2;
                map2.put("", "");
            }
            this.j = (Map) c1417k.a(f26709l, 10, true);
        } catch (Exception e10) {
            e10.printStackTrace();
            System.out.println("RequestPacket decode error " + C1412f.a(this.f26716g));
            throw new RuntimeException(e10);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(StringBuilder sb2, int i3) {
        C1415i c1415i = new C1415i(sb2, i3);
        c1415i.a(this.f26711a, "iVersion");
        c1415i.a(this.f26712b, "cPacketType");
        c1415i.a(this.c, "iMessageType");
        c1415i.a(this.f26713d, "iRequestId");
        c1415i.a(this.f26714e, "sServantName");
        c1415i.a(this.f26715f, "sFuncName");
        c1415i.a(this.f26716g, "sBuffer");
        c1415i.a(this.f26717h, "iTimeout");
        c1415i.a((Map) this.f26718i, com.quick.qt.analytics.pro.j.al);
        c1415i.a((Map) this.j, "status");
    }
}
