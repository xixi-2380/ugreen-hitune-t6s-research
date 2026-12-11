package com.caverock.androidsvg;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.caverock.androidsvg.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1073w extends W implements U {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f19830h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f19831i;
    public Matrix j;
    public SVG$GradientSpread k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f19832l;

    @Override // com.caverock.androidsvg.U
    public final void g(Y y6) throws SVGParseException {
        if (y6 instanceof O) {
            this.f19830h.add(y6);
            return;
        }
        throw new SVGParseException("Gradient elements cannot contain " + y6 + " elements.");
    }

    @Override // com.caverock.androidsvg.U
    public final List getChildren() {
        return this.f19830h;
    }
}
