package com.ugreen.common;

import androidx.appcompat.widget.d1;
import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27619b;
    public final boolean c;

    public e(String mac, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(mac, "mac");
        this.f27618a = mac;
        this.f27619b = z10;
        this.c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.h.b(this.f27618a, eVar.f27618a) && this.f27619b == eVar.f27619b && this.c == eVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + d1.e(this.f27618a.hashCode() * 31, 31, this.f27619b);
    }

    public final String toString() {
        return AbstractC1141j.q(androidx.media3.common.d.p("DeviceFirstConnectionStateEvent(mac=", this.f27618a, ", classicConnected=", this.f27619b, ", dataChannelConnected="), this.c, ")");
    }
}
