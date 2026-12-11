package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends com.bumptech.glide.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f19833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f19835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z0 f19836h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f19837i;

    public w0(z0 z0Var, float f10, float f11) {
        this.f19833e = 1;
        this.f19836h = z0Var;
        this.f19837i = new RectF();
        this.f19834f = f10;
        this.f19835g = f11;
    }

    @Override // com.bumptech.glide.c
    public final void K(String str) {
        String str2;
        switch (this.f19833e) {
            case 0:
                z0 z0Var = this.f19836h;
                if (z0Var.V()) {
                    Path path = new Path();
                    str2 = str;
                    z0Var.c.f19844d.getTextPath(str2, 0, str.length(), this.f19834f, this.f19835g, path);
                    ((Path) this.f19837i).addPath(path);
                } else {
                    str2 = str;
                }
                this.f19834f = z0Var.c.f19844d.measureText(str2) + this.f19834f;
                break;
            default:
                z0 z0Var2 = this.f19836h;
                if (z0Var2.V()) {
                    Rect rect = new Rect();
                    z0Var2.c.f19844d.getTextBounds(str, 0, str.length(), rect);
                    RectF rectF = new RectF(rect);
                    rectF.offset(this.f19834f, this.f19835g);
                    ((RectF) this.f19837i).union(rectF);
                }
                this.f19834f = z0Var2.c.f19844d.measureText(str) + this.f19834f;
                break;
        }
    }

    @Override // com.bumptech.glide.c
    public final boolean n(j0 j0Var) {
        switch (this.f19833e) {
            case 0:
                if (!(j0Var instanceof k0)) {
                    return true;
                }
                Log.w("SVGAndroidRenderer", "Using <textPath> elements in a clip path is not supported.");
                return false;
            default:
                if (!(j0Var instanceof k0)) {
                    return true;
                }
                k0 k0Var = (k0) j0Var;
                W wD = j0Var.f19744a.d(k0Var.f19774n);
                if (wD == null) {
                    z0.o("TextPath path reference '%s' not found", k0Var.f19774n);
                } else {
                    H h10 = (H) wD;
                    t0 t0Var = new t0(h10.f19660o);
                    Matrix matrix = h10.f19841n;
                    Path path = t0Var.f19819a;
                    if (matrix != null) {
                        path.transform(matrix);
                    }
                    RectF rectF = new RectF();
                    path.computeBounds(rectF, true);
                    ((RectF) this.f19837i).union(rectF);
                }
                return false;
        }
    }

    public w0(z0 z0Var, float f10, float f11, Path path) {
        this.f19833e = 0;
        this.f19836h = z0Var;
        this.f19834f = f10;
        this.f19835g = f11;
        this.f19837i = path;
    }
}
