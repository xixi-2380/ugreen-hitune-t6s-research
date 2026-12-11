package I1;

import A.n;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import com.airbnb.lottie.utils.OffscreenLayer$RenderStrategy;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final Matrix f2583B = new Matrix();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public b f2584A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f2585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f2586b;
    public OffscreenLayer$RenderStrategy c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RectF f2587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RectF f2588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f2589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF f2590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RectF f2591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f2592i;
    public RectF j;
    public F1.j k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Bitmap f2593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Canvas f2594m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f2595n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public F1.j f2596o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Matrix f2597p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f2598q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bitmap f2599r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Bitmap f2600s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Canvas f2601t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Canvas f2602u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public F1.j f2603v;
    public BlurMaskFilter w;
    public float x = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RenderNode f2604y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public RenderNode f2605z;

    public static Bitmap a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    public static boolean d(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    public final RectF b(RectF rectF, b bVar) {
        if (this.f2588e == null) {
            this.f2588e = new RectF();
        }
        if (this.f2590g == null) {
            this.f2590g = new RectF();
        }
        this.f2588e.set(rectF);
        this.f2588e.offsetTo(rectF.left + bVar.f2563b, rectF.top + bVar.c);
        RectF rectF2 = this.f2588e;
        float f10 = bVar.f2562a;
        rectF2.inset(-f10, -f10);
        this.f2590g.set(rectF);
        this.f2588e.union(this.f2590g);
        return this.f2588e;
    }

    public final void c() {
        float f10;
        F1.j jVar;
        if (this.f2585a == null || this.f2586b == null || this.f2598q == null || this.f2587d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int i3 = i.f2582a[this.c.ordinal()];
        if (i3 == 1 || i3 == 2) {
            this.f2585a.restore();
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    if (this.f2604y == null) {
                        throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                    }
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 < 29) {
                        throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                    }
                    this.f2585a.save();
                    Canvas canvas = this.f2585a;
                    float[] fArr = this.f2598q;
                    canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                    this.f2604y.endRecording();
                    if (this.f2586b.t()) {
                        Canvas canvas2 = this.f2585a;
                        b bVar = (b) this.f2586b.c;
                        if (this.f2604y == null || this.f2605z == null) {
                            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
                        }
                        if (i10 < 31) {
                            throw new RuntimeException("RenderEffect is not supported on API level <31");
                        }
                        float[] fArr2 = this.f2598q;
                        float f11 = fArr2 != null ? fArr2[0] : 1.0f;
                        f10 = fArr2 != null ? fArr2[4] : 1.0f;
                        b bVar2 = this.f2584A;
                        if (bVar2 == null || bVar.f2562a != bVar2.f2562a || bVar.f2563b != bVar2.f2563b || bVar.c != bVar2.c || bVar.f2564d != bVar2.f2564d) {
                            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(bVar.f2564d, PorterDuff.Mode.SRC_IN));
                            float f12 = bVar.f2562a;
                            if (f12 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                float f13 = ((f11 + f10) * f12) / 2.0f;
                                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(f13, f13, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
                            }
                            this.f2605z.setRenderEffect(renderEffectCreateColorFilterEffect);
                            this.f2584A = bVar;
                        }
                        RectF rectFB = b(this.f2587d, bVar);
                        RectF rectF = new RectF(rectFB.left * f11, rectFB.top * f10, rectFB.right * f11, rectFB.bottom * f10);
                        this.f2605z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
                        RecordingCanvas recordingCanvasBeginRecording = this.f2605z.beginRecording((int) rectF.width(), (int) rectF.height());
                        recordingCanvasBeginRecording.translate((bVar.f2563b * f11) + (-rectF.left), (bVar.c * f10) + (-rectF.top));
                        recordingCanvasBeginRecording.drawRenderNode(this.f2604y);
                        this.f2605z.endRecording();
                        canvas2.save();
                        canvas2.translate(rectF.left, rectF.top);
                        canvas2.drawRenderNode(this.f2605z);
                        canvas2.restore();
                    }
                    this.f2585a.drawRenderNode(this.f2604y);
                    this.f2585a.restore();
                }
            } else {
                if (this.f2593l == null) {
                    throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
                }
                if (this.f2586b.t()) {
                    Canvas canvas3 = this.f2585a;
                    b bVar3 = (b) this.f2586b.c;
                    RectF rectF2 = this.f2587d;
                    if (rectF2 == null || this.f2593l == null) {
                        throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
                    }
                    RectF rectFB2 = b(rectF2, bVar3);
                    if (this.f2589f == null) {
                        this.f2589f = new Rect();
                    }
                    this.f2589f.set((int) Math.floor(rectFB2.left), (int) Math.floor(rectFB2.top), (int) Math.ceil(rectFB2.right), (int) Math.ceil(rectFB2.bottom));
                    float[] fArr3 = this.f2598q;
                    float f14 = fArr3 != null ? fArr3[0] : 1.0f;
                    f10 = fArr3 != null ? fArr3[4] : 1.0f;
                    if (this.f2591h == null) {
                        this.f2591h = new RectF();
                    }
                    this.f2591h.set(rectFB2.left * f14, rectFB2.top * f10, rectFB2.right * f14, rectFB2.bottom * f10);
                    if (this.f2592i == null) {
                        this.f2592i = new Rect();
                    }
                    this.f2592i.set(0, 0, Math.round(this.f2591h.width()), Math.round(this.f2591h.height()));
                    if (d(this.f2599r, this.f2591h)) {
                        Bitmap bitmap = this.f2599r;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        Bitmap bitmap2 = this.f2600s;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        this.f2599r = a(this.f2591h, Bitmap.Config.ARGB_8888);
                        this.f2600s = a(this.f2591h, Bitmap.Config.ALPHA_8);
                        this.f2601t = new Canvas(this.f2599r);
                        this.f2602u = new Canvas(this.f2600s);
                    } else {
                        Canvas canvas4 = this.f2601t;
                        if (canvas4 == null || this.f2602u == null || (jVar = this.f2596o) == null) {
                            throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
                        }
                        canvas4.drawRect(this.f2592i, jVar);
                        this.f2602u.drawRect(this.f2592i, this.f2596o);
                    }
                    if (this.f2600s == null) {
                        throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
                    }
                    if (this.f2603v == null) {
                        this.f2603v = new F1.j(1, 2);
                    }
                    RectF rectF3 = this.f2587d;
                    this.f2602u.drawBitmap(this.f2593l, Math.round((rectF3.left - rectFB2.left) * f14), Math.round((rectF3.top - rectFB2.top) * f10), (Paint) null);
                    if (this.w == null || this.x != bVar3.f2562a) {
                        float f15 = ((f14 + f10) * bVar3.f2562a) / 2.0f;
                        if (f15 > CropImageView.DEFAULT_ASPECT_RATIO) {
                            this.w = new BlurMaskFilter(f15, BlurMaskFilter.Blur.NORMAL);
                        } else {
                            this.w = null;
                        }
                        this.x = bVar3.f2562a;
                    }
                    this.f2603v.setColor(bVar3.f2564d);
                    if (bVar3.f2562a > CropImageView.DEFAULT_ASPECT_RATIO) {
                        this.f2603v.setMaskFilter(this.w);
                    } else {
                        this.f2603v.setMaskFilter(null);
                    }
                    this.f2603v.setFilterBitmap(true);
                    this.f2601t.drawBitmap(this.f2600s, Math.round(bVar3.f2563b * f14), Math.round(bVar3.c * f10), this.f2603v);
                    canvas3.drawBitmap(this.f2599r, this.f2592i, this.f2589f, this.k);
                }
                if (this.f2595n == null) {
                    this.f2595n = new Rect();
                }
                this.f2595n.set(0, 0, (int) (this.f2587d.width() * this.f2598q[0]), (int) (this.f2587d.height() * this.f2598q[4]));
                this.f2585a.drawBitmap(this.f2593l, this.f2595n, this.f2587d, this.k);
            }
        }
        this.f2585a = null;
    }

    public final Canvas e(Canvas canvas, RectF rectF, n nVar) {
        OffscreenLayer$RenderStrategy offscreenLayer$RenderStrategy;
        if (this.f2585a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f2598q == null) {
            this.f2598q = new float[9];
        }
        if (this.f2597p == null) {
            this.f2597p = new Matrix();
        }
        canvas.getMatrix(this.f2597p);
        this.f2597p.getValues(this.f2598q);
        float[] fArr = this.f2598q;
        float f10 = fArr[0];
        float f11 = fArr[4];
        if (this.j == null) {
            this.j = new RectF();
        }
        this.j.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
        this.f2585a = canvas;
        this.f2586b = nVar;
        if (nVar.f32b >= 255 && !nVar.t()) {
            offscreenLayer$RenderStrategy = OffscreenLayer$RenderStrategy.DIRECT;
        } else if (nVar.t()) {
            int i3 = Build.VERSION.SDK_INT;
            offscreenLayer$RenderStrategy = (i3 < 29 || !canvas.isHardwareAccelerated() || i3 <= 31) ? OffscreenLayer$RenderStrategy.BITMAP : OffscreenLayer$RenderStrategy.RENDER_NODE;
        } else {
            offscreenLayer$RenderStrategy = OffscreenLayer$RenderStrategy.SAVE_LAYER;
        }
        this.c = offscreenLayer$RenderStrategy;
        if (this.f2587d == null) {
            this.f2587d = new RectF();
        }
        this.f2587d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.k == null) {
            this.k = new F1.j();
        }
        this.k.reset();
        int i10 = i.f2582a[this.c.ordinal()];
        if (i10 == 1) {
            canvas.save();
            return canvas;
        }
        if (i10 == 2) {
            this.k.setAlpha(nVar.f32b);
            this.k.setColorFilter(null);
            l.e(canvas, rectF, this.k);
            return canvas;
        }
        Matrix matrix = f2583B;
        if (i10 == 3) {
            if (this.f2596o == null) {
                F1.j jVar = new F1.j();
                this.f2596o = jVar;
                jVar.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (d(this.f2593l, this.j)) {
                Bitmap bitmap = this.f2593l;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.f2593l = a(this.j, Bitmap.Config.ARGB_8888);
                this.f2594m = new Canvas(this.f2593l);
            } else {
                Canvas canvas2 = this.f2594m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(matrix);
                this.f2594m.drawRect(-1.0f, -1.0f, this.j.width() + 1.0f, this.j.height() + 1.0f, this.f2596o);
            }
            p093h0.d.a(this.k, null);
            this.k.setColorFilter(null);
            this.k.setAlpha(nVar.f32b);
            Canvas canvas3 = this.f2594m;
            canvas3.scale(f10, f11);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (i10 != 4) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f2604y == null) {
            this.f2604y = new RenderNode("OffscreenLayer.main");
        }
        if (nVar.t() && this.f2605z == null) {
            this.f2605z = new RenderNode("OffscreenLayer.shadow");
            this.f2584A = null;
        }
        this.f2604y.setAlpha(nVar.f32b / 255.0f);
        if (nVar.t()) {
            RenderNode renderNode = this.f2605z;
            if (renderNode == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode.setAlpha(nVar.f32b / 255.0f);
        }
        this.f2604y.setHasOverlappingRendering(true);
        RenderNode renderNode2 = this.f2604y;
        RectF rectF2 = this.j;
        renderNode2.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f2604y.beginRecording((int) this.j.width(), (int) this.j.height());
        recordingCanvasBeginRecording.setMatrix(matrix);
        recordingCanvasBeginRecording.scale(f10, f11);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
