package com.caverock.androidsvg;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f19819a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f19820b;
    public float c;

    public t0(G0 g3) {
        if (g3 == null) {
            return;
        }
        g3.n(this);
    }

    @Override // com.caverock.androidsvg.I
    public final void a(float f10, float f11, float f12, float f13) {
        this.f19819a.quadTo(f10, f11, f12, f13);
        this.f19820b = f12;
        this.c = f13;
    }

    @Override // com.caverock.androidsvg.I
    public final void b(float f10, float f11) {
        this.f19819a.moveTo(f10, f11);
        this.f19820b = f10;
        this.c = f11;
    }

    @Override // com.caverock.androidsvg.I
    public final void c(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f19819a.cubicTo(f10, f11, f12, f13, f14, f15);
        this.f19820b = f14;
        this.c = f15;
    }

    @Override // com.caverock.androidsvg.I
    public final void close() {
        this.f19819a.close();
    }

    @Override // com.caverock.androidsvg.I
    public final void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        z0.a(this.f19820b, this.c, f10, f11, f12, z10, z11, f13, f14, this);
        this.f19820b = f13;
        this.c = f14;
    }

    @Override // com.caverock.androidsvg.I
    public final void e(float f10, float f11) {
        this.f19819a.lineTo(f10, f11);
        this.f19820b = f10;
        this.c = f11;
    }
}
