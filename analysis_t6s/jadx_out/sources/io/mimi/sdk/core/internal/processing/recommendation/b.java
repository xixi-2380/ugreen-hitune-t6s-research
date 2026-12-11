package io.mimi.sdk.core.internal.processing.recommendation;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f31465a;

    public b(a capability) {
        kotlin.jvm.internal.h.g(capability, "capability");
        this.f31465a = capability;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && kotlin.jvm.internal.h.b(this.f31465a, ((b) obj).f31465a);
    }

    public final int hashCode() {
        return this.f31465a.hashCode();
    }

    public final String toString() {
        return "Available(capability=" + this.f31465a + ')';
    }
}
