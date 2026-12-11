package com.ugreen.iot.ui.user;

/* JADX INFO: renamed from: com.ugreen.iot.ui.user.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC1586f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f28998b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.k f28999d;

    public /* synthetic */ RunnableC1586f(com.ugreen.iot.base.k kVar, String str, String str2, int i3) {
        this.f28997a = i3;
        this.f28999d = kVar;
        this.f28998b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28997a) {
            case 0:
                AboutActivity$startShareLog$1.AnonymousClass1.invokeSuspend$lambda$1$lambda$0((AboutActivity) this.f28999d, this.f28998b, this.c);
                break;
            default:
                ConnectUsActivity$startShareLog$1.AnonymousClass1.invokeSuspend$lambda$1$lambda$0((ConnectUsActivity) this.f28999d, this.f28998b, this.c);
                break;
        }
    }
}
