package com.facebook.react.runtime.internal.bolts;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f20347b;
    public final /* synthetic */ Task c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f20348d;

    public /* synthetic */ d(Continuation continuation, Task task, TaskCompletionSource taskCompletionSource, int i3) {
        this.f20346a = i3;
        this.f20347b = continuation;
        this.c = task;
        this.f20348d = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f20346a) {
            case 0:
                Task.Companion.completeImmediately$lambda$3(this.f20347b, this.c, this.f20348d);
                break;
            default:
                Task.Companion.completeAfterTask$lambda$5(this.f20347b, this.c, this.f20348d);
                break;
        }
    }
}
