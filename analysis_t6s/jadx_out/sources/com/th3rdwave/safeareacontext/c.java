package com.th3rdwave.safeareacontext;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26791b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26792d;

    public c(float f10, float f11, float f12, float f13) {
        this.f26790a = f10;
        this.f26791b = f11;
        this.c = f12;
        this.f26792d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f26790a, cVar.f26790a) == 0 && Float.compare(this.f26791b, cVar.f26791b) == 0 && Float.compare(this.c, cVar.c) == 0 && Float.compare(this.f26792d, cVar.f26792d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26792d) + d1.b(d1.b(Float.hashCode(this.f26790a) * 31, this.f26791b, 31), this.c, 31);
    }

    public final String toString() {
        return "Rect(x=" + this.f26790a + ", y=" + this.f26791b + ", width=" + this.c + ", height=" + this.f26792d + ")";
    }
}
