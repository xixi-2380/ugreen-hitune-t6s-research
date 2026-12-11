package com.facebook.react.runtime.internal.bolts;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f20340b;
    public final /* synthetic */ Continuation c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Executor f20341d;

    public /* synthetic */ a(TaskCompletionSource taskCompletionSource, Continuation continuation, Executor executor, int i3) {
        this.f20339a = i3;
        this.f20340b = taskCompletionSource;
        this.c = continuation;
        this.f20341d = executor;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20339a) {
            case 0:
                return Task.continueWithTask$lambda$11$lambda$10(this.f20340b, this.c, this.f20341d, task);
            default:
                return Task.continueWith$lambda$9$lambda$8(this.f20340b, this.c, this.f20341d, task);
        }
    }
}
