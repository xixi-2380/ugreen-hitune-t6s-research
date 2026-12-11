package io.mimi.sdk.common.observable;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f31319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f31320b;

    public b(f fVar, String str) {
        this.f31319a = fVar;
        this.f31320b = str;
    }

    @Override // io.mimi.sdk.common.observable.f
    public final Object emit(Object obj, Continuation continuation) {
        Object objEmit = this.f31319a.emit(obj, continuation);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : m.f33901a;
    }

    public final String toString() {
        String str = this.f31320b;
        return str == null ? super.toString() : str;
    }
}
