package com.google.android.exoplayer2;

/* JADX INFO: renamed from: com.google.android.exoplayer2.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1143l implements C4.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1146o f20833b;

    public /* synthetic */ C1143l(C1146o c1146o, int i3) {
        this.f20832a = i3;
        this.f20833b = c1146o;
    }

    @Override // C4.j
    public void invoke(Object obj) {
        S s10 = (S) obj;
        switch (this.f20832a) {
            case 1:
                s10.f(this.f20833b.x);
                break;
            default:
                s10.d(this.f20833b.w);
                break;
        }
    }
}
