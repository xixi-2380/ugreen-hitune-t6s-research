package io.mimi.sdk.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f31667a;

    public g(Exception exc) {
        this.f31667a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && kotlin.jvm.internal.h.b(this.f31667a, ((g) obj).f31667a);
    }

    public final int hashCode() {
        return this.f31667a.hashCode();
    }

    public final String toString() {
        return "Failure(cause=" + this.f31667a + ')';
    }
}
