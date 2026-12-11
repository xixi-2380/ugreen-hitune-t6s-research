package com.facebook.react.runtime.internal.bolts;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f20343b;

    public /* synthetic */ b(Continuation continuation, int i3) {
        this.f20342a = i3;
        this.f20343b = continuation;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20342a) {
            case 0:
                return Task.onSuccess$lambda$12(this.f20343b, task);
            default:
                return Task.onSuccessTask$lambda$13(this.f20343b, task);
        }
    }
}
