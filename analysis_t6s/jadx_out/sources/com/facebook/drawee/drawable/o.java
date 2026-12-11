package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f20012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20013b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f20014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Matrix f20015e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Drawable drawable, q scaleType) {
        super(drawable);
        kotlin.jvm.internal.h.g(scaleType, "scaleType");
        this.f20015e = new Matrix();
        this.f20012a = scaleType;
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        kotlin.jvm.internal.h.g(canvas, "canvas");
        Drawable current = getCurrent();
        if (current != null && (this.f20013b != current.getIntrinsicWidth() || this.c != current.getIntrinsicHeight())) {
            h();
        }
        if (this.f20014d == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.f20014d);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.f, com.facebook.drawee.drawable.t
    public final void getTransform(Matrix transform) {
        kotlin.jvm.internal.h.g(transform, "transform");
        getParentTransform(transform);
        Drawable current = getCurrent();
        if (current != null && (this.f20013b != current.getIntrinsicWidth() || this.c != current.getIntrinsicHeight())) {
            h();
        }
        Matrix matrix = this.f20014d;
        if (matrix != null) {
            transform.preConcat(matrix);
        }
    }

    public final void h() {
        Drawable current = getCurrent();
        if (current == null) {
            this.c = 0;
            this.f20013b = 0;
            this.f20014d = null;
            return;
        }
        Rect bounds = getBounds();
        kotlin.jvm.internal.h.f(bounds, "getBounds(...)");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        int intrinsicWidth = current.getIntrinsicWidth();
        this.f20013b = intrinsicWidth;
        int intrinsicHeight = current.getIntrinsicHeight();
        this.c = intrinsicHeight;
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            current.setBounds(bounds);
            this.f20014d = null;
            return;
        }
        if (intrinsicWidth == iWidth && intrinsicHeight == iHeight) {
            current.setBounds(bounds);
            this.f20014d = null;
        } else {
            if (this.f20012a == r.f20022i) {
                current.setBounds(bounds);
                this.f20014d = null;
                return;
            }
            current.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            Matrix matrix = this.f20015e;
            matrix.reset();
            this.f20012a.getTransform(matrix, bounds, intrinsicWidth, intrinsicHeight, 0.5f, 0.5f);
            this.f20014d = matrix;
        }
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        kotlin.jvm.internal.h.g(bounds, "bounds");
        h();
    }

    @Override // com.facebook.drawee.drawable.f
    public final Drawable setCurrent(Drawable drawable) {
        Drawable current = super.setCurrent(drawable);
        h();
        return current;
    }
}
