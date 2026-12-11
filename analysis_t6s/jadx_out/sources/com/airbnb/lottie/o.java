package com.airbnb.lottie;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f14629b;
    public final /* synthetic */ String c;

    public /* synthetic */ o(w wVar, String str, int i3) {
        this.f14628a = i3;
        this.f14629b = wVar;
        this.c = str;
    }

    @Override // com.airbnb.lottie.v
    public final void run() {
        switch (this.f14628a) {
            case 0:
                this.f14629b.t(this.c);
                break;
            case 1:
                this.f14629b.r(this.c);
                break;
            default:
                this.f14629b.v(this.c);
                break;
        }
    }
}
