package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bv extends AbstractC1419m implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static ArrayList<bu> f26687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static Map<String, String> f26688g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f26689a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26690b = "";
    public String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<bu> f26691d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<String, String> f26692e = null;

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(StringBuilder sb2, int i3) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26689a, 0);
        String str = this.f26690b;
        if (str != null) {
            c1418l.a(str, 1);
        }
        String str2 = this.c;
        if (str2 != null) {
            c1418l.a(str2, 2);
        }
        ArrayList<bu> arrayList = this.f26691d;
        if (arrayList != null) {
            c1418l.a((Collection) arrayList, 3);
        }
        Map<String, String> map = this.f26692e;
        if (map != null) {
            c1418l.a((Map) map, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26689a = c1417k.a(this.f26689a, 0, true);
        this.f26690b = c1417k.b(1, false);
        this.c = c1417k.b(2, false);
        if (f26687f == null) {
            f26687f = new ArrayList<>();
            f26687f.add(new bu());
        }
        this.f26691d = (ArrayList) c1417k.a(f26687f, 3, false);
        if (f26688g == null) {
            HashMap map = new HashMap();
            f26688g = map;
            map.put("", "");
        }
        this.f26692e = (Map) c1417k.a(f26688g, 4, false);
    }
}
