package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactHostImpl f20333b;
    public final /* synthetic */ Function2 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20334d;

    public /* synthetic */ g(ReactHostImpl reactHostImpl, Function2 function2, String str, int i3) {
        this.f20332a = i3;
        this.f20333b = reactHostImpl;
        this.c = function2;
        this.f20334d = str;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20332a) {
            case 0:
                return ReactHostImpl.getOrCreateReloadTask$lambda$49(this.f20333b, "getOrCreateReloadTask()", this.c, this.f20334d, task);
            case 1:
                return ReactHostImpl.getOrCreateDestroyTask$lambda$58(this.f20333b, "getOrCreateDestroyTask()", this.c, this.f20334d, task);
            default:
                return ReactHostImpl.getOrCreateDestroyTask$lambda$61(this.c, this.f20333b, "getOrCreateDestroyTask()", this.f20334d, task);
        }
    }

    public /* synthetic */ g(Function2 function2, ReactHostImpl reactHostImpl, String str) {
        this.f20332a = 2;
        this.c = function2;
        this.f20333b = reactHostImpl;
        this.f20334d = str;
    }
}
