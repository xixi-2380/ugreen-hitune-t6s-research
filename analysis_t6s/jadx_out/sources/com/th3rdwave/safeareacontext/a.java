package com.th3rdwave.safeareacontext;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f26786b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26787d;

    public a(float f10, float f11, float f12, float f13) {
        this.f26785a = f10;
        this.f26786b = f11;
        this.c = f12;
        this.f26787d = f13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f26785a, aVar.f26785a) == 0 && Float.compare(this.f26786b, aVar.f26786b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.f26787d, aVar.f26787d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26787d) + d1.b(d1.b(Float.hashCode(this.f26785a) * 31, this.f26786b, 31), this.c, 31);
    }

    public final String toString() {
        return "EdgeInsets(top=" + this.f26785a + ", right=" + this.f26786b + ", bottom=" + this.c + ", left=" + this.f26787d + ")";
    }
}
