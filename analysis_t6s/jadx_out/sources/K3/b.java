package K3;

import Z4.e;
import android.content.Context;
import android.text.TextPaint;
import android.util.SizeF;
import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.google.android.material.internal.h;
import com.yalantis.ucrop.view.CropImageView;
import io.legere.pdfiumandroid.util.Size;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3055b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f3059g;

    public b(FitPolicy fitPolicy, Size size, Size size2, Size size3, boolean z10) {
        this.f3056d = fitPolicy;
        this.f3057e = size3;
        this.c = z10;
        int i3 = a.f3053a[fitPolicy.ordinal()];
        if (i3 == 1) {
            SizeF sizeFB = b(size2, size3.getHeight());
            this.f3059g = sizeFB;
            this.f3055b = sizeFB.getHeight() / size2.getHeight();
            this.f3058f = b(size, size.getHeight() * this.f3055b);
            return;
        }
        if (i3 != 2) {
            SizeF sizeFC = c(size, size3.getWidth());
            this.f3058f = sizeFC;
            this.f3054a = sizeFC.getWidth() / size.getWidth();
            this.f3059g = c(size2, size2.getWidth() * this.f3054a);
            return;
        }
        SizeF sizeFA = a(size2, size2.getWidth() * (a(size, size3.getWidth(), size3.getHeight()).getWidth() / size.getWidth()), size3.getHeight());
        this.f3059g = sizeFA;
        this.f3055b = sizeFA.getHeight() / size2.getHeight();
        SizeF sizeFA2 = a(size, size3.getWidth(), size.getHeight() * this.f3055b);
        this.f3058f = sizeFA2;
        this.f3054a = sizeFA2.getWidth() / size.getWidth();
    }

    public static SizeF a(Size size, float f10, float f11) {
        float width = size.getWidth() / size.getHeight();
        float fFloor = (float) Math.floor(f10 / width);
        if (fFloor > f11) {
            f10 = (float) Math.floor(width * f11);
        } else {
            f11 = fFloor;
        }
        return new SizeF(f10, f11);
    }

    public static SizeF b(Size size, float f10) {
        return new SizeF((float) Math.floor(f10 / (size.getHeight() / size.getWidth())), f10);
    }

    public static SizeF c(Size size, float f10) {
        return new SizeF(f10, (float) Math.floor(f10 / (size.getWidth() / size.getHeight())));
    }

    public void d(String str) {
        TextPaint textPaint = (TextPaint) this.f3056d;
        float fAbs = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f3054a = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            fAbs = Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f3055b = fAbs;
        this.c = false;
    }

    public void e(e eVar, Context context) {
        Q4.a aVar = (Q4.a) this.f3057e;
        TextPaint textPaint = (TextPaint) this.f3056d;
        if (((e) this.f3059g) != eVar) {
            this.f3059g = eVar;
            if (eVar != null) {
                eVar.f(context, textPaint, aVar);
                h hVar = (h) ((WeakReference) this.f3058f).get();
                if (hVar != null) {
                    textPaint.drawableState = hVar.getState();
                }
                eVar.e(context, textPaint, aVar);
                this.c = true;
            }
            h hVar2 = (h) ((WeakReference) this.f3058f).get();
            if (hVar2 != null) {
                hVar2.a();
                hVar2.onStateChange(hVar2.getState());
            }
        }
    }

    public b(h hVar) {
        this.f3056d = new TextPaint(1);
        this.f3057e = new Q4.a(this, 1);
        this.c = true;
        this.f3058f = new WeakReference(null);
        this.f3058f = new WeakReference(hVar);
    }
}
