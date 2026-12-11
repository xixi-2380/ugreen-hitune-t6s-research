package com.ugreen.iot.viewModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class H0 extends I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29141a;

    public H0(String str) {
        this.f29141a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof H0) && kotlin.jvm.internal.h.b(this.f29141a, ((H0) obj).f29141a);
    }

    public final int hashCode() {
        Object obj = this.f29141a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Success(data=" + this.f29141a + ")";
    }
}
