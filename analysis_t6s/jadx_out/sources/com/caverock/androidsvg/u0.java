package com.caverock.androidsvg;

import android.graphics.Path;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends v0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f19821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ z0 f19822i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(z0 z0Var, Path path, float f10) {
        super(z0Var, f10, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f19822i = z0Var;
        this.f19821h = path;
    }

    @Override // com.caverock.androidsvg.v0, com.bumptech.glide.c
    public final void K(String str) {
        z0 z0Var = this.f19822i;
        if (z0Var.V()) {
            x0 x0Var = z0Var.c;
            if (x0Var.f19843b) {
                z0Var.f19853a.drawTextOnPath(str, this.f19821h, this.f19827e, this.f19828f, x0Var.f19844d);
            }
            x0 x0Var2 = z0Var.c;
            if (x0Var2.c) {
                z0Var.f19853a.drawTextOnPath(str, this.f19821h, this.f19827e, this.f19828f, x0Var2.f19845e);
            }
        }
        this.f19827e = z0Var.c.f19844d.measureText(str) + this.f19827e;
    }
}
