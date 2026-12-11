package com.facebook.react.bridge;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CatalystInstanceImpl f20244b;

    public /* synthetic */ a(CatalystInstanceImpl catalystInstanceImpl, int i3) {
        this.f20243a = i3;
        this.f20244b = catalystInstanceImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20243a) {
            case 0:
                CatalystInstanceImpl.InstanceCallback.lambda$onBatchComplete$0(this.f20244b);
                break;
            case 1:
                this.f20244b.lambda$destroy$2();
                break;
            case 2:
                this.f20244b.lambda$destroy$1();
                break;
            case 3:
                this.f20244b.lambda$onNativeException$6();
                break;
            case 4:
                this.f20244b.lambda$destroy$0();
                break;
            case 5:
                this.f20244b.lambda$incrementPendingJSCalls$4();
                break;
            case 6:
                this.f20244b.lambda$initialize$3();
                break;
            default:
                this.f20244b.lambda$decrementPendingJSCalls$5();
                break;
        }
    }
}
