package com.ugreen.iot.viewModel;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1627k0 extends l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29243a;

    public C1627k0(String value) {
        kotlin.jvm.internal.h.g(value, "value");
        this.f29243a = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1627k0) && kotlin.jvm.internal.h.b(this.f29243a, ((C1627k0) obj).f29243a);
    }

    public final int hashCode() {
        return this.f29243a.hashCode();
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.C("DynamicString(value=", this.f29243a, ")");
    }
}
