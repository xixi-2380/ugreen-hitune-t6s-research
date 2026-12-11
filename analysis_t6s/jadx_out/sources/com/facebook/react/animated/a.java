package com.facebook.react.animated;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements AnimatedNodeValueListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ NativeAnimatedModule f20237b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(NativeAnimatedModule nativeAnimatedModule, int i3, int i10) {
        this.f20236a = i10;
        this.f20237b = nativeAnimatedModule;
        this.c = i3;
    }

    @Override // com.facebook.react.animated.AnimatedNodeValueListener
    public final void onValueUpdate(double d10, double d11) {
        switch (this.f20236a) {
            case 0:
                NativeAnimatedModule.startListeningToAnimatedNodeValue$lambda$6(this.f20237b, this.c, d10, d11);
                break;
            default:
                NativeAnimatedModule.C11111.execute$lambda$1(this.f20237b, this.c, d10, d11);
                break;
        }
    }
}
