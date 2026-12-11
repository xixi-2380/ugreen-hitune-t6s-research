package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.horcrux.svg.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1336b extends RenderableView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f22417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f22418b;
    public S c;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        double dRelativeOnWidth = relativeOnWidth(this.f22417a);
        double dRelativeOnHeight = relativeOnHeight(this.f22418b);
        double dRelativeOnOther = relativeOnOther(this.c);
        path.addCircle((float) dRelativeOnWidth, (float) dRelativeOnHeight, (float) dRelativeOnOther, Path.Direction.CW);
        ArrayList<E> arrayList = new ArrayList<>();
        this.elements = arrayList;
        double d10 = dRelativeOnHeight - dRelativeOnOther;
        arrayList.add(new E(ElementType.kCGPathElementMoveToPoint, new I[]{new I(dRelativeOnWidth, d10)}));
        ArrayList<E> arrayList2 = this.elements;
        ElementType elementType = ElementType.kCGPathElementAddLineToPoint;
        double d11 = dRelativeOnWidth + dRelativeOnOther;
        arrayList2.add(new E(elementType, new I[]{new I(dRelativeOnWidth, d10), new I(d11, dRelativeOnHeight)}));
        double d12 = dRelativeOnHeight + dRelativeOnOther;
        this.elements.add(new E(elementType, new I[]{new I(d11, dRelativeOnHeight), new I(dRelativeOnWidth, d12)}));
        ArrayList<E> arrayList3 = this.elements;
        I i3 = new I(dRelativeOnWidth, d12);
        double d13 = dRelativeOnWidth - dRelativeOnOther;
        arrayList3.add(new E(elementType, new I[]{i3, new I(d13, dRelativeOnHeight)}));
        this.elements.add(new E(elementType, new I[]{new I(d13, dRelativeOnHeight), new I(dRelativeOnWidth, d10)}));
        return path;
    }
}
