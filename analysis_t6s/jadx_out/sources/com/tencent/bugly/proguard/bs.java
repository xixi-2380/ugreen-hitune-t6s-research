package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class bs extends AbstractC1419m implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26665a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26666b = "";

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(StringBuilder sb2, int i3) {
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1418l c1418l) {
        c1418l.a(this.f26665a, 0);
        c1418l.a(this.f26666b, 1);
    }

    @Override // com.tencent.bugly.proguard.AbstractC1419m
    public final void a(C1417k c1417k) {
        this.f26665a = c1417k.b(0, true);
        this.f26666b = c1417k.b(1, true);
    }
}
