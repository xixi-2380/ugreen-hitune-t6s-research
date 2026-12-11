package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bl extends AbstractC1419m implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26601a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26602b = "";
    public String c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f26603d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f26604e = "";

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(StringBuilder sb2, int i3) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26601a, 0);
        String str = this.f26602b;
        if (str != null) {
            c1418l.a(str, 1);
        }
        String str2 = this.c;
        if (str2 != null) {
            c1418l.a(str2, 2);
        }
        String str3 = this.f26603d;
        if (str3 != null) {
            c1418l.a(str3, 3);
        }
        String str4 = this.f26604e;
        if (str4 != null) {
            c1418l.a(str4, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26601a = c1417k.b(0, true);
        this.f26602b = c1417k.b(1, false);
        this.c = c1417k.b(2, false);
        this.f26603d = c1417k.b(3, false);
        this.f26604e = c1417k.b(4, false);
    }
}
