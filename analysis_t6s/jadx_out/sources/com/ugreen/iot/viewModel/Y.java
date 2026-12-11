package com.ugreen.iot.viewModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class Y extends Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29190a;

    public Y(String str) {
        this.f29190a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Y) && kotlin.jvm.internal.h.b(this.f29190a, ((Y) obj).f29190a);
    }

    public final int hashCode() {
        return this.f29190a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("Success(path=", this.f29190a, ")");
    }
}
