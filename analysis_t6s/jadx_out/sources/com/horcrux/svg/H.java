package com.horcrux.svg;

import android.graphics.Matrix;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class H extends C1366x {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final float[] f22366s = {1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f22367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S f22368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public S f22369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public S f22370i;
    public Brush$BrushUnits j;
    public Brush$BrushUnits k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f22371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f22372m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f22373n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f22374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f22375p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f22376q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Matrix f22377r;

    @Override // com.horcrux.svg.C1366x, com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            C1334a c1334a = new C1334a(Brush$BrushType.PATTERN, new S[]{this.f22367f, this.f22368g, this.f22369h, this.f22370i}, this.j);
            c1334a.f22413e = this.k == Brush$BrushUnits.OBJECT_BOUNDING_BOX;
            c1334a.f22416h = this;
            Matrix matrix = this.f22377r;
            if (matrix != null) {
                c1334a.f22414f = matrix;
            }
            SvgView svgView = getSvgView();
            Brush$BrushUnits brush$BrushUnits = this.j;
            Brush$BrushUnits brush$BrushUnits2 = Brush$BrushUnits.USER_SPACE_ON_USE;
            if (brush$BrushUnits == brush$BrushUnits2 || this.k == brush$BrushUnits2) {
                c1334a.f22415g = svgView.getCanvasBounds();
            }
            svgView.defineBrush(c1334a, this.mName);
        }
    }
}
