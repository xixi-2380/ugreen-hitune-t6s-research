package com.ugreen.iot.base;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f28350b;
    public final /* synthetic */ String c;

    public /* synthetic */ e(f fVar, String str, int i3) {
        this.f28349a = i3;
        this.f28350b = fVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28349a) {
            case 0:
                ga.m.b(this.f28350b, this.c);
                break;
            case 1:
                ga.m.c(this.f28350b, 1, this.c);
                break;
            default:
                String text = this.c;
                kotlin.jvm.internal.h.g(text, "text");
                ga.m.c(this.f28350b, 2, text);
                break;
        }
    }
}
