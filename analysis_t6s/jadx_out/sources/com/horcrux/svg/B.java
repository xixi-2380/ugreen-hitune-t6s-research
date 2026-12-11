package com.horcrux.svg;

import android.graphics.Matrix;
import com.facebook.react.bridge.ReadableArray;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends AbstractC1342e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float[] f22305h = {1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f22306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S f22307b;
    public S c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f22308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ReadableArray f22309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Brush$BrushUnits f22310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Matrix f22311g;

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            C1334a c1334a = new C1334a(Brush$BrushType.LINEAR_GRADIENT, new S[]{this.f22306a, this.f22307b, this.c, this.f22308d}, this.f22310f);
            c1334a.c = this.f22309e;
            Matrix matrix = this.f22311g;
            if (matrix != null) {
                c1334a.f22414f = matrix;
            }
            SvgView svgView = getSvgView();
            if (this.f22310f == Brush$BrushUnits.USER_SPACE_ON_USE) {
                c1334a.f22415g = svgView.getCanvasBounds();
            }
            svgView.defineBrush(c1334a, this.mName);
        }
    }
}
