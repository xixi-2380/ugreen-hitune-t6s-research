package com.caverock.androidsvg;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f19634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SVG$Unit f19635b;

    public B(float f10, SVG$Unit sVG$Unit) {
        this.f19634a = f10;
        this.f19635b = sVG$Unit;
    }

    public final float b(z0 z0Var) {
        float fSqrt;
        if (this.f19635b != SVG$Unit.percent) {
            return e(z0Var);
        }
        x0 x0Var = z0Var.c;
        F.b bVar = x0Var.f19847g;
        if (bVar == null) {
            bVar = x0Var.f19846f;
        }
        float f10 = this.f19634a;
        if (bVar == null) {
            return f10;
        }
        float f11 = bVar.f1548d;
        float f12 = bVar.f1549e;
        if (f11 == f12) {
            fSqrt = f10 * f11;
        } else {
            fSqrt = f10 * ((float) (Math.sqrt((f12 * f12) + (f11 * f11)) / 1.414213562373095d));
        }
        return fSqrt / 100.0f;
    }

    public final float c(z0 z0Var, float f10) {
        return this.f19635b == SVG$Unit.percent ? (this.f19634a * f10) / 100.0f : e(z0Var);
    }

    public final float d() {
        float f10;
        float f11;
        int i3 = AbstractC1067p.f19796a[this.f19635b.ordinal()];
        float f12 = this.f19634a;
        if (i3 == 1) {
            return f12;
        }
        switch (i3) {
            case 4:
                return f12 * 96.0f;
            case 5:
                f10 = f12 * 96.0f;
                f11 = 2.54f;
                break;
            case 6:
                f10 = f12 * 96.0f;
                f11 = 25.4f;
                break;
            case 7:
                f10 = f12 * 96.0f;
                f11 = 72.0f;
                break;
            case 8:
                f10 = f12 * 96.0f;
                f11 = 6.0f;
                break;
            default:
                return f12;
        }
        return f10 / f11;
    }

    public final float e(z0 z0Var) {
        float textSize;
        int i3 = AbstractC1067p.f19796a[this.f19635b.ordinal()];
        float f10 = this.f19634a;
        switch (i3) {
            case 2:
                textSize = z0Var.c.f19844d.getTextSize();
                break;
            case 3:
                textSize = z0Var.c.f19844d.getTextSize() / 2.0f;
                break;
            case 4:
                z0Var.getClass();
                return f10 * 96.0f;
            case 5:
                z0Var.getClass();
                return (f10 * 96.0f) / 2.54f;
            case 6:
                z0Var.getClass();
                return (f10 * 96.0f) / 25.4f;
            case 7:
                z0Var.getClass();
                return (f10 * 96.0f) / 72.0f;
            case 8:
                z0Var.getClass();
                return (f10 * 96.0f) / 6.0f;
            case 9:
                x0 x0Var = z0Var.c;
                F.b bVar = x0Var.f19847g;
                if (bVar == null) {
                    bVar = x0Var.f19846f;
                }
                if (bVar != null) {
                    return (f10 * bVar.f1548d) / 100.0f;
                }
            default:
                return f10;
        }
        return textSize * f10;
    }

    public final float f(z0 z0Var) {
        if (this.f19635b != SVG$Unit.percent) {
            return e(z0Var);
        }
        x0 x0Var = z0Var.c;
        F.b bVar = x0Var.f19847g;
        if (bVar == null) {
            bVar = x0Var.f19846f;
        }
        float f10 = this.f19634a;
        return bVar == null ? f10 : (f10 * bVar.f1549e) / 100.0f;
    }

    public final boolean g() {
        return this.f19634a < CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final boolean h() {
        return this.f19634a == CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final String toString() {
        return String.valueOf(this.f19634a) + this.f19635b;
    }

    public B(float f10) {
        this.f19634a = f10;
        this.f19635b = SVG$Unit.px;
    }
}
