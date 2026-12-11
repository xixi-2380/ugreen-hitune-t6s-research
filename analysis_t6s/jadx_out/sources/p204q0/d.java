package p204q0;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.C0354u0;
import com.yalantis.ucrop.view.CropImageView;
import p107i.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f37333r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f37334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AccelerateInterpolator f37335b;
    public final C0354u0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public G f37336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f37337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f37338f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37339g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f37340h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f37341i;
    public final float[] j;
    public final float[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f37342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f37343m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f37344n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f37345o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f37346p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0354u0 f37347q;

    public d(C0354u0 c0354u0) {
        a aVar = new a();
        aVar.f37328e = Long.MIN_VALUE;
        aVar.f37330g = -1L;
        aVar.f37329f = 0L;
        this.f37334a = aVar;
        this.f37335b = new AccelerateInterpolator();
        float[] fArr = {CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO};
        this.f37337e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f37338f = fArr2;
        float[] fArr3 = {CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO};
        this.f37341i = fArr3;
        float[] fArr4 = {CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO};
        this.j = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.k = fArr5;
        this.c = c0354u0;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.f37339g = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f37340h = f37333r;
        aVar.f37325a = 500;
        aVar.f37326b = 500;
        this.f37347q = c0354u0;
    }

    public static float b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(float f10, float f11, float f12, int i3) {
        float fB;
        float interpolation;
        float fB2 = b(this.f37337e[i3] * f11, CropImageView.DEFAULT_ASPECT_RATIO, this.f37338f[i3]);
        float fC = c(f11 - f10, fB2) - c(f10, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f37335b;
        if (fC >= CropImageView.DEFAULT_ASPECT_RATIO) {
            if (fC > CropImageView.DEFAULT_ASPECT_RATIO) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == CropImageView.DEFAULT_ASPECT_RATIO) {
                return CropImageView.DEFAULT_ASPECT_RATIO;
            }
            float f13 = this.f37341i[i3];
            float f14 = this.j[i3];
            float f15 = this.k[i3];
            float f16 = f13 * f12;
            return fB > CropImageView.DEFAULT_ASPECT_RATIO ? b(fB * f16, f14, f15) : -b((-fB) * f16, f14, f15);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == CropImageView.DEFAULT_ASPECT_RATIO) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        float f17 = this.f37341i[i3];
        float f18 = this.j[i3];
        float f19 = this.k[i3];
        float f110 = f17 * f12;
        if (fB > CropImageView.DEFAULT_ASPECT_RATIO) {
        }
    }

    public final float c(float f10, float f11) {
        if (f11 != CropImageView.DEFAULT_ASPECT_RATIO) {
            int i3 = this.f37339g;
            if (i3 == 0 || i3 == 1) {
                if (f10 < f11) {
                    if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                        return 1.0f - (f10 / f11);
                    }
                    if (this.f37345o && i3 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i3 == 2 && f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                return f10 / (-f11);
            }
        }
        return CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public final void d() {
        int i3 = 0;
        if (this.f37343m) {
            this.f37345o = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        a aVar = this.f37334a;
        int i10 = (int) (jCurrentAnimationTimeMillis - aVar.f37328e);
        int i11 = aVar.f37326b;
        if (i10 > i11) {
            i3 = i11;
        } else if (i10 >= 0) {
            i3 = i10;
        }
        aVar.f37332i = i3;
        aVar.f37331h = aVar.a(jCurrentAnimationTimeMillis);
        aVar.f37330g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        C0354u0 c0354u0;
        int count;
        a aVar = this.f37334a;
        float f10 = aVar.f37327d;
        int iAbs = (int) (f10 / Math.abs(f10));
        Math.abs(aVar.c);
        if (iAbs != 0 && (count = (c0354u0 = this.f37347q).getCount()) != 0) {
            int childCount = c0354u0.getChildCount();
            int firstVisiblePosition = c0354u0.getFirstVisiblePosition();
            int i3 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && c0354u0.getChildAt(0).getTop() >= 0)) : !(i3 >= count && c0354u0.getChildAt(childCount - 1).getBottom() <= c0354u0.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f37346p
            r1 = 0
            if (r0 != 0) goto L7
            goto L7d
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7d
        L17:
            r7.d()
            return r1
        L1b:
            r7.f37344n = r2
            r7.f37342l = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            androidx.appcompat.widget.u0 r4 = r7.c
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r9, r8, r3, r2)
            q0.a r9 = r7.f37334a
            r9.c = r0
            r9.f37327d = r8
            boolean r8 = r7.f37345o
            if (r8 != 0) goto L7d
            boolean r8 = r7.e()
            if (r8 == 0) goto L7d
            i.G r8 = r7.f37336d
            if (r8 != 0) goto L61
            i.G r8 = new i.G
            r9 = 4
            r8.<init>(r7, r9)
            r7.f37336d = r8
        L61:
            r7.f37345o = r2
            r7.f37343m = r2
            boolean r8 = r7.f37342l
            if (r8 != 0) goto L76
            int r8 = r7.f37340h
            if (r8 <= 0) goto L76
            i.G r9 = r7.f37336d
            long r5 = (long) r8
            java.util.WeakHashMap r8 = androidx.core.view.AbstractC0872f0.f12745a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7b
        L76:
            i.G r8 = r7.f37336d
            r8.run()
        L7b:
            r7.f37342l = r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p204q0.d.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
