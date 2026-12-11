package com.caverock.androidsvg;

import android.graphics.Matrix;
import com.luck.picture.lib.config.PictureMimeType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A extends AbstractC1044a0 implements InterfaceC1076z {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f19626o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public B f19627p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public B f19628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public B f19629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public B f19630s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Matrix f19631t;

    @Override // com.caverock.androidsvg.InterfaceC1076z
    public final void k(Matrix matrix) {
        this.f19631t = matrix;
    }

    @Override // com.caverock.androidsvg.Y
    public final String n() {
        return PictureMimeType.MIME_TYPE_PREFIX_IMAGE;
    }
}
