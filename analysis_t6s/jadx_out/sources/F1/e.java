package F1;

import A.n;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Base64;
import com.airbnb.lottie.utils.OffscreenLayer$RenderStrategy;
import com.airbnb.lottie.w;
import com.airbnb.lottie.x;
import com.airbnb.lottie.z;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.HashMap;
import p298z1.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final j f1607D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Rect f1608E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Rect f1609F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final RectF f1610G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final x f1611H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public q f1612I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public q f1613J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final p298z1.f f1614K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public I1.j f1615L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public n f1616M;

    public e(w wVar, f fVar) {
        super(wVar, fVar);
        this.f1607D = new j(3, 2);
        this.f1608E = new Rect();
        this.f1609F = new Rect();
        this.f1610G = new RectF();
        String str = fVar.f1622g;
        com.airbnb.lottie.j jVar = wVar.f14692a;
        this.f1611H = jVar == null ? null : (x) ((HashMap) jVar.c()).get(str);
        U2.a aVar = this.f1587p.x;
        if (aVar != null) {
            this.f1614K = new p298z1.f(this, this, aVar);
        }
    }

    @Override // F1.b, C1.f
    public final void d(A3.a aVar, Object obj) {
        super.d(aVar, obj);
        if (obj == z.f14726I) {
            this.f1612I = new q(aVar, null);
            return;
        }
        if (obj == z.f14729L) {
            this.f1613J = new q(aVar, null);
            return;
        }
        p298z1.f fVar = this.f1614K;
        if (obj == 5 && fVar != null) {
            fVar.c.k(aVar);
            return;
        }
        if (obj == z.f14722E && fVar != null) {
            fVar.c(aVar);
            return;
        }
        if (obj == z.f14723F && fVar != null) {
            fVar.f39444e.k(aVar);
            return;
        }
        if (obj == z.f14724G && fVar != null) {
            fVar.f39445f.k(aVar);
        } else {
            if (obj != z.f14725H || fVar == null) {
                return;
            }
            fVar.f39446g.k(aVar);
        }
    }

    @Override // F1.b, p287y1.e
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        Bitmap bitmapR;
        super.f(rectF, matrix, z10);
        x xVar = this.f1611H;
        if (xVar != null) {
            int i3 = xVar.f14714b;
            int i10 = xVar.f14713a;
            float fC = I1.l.c();
            if (this.f1586o.f14704p || (bitmapR = r()) == null) {
                rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, i10 * fC, i3 * fC);
            } else {
                rectF.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmapR.getWidth() * fC, bitmapR.getHeight() * fC);
            }
            this.f1585n.mapRect(rectF);
        }
    }

    @Override // F1.b
    public final void j(Canvas canvas, Matrix matrix, int i3, I1.b bVar) {
        x xVar;
        Bitmap bitmapR = r();
        if (bitmapR == null || bitmapR.isRecycled() || (xVar = this.f1611H) == null) {
            return;
        }
        float fC = I1.l.c();
        j jVar = this.f1607D;
        jVar.setAlpha(i3);
        q qVar = this.f1612I;
        if (qVar != null) {
            jVar.setColorFilter((ColorFilter) qVar.f());
        }
        p298z1.f fVar = this.f1614K;
        if (fVar != null) {
            bVar = fVar.b(matrix, i3);
        }
        int width = bitmapR.getWidth();
        int height = bitmapR.getHeight();
        Rect rect = this.f1608E;
        rect.set(0, 0, width, height);
        boolean z10 = this.f1586o.f14704p;
        Rect rect2 = this.f1609F;
        if (z10) {
            rect2.set(0, 0, (int) (xVar.f14713a * fC), (int) (xVar.f14714b * fC));
        } else {
            rect2.set(0, 0, (int) (bitmapR.getWidth() * fC), (int) (bitmapR.getHeight() * fC));
        }
        boolean z11 = bVar != null;
        if (z11) {
            if (this.f1615L == null) {
                this.f1615L = new I1.j();
            }
            if (this.f1616M == null) {
                this.f1616M = new n(4);
            }
            n nVar = this.f1616M;
            nVar.f32b = 255;
            nVar.c = null;
            bVar.getClass();
            I1.b bVar2 = new I1.b(bVar);
            nVar.c = bVar2;
            bVar2.b(i3);
            float f10 = rect2.left;
            float f11 = rect2.top;
            float f12 = rect2.right;
            float f13 = rect2.bottom;
            RectF rectF = this.f1610G;
            rectF.set(f10, f11, f12, f13);
            matrix.mapRect(rectF);
            canvas = this.f1615L.e(canvas, rectF, this.f1616M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapR, rect, rect2, jVar);
        if (z11) {
            this.f1615L.c();
            if (this.f1615L.c == OffscreenLayer$RenderStrategy.RENDER_NODE) {
                return;
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b6  */
    public final Bitmap r() {
        Bitmap bitmapD;
        Bitmap bitmap;
        q qVar = this.f1613J;
        if (qVar != null && (bitmap = (Bitmap) qVar.f()) != null) {
            return bitmap;
        }
        String str = this.f1587p.f1622g;
        w wVar = this.f1586o;
        B1.a aVar = wVar.f14698h;
        if (aVar != null) {
            Context contextH = wVar.h();
            Context context = aVar.f198a;
            if (contextH != null) {
                if (context instanceof Application) {
                    contextH = contextH.getApplicationContext();
                }
                if (contextH != context) {
                    wVar.f14698h = null;
                }
            } else if (context != null) {
                wVar.f14698h = null;
            }
        }
        if (wVar.f14698h == null) {
            wVar.f14698h = new B1.a(wVar.getCallback(), wVar.f14699i, wVar.f14692a.c());
        }
        B1.a aVar2 = wVar.f14698h;
        if (aVar2 != null) {
            String str2 = aVar2.f199b;
            x xVar = (x) aVar2.c.get(str);
            if (xVar == null) {
                bitmapD = null;
            } else {
                int i3 = xVar.f14714b;
                int i10 = xVar.f14713a;
                bitmapD = xVar.f14717f;
                if (bitmapD == null) {
                    Context context2 = aVar2.f198a;
                    if (context2 == null) {
                        bitmapD = null;
                    } else {
                        String str3 = xVar.f14715d;
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = true;
                        options.inDensity = 160;
                        if (!str3.startsWith("data:") || str3.indexOf("base64,") <= 0) {
                            try {
                                if (TextUtils.isEmpty(str2)) {
                                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                                }
                                try {
                                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context2.getAssets().open(str2 + str3), null, options);
                                    if (bitmapDecodeStream == null) {
                                        I1.d.b("Decoded image `" + str + "` is null.");
                                        bitmapD = null;
                                    } else {
                                        bitmapD = I1.l.d(bitmapDecodeStream, i10, i3);
                                        synchronized (B1.a.f197d) {
                                            ((x) aVar2.c.get(str)).f14717f = bitmapD;
                                        }
                                    }
                                } catch (IllegalArgumentException e10) {
                                    I1.d.c("Unable to decode image `" + str + "`.", e10);
                                }
                            } catch (IOException e11) {
                                I1.d.c("Unable to open asset.", e11);
                            }
                        } else {
                            try {
                                byte[] bArrDecode = Base64.decode(str3.substring(str3.indexOf(44) + 1), 0);
                                try {
                                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                                    if (bitmapDecodeByteArray == null) {
                                        I1.d.b("Decoded image `" + str + "` is null.");
                                        bitmapD = null;
                                    } else {
                                        bitmapD = I1.l.d(bitmapDecodeByteArray, i10, i3);
                                        synchronized (B1.a.f197d) {
                                            ((x) aVar2.c.get(str)).f14717f = bitmapD;
                                        }
                                    }
                                } catch (IllegalArgumentException e12) {
                                    I1.d.c("Unable to decode image `" + str + "`.", e12);
                                }
                            } catch (IllegalArgumentException e13) {
                                I1.d.c("data URL did not have correct base64 format.", e13);
                            }
                        }
                    }
                }
            }
        } else {
            bitmapD = null;
        }
        if (bitmapD != null) {
            return bitmapD;
        }
        x xVar2 = this.f1611H;
        if (xVar2 != null) {
            return xVar2.f14717f;
        }
        return null;
    }
}
