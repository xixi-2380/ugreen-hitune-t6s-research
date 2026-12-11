package com.ugreen.uikit.dialog;

import android.widget.LinearLayout;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.recyclerview.widget.M0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Eb.a f29706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p192p2.d f29707b;
    public final boolean c;

    public W(Eb.a aVar, p192p2.d dVar, boolean z10) {
        super((LinearLayout) aVar.f1354b);
        this.f29706a = aVar;
        this.f29707b = dVar;
        this.c = z10;
    }

    public final void a() {
        p192p2.d dVar = this.f29707b;
        Eb.a aVar = this.f29706a;
        if (dVar == null) {
            ((ImageFilterView) aVar.c).setImageDrawable(null);
            return;
        }
        ImageFilterView imageFilterView = (ImageFilterView) aVar.c;
        com.bumptech.glide.l lVarD = com.bumptech.glide.b.d(imageFilterView);
        lVarD.getClass();
        lVarD.f(new com.bumptech.glide.j(imageFilterView));
    }
}
