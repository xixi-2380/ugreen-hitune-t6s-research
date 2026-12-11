package com.google.android.exoplayer2;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20585b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20587e;

    public A(long j, long j2, long j3, float f10, float f11) {
        this.f20584a = j;
        this.f20585b = j2;
        this.c = j3;
        this.f20586d = f10;
        this.f20587e = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return this.f20584a == a2.f20584a && this.f20585b == a2.f20585b && this.c == a2.c && this.f20586d == a2.f20586d && this.f20587e == a2.f20587e;
    }

    public final int hashCode() {
        long j = this.f20584a;
        long j2 = this.f20585b;
        int i3 = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.c;
        int i10 = (i3 + ((int) ((j3 >>> 32) ^ j3))) * 31;
        float f10 = this.f20586d;
        int iFloatToIntBits = (i10 + (f10 != CropImageView.DEFAULT_ASPECT_RATIO ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.f20587e;
        return iFloatToIntBits + (f11 != CropImageView.DEFAULT_ASPECT_RATIO ? Float.floatToIntBits(f11) : 0);
    }
}
