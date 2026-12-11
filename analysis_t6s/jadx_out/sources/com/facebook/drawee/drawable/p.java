package com.facebook.drawee.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements q {
    @Override // com.facebook.drawee.drawable.q
    public Matrix getTransform(Matrix matrix, Rect rect, int i3, int i10, float f10, float f11) {
        getTransformImpl(matrix, rect, i3, i10, f10, f11, rect.width() / i3, rect.height() / i10);
        return matrix;
    }

    public abstract void getTransformImpl(Matrix matrix, Rect rect, int i3, int i10, float f10, float f11, float f12, float f13);
}
