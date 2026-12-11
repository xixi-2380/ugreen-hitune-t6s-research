package io.mimi.sdk.testflow.shared.interruption.monitor;

import io.mimi.sdk.testflow.shared.interruption.k;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f32190a;

    public d(k kVar) {
        this.f32190a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && h.b(this.f32190a, ((d) obj).f32190a);
    }

    public final int hashCode() {
        return this.f32190a.hashCode();
    }

    public final String toString() {
        return "RequestInterruption(interruption=" + this.f32190a + ')';
    }
}
