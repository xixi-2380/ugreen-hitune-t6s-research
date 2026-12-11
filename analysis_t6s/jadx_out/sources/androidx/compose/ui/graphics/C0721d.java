package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0721d implements InterfaceC0735s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f11234a = AbstractC0722e.f11237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f11235b;
    public Rect c;

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void a(float f10, float f11) {
        this.f11234a.scale(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void b(float f10, float f11, float f12, float f13, float f14, float f15, C4.u uVar) {
        this.f11234a.drawRoundRect(f10, f11, f12, f13, f14, f15, (Paint) uVar.f638b);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void c(long j, long j2, C4.u uVar) {
        this.f11234a.drawLine(F.c.d(j), F.c.e(j), F.c.d(j2), F.c.e(j2), (Paint) uVar.f638b);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void e(F f10, long j, long j2, long j3, long j9, C4.u uVar) {
        if (this.f11235b == null) {
            this.f11235b = new Rect();
            this.c = new Rect();
        }
        Canvas canvas = this.f11234a;
        Bitmap bitmapA = AbstractC0724g.a(f10);
        Rect rect = this.f11235b;
        kotlin.jvm.internal.h.d(rect);
        int i3 = T.i.c;
        int i10 = (int) (j >> 32);
        rect.left = i10;
        int i11 = (int) (j & 4294967295L);
        rect.top = i11;
        rect.right = i10 + ((int) (j2 >> 32));
        rect.bottom = i11 + ((int) (j2 & 4294967295L));
        Rect rect2 = this.c;
        kotlin.jvm.internal.h.d(rect2);
        int i12 = (int) (j3 >> 32);
        rect2.left = i12;
        int i13 = (int) (j3 & 4294967295L);
        rect2.top = i13;
        rect2.right = i12 + ((int) (j9 >> 32));
        rect2.bottom = i13 + ((int) (j9 & 4294967295L));
        canvas.drawBitmap(bitmapA, rect, rect2, (Paint) uVar.f638b);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void f(float f10, float f11, float f12, float f13, int i3) {
        this.f11234a.clipRect(f10, f11, f12, f13, i3 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void g(float f10, float f11) {
        this.f11234a.translate(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void h() {
        this.f11234a.restore();
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void i() {
        C.k(this.f11234a, true);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void j(F f10, long j, C4.u uVar) {
        this.f11234a.drawBitmap(AbstractC0724g.a(f10), F.c.d(j), F.c.e(j), (Paint) uVar.f638b);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void k(float f10, float f11, float f12, float f13, float f14, float f15, C4.u uVar) {
        this.f11234a.drawArc(f10, f11, f12, f13, f14, f15, false, (Paint) uVar.f638b);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void l(float f10) {
        this.f11234a.rotate(f10);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void m() {
        this.f11234a.save();
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void n() {
        C.k(this.f11234a, false);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void o(M m2) {
        Canvas canvas = this.f11234a;
        if (!(m2 instanceof C0726i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C0726i) m2).f11241a, Region.Op.INTERSECT);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void p(float[] fArr) {
        int i3 = 0;
        while (i3 < 4) {
            int i10 = 0;
            while (i10 < 4) {
                if (fArr[(i3 * 4) + i10] != (i3 == i10 ? 1.0f : CropImageView.DEFAULT_ASPECT_RATIO)) {
                    Matrix matrix = new Matrix();
                    C.p(matrix, fArr);
                    this.f11234a.concat(matrix);
                    return;
                }
                i10++;
            }
            i3++;
        }
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void q(float f10, long j, C4.u uVar) {
        this.f11234a.drawCircle(F.c.d(j), F.c.e(j), f10, (Paint) uVar.f638b);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void r(M m2, C4.u uVar) {
        Canvas canvas = this.f11234a;
        if (!(m2 instanceof C0726i)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C0726i) m2).f11241a, (Paint) uVar.f638b);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void s(float f10, float f11, float f12, float f13, C4.u uVar) {
        this.f11234a.drawRect(f10, f11, f12, f13, (Paint) uVar.f638b);
    }

    @Override // androidx.compose.ui.graphics.InterfaceC0735s
    public final void t(F.d dVar, C4.u uVar) {
        this.f11234a.saveLayer(dVar.f1555a, dVar.f1556b, dVar.c, dVar.f1557d, (Paint) uVar.f638b, 31);
    }
}
