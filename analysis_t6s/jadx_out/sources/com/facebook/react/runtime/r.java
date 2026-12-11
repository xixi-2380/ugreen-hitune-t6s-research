package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20371a;

    public /* synthetic */ r(int i3) {
        this.f20371a = i3;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20371a) {
            case 0:
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$42$lambda$41(task);
            default:
                return Task.makeVoid$lambda$7(task);
        }
    }
}
