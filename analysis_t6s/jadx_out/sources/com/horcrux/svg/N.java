package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class N extends RenderableView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f22400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f22401b;
    public S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f22402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public S f22403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f22404f;

    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        double dRelativeOnWidth;
        double dRelativeOnHeight;
        double d10;
        double d11;
        Path path = new Path();
        double dRelativeOnWidth2 = relativeOnWidth(this.f22400a);
        double dRelativeOnHeight2 = relativeOnHeight(this.f22401b);
        double dRelativeOnWidth3 = relativeOnWidth(this.c);
        double dRelativeOnHeight3 = relativeOnHeight(this.f22402d);
        S s10 = this.f22403e;
        if (s10 == null && this.f22404f == null) {
            path.addRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), Path.Direction.CW);
            path.close();
        } else {
            if (s10 == null) {
                dRelativeOnWidth = relativeOnHeight(this.f22404f);
            } else {
                if (this.f22404f == null) {
                    dRelativeOnWidth = relativeOnWidth(s10);
                } else {
                    dRelativeOnWidth = relativeOnWidth(s10);
                    dRelativeOnHeight = relativeOnHeight(this.f22404f);
                }
                d10 = dRelativeOnWidth3 / 2.0d;
                if (dRelativeOnWidth > d10) {
                    dRelativeOnWidth = d10;
                }
                d11 = dRelativeOnHeight3 / 2.0d;
                if (dRelativeOnHeight > d11) {
                    dRelativeOnHeight = d11;
                }
                path.addRoundRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
            }
            dRelativeOnHeight = dRelativeOnWidth;
            d10 = dRelativeOnWidth3 / 2.0d;
            if (dRelativeOnWidth > d10) {
                dRelativeOnWidth = d10;
            }
            d11 = dRelativeOnHeight3 / 2.0d;
            if (dRelativeOnHeight > d11) {
                dRelativeOnHeight = d11;
            }
            path.addRoundRect((float) dRelativeOnWidth2, (float) dRelativeOnHeight2, (float) (dRelativeOnWidth2 + dRelativeOnWidth3), (float) (dRelativeOnHeight2 + dRelativeOnHeight3), (float) dRelativeOnWidth, (float) dRelativeOnHeight, Path.Direction.CW);
        }
        ArrayList<E> arrayList = new ArrayList<>();
        this.elements = arrayList;
        arrayList.add(new E(ElementType.kCGPathElementMoveToPoint, new I[]{new I(dRelativeOnWidth2, dRelativeOnHeight2)}));
        ArrayList<E> arrayList2 = this.elements;
        ElementType elementType = ElementType.kCGPathElementAddLineToPoint;
        double d12 = dRelativeOnWidth3 + dRelativeOnWidth2;
        arrayList2.add(new E(elementType, new I[]{new I(d12, dRelativeOnHeight2)}));
        double d13 = dRelativeOnHeight2 + dRelativeOnHeight3;
        this.elements.add(new E(elementType, new I[]{new I(d12, d13)}));
        this.elements.add(new E(elementType, new I[]{new I(dRelativeOnWidth2, d13)}));
        this.elements.add(new E(elementType, new I[]{new I(dRelativeOnWidth2, dRelativeOnHeight2)}));
        return path;
    }
}
