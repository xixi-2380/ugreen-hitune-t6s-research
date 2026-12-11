package com.ugreen.common;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27561a;

    public d(String str) {
        this.f27561a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.h.b(this.f27561a, ((d) obj).f27561a);
    }

    public final int hashCode() {
        return this.f27561a.hashCode();
    }

    public final String toString() {
        return o.C("DeviceFirstConnectionAttemptEndedEvent(mac=", this.f27561a, ")");
    }
}
