package p031c5;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f14136b;
    public float c;

    @Override // p031c5.s
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f14137a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f14136b, this.c);
        path.transform(matrix);
    }
}
