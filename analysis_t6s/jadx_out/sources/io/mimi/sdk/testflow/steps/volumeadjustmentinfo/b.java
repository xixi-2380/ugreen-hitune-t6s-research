package io.mimi.sdk.testflow.steps.volumeadjustmentinfo;

import io.mimi.sdk.testflow.shared.interruption.k;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f32525a;

    public b(k interruption) {
        h.g(interruption, "interruption");
        this.f32525a = interruption;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && h.b(this.f32525a, ((b) obj).f32525a);
    }

    public final int hashCode() {
        return this.f32525a.hashCode();
    }

    public final String toString() {
        return "Interrupted(interruption=" + this.f32525a + ')';
    }
}
