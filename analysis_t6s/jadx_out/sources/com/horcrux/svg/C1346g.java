package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.horcrux.svg.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1346g extends RenderableView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f22420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f22421b;
    public S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f22422d;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        double dRelativeOnWidth = relativeOnWidth(this.f22420a);
        double dRelativeOnHeight = relativeOnHeight(this.f22421b);
        double dRelativeOnWidth2 = relativeOnWidth(this.c);
        double dRelativeOnHeight2 = relativeOnHeight(this.f22422d);
        double d10 = dRelativeOnWidth - dRelativeOnWidth2;
        double d11 = dRelativeOnHeight - dRelativeOnHeight2;
        double d12 = dRelativeOnWidth + dRelativeOnWidth2;
        double d13 = dRelativeOnHeight + dRelativeOnHeight2;
        path.addOval(new RectF((float) d10, (float) d11, (float) d12, (float) d13), Path.Direction.CW);
        ArrayList<E> arrayList = new ArrayList<>();
        this.elements = arrayList;
        arrayList.add(new E(ElementType.kCGPathElementMoveToPoint, new I[]{new I(dRelativeOnWidth, d11)}));
        ArrayList<E> arrayList2 = this.elements;
        ElementType elementType = ElementType.kCGPathElementAddLineToPoint;
        arrayList2.add(new E(elementType, new I[]{new I(dRelativeOnWidth, d11), new I(d12, dRelativeOnHeight)}));
        this.elements.add(new E(elementType, new I[]{new I(d12, dRelativeOnHeight), new I(dRelativeOnWidth, d13)}));
        this.elements.add(new E(elementType, new I[]{new I(dRelativeOnWidth, d13), new I(d10, dRelativeOnHeight)}));
        this.elements.add(new E(elementType, new I[]{new I(d10, dRelativeOnHeight), new I(dRelativeOnWidth, d11)}));
        return path;
    }
}
