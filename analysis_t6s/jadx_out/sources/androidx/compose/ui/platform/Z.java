package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f11903a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f11904b = new int[2];

    @Override // androidx.compose.ui.platform.X
    public void a(View view, float[] fArr) {
        Matrix matrix = this.f11903a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f11904b;
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i10 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i3, iArr[1] - i10);
        androidx.compose.ui.graphics.C.q(matrix, fArr);
    }
}
