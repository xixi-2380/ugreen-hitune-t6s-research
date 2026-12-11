package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D0 extends E0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f22335q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextProperties$TextPathSide f22336r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextProperties$TextPathMidLine f22337s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public S f22338t;

    @Override // com.horcrux.svg.E0, com.horcrux.svg.C1366x, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f10) {
        b(canvas, paint, f10);
    }

    @Override // com.horcrux.svg.E0, com.horcrux.svg.C1366x, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final Path getPath(Canvas canvas, Paint paint) {
        return i(canvas, paint);
    }

    @Override // com.horcrux.svg.E0
    public final void k(String str) {
        TextProperties$TextPathMethod.valueOf(str);
        invalidate();
    }

    @Override // com.horcrux.svg.C1366x
    public final void f() {
    }

    @Override // com.horcrux.svg.E0, com.horcrux.svg.C1366x
    public final void g() {
    }
}
