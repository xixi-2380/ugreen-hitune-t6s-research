package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.facebook.react.common.ReactConstants;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class F0 extends RenderableView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f22361b;
    public S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f22362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public S f22363e;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f10) {
        Canvas canvas2;
        Paint paint2;
        VirtualView definedTemplate = getSvgView().getDefinedTemplate(this.f22360a);
        if (definedTemplate == null) {
            p252u2.a.t(ReactConstants.TAG, "`Use` element expected a pre-defined svg template as `href` prop, template named: " + this.f22360a + " is not defined.");
            return;
        }
        definedTemplate.clearCache();
        canvas.translate((float) relativeOnWidth(this.f22361b), (float) relativeOnHeight(this.c));
        boolean z10 = definedTemplate instanceof RenderableView;
        if (z10) {
            ((RenderableView) definedTemplate).mergeProperties(this);
        }
        int iSaveAndSetupCanvas = definedTemplate.saveAndSetupCanvas(canvas, this.mCTM);
        clip(canvas, paint);
        if (definedTemplate instanceof A0) {
            canvas2 = canvas;
            paint2 = paint;
            ((A0) definedTemplate).i(canvas2, paint2, f10, (float) relativeOnWidth(this.f22362d), (float) relativeOnHeight(this.f22363e));
        } else {
            canvas2 = canvas;
            paint2 = paint;
            definedTemplate.draw(canvas2, paint2, f10 * this.mOpacity);
        }
        RectF rectF = new RectF();
        getPath(canvas2, paint2).computeBounds(rectF, true);
        canvas2.getMatrix().mapRect(rectF);
        setClientRect(rectF);
        definedTemplate.restoreCanvas(canvas2, iSaveAndSetupCanvas);
        if (z10) {
            ((RenderableView) definedTemplate).resetProperties();
        }
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        VirtualView definedTemplate = getSvgView().getDefinedTemplate(this.f22360a);
        if (definedTemplate == null) {
            p252u2.a.t(ReactConstants.TAG, "`Use` element expected a pre-defined svg template as `href` prop, template named: " + this.f22360a + " is not defined.");
            return null;
        }
        Path path = definedTemplate.getPath(canvas, paint);
        Path path2 = new Path();
        Matrix matrix = new Matrix();
        matrix.setTranslate((float) relativeOnWidth(this.f22361b), (float) relativeOnHeight(this.c));
        path.transform(matrix, path2);
        return path2;
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final int hitTest(float[] fArr) {
        if (this.mInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            VirtualView definedTemplate = getSvgView().getDefinedTemplate(this.f22360a);
            if (definedTemplate == null) {
                p252u2.a.t(ReactConstants.TAG, "`Use` element expected a pre-defined svg template as `href` prop, template named: " + this.f22360a + " is not defined.");
                return -1;
            }
            int iHitTest = definedTemplate.hitTest(fArr2);
            if (iHitTest != -1) {
                return (definedTemplate.isResponsible() || iHitTest != definedTemplate.getId()) ? iHitTest : getId();
            }
        }
        return -1;
    }
}
