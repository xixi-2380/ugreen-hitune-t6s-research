package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class br extends AbstractC1419m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static byte[] f26657i = {0};
    static Map<String, String> j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f26658a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26659b = 0;
    public byte[] c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f26660d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f26661e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f26662f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f26663g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, String> f26664h = null;

    static {
        HashMap map = new HashMap();
        j = map;
        map.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26658a, 0);
        c1418l.a(this.f26659b, 1);
        byte[] bArr = this.c;
        if (bArr != null) {
            c1418l.a(bArr, 2);
        }
        String str = this.f26660d;
        if (str != null) {
            c1418l.a(str, 3);
        }
        c1418l.a(this.f26661e, 4);
        String str2 = this.f26662f;
        if (str2 != null) {
            c1418l.a(str2, 5);
        }
        String str3 = this.f26663g;
        if (str3 != null) {
            c1418l.a(str3, 6);
        }
        Map<String, String> map = this.f26664h;
        if (map != null) {
            c1418l.a((Map) map, 7);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26658a = c1417k.a(this.f26658a, 0, true);
        this.f26659b = c1417k.a(this.f26659b, 1, true);
        this.c = c1417k.c(2, false);
        this.f26660d = c1417k.b(3, false);
        this.f26661e = c1417k.a(this.f26661e, 4, false);
        this.f26662f = c1417k.b(5, false);
        this.f26663g = c1417k.b(6, false);
        this.f26664h = (Map) c1417k.a(j, 7, false);
    }
}
