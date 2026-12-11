package com.airbnb.lottie;

import B4.C0165e;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class w extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final boolean f14670U;
    public static final List V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final ThreadPoolExecutor f14671W;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Matrix f14672A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Bitmap f14673B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Canvas f14674C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Rect f14675D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public RectF f14676E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public F1.j f14677F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Rect f14678G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Rect f14679H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public RectF f14680I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public RectF f14681J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Matrix f14682K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final float[] f14683L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Matrix f14684M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f14685N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public AsyncUpdates f14686O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final Semaphore f14687P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Handler f14688Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public t f14689R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final t f14690S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f14691T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f14692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I1.f f14693b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LottieDrawable$OnVisibleAction f14696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f14697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B1.a f14698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f14699i;
    public He.d j;
    public Map k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f14700l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AbstractC1025a f14701m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public H f14702n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0165e f14703o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14704p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14705q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public F1.d f14706r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14707s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f14708t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f14709u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f14710v;
    public boolean w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RenderMode f14711y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f14712z;

    static {
        f14670U = Build.VERSION.SDK_INT <= 25;
        V = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        f14671W = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new I1.e());
    }

    public w() {
        I1.f fVar = new I1.f();
        fVar.f2571d = 1.0f;
        fVar.f2572e = false;
        fVar.f2573f = 0L;
        fVar.f2574g = CropImageView.DEFAULT_ASPECT_RATIO;
        fVar.f2575h = CropImageView.DEFAULT_ASPECT_RATIO;
        fVar.f2576i = 0;
        fVar.j = -2.14748365E9f;
        fVar.k = 2.14748365E9f;
        fVar.f2578m = false;
        fVar.f2579n = false;
        this.f14693b = fVar;
        this.c = true;
        this.f14694d = false;
        this.f14695e = false;
        this.f14696f = LottieDrawable$OnVisibleAction.NONE;
        this.f14697g = new ArrayList();
        this.f14703o = new C0165e(23);
        this.f14704p = false;
        this.f14705q = true;
        this.f14707s = 255;
        this.x = false;
        this.f14711y = RenderMode.AUTOMATIC;
        this.f14712z = false;
        this.f14672A = new Matrix();
        this.f14683L = new float[9];
        this.f14685N = false;
        J7.c cVar = new J7.c(this, 1);
        this.f14687P = new Semaphore(1);
        this.f14690S = new t(this, 1);
        this.f14691T = -3.4028235E38f;
        fVar.addUpdateListener(cVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static boolean k(float f10) {
        return (Float.isNaN(f10) || Float.isInfinite(f10)) ? false : true;
    }

    public final void a(final C1.e eVar, final Object obj, final A3.a aVar) {
        F1.d dVar = this.f14706r;
        if (dVar == null) {
            this.f14697g.add(new v() { // from class: com.airbnb.lottie.q
                @Override // com.airbnb.lottie.v
                public final void run() {
                    this.f14659a.a(eVar, obj, aVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (eVar == C1.e.c) {
            dVar.d(aVar, obj);
        } else {
            C1.f fVar = eVar.f547b;
            if (fVar != null) {
                fVar.d(aVar, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f14706r.e(eVar, 0, arrayList, new C1.e(new String[0]));
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((C1.e) arrayList.get(i3)).f547b.d(aVar, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == z.f14720C) {
                w(this.f14693b.e());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public final boolean b(Context context) {
        ReducedMotionMode reducedMotionMode;
        if (this.f14694d) {
            return true;
        }
        if (!this.c) {
            return false;
        }
        AbstractC1027c.f14589d.getClass();
        if (context != null) {
            Matrix matrix = I1.l.f2607a;
            if (Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != CropImageView.DEFAULT_ASPECT_RATIO) {
                reducedMotionMode = ReducedMotionMode.STANDARD_MOTION;
            } else {
                reducedMotionMode = ReducedMotionMode.REDUCED_MOTION;
            }
        } else {
            reducedMotionMode = ReducedMotionMode.STANDARD_MOTION;
        }
        return reducedMotionMode == ReducedMotionMode.STANDARD_MOTION;
    }

    public final void c() {
        j jVar = this.f14692a;
        if (jVar == null) {
            return;
        }
        com.airbnb.lottie.parser.moshi.a aVar = H1.s.f2399a;
        Rect rect = jVar.k;
        List list = Collections.EMPTY_LIST;
        F1.d dVar = new F1.d(this, new F1.f(list, jVar, "__container", -1L, Layer$LayerType.PRE_COMP, -1L, null, list, new D1.f(), 0, 0, 0, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, rect.width(), rect.height(), null, null, list, Layer$MatteType.NONE, null, false, null, null, LBlendMode.NORMAL), jVar.j, jVar);
        this.f14706r = dVar;
        if (this.f14709u) {
            dVar.p(true);
        }
        this.f14706r.f1605L = this.f14705q;
    }

    public final void d() {
        I1.f fVar = this.f14693b;
        if (fVar.f2578m) {
            fVar.cancel();
            if (!isVisible()) {
                this.f14696f = LottieDrawable$OnVisibleAction.NONE;
            }
        }
        this.f14692a = null;
        this.f14706r = null;
        this.f14698h = null;
        this.f14691T = -3.4028235E38f;
        fVar.f2577l = null;
        fVar.j = -2.14748365E9f;
        fVar.k = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        j jVar;
        F1.d dVar = this.f14706r;
        if (dVar == null) {
            return;
        }
        AsyncUpdates asyncUpdates = this.f14686O;
        if (asyncUpdates == null) {
            asyncUpdates = AbstractC1027c.f14587a;
        }
        boolean z10 = asyncUpdates == AsyncUpdates.ENABLED;
        t tVar = this.f14690S;
        ThreadPoolExecutor threadPoolExecutor = f14671W;
        Semaphore semaphore = this.f14687P;
        I1.f fVar = this.f14693b;
        if (z10) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                AsyncUpdates asyncUpdates2 = AbstractC1027c.f14587a;
                if (!z10) {
                    return;
                }
                semaphore.release();
                if (dVar.f1604K == fVar.e()) {
                    return;
                }
            } catch (Throwable th) {
                AsyncUpdates asyncUpdates3 = AbstractC1027c.f14587a;
                if (z10) {
                    semaphore.release();
                    if (dVar.f1604K != fVar.e()) {
                        threadPoolExecutor.execute(tVar);
                    }
                }
                throw th;
            }
        }
        AsyncUpdates asyncUpdates4 = AbstractC1027c.f14587a;
        if (z10 && (jVar = this.f14692a) != null) {
            float f10 = this.f14691T;
            float fE = fVar.e();
            this.f14691T = fE;
            if (Math.abs(fE - f10) * jVar.b() >= 50.0f) {
                w(fVar.e());
            }
        }
        if (this.f14695e) {
            try {
                if (this.f14712z) {
                    n(canvas, dVar);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused2) {
                I1.d.f2567a.getClass();
                AsyncUpdates asyncUpdates5 = AbstractC1027c.f14587a;
            }
        } else if (this.f14712z) {
            n(canvas, dVar);
        } else {
            g(canvas);
        }
        this.f14685N = false;
        if (z10) {
            semaphore.release();
            if (dVar.f1604K == fVar.e()) {
                return;
            }
            threadPoolExecutor.execute(tVar);
        }
    }

    public final void e() {
        j jVar = this.f14692a;
        if (jVar == null) {
            return;
        }
        this.f14712z = this.f14711y.useSoftwareRendering(Build.VERSION.SDK_INT, jVar.f14615o, jVar.f14616p);
    }

    public final void g(Canvas canvas) {
        F1.d dVar = this.f14706r;
        j jVar = this.f14692a;
        if (dVar == null || jVar == null) {
            return;
        }
        Matrix matrix = this.f14672A;
        matrix.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / jVar.k.width();
            float fHeight = bounds.height() / jVar.k.height();
            matrix.preTranslate(bounds.left, bounds.top);
            matrix.preScale(fWidth, fHeight);
        }
        dVar.c(canvas, matrix, this.f14707s, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f14707s;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        j jVar = this.f14692a;
        if (jVar == null) {
            return -1;
        }
        return jVar.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        j jVar = this.f14692a;
        if (jVar == null) {
            return -1;
        }
        return jVar.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final Context h() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final He.d i() {
        if (getCallback() == null) {
            return null;
        }
        if (this.j == null) {
            Drawable.Callback callback = getCallback();
            AbstractC1025a abstractC1025a = this.f14701m;
            He.d dVar = new He.d();
            dVar.f2552a = new C1.i();
            dVar.f2553b = new HashMap();
            dVar.c = new HashMap();
            dVar.f2556f = ".ttf";
            dVar.f2555e = abstractC1025a;
            if (callback instanceof View) {
                dVar.f2554d = ((View) callback).getContext().getAssets();
            } else {
                I1.d.b("LottieDrawable must be inside of a view for images to work.");
                dVar.f2554d = null;
            }
            this.j = dVar;
            String str = this.f14700l;
            if (str != null) {
                dVar.f2556f = str;
            }
        }
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f14685N) {
            return;
        }
        this.f14685N = true;
        if ((!f14670U || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return j();
    }

    public final boolean j() {
        I1.f fVar = this.f14693b;
        if (fVar == null) {
            return false;
        }
        return fVar.f2578m;
    }

    public final void l() {
        this.f14697g.clear();
        I1.f fVar = this.f14693b;
        fVar.i(true);
        Iterator it = fVar.c.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(fVar);
        }
        if (isVisible()) {
            return;
        }
        this.f14696f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void m() {
        if (this.f14706r == null) {
            this.f14697g.add(new u(this, 1));
            return;
        }
        e();
        boolean zB = b(h());
        I1.f fVar = this.f14693b;
        if (zB || fVar.getRepeatCount() == 0) {
            if (isVisible()) {
                fVar.f2578m = true;
                fVar.c(fVar.h());
                fVar.j((int) (fVar.h() ? fVar.f() : fVar.g()));
                fVar.f2573f = 0L;
                fVar.f2576i = 0;
                if (fVar.f2578m) {
                    fVar.i(false);
                    Choreographer.getInstance().postFrameCallback(fVar);
                }
                this.f14696f = LottieDrawable$OnVisibleAction.NONE;
            } else {
                this.f14696f = LottieDrawable$OnVisibleAction.PLAY;
            }
        }
        if (b(h())) {
            return;
        }
        Iterator it = V.iterator();
        C1.h hVarD = null;
        while (it.hasNext()) {
            hVarD = this.f14692a.d((String) it.next());
            if (hVarD != null) {
                break;
            }
        }
        if (hVarD != null) {
            p((int) hVarD.f551b);
        } else {
            p((int) (fVar.f2571d < CropImageView.DEFAULT_ASPECT_RATIO ? fVar.g() : fVar.f()));
        }
        fVar.i(true);
        fVar.b(fVar.h());
        if (isVisible()) {
            return;
        }
        this.f14696f = LottieDrawable$OnVisibleAction.NONE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00d5  */
    public final void n(Canvas canvas, F1.d dVar) {
        boolean z10;
        if (this.f14692a == null || dVar == null) {
            return;
        }
        if (this.f14674C == null) {
            this.f14674C = new Canvas();
            this.f14681J = new RectF();
            this.f14682K = new Matrix();
            this.f14684M = new Matrix();
            this.f14675D = new Rect();
            this.f14676E = new RectF();
            this.f14677F = new F1.j();
            this.f14678G = new Rect();
            this.f14679H = new Rect();
            this.f14680I = new RectF();
        }
        canvas.getMatrix(this.f14682K);
        canvas.getClipBounds(this.f14675D);
        Rect rect = this.f14675D;
        this.f14676E.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f14682K.mapRect(this.f14676E);
        f(this.f14675D, this.f14676E);
        if (this.f14705q) {
            this.f14681J.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            dVar.f(this.f14681J, null, false);
        }
        this.f14682K.mapRect(this.f14681J);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        RectF rectF = this.f14681J;
        rectF.set(rectF.left * fWidth, rectF.top * fHeight, rectF.right * fWidth, rectF.bottom * fHeight);
        Drawable.Callback callback = getCallback();
        if (callback instanceof View) {
            ViewParent parent = ((View) callback).getParent();
            if (parent instanceof ViewGroup) {
                z10 = !((ViewGroup) parent).getClipChildren();
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            RectF rectF2 = this.f14681J;
            Rect rect2 = this.f14675D;
            rectF2.intersect(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
        RectF rectF3 = this.f14681J;
        if (!(k(rectF3.left) && k(rectF3.top) && k(rectF3.right) && k(rectF3.bottom))) {
            I1.d.b("Skipping software rendering: transformed bounds contain non-finite values.");
            return;
        }
        int iCeil = (int) Math.ceil(this.f14681J.width());
        int iCeil2 = (int) Math.ceil(this.f14681J.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            I1.d.b("Skipping software rendering: transformed bounds have negative values.");
            return;
        }
        long j = ((long) iCeil) * ((long) iCeil2);
        if (j > 50000000) {
            I1.d.b("Skipping software rendering: bitmap request exceeds safe pixel count (" + j + ")");
            return;
        }
        Bitmap bitmap = this.f14673B;
        if (bitmap == null || bitmap.getWidth() < iCeil || this.f14673B.getHeight() < iCeil2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
            this.f14673B = bitmapCreateBitmap;
            this.f14674C.setBitmap(bitmapCreateBitmap);
            this.f14685N = true;
        } else if (this.f14673B.getWidth() > iCeil || this.f14673B.getHeight() > iCeil2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f14673B, 0, 0, iCeil, iCeil2);
            this.f14673B = bitmapCreateBitmap2;
            this.f14674C.setBitmap(bitmapCreateBitmap2);
            this.f14685N = true;
        }
        if (this.f14685N) {
            Matrix matrix = this.f14682K;
            float[] fArr = this.f14683L;
            matrix.getValues(fArr);
            float f10 = fArr[0];
            float f11 = fArr[4];
            Matrix matrix2 = this.f14682K;
            Matrix matrix3 = this.f14672A;
            matrix3.set(matrix2);
            matrix3.preScale(fWidth, fHeight);
            RectF rectF4 = this.f14681J;
            matrix3.postTranslate(-rectF4.left, -rectF4.top);
            matrix3.postScale(1.0f / f10, 1.0f / f11);
            this.f14673B.eraseColor(0);
            this.f14674C.setMatrix(I1.l.f2607a);
            this.f14674C.scale(f10, f11);
            dVar.c(this.f14674C, matrix3, this.f14707s, null);
            this.f14682K.invert(this.f14684M);
            this.f14684M.mapRect(this.f14680I, this.f14681J);
            f(this.f14679H, this.f14680I);
        }
        this.f14678G.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f14673B, this.f14678G, this.f14679H, this.f14677F);
    }

    public final void o() {
        if (this.f14706r == null) {
            this.f14697g.add(new u(this, 0));
            return;
        }
        e();
        boolean zB = b(h());
        I1.f fVar = this.f14693b;
        if (zB || fVar.getRepeatCount() == 0) {
            if (isVisible()) {
                fVar.f2578m = true;
                fVar.i(false);
                Choreographer.getInstance().postFrameCallback(fVar);
                fVar.f2573f = 0L;
                if (fVar.h() && fVar.f2575h == fVar.g()) {
                    fVar.j(fVar.f());
                } else if (!fVar.h() && fVar.f2575h == fVar.f()) {
                    fVar.j(fVar.g());
                }
                Iterator it = fVar.c.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(fVar);
                }
                this.f14696f = LottieDrawable$OnVisibleAction.NONE;
            } else {
                this.f14696f = LottieDrawable$OnVisibleAction.RESUME;
            }
        }
        if (b(h())) {
            return;
        }
        p((int) (fVar.f2571d < CropImageView.DEFAULT_ASPECT_RATIO ? fVar.g() : fVar.f()));
        fVar.i(true);
        fVar.b(fVar.h());
        if (isVisible()) {
            return;
        }
        this.f14696f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void p(int i3) {
        if (this.f14692a != null) {
            this.f14693b.j(i3);
        } else {
            this.f14697g.add(new p(this, i3, 2));
        }
    }

    public final void q(int i3) {
        if (this.f14692a == null) {
            this.f14697g.add(new p(this, i3, 0));
        } else {
            I1.f fVar = this.f14693b;
            fVar.k(fVar.j, i3 + 0.99f);
        }
    }

    public final void r(String str) {
        j jVar = this.f14692a;
        if (jVar == null) {
            this.f14697g.add(new o(this, str, 1));
        } else {
            C1.h hVarD = jVar.d(str);
            if (hVarD == null) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.o.C("Cannot find marker with name ", str, "."));
            }
            q((int) (hVarD.f551b + hVarD.c));
        }
    }

    public final void s(final int i3, final int i10) {
        if (this.f14692a == null) {
            this.f14697g.add(new v() { // from class: com.airbnb.lottie.s
                @Override // com.airbnb.lottie.v
                public final void run() {
                    this.f14664a.s(i3, i10);
                }
            });
        } else {
            this.f14693b.k(i3, i10 + 0.99f);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f14707s = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        I1.d.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = this.f14696f;
            if (lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.PLAY) {
                m();
                return visible;
            }
            if (lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.RESUME) {
                o();
                return visible;
            }
        } else {
            if (this.f14693b.f2578m) {
                l();
                this.f14696f = LottieDrawable$OnVisibleAction.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f14696f = LottieDrawable$OnVisibleAction.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f14697g.clear();
        I1.f fVar = this.f14693b;
        fVar.i(true);
        fVar.b(fVar.h());
        if (isVisible()) {
            return;
        }
        this.f14696f = LottieDrawable$OnVisibleAction.NONE;
    }

    public final void t(String str) {
        j jVar = this.f14692a;
        if (jVar == null) {
            this.f14697g.add(new o(this, str, 0));
            return;
        }
        C1.h hVarD = jVar.d(str);
        if (hVarD == null) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.C("Cannot find marker with name ", str, "."));
        }
        int i3 = (int) hVarD.f551b;
        s(i3, ((int) hVarD.c) + i3);
    }

    public final void u(int i3) {
        if (this.f14692a == null) {
            this.f14697g.add(new p(this, i3, 1));
        } else {
            I1.f fVar = this.f14693b;
            fVar.k(i3, (int) fVar.k);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v(String str) {
        j jVar = this.f14692a;
        if (jVar == null) {
            this.f14697g.add(new o(this, str, 2));
        } else {
            C1.h hVarD = jVar.d(str);
            if (hVarD == null) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.o.C("Cannot find marker with name ", str, "."));
            }
            u((int) hVarD.f551b);
        }
    }

    public final void w(float f10) {
        j jVar = this.f14692a;
        if (jVar == null) {
            this.f14697g.add(new r(this, f10, 2));
        } else {
            AsyncUpdates asyncUpdates = AbstractC1027c.f14587a;
            this.f14693b.j(I1.h.f(jVar.f14612l, jVar.f14613m, f10));
        }
    }
}
