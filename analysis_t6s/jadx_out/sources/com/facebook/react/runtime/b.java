package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20323b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f20322a = i3;
        this.f20323b = obj;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20322a) {
            case 0:
                return ReactHostImpl.getOrCreateStartTask$lambda$27$lambda$26((Exception) this.f20323b, task);
            default:
                return ReactHostImpl.destroy$lambda$9((Function1) this.f20323b, task);
        }
    }
}
