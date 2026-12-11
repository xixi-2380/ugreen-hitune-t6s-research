package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.processing.j f31882a;

    public d(io.mimi.sdk.processing.j state) {
        kotlin.jvm.internal.h.g(state, "state");
        this.f31882a = state;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.h.b(this.f31882a, ((d) obj).f31882a);
    }

    public final int hashCode() {
        return this.f31882a.hashCode();
    }

    public final String toString() {
        return "PresetParameterChanged(state=" + this.f31882a + ')';
    }
}
