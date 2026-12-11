package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class E0 extends C1366x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f22341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S f22342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f22343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextProperties$TextLengthAdjust f22344i;
    public TextProperties$AlignmentBaseline j;
    public ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f22345l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f22346m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f22347n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f22348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f22349p;

    public E0(ReactContext reactContext) {
        super(reactContext);
        this.f22341f = null;
        this.f22342g = null;
        this.f22343h = null;
        this.f22344i = TextProperties$TextLengthAdjust.spacing;
        this.f22349p = Double.NaN;
    }

    @Override // com.horcrux.svg.VirtualView
    public void clearCache() {
        this.f22349p = Double.NaN;
        super.clearCache();
    }

    @Override // com.horcrux.svg.C1366x
    public final Path d(Canvas canvas, Paint paint) {
        return getPath(canvas, paint);
    }

    @Override // com.horcrux.svg.C1366x, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f10) {
        h(canvas);
        clip(canvas, paint);
        i(canvas, paint);
        g();
        b(canvas, paint, f10);
        f();
    }

    @Override // com.horcrux.svg.C1366x
    public void g() {
        boolean z10 = ((this instanceof D0) || (this instanceof C0)) ? false : true;
        C1365w c1365wE = e();
        ReadableMap readableMap = this.f22502a;
        ArrayList arrayList = this.k;
        ArrayList arrayList2 = this.f22345l;
        ArrayList arrayList3 = this.f22347n;
        ArrayList arrayList4 = this.f22348o;
        ArrayList arrayList5 = this.f22346m;
        if (z10) {
            c1365wE.f22471F = 0;
            c1365wE.f22470E = 0;
            c1365wE.f22469D = 0;
            c1365wE.f22468C = 0;
            c1365wE.f22467B = 0;
            c1365wE.f22476K = -1;
            c1365wE.f22475J = -1;
            c1365wE.f22474I = -1;
            c1365wE.f22473H = -1;
            c1365wE.f22472G = -1;
            c1365wE.f22499v = 0.0d;
            c1365wE.f22498u = 0.0d;
            c1365wE.f22497t = 0.0d;
            c1365wE.f22496s = 0.0d;
        }
        c1365wE.f(this, readableMap);
        if (arrayList != null && arrayList.size() != 0) {
            c1365wE.f22467B++;
            c1365wE.f22472G = -1;
            c1365wE.f22486g.add(-1);
            S[] sArrA = C1365w.a(arrayList);
            c1365wE.w = sArrA;
            c1365wE.f22482b.add(sArrA);
        }
        if (arrayList2 != null && arrayList2.size() != 0) {
            c1365wE.f22468C++;
            c1365wE.f22473H = -1;
            c1365wE.f22487h.add(-1);
            S[] sArrA2 = C1365w.a(arrayList2);
            c1365wE.x = sArrA2;
            c1365wE.c.add(sArrA2);
        }
        if (arrayList3 != null && arrayList3.size() != 0) {
            c1365wE.f22469D++;
            c1365wE.f22474I = -1;
            c1365wE.f22488i.add(-1);
            S[] sArrA3 = C1365w.a(arrayList3);
            c1365wE.f22500y = sArrA3;
            c1365wE.f22483d.add(sArrA3);
        }
        if (arrayList4 != null && arrayList4.size() != 0) {
            c1365wE.f22470E++;
            c1365wE.f22475J = -1;
            c1365wE.j.add(-1);
            S[] sArrA4 = C1365w.a(arrayList4);
            c1365wE.f22501z = sArrA4;
            c1365wE.f22484e.add(sArrA4);
        }
        if (arrayList5 != null && arrayList5.size() != 0) {
            c1365wE.f22471F++;
            c1365wE.f22476K = -1;
            c1365wE.k.add(-1);
            int size = arrayList5.size();
            double[] dArr = new double[size];
            for (int i3 = 0; i3 < size; i3++) {
                dArr[i3] = ((S) arrayList5.get(i3)).f22408a;
            }
            c1365wE.f22466A = dArr;
            c1365wE.f22485f.add(dArr);
        }
        c1365wE.e();
    }

    @Override // com.horcrux.svg.C1366x, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        h(canvas);
        return i(canvas, paint);
    }

    public final Path i(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        g();
        this.mPath = super.getPath(canvas, paint);
        f();
        return this.mPath;
    }

    @Override // com.horcrux.svg.VirtualView, android.view.View
    public void invalidate() {
        if (this.mPath == null) {
            return;
        }
        super.invalidate();
        ViewParent parent = getParent();
        E0 e10 = this;
        while (parent instanceof E0) {
            e10 = (E0) parent;
            parent = e10.getParent();
        }
        e10.clearChildCache();
    }

    public double j(Paint paint) {
        if (!Double.isNaN(this.f22349p)) {
            return this.f22349p;
        }
        double dJ = 0.0d;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof E0) {
                dJ = ((E0) childAt).j(paint) + dJ;
            }
        }
        this.f22349p = dJ;
        return dJ;
    }

    public void k(String str) {
        this.j = TextProperties$AlignmentBaseline.getEnum(str);
        invalidate();
    }
}
