package com.ugreen.iot.viewModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class X extends Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29189a;

    public X(String error) {
        kotlin.jvm.internal.h.g(error, "error");
        this.f29189a = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof X) && kotlin.jvm.internal.h.b(this.f29189a, ((X) obj).f29189a);
    }

    public final int hashCode() {
        return this.f29189a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("Failure(error=", this.f29189a, ")");
    }
}
