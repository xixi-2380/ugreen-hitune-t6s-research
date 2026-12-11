package com.caverock.androidsvg;

import android.graphics.Matrix;

/* JADX INFO: renamed from: com.caverock.androidsvg.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class C1075y extends T implements InterfaceC1076z {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Matrix f19849n;

    @Override // com.caverock.androidsvg.InterfaceC1076z
    public final void k(Matrix matrix) {
        this.f19849n = matrix;
    }

    @Override // com.caverock.androidsvg.Y
    public String n() {
        return "group";
    }
}
