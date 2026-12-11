package com.ugreen.aiaudio.contract;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z0 implements A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27113a;

    public z0(int i3) {
        this.f27113a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z0) && this.f27113a == ((z0) obj).f27113a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27113a);
    }

    public final String toString() {
        return d1.m(this.f27113a, "Volume(value=", ")");
    }
}
