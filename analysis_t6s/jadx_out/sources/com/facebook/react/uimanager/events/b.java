package com.facebook.react.uimanager.events;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FabricEventDispatcher f20380b;

    public /* synthetic */ b(FabricEventDispatcher fabricEventDispatcher, int i3) {
        this.f20379a = i3;
        this.f20380b = fabricEventDispatcher;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20379a) {
            case 0:
                this.f20380b.cancelDispatchOfBatchedEvents();
                break;
            default:
                FabricEventDispatcher.dispatchEventsRunnable$lambda$0(this.f20380b);
                break;
        }
    }
}
