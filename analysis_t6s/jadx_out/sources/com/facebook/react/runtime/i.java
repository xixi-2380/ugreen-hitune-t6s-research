package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactHostImpl f20338b;
    public final /* synthetic */ String c;

    public /* synthetic */ i(ReactHostImpl reactHostImpl, String str, int i3) {
        this.f20337a = i3;
        this.f20338b = reactHostImpl;
        this.c = str;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20337a) {
            case 0:
                return ReactHostImpl.getOrCreateReloadTask$lambda$55(this.f20338b, "getOrCreateReloadTask()", this.c, task);
            case 1:
                return ReactHostImpl.reload$lambda$8$lambda$6$lambda$5(this.f20338b, this.c, task);
            case 2:
                return ReactHostImpl.getOrCreateDestroyTask$lambda$63(this.f20338b, "getOrCreateDestroyTask()", this.c, task);
            default:
                return ReactHostImpl.getOrCreateReactInstanceTask$lambda$42$lambda$38(this.f20338b, this.c, task);
        }
    }
}
