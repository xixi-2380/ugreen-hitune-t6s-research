package kotlinx.coroutines.flow.internal;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements kotlin.coroutines.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f35245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.h f35246b;

    public n(Throwable th, kotlin.coroutines.h hVar) {
        this.f35245a = th;
        this.f35246b = hVar;
    }

    @Override // kotlin.coroutines.h
    public final Object fold(Object obj, Function2 function2) {
        return this.f35246b.fold(obj, function2);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.f get(kotlin.coroutines.g gVar) {
        return this.f35246b.get(gVar);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h minusKey(kotlin.coroutines.g gVar) {
        return this.f35246b.minusKey(gVar);
    }

    @Override // kotlin.coroutines.h
    public final kotlin.coroutines.h plus(kotlin.coroutines.h hVar) {
        return this.f35246b.plus(hVar);
    }
}
