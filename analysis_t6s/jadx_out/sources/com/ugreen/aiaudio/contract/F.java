package com.ugreen.aiaudio.contract;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f26982a;

    public F(Object obj) {
        this.f26982a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof F) && kotlin.jvm.internal.h.b(this.f26982a, ((F) obj).f26982a);
    }

    public final int hashCode() {
        Object obj = this.f26982a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Success(value=" + this.f26982a + ")";
    }
}
