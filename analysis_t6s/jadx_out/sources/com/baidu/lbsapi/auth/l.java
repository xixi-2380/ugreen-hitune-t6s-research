package com.baidu.lbsapi.auth;

import java.util.Hashtable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f16014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f16015b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f16016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Hashtable f16017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ LBSAuthManager f16018f;

    public l(LBSAuthManager lBSAuthManager, int i3, boolean z10, String str, String str2, Hashtable hashtable) {
        this.f16018f = lBSAuthManager;
        this.f16014a = i3;
        this.f16015b = z10;
        this.c = str;
        this.f16016d = str2;
        this.f16017e = hashtable;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a("status = " + this.f16014a + "; forced = " + this.f16015b + "checkAK = " + this.f16018f.b(this.c));
        int i3 = this.f16014a;
        if (i3 != 601 && !this.f16015b && i3 != -1 && !this.f16018f.b(this.c)) {
            if (602 != this.f16014a) {
                b.a("authenticate else");
                this.f16018f.a((String) null, this.c);
                return;
            } else {
                b.a("authenticate wait ");
                if (LBSAuthManager.f15990d != null) {
                    LBSAuthManager.f15990d.b();
                }
                this.f16018f.a((String) null, this.c);
                return;
            }
        }
        b.a("authenticate sendAuthRequest");
        String[] strArrB = d.b(LBSAuthManager.f15989a);
        if (strArrB == null || strArrB.length <= 1) {
            this.f16018f.a(this.f16015b, this.f16016d, this.f16017e, this.c);
            return;
        }
        b.a("authStrings.length:" + strArrB.length);
        b.a("more sha1 auth");
        this.f16018f.a(this.f16015b, this.f16016d, (Hashtable<String, String>) this.f16017e, strArrB, this.c);
    }
}
