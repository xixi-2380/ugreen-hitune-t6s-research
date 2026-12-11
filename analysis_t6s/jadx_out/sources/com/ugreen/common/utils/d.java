package com.ugreen.common.utils;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f27682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f27683b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f27684d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f27682a, dVar.f27682a) == 0 && Float.compare(this.f27683b, dVar.f27683b) == 0 && Float.compare(this.c, dVar.c) == 0 && Float.compare(this.f27684d, dVar.f27684d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f27684d) + d1.b(d1.b(Float.hashCode(this.f27682a) * 31, this.f27683b, 31), this.c, 31);
    }

    public final String toString() {
        return "CornerRadius(topLeft=" + this.f27682a + ", topRight=" + this.f27683b + ", bottomRight=" + this.c + ", bottomLeft=" + this.f27684d + ")";
    }
}
