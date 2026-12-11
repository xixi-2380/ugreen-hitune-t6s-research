package com.baidu.location.indoor;

/* JADX INFO: loaded from: classes.dex */
class s implements l.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n.j f17191a;

    public s(n.j jVar) {
        this.f17191a = jVar;
    }

    @Override // com.baidu.location.indoor.l.c
    public void a(boolean z10, String str, String str2, String str3) {
        if (z10) {
            n nVar = n.this;
            StringBuilder sbO = androidx.media3.common.d.o("&ibuuid=", str, "&ibname=", str2, "&ibfls=");
            sbO.append(str3);
            nVar.f17090P = sbO.toString();
        }
    }
}
