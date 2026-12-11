package com.quick.qt.commonsdk.statistics.idtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24893a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24894b = 100;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<com.quick.qt.commonsdk.statistics.proto.a> f24895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.quick.qt.commonsdk.statistics.proto.b f24896e;

    public a(String str) {
        this.c = str;
    }

    private boolean g() {
        com.quick.qt.commonsdk.statistics.proto.b bVar = this.f24896e;
        String strB = bVar == null ? null : bVar.b();
        int iH = bVar == null ? 0 : bVar.h();
        String strA = a(f());
        if (strA == null || strA.equals(strB)) {
            return false;
        }
        if (bVar == null) {
            bVar = new com.quick.qt.commonsdk.statistics.proto.b();
        }
        bVar.a(strA);
        bVar.a(System.currentTimeMillis());
        bVar.a(iH + 1);
        com.quick.qt.commonsdk.statistics.proto.a aVar = new com.quick.qt.commonsdk.statistics.proto.a();
        aVar.a(this.c);
        aVar.c(strA);
        aVar.b(strB);
        aVar.a(bVar.e());
        if (this.f24895d == null) {
            this.f24895d = new ArrayList(2);
        }
        this.f24895d.add(aVar);
        if (this.f24895d.size() > 10) {
            this.f24895d.remove(0);
        }
        this.f24896e = bVar;
        return true;
    }

    public boolean a() {
        return g();
    }

    public String b() {
        return this.c;
    }

    public boolean c() {
        com.quick.qt.commonsdk.statistics.proto.b bVar = this.f24896e;
        return bVar == null || bVar.h() <= 100;
    }

    public com.quick.qt.commonsdk.statistics.proto.b d() {
        return this.f24896e;
    }

    public List<com.quick.qt.commonsdk.statistics.proto.a> e() {
        return this.f24895d;
    }

    public abstract String f();

    public void a(com.quick.qt.commonsdk.statistics.proto.b bVar) {
        this.f24896e = bVar;
    }

    public void a(List<com.quick.qt.commonsdk.statistics.proto.a> list) {
        this.f24895d = list;
    }

    public String a(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0 || "0".equals(strTrim) || "unknown".equals(strTrim.toLowerCase(Locale.US))) {
            return null;
        }
        return strTrim;
    }

    public void a(com.quick.qt.commonsdk.statistics.proto.c cVar) {
        this.f24896e = cVar.c().get(this.c);
        List<com.quick.qt.commonsdk.statistics.proto.a> listH = cVar.h();
        if (listH == null || listH.size() <= 0) {
            return;
        }
        if (this.f24895d == null) {
            this.f24895d = new ArrayList();
        }
        for (com.quick.qt.commonsdk.statistics.proto.a aVar : listH) {
            if (this.c.equals(aVar.f24955a)) {
                this.f24895d.add(aVar);
            }
        }
    }
}
