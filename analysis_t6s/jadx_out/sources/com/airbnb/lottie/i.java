package com.airbnb.lottie;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f14603b;

    public i(LottieAnimationView lottieAnimationView, int i3) {
        this.f14602a = i3;
        switch (i3) {
            case 1:
                this.f14603b = new WeakReference(lottieAnimationView);
                break;
            default:
                this.f14603b = new WeakReference(lottieAnimationView);
                break;
        }
    }

    @Override // com.airbnb.lottie.y
    public final void onResult(Object obj) {
        switch (this.f14602a) {
            case 0:
                Throwable th = (Throwable) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f14603b.get();
                if (lottieAnimationView != null) {
                    int i3 = lottieAnimationView.f14579d;
                    if (i3 != 0) {
                        lottieAnimationView.setImageResource(i3);
                    }
                    y yVar = lottieAnimationView.c;
                    if (yVar == null) {
                        yVar = LottieAnimationView.f14576n;
                    }
                    yVar.onResult(th);
                    break;
                }
                break;
            default:
                j jVar = (j) obj;
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.f14603b.get();
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setComposition(jVar);
                    break;
                }
                break;
        }
    }
}
