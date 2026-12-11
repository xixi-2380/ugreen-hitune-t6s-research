package com.ugreen.mimi.api;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29327a;

    public e(long j) {
        this.f29327a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f29327a == ((e) obj).f29327a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f29327a);
    }

    public final String toString() {
        return o.j(this.f29327a, "MimiBindingCommitGate(initialPresetRevision=", ")");
    }
}
