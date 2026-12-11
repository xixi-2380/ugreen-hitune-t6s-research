package p031c5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f14130h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f14131b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f14132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f14133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14135g;

    public q(float f10, float f11, float f12, float f13) {
        this.f14131b = f10;
        this.c = f11;
        this.f14132d = f12;
        this.f14133e = f13;
    }

    @Override // p031c5.s
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f14137a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f10 = this.f14132d;
        float f11 = this.f14133e;
        RectF rectF = f14130h;
        rectF.set(this.f14131b, this.c, f10, f11);
        path.arcTo(rectF, this.f14134f, this.f14135g, false);
        path.transform(matrix);
    }
}
