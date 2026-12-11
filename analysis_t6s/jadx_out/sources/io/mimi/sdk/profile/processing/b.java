package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.processing.j f31880a;

    public b(io.mimi.sdk.processing.j state) {
        kotlin.jvm.internal.h.g(state, "state");
        this.f31880a = state;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && kotlin.jvm.internal.h.b(this.f31880a, ((b) obj).f31880a);
    }

    public final int hashCode() {
        return this.f31880a.hashCode();
    }

    public final String toString() {
        return "IntensityParameterChanged(state=" + this.f31880a + ')';
    }
}
