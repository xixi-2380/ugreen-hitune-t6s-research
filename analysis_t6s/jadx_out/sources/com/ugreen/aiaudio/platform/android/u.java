package com.ugreen.aiaudio.platform.android;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27276b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27277d;

    public u(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f27275a = z10;
        this.f27276b = z11;
        this.c = z12;
        this.f27277d = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f27275a == uVar.f27275a && this.f27276b == uVar.f27276b && this.c == uVar.c && this.f27277d == uVar.f27277d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f27277d) + d1.e(d1.e(d1.e(d1.e(Boolean.hashCode(this.f27275a) * 31, 31, true), 31, this.f27276b), 31, this.c), 31, false);
    }

    public final String toString() {
        StringBuilder sbQ = androidx.media3.common.d.q("AndroidRecordingFocusSpec(modernApi=", ", transientExclusive=true, voiceCommunicationUsage=", ", speechContent=", this.f27275a, this.f27276b);
        sbQ.append(this.c);
        sbQ.append(", acceptsDelayedFocus=false, legacyVoiceCallStream=");
        sbQ.append(this.f27277d);
        sbQ.append(")");
        return sbQ.toString();
    }
}
