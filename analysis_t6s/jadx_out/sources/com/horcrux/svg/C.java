package com.horcrux.svg;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class C extends C1366x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f22314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S f22315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public S f22316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public S f22317i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f22318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f22319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f22320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f22321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f22322p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22323q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Matrix f22324r;

    @Override // com.horcrux.svg.C1366x, com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            getSvgView().defineMarker(this, this.mName);
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt instanceof VirtualView) {
                    ((VirtualView) childAt).saveDefinition();
                }
            }
        }
    }
}
