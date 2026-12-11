package io.mimi.sdk.profile.onboarding;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Exception f31832a;

    public s(Exception exc) {
        this.f31832a = exc;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && kotlin.jvm.internal.h.b(this.f31832a, ((s) obj).f31832a);
    }

    public final int hashCode() {
        return this.f31832a.hashCode();
    }

    public final String toString() {
        return "Error(exception=" + this.f31832a + ')';
    }
}
