package com.ugreen.iot.viewModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F0 extends I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29137a;

    public F0(String message) {
        kotlin.jvm.internal.h.g(message, "message");
        this.f29137a = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F0) && kotlin.jvm.internal.h.b(this.f29137a, ((F0) obj).f29137a);
    }

    public final int hashCode() {
        return this.f29137a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("Error(message=", this.f29137a, ")");
    }
}
