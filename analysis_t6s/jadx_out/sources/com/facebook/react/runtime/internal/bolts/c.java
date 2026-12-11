package com.facebook.react.runtime.internal.bolts;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f20345b;

    public /* synthetic */ c(TaskCompletionSource taskCompletionSource, int i3) {
        this.f20344a = i3;
        this.f20345b = taskCompletionSource;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20344a) {
            case 0:
                return Task.Companion.completeAfterTask$lambda$5$lambda$4(this.f20345b, task);
            default:
                return Task.Companion.call$lambda$2$lambda$0(this.f20345b, task);
        }
    }
}
