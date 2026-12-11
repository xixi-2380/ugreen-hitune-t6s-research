package io.mimi.sdk.profile.processing;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final io.mimi.sdk.processing.o f31883a;

    public e(io.mimi.sdk.processing.o session) {
        kotlin.jvm.internal.h.g(session, "session");
        this.f31883a = session;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.h.b(this.f31883a, ((e) obj).f31883a);
    }

    public final int hashCode() {
        return this.f31883a.hashCode();
    }

    public final String toString() {
        return "SessionActivated(session=" + this.f31883a + ')';
    }
}
