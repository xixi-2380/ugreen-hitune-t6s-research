package com.facebook.react.uimanager.events;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20378b;

    public /* synthetic */ a(Object obj, int i3) {
        this.f20377a = i3;
        this.f20378b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20377a) {
            case 0:
                ((EventDispatcherImpl.ScheduleDispatchFrameCallback) this.f20378b).maybePost();
                break;
            case 1:
                FabricEventDispatcher.ScheduleDispatchFrameCallback.maybeScheduleDispatchOfBatchedEvents$lambda$0((FabricEventDispatcher.ScheduleDispatchFrameCallback) this.f20378b);
                break;
            default:
                ((EventDispatcherImpl) this.f20378b).stopFrameCallback();
                break;
        }
    }
}
