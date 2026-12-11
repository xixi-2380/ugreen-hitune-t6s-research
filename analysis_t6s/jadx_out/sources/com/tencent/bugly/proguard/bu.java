package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bu extends AbstractC1419m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static Map<String, String> f26679i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26680a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f26681b = 0;
    public String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f26682d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26683e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<String, String> f26684f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f26685g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26686h = true;

    static {
        HashMap map = new HashMap();
        f26679i = map;
        map.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26680a, 0);
        c1418l.a(this.f26681b, 1);
        String str = this.c;
        if (str != null) {
            c1418l.a(str, 2);
        }
        String str2 = this.f26682d;
        if (str2 != null) {
            c1418l.a(str2, 3);
        }
        String str3 = this.f26683e;
        if (str3 != null) {
            c1418l.a(str3, 4);
        }
        Map<String, String> map = this.f26684f;
        if (map != null) {
            c1418l.a((Map) map, 5);
        }
        String str4 = this.f26685g;
        if (str4 != null) {
            c1418l.a(str4, 6);
        }
        c1418l.a(this.f26686h, 7);
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26680a = c1417k.a(this.f26680a, 0, true);
        this.f26681b = c1417k.a(this.f26681b, 1, true);
        this.c = c1417k.b(2, false);
        this.f26682d = c1417k.b(3, false);
        this.f26683e = c1417k.b(4, false);
        this.f26684f = (Map) c1417k.a(f26679i, 5, false);
        this.f26685g = c1417k.b(6, false);
        this.f26686h = c1417k.a(7, false);
    }
}
