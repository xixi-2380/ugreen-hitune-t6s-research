package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactHostImpl f20327b;

    public /* synthetic */ d(ReactHostImpl reactHostImpl, int i3) {
        this.f20326a = i3;
        this.f20327b = reactHostImpl;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20326a) {
            case 0:
                return ReactHostImpl._get_jsBundleLoader_$lambda$43(this.f20327b, task);
            case 1:
                return ReactHostImpl.reload$lambda$8$lambda$7(this.f20327b, task);
            default:
                return ReactHostImpl.getOrCreateStartTask$lambda$27(this.f20327b, task);
        }
    }
}
