package io.mimi.sdk.ux.flow;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32568a;

    public d(List steps) {
        kotlin.jvm.internal.h.g(steps, "steps");
        this.f32568a = steps;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.h.b(this.f32568a, ((d) obj).f32568a);
    }

    public final int hashCode() {
        return this.f32568a.hashCode();
    }

    public final String toString() {
        return D0.c.o(new StringBuilder("Flow(steps="), this.f32568a, ')');
    }
}
