package io.mimi.sdk.core.internal.processing.recommendation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p058e3.a f31521a;

    public o(p058e3.a aVar) {
        this.f31521a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && kotlin.jvm.internal.h.b(this.f31521a, ((o) obj).f31521a);
    }

    public final int hashCode() {
        return this.f31521a.hashCode();
    }

    public final String toString() {
        return "UserTestResultsChanged(status=" + this.f31521a + ')';
    }
}
