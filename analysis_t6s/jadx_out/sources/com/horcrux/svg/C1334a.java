package com.horcrux.svg;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: renamed from: com.horcrux.svg.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1334a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Brush$BrushType f22410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S[] f22411b;
    public ReadableArray c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Matrix f22414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f22415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public H f22416h;

    public C1334a(Brush$BrushType brush$BrushType, S[] sArr, Brush$BrushUnits brush$BrushUnits) {
        this.f22410a = brush$BrushType;
        this.f22411b = sArr;
        this.f22412d = brush$BrushUnits == Brush$BrushUnits.OBJECT_BOUNDING_BOX;
    }

    public final double a(S s10, double d10, float f10, float f11) {
        return F.d(s10, d10, (this.f22412d && s10.f22409b == SVGLength$UnitType.NUMBER) ? d10 : f10, f11);
    }
}
