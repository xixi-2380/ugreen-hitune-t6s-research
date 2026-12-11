package kotlinx.coroutines.internal;

import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.h f35280a;

    public e(kotlin.coroutines.h hVar) {
        this.f35280a = hVar;
    }

    @Override // kotlinx.coroutines.B
    public final kotlin.coroutines.h J() {
        return this.f35280a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f35280a + ')';
    }
}
