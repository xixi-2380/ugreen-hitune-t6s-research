package com.horcrux.svg;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class D extends C1366x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f22331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S f22332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public S f22333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public S f22334i;
    public Brush$BrushUnits j;
    public MaskView$MaskType k;

    @Override // com.horcrux.svg.C1366x, com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            getSvgView().defineMask(this, this.mName);
        }
    }
}
