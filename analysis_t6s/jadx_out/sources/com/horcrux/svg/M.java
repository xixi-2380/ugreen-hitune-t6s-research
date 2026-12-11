package com.horcrux.svg;

import android.graphics.Matrix;
import com.facebook.react.bridge.ReadableArray;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class M extends AbstractC1342e {
    public static final float[] j = {1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f22392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f22393b;
    public S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f22394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public S f22395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f22396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ReadableArray f22397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Brush$BrushUnits f22398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Matrix f22399i;

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            C1334a c1334a = new C1334a(Brush$BrushType.RADIAL_GRADIENT, new S[]{this.f22392a, this.f22393b, this.c, this.f22394d, this.f22395e, this.f22396f}, this.f22398h);
            c1334a.c = this.f22397g;
            Matrix matrix = this.f22399i;
            if (matrix != null) {
                c1334a.f22414f = matrix;
            }
            SvgView svgView = getSvgView();
            if (this.f22398h == Brush$BrushUnits.USER_SPACE_ON_USE) {
                c1334a.f22415g = svgView.getCanvasBounds();
            }
            svgView.defineBrush(c1334a, this.mName);
        }
    }
}
