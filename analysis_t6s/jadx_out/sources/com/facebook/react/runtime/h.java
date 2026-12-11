package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f20336b;
    public final /* synthetic */ ReactHostImpl c;

    public /* synthetic */ h(Function2 function2, ReactHostImpl reactHostImpl, int i3) {
        this.f20335a = i3;
        this.f20336b = function2;
        this.c = reactHostImpl;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20335a) {
            case 0:
                return ReactHostImpl.getOrCreateReloadTask$lambda$50(this.f20336b, this.c, "getOrCreateReloadTask()", task);
            case 1:
                return ReactHostImpl.getOrCreateReloadTask$lambda$52(this.f20336b, this.c, "getOrCreateReloadTask()", task);
            case 2:
                return ReactHostImpl.getOrCreateReloadTask$lambda$53(this.f20336b, this.c, "getOrCreateReloadTask()", task);
            case 3:
                return ReactHostImpl.getOrCreateReloadTask$lambda$54(this.f20336b, this.c, "getOrCreateReloadTask()", task);
            case 4:
                return ReactHostImpl.getOrCreateDestroyTask$lambda$60(this.f20336b, this.c, "getOrCreateDestroyTask()", task);
            default:
                return ReactHostImpl.getOrCreateDestroyTask$lambda$62(this.f20336b, this.c, "getOrCreateDestroyTask()", task);
        }
    }
}
