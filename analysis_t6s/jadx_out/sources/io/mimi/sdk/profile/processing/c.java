package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.processing.j f31881a;

    public c(io.mimi.sdk.processing.j state) {
        kotlin.jvm.internal.h.g(state, "state");
        this.f31881a = state;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.h.b(this.f31881a, ((c) obj).f31881a);
    }

    public final int hashCode() {
        return this.f31881a.hashCode();
    }

    public final String toString() {
        return "IsEnabledParameterChanged(state=" + this.f31881a + ')';
    }
}
