package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class v implements Continuation, Wb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Continuation f35252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.coroutines.h f35253b;

    public v(Continuation continuation, kotlin.coroutines.h hVar) {
        this.f35252a = continuation;
        this.f35253b = hVar;
    }

    @Override // Wb.b
    public final Wb.b getCallerFrame() {
        Continuation continuation = this.f35252a;
        if (continuation instanceof Wb.b) {
            return (Wb.b) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final kotlin.coroutines.h getContext() {
        return this.f35253b;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.f35252a.resumeWith(obj);
    }
}
