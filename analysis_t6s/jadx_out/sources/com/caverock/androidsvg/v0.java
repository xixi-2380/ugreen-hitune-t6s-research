package com.caverock.androidsvg;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class v0 extends com.bumptech.glide.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f19828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z0 f19829g;

    public v0(z0 z0Var, float f10, float f11) {
        this.f19829g = z0Var;
        this.f19827e = f10;
        this.f19828f = f11;
    }

    @Override // com.bumptech.glide.c
    public void K(String str) {
        z0 z0Var = this.f19829g;
        if (z0Var.V()) {
            x0 x0Var = z0Var.c;
            if (x0Var.f19843b) {
                z0Var.f19853a.drawText(str, this.f19827e, this.f19828f, x0Var.f19844d);
            }
            x0 x0Var2 = z0Var.c;
            if (x0Var2.c) {
                z0Var.f19853a.drawText(str, this.f19827e, this.f19828f, x0Var2.f19845e);
            }
        }
        this.f19827e = z0Var.c.f19844d.measureText(str) + this.f19827e;
    }
}
