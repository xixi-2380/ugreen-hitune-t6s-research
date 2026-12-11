package com.caverock.androidsvg;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f19814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19815b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f19816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19817e = false;

    public s0(float f10, float f11, float f12, float f13) {
        this.c = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f19816d = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f19814a = f10;
        this.f19815b = f11;
        double dSqrt = Math.sqrt((f13 * f13) + (f12 * f12));
        if (dSqrt != 0.0d) {
            this.c = (float) (((double) f12) / dSqrt);
            this.f19816d = (float) (((double) f13) / dSqrt);
        }
    }

    public final void a(float f10, float f11) {
        float f12 = f10 - this.f19814a;
        float f13 = f11 - this.f19815b;
        double dSqrt = Math.sqrt((f13 * f13) + (f12 * f12));
        if (dSqrt != 0.0d) {
            f12 = (float) (((double) f12) / dSqrt);
            f13 = (float) (((double) f13) / dSqrt);
        }
        float f14 = this.c;
        if (f12 != (-f14) || f13 != (-this.f19816d)) {
            this.c = f14 + f12;
            this.f19816d += f13;
        } else {
            this.f19817e = true;
            this.c = -f13;
            this.f19816d = f12;
        }
    }

    public final void b(s0 s0Var) {
        float f10 = s0Var.c;
        float f11 = this.c;
        if (f10 == (-f11)) {
            float f12 = s0Var.f19816d;
            if (f12 == (-this.f19816d)) {
                this.f19817e = true;
                this.c = -f12;
                this.f19816d = s0Var.c;
                return;
            }
        }
        this.c = f11 + f10;
        this.f19816d += s0Var.f19816d;
    }

    public final String toString() {
        return "(" + this.f19814a + "," + this.f19815b + " " + this.c + "," + this.f19816d + ")";
    }
}
