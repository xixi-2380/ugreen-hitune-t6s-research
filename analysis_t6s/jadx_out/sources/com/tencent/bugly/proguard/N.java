package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26353b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26354d;

    public /* synthetic */ N(String str, String str2, String str3, int i3) {
        this.f26352a = i3;
        this.f26353b = str;
        this.c = str2;
        this.f26354d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f26352a) {
            case 0:
                ao.d(this.f26353b, this.c, this.f26354d);
                break;
            default:
                ao.e(this.f26353b, this.c, this.f26354d);
                break;
        }
    }
}
