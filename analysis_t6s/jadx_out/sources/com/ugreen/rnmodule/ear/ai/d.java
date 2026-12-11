package com.ugreen.rnmodule.ear.ai;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29445a;

    public d(boolean z10) {
        this.f29445a = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f29445a == ((d) obj).f29445a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f29445a);
    }

    public final String toString() {
        return "AiChatStateChange(isStart=" + this.f29445a + ")";
    }
}
