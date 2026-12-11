package io.mimi.sdk.testflow.steps.explanation;

import io.mimi.sdk.testflow.shared.interruption.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f32266a;

    public d(k interruption) {
        kotlin.jvm.internal.h.g(interruption, "interruption");
        this.f32266a = interruption;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.h.b(this.f32266a, ((d) obj).f32266a);
    }

    public final int hashCode() {
        return this.f32266a.hashCode();
    }

    public final String toString() {
        return "Interrupted(interruption=" + this.f32266a + ')';
    }
}
