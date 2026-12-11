package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: renamed from: androidx.recyclerview.widget.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1017z extends AbstractC0997o0 implements InterfaceC1012w0 {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f13555C = {R.attr.state_pressed};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f13556D = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f13557A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final RunnableC1011w f13558B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13560b;
    public final StateListDrawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f13561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f13564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f13565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13566i;
    public final int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f13568m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13569n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13570o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f13571p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f13574s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f13579z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13572q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13573r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f13575t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13576u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f13577v = 0;
    public int w = 0;
    public final int[] x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f13578y = new int[2];

    public C1017z(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i3, int i10, int i11) {
        int i12 = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
        this.f13579z = valueAnimatorOfFloat;
        this.f13557A = 0;
        RunnableC1011w runnableC1011w = new RunnableC1011w(this, i12);
        this.f13558B = runnableC1011w;
        H9.e eVar = new H9.e(this, 2);
        this.c = stateListDrawable;
        this.f13561d = drawable;
        this.f13564g = stateListDrawable2;
        this.f13565h = drawable2;
        this.f13562e = Math.max(i3, stateListDrawable.getIntrinsicWidth());
        this.f13563f = Math.max(i3, drawable.getIntrinsicWidth());
        this.f13566i = Math.max(i3, stateListDrawable2.getIntrinsicWidth());
        this.j = Math.max(i3, drawable2.getIntrinsicWidth());
        this.f13559a = i10;
        this.f13560b = i11;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new C1013x(this));
        valueAnimatorOfFloat.addUpdateListener(new C1015y(this, i12));
        RecyclerView recyclerView2 = this.f13574s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.removeItemDecoration(this);
            this.f13574s.removeOnItemTouchListener(this);
            this.f13574s.removeOnScrollListener(eVar);
            this.f13574s.removeCallbacks(runnableC1011w);
        }
        this.f13574s = recyclerView;
        recyclerView.addItemDecoration(this);
        this.f13574s.addOnItemTouchListener(this);
        this.f13574s.addOnScrollListener(eVar);
    }

    public static int c(float f10, float f11, int[] iArr, int i3, int i10, int i11) {
        int i12 = iArr[1] - iArr[0];
        if (i12 != 0) {
            int i13 = i3 - i11;
            int i14 = (int) (((f11 - f10) / i12) * i13);
            int i15 = i10 + i14;
            if (i15 < i13 && i15 >= 0) {
                return i14;
            }
        }
        return 0;
    }

    public final boolean a(float f10, float f11) {
        if (f11 < this.f13573r - this.f13566i) {
            return false;
        }
        int i3 = this.f13570o;
        int i10 = this.f13569n;
        return f10 >= ((float) (i3 - (i10 / 2))) && f10 <= ((float) ((i10 / 2) + i3));
    }

    public final boolean b(float f10, float f11) {
        int layoutDirection = this.f13574s.getLayoutDirection();
        int i3 = this.f13562e;
        if (layoutDirection == 1) {
            if (f10 > i3) {
                return false;
            }
        } else if (f10 < this.f13572q - i3) {
            return false;
        }
        int i10 = this.f13567l;
        int i11 = this.k / 2;
        return f11 >= ((float) (i10 - i11)) && f11 <= ((float) (i11 + i10));
    }

    public final void d(int i3) {
        RunnableC1011w runnableC1011w = this.f13558B;
        StateListDrawable stateListDrawable = this.c;
        if (i3 == 2 && this.f13577v != 2) {
            stateListDrawable.setState(f13555C);
            this.f13574s.removeCallbacks(runnableC1011w);
        }
        if (i3 == 0) {
            this.f13574s.invalidate();
        } else {
            e();
        }
        if (this.f13577v == 2 && i3 != 2) {
            stateListDrawable.setState(f13556D);
            this.f13574s.removeCallbacks(runnableC1011w);
            this.f13574s.postDelayed(runnableC1011w, 1200);
        } else if (i3 == 1) {
            this.f13574s.removeCallbacks(runnableC1011w);
            this.f13574s.postDelayed(runnableC1011w, 1500);
        }
        this.f13577v = i3;
    }

    public final void e() {
        int i3 = this.f13557A;
        ValueAnimator valueAnimator = this.f13579z;
        if (i3 != 0) {
            if (i3 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f13557A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    @Override // androidx.recyclerview.widget.AbstractC0997o0
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, I0 i3) {
        if (this.f13572q != this.f13574s.getWidth() || this.f13573r != this.f13574s.getHeight()) {
            this.f13572q = this.f13574s.getWidth();
            this.f13573r = this.f13574s.getHeight();
            d(0);
            return;
        }
        if (this.f13557A != 0) {
            if (this.f13575t) {
                int i10 = this.f13572q;
                int i11 = this.f13562e;
                int i12 = i10 - i11;
                int i13 = this.f13567l;
                int i14 = this.k;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable = this.c;
                stateListDrawable.setBounds(0, 0, i11, i14);
                int i16 = this.f13563f;
                int i17 = this.f13573r;
                Drawable drawable = this.f13561d;
                drawable.setBounds(0, 0, i16, i17);
                if (this.f13574s.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i11, i15);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i11, -i15);
                } else {
                    canvas.translate(i12, CropImageView.DEFAULT_ASPECT_RATIO);
                    drawable.draw(canvas);
                    canvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, i15);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i12, -i15);
                }
            }
            if (this.f13576u) {
                int i18 = this.f13573r;
                int i19 = this.f13566i;
                int i20 = i18 - i19;
                int i21 = this.f13570o;
                int i22 = this.f13569n;
                int i23 = i21 - (i22 / 2);
                StateListDrawable stateListDrawable2 = this.f13564g;
                stateListDrawable2.setBounds(0, 0, i22, i19);
                int i24 = this.f13572q;
                int i25 = this.j;
                Drawable drawable2 = this.f13565h;
                drawable2.setBounds(0, 0, i24, i25);
                canvas.translate(CropImageView.DEFAULT_ASPECT_RATIO, i20);
                drawable2.draw(canvas);
                canvas.translate(i23, CropImageView.DEFAULT_ASPECT_RATIO);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i23, -i20);
            }
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i3 = this.f13577v;
        if (i3 != 1) {
            return i3 == 2;
        }
        boolean zB = b(motionEvent.getX(), motionEvent.getY());
        boolean zA = a(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!zB && !zA) {
            return false;
        }
        if (zA) {
            this.w = 1;
            this.f13571p = (int) motionEvent.getX();
        } else if (zB) {
            this.w = 2;
            this.f13568m = (int) motionEvent.getY();
        }
        d(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public final void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f13577v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zB = b(motionEvent.getX(), motionEvent.getY());
            boolean zA = a(motionEvent.getX(), motionEvent.getY());
            if (zB || zA) {
                if (zA) {
                    this.w = 1;
                    this.f13571p = (int) motionEvent.getX();
                } else if (zB) {
                    this.w = 2;
                    this.f13568m = (int) motionEvent.getY();
                }
                d(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f13577v == 2) {
            this.f13568m = CropImageView.DEFAULT_ASPECT_RATIO;
            this.f13571p = CropImageView.DEFAULT_ASPECT_RATIO;
            d(1);
            this.w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f13577v == 2) {
            e();
            int i3 = this.w;
            int i10 = this.f13560b;
            if (i3 == 1) {
                float x = motionEvent.getX();
                int[] iArr = this.f13578y;
                iArr[0] = i10;
                int i11 = this.f13572q - i10;
                iArr[1] = i11;
                float fMax = Math.max(i10, Math.min(i11, x));
                if (Math.abs(this.f13570o - fMax) >= 2.0f) {
                    int iC = c(this.f13571p, fMax, iArr, this.f13574s.computeHorizontalScrollRange(), this.f13574s.computeHorizontalScrollOffset(), this.f13572q);
                    if (iC != 0) {
                        this.f13574s.scrollBy(iC, 0);
                    }
                    this.f13571p = fMax;
                }
            }
            if (this.w == 2) {
                float y6 = motionEvent.getY();
                int[] iArr2 = this.x;
                iArr2[0] = i10;
                int i12 = this.f13573r - i10;
                iArr2[1] = i12;
                float fMax2 = Math.max(i10, Math.min(i12, y6));
                if (Math.abs(this.f13567l - fMax2) < 2.0f) {
                    return;
                }
                int iC2 = c(this.f13568m, fMax2, iArr2, this.f13574s.computeVerticalScrollRange(), this.f13574s.computeVerticalScrollOffset(), this.f13573r);
                if (iC2 != 0) {
                    this.f13574s.scrollBy(0, iC2);
                }
                this.f13568m = fMax2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC1012w0
    public final void onRequestDisallowInterceptTouchEvent(boolean z10) {
    }
}
