package com.baidu.location.indoor;

/* JADX INFO: loaded from: classes.dex */
class q implements com.baidu.location.indoor.mapversion.b.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f17187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f17188b;
    final /* synthetic */ n c;

    public q(n nVar, String str, String str2) {
        this.c = nVar;
        this.f17187a = str;
        this.f17188b = str2;
    }

    @Override // com.baidu.location.indoor.mapversion.b.a.c
    public void a(boolean z10, String str) {
        this.c.f17099Z = z10;
        if (z10) {
            this.c.aa = com.baidu.location.indoor.mapversion.a.a.a(this.f17188b);
        }
    }
}
