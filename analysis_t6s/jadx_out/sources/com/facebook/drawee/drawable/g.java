package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.alibaba.fastjson.asm.Opcodes;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f19961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19962b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Matrix f19963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f19964e;

    public g(BitmapDrawable bitmapDrawable, int i3, int i10) {
        super(bitmapDrawable);
        this.f19961a = new Matrix();
        this.f19962b = i3 - (i3 % 90);
        this.c = (i10 < 0 || i10 > 8) ? 0 : i10;
        this.f19963d = new Matrix();
        this.f19964e = new RectF();
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i3;
        kotlin.jvm.internal.h.g(canvas, "canvas");
        if (this.f19962b <= 0 && ((i3 = this.c) == 0 || i3 == 1)) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.concat(this.f19961a);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i3 = this.c;
        return (i3 == 5 || i3 == 7 || this.f19962b % Opcodes.GETFIELD != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i3 = this.c;
        return (i3 == 5 || i3 == 7 || this.f19962b % Opcodes.GETFIELD != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // com.facebook.drawee.drawable.f, com.facebook.drawee.drawable.t
    public final void getTransform(Matrix transform) {
        kotlin.jvm.internal.h.g(transform, "transform");
        getParentTransform(transform);
        Matrix matrix = this.f19961a;
        if (matrix.isIdentity()) {
            return;
        }
        transform.preConcat(matrix);
    }

    @Override // com.facebook.drawee.drawable.f, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        kotlin.jvm.internal.h.g(bounds, "bounds");
        Drawable current = getCurrent();
        if (current == null) {
            return;
        }
        int i3 = this.c;
        int i10 = this.f19962b;
        if (i10 <= 0 && (i3 == 0 || i3 == 1)) {
            current.setBounds(bounds);
            return;
        }
        Matrix matrix = this.f19961a;
        if (i3 == 2) {
            matrix.setScale(-1.0f, 1.0f);
        } else if (i3 == 7) {
            matrix.setRotate(270.0f, bounds.centerX(), bounds.centerY());
            matrix.postScale(-1.0f, 1.0f);
        } else if (i3 == 4) {
            matrix.setScale(1.0f, -1.0f);
        } else if (i3 != 5) {
            matrix.setRotate(i10, bounds.centerX(), bounds.centerY());
        } else {
            matrix.setRotate(270.0f, bounds.centerX(), bounds.centerY());
            matrix.postScale(1.0f, -1.0f);
        }
        Matrix matrix2 = this.f19963d;
        matrix2.reset();
        matrix.invert(matrix2);
        RectF rectF = this.f19964e;
        rectF.set(bounds);
        matrix2.mapRect(rectF);
        current.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
