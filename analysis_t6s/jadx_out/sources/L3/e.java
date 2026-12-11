package L3;

import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.C1006t0;
import androidx.recyclerview.widget.M0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f3177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f3178b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, ImageView imageView) {
        super(imageView);
        this.f3178b = fVar;
    }

    public final Bitmap a(int i3, float f10, int i10) {
        f fVar = this.f3178b;
        int iRound = Math.round(((fVar.c.getResources().getDisplayMetrics().densityDpi * i3) * f10) / 72.0f);
        int iRound2 = Math.round(((fVar.c.getResources().getDisplayMetrics().densityDpi * i10) * f10) / 72.0f);
        float f11 = fVar.c.f3189i;
        float f12 = iRound;
        float f13 = iRound2;
        float fMin = Math.min(f10, Math.min(f11 / f12, f11 / f13));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.round(f12 * fMin), Math.round(f13 * fMin), Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(-1);
        return bitmapCreateBitmap;
    }

    public final void b(float f10, int i3) {
        f fVar = this.f3178b;
        i iVar = fVar.c;
        try {
            PdfRenderer.Page pageOpenPage = fVar.f3179a.openPage(i3);
            try {
                int width = pageOpenPage.getWidth();
                int height = pageOpenPage.getHeight();
                Bitmap bitmapA = a(width, f10, height);
                pageOpenPage.render(bitmapA, null, null, 1);
                ImageView imageView = (ImageView) this.itemView;
                imageView.setImageBitmap(bitmapA);
                C1006t0 c1006t0 = (C1006t0) imageView.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) c1006t0).width = -1;
                if (iVar.f3192n) {
                    ((ViewGroup.MarginLayoutParams) c1006t0).height = -1;
                    c1006t0.setMargins(0, 0, 0, 0);
                } else {
                    ((ViewGroup.MarginLayoutParams) c1006t0).height = Math.round((iVar.k / width) * height);
                    c1006t0.setMargins(0, 0, 0, (int) iVar.j);
                }
                imageView.setLayoutParams(c1006t0);
                pageOpenPage.close();
            } catch (Throwable th) {
                if (pageOpenPage != null) {
                    try {
                        pageOpenPage.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception unused) {
        }
    }
}
