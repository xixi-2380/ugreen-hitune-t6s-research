package io.mimi.sdk.testflow.shared.interruption.monitor;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f32189a;

    public c(Class cls) {
        this.f32189a = cls;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && h.b(this.f32189a, ((c) obj).f32189a);
    }

    public final int hashCode() {
        return this.f32189a.hashCode();
    }

    public final String toString() {
        return "ClearInterruption(type=" + this.f32189a + ')';
    }
}
