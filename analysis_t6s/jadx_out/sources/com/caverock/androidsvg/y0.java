package com.caverock.androidsvg;

import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends com.bumptech.glide.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19850e = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f19851f;

    public y0(z0 z0Var) {
        this.f19851f = z0Var;
    }

    @Override // com.bumptech.glide.c
    public final void K(String str) {
        this.f19850e = this.f19851f.c.f19844d.measureText(str) + this.f19850e;
    }
}
