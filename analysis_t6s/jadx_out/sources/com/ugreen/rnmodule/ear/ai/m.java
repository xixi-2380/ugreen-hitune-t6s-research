package com.ugreen.rnmodule.ear.ai;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29501a;

    public m(int i3) {
        this.f29501a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && this.f29501a == ((m) obj).f29501a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29501a);
    }

    public final String toString() {
        return d1.m(this.f29501a, "RecordingStatusUpdate(status=", ")");
    }
}
