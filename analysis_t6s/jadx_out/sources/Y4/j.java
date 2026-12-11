package Y4;

import android.graphics.Canvas;
import android.graphics.Rect;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f6211a;

    public final void a(Canvas canvas, Rect rect, float f10, boolean z10, boolean z11) {
        this.f6211a.a();
        l lVar = (l) this;
        lVar.f6214b = rect.width();
        p pVar = lVar.f6211a;
        float f11 = pVar.f6234a;
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(CropImageView.DEFAULT_ASPECT_RATIO, (rect.height() - f11) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (pVar.j) {
            canvas.scale(-1.0f, 1.0f);
        }
        float f12 = lVar.f6214b / 2.0f;
        float f13 = f11 / 2.0f;
        canvas.clipRect(-f12, -f13, f12, f13);
        int i3 = pVar.f6234a;
        int i10 = i3 / 2;
        int i11 = pVar.f6235b;
        lVar.f6216e = i10 == i11;
        lVar.c = i3 * f10;
        lVar.f6215d = Math.min(i10, i11) * f10;
        if (z10 || z11) {
            if ((z10 && pVar.f6237e == 2) || (z11 && pVar.f6238f == 1)) {
                canvas.scale(1.0f, -1.0f);
            }
            if (z10 || (z11 && pVar.f6238f != 3)) {
                canvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, ((1.0f - f10) * pVar.f6234a) / 2.0f);
            }
        }
        if (z11 && pVar.f6238f == 3) {
            lVar.f6217f = f10;
        } else {
            lVar.f6217f = 1.0f;
        }
    }
}
