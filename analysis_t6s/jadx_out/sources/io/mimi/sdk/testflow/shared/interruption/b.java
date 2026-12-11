package io.mimi.sdk.testflow.shared.interruption;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f32169a;

    public b(k current) {
        kotlin.jvm.internal.h.g(current, "current");
        this.f32169a = current;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && kotlin.jvm.internal.h.b(this.f32169a, ((b) obj).f32169a);
    }

    public final int hashCode() {
        return this.f32169a.hashCode();
    }

    public final String toString() {
        return "Interrupted(current=" + this.f32169a + ')';
    }
}
