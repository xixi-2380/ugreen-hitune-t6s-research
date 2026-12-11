package com.caverock.androidsvg;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 extends T {
    @Override // com.caverock.androidsvg.T, com.caverock.androidsvg.U
    public final void g(Y y6) throws SVGParseException {
        if (y6 instanceof InterfaceC1060i0) {
            this.f19732i.add(y6);
            return;
        }
        throw new SVGParseException("Text content elements cannot contain " + y6 + " elements.");
    }
}
