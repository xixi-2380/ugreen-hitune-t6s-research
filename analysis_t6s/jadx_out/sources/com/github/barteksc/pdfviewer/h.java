package com.github.barteksc.pdfviewer;

import android.graphics.RectF;
import android.util.TypedValue;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f20538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20539b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f20540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f20541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f20542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f20543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f20544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f20545i = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f);
    public final int j;

    public h(f fVar) {
        this.f20538a = fVar;
        this.j = (int) TypedValue.applyDimension(1, 20, fVar.getContext().getResources().getDisplayMetrics());
    }
}
