package Y0;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class O extends N {
    @Override // p095h3.d
    public final float D(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p095h3.d
    public final void T(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // Y0.N, p095h3.d
    public final void U(View view, int i3) {
        view.setTransitionVisibility(i3);
    }

    @Override // Y0.N
    public final void Z(View view, int i3, int i10, int i11, int i12) {
        view.setLeftTopRightBottom(i3, i10, i11, i12);
    }

    @Override // Y0.N
    public final void a0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // Y0.N
    public final void b0(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
