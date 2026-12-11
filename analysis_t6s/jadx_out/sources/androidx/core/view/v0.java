package androidx.core.view;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f12796b;
    public final Interpolator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12797d;

    public v0(int i3, Interpolator interpolator, long j) {
        this.f12795a = i3;
        this.c = interpolator;
        this.f12797d = j;
    }

    public long a() {
        return this.f12797d;
    }

    public float b() {
        Interpolator interpolator = this.c;
        return interpolator != null ? interpolator.getInterpolation(this.f12796b) : this.f12796b;
    }

    public int c() {
        return this.f12795a;
    }

    public void d(float f10) {
        this.f12796b = f10;
    }
}
