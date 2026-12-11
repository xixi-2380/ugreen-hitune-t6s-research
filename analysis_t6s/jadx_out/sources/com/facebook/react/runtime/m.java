package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Continuation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactHostImpl f20360b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20361d;

    public /* synthetic */ m(ReactHostImpl reactHostImpl, String str, Object obj, int i3) {
        this.f20359a = i3;
        this.f20360b = reactHostImpl;
        this.c = str;
        this.f20361d = obj;
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final Object then(Task task) {
        switch (this.f20359a) {
            case 0:
                return ReactHostImpl.callWithExistingReactInstance$lambda$29(this.f20360b, this.c, (Function1) this.f20361d, task);
            case 1:
                return ReactHostImpl.callAfterGetOrCreateReactInstance$lambda$30(this.f20360b, this.c, (Function1) this.f20361d, task);
            default:
                return ReactHostImpl.destroy$lambda$11$lambda$10(this.f20360b, this.c, (Exception) this.f20361d, task);
        }
    }
}
