package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class A extends RenderableView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f22298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f22299b;
    public S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f22300d;

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        Path path = new Path();
        double dRelativeOnWidth = relativeOnWidth(this.f22298a);
        double dRelativeOnHeight = relativeOnHeight(this.f22299b);
        double dRelativeOnWidth2 = relativeOnWidth(this.c);
        double dRelativeOnHeight2 = relativeOnHeight(this.f22300d);
        path.moveTo((float) dRelativeOnWidth, (float) dRelativeOnHeight);
        path.lineTo((float) dRelativeOnWidth2, (float) dRelativeOnHeight2);
        ArrayList<E> arrayList = new ArrayList<>();
        this.elements = arrayList;
        arrayList.add(new E(ElementType.kCGPathElementMoveToPoint, new I[]{new I(dRelativeOnWidth, dRelativeOnHeight)}));
        this.elements.add(new E(ElementType.kCGPathElementAddLineToPoint, new I[]{new I(dRelativeOnWidth2, dRelativeOnHeight2)}));
        return path;
    }
}
