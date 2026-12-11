package com.horcrux.svg;

import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.react.bridge.Dynamic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FilterRegion {
    S mH;
    S mW;
    S mX;
    S mY;

    private double getRelativeOrDefault(VirtualView virtualView, S s10, float f10, double d10) {
        return (s10 == null || s10.f22409b == SVGLength$UnitType.UNKNOWN) ? d10 : virtualView.relativeOn(s10, f10);
    }

    public Rect getCropRect(VirtualView virtualView, FilterProperties$Units filterProperties$Units, RectF rectF) {
        double dRelativeOnFraction;
        double relativeOrDefault;
        double dRelativeOnFraction2;
        double dRelativeOnFraction3;
        if (rectF == null) {
            return new Rect(0, 0, 0, 0);
        }
        if (filterProperties$Units == FilterProperties$Units.OBJECT_BOUNDING_BOX) {
            dRelativeOnFraction = virtualView.relativeOnFraction(this.mX, rectF.width()) + ((double) rectF.left);
            dRelativeOnFraction3 = virtualView.relativeOnFraction(this.mY, rectF.height()) + ((double) rectF.top);
            dRelativeOnFraction2 = virtualView.relativeOnFraction(this.mW, rectF.width());
            relativeOrDefault = virtualView.relativeOnFraction(this.mH, rectF.height());
        } else {
            float canvasWidth = virtualView.getSvgView().getCanvasWidth();
            float canvasHeight = virtualView.getSvgView().getCanvasHeight();
            double relativeOrDefault2 = getRelativeOrDefault(virtualView, this.mX, canvasWidth, rectF.left);
            double relativeOrDefault3 = getRelativeOrDefault(virtualView, this.mY, canvasHeight, rectF.top);
            double relativeOrDefault4 = getRelativeOrDefault(virtualView, this.mW, canvasWidth, rectF.width());
            dRelativeOnFraction = relativeOrDefault2;
            relativeOrDefault = getRelativeOrDefault(virtualView, this.mH, canvasHeight, rectF.height());
            dRelativeOnFraction2 = relativeOrDefault4;
            dRelativeOnFraction3 = relativeOrDefault3;
        }
        return new Rect((int) dRelativeOnFraction, (int) dRelativeOnFraction3, (int) (dRelativeOnFraction + dRelativeOnFraction2), (int) (dRelativeOnFraction3 + relativeOrDefault));
    }

    public void setHeight(Dynamic dynamic) {
        this.mH = S.b(dynamic);
    }

    public void setWidth(Dynamic dynamic) {
        this.mW = S.b(dynamic);
    }

    public void setX(Dynamic dynamic) {
        this.mX = S.b(dynamic);
    }

    public void setY(Dynamic dynamic) {
        this.mY = S.b(dynamic);
    }
}
