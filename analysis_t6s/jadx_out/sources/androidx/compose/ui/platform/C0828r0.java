package androidx.compose.ui.platform;

import android.graphics.Matrix;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.platform.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0828r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f12050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f12051b;
    public Matrix c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f12052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f12053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12054f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12055g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12056h = true;

    public C0828r0(Function2 function2) {
        this.f12050a = function2;
    }

    public final float[] a(Object obj) {
        float[] fArrA = this.f12053e;
        if (fArrA == null) {
            fArrA = androidx.compose.ui.graphics.I.a();
            this.f12053e = fArrA;
        }
        if (this.f12055g) {
            this.f12056h = F.g(b(obj), fArrA);
            this.f12055g = false;
        }
        if (this.f12056h) {
            return fArrA;
        }
        return null;
    }

    public final float[] b(Object obj) {
        float[] fArrA = this.f12052d;
        if (fArrA == null) {
            fArrA = androidx.compose.ui.graphics.I.a();
            this.f12052d = fArrA;
        }
        if (!this.f12054f) {
            return fArrA;
        }
        Matrix matrix = this.f12051b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f12051b = matrix;
        }
        this.f12050a.invoke(obj, matrix);
        Matrix matrix2 = this.c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            androidx.compose.ui.graphics.C.q(matrix, fArrA);
            this.f12051b = matrix2;
            this.c = matrix;
        }
        this.f12054f = false;
        return fArrA;
    }

    public final void c() {
        this.f12054f = true;
        this.f12055g = true;
    }
}
