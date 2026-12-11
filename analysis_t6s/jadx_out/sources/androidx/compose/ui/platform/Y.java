package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class Y implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f11899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f11900b;

    public Y(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f11899a = new int[size];
        this.f11900b = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            this.f11899a[i3] = ((Integer) arrayList.get(i3)).intValue();
            this.f11900b[i3] = ((Float) arrayList2.get(i3)).floatValue();
        }
    }

    @Override // androidx.compose.ui.platform.X
    public void a(View view, float[] fArr) {
        androidx.compose.ui.graphics.I.d(fArr);
        b(view, fArr);
    }

    public void b(View view, float[] fArr) {
        Object parent = view.getParent();
        boolean z10 = parent instanceof View;
        float[] fArr2 = this.f11900b;
        if (z10) {
            b((View) parent, fArr);
            float f10 = -view.getScrollX();
            float f11 = -view.getScrollY();
            Function1 function1 = L.f11848a;
            androidx.compose.ui.graphics.I.d(fArr2);
            androidx.compose.ui.graphics.I.f(fArr2, f10, f11);
            L.b(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            androidx.compose.ui.graphics.I.d(fArr2);
            androidx.compose.ui.graphics.I.f(fArr2, left, top);
            L.b(fArr, fArr2);
        } else {
            int[] iArr = this.f11899a;
            view.getLocationInWindow(iArr);
            float f12 = -view.getScrollX();
            float f13 = -view.getScrollY();
            Function1 function2 = L.f11848a;
            androidx.compose.ui.graphics.I.d(fArr2);
            androidx.compose.ui.graphics.I.f(fArr2, f12, f13);
            L.b(fArr, fArr2);
            float f14 = iArr[0];
            float f15 = iArr[1];
            androidx.compose.ui.graphics.I.d(fArr2);
            androidx.compose.ui.graphics.I.f(fArr2, f14, f15);
            L.b(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        androidx.compose.ui.graphics.C.q(matrix, fArr2);
        L.b(fArr, fArr2);
    }

    public Y(int i3, int i10) {
        this.f11899a = new int[]{i3, i10};
        this.f11900b = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 1.0f};
    }

    public Y(int i3, int i10, int i11) {
        this.f11899a = new int[]{i3, i10, i11};
        this.f11900b = new float[]{CropImageView.DEFAULT_ASPECT_RATIO, 0.5f, 1.0f};
    }

    public Y(float[] fArr) {
        this.f11900b = fArr;
        this.f11899a = new int[2];
    }
}
