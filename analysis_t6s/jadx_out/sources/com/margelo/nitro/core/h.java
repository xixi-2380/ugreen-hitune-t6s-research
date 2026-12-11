package com.margelo.nitro.core;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Promise.OnRejectedCallback, kotlin.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f23708a;

    public h(Function1 function1) {
        this.f23708a = function1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Promise.OnRejectedCallback) || !(obj instanceof kotlin.jvm.internal.e)) {
            return false;
        }
        return this.f23708a.equals(((kotlin.jvm.internal.e) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        return this.f23708a;
    }

    public final int hashCode() {
        return this.f23708a.hashCode();
    }

    @Override // com.margelo.nitro.core.Promise.OnRejectedCallback
    public final /* synthetic */ void onRejected(Throwable th) {
        this.f23708a.invoke(th);
    }
}
