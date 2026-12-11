package androidx.customview.widget;

import B4.z;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.core.view.AbstractC0872f0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final f x = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12840b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f12841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f12842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f12843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f12844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f12845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f12846i;
    public int[] j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f12847l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f12848m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f12849n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12850o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f12851p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12852q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final OverScroller f12853r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.th3rdwave.safeareacontext.g f12854s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f12855t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12856u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ViewGroup f12857v;
    public int c = -1;
    public final z w = new z(this, 15);

    public g(Context context, ViewGroup viewGroup, com.th3rdwave.safeareacontext.g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f12857v = viewGroup;
        this.f12854s = gVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i3 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f12851p = i3;
        this.f12850o = i3;
        this.f12840b = viewConfiguration.getScaledTouchSlop();
        this.f12848m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f12849n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f12853r = new OverScroller(context, x);
    }

    public final void a() {
        b();
        if (this.f12839a == 2) {
            OverScroller overScroller = this.f12853r;
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            overScroller.abortAnimation();
            int currX2 = overScroller.getCurrX();
            int currY2 = overScroller.getCurrY();
            this.f12854s.L(this.f12855t, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        q(0);
    }

    public final void b() {
        this.c = -1;
        float[] fArr = this.f12841d;
        if (fArr != null) {
            Arrays.fill(fArr, CropImageView.DEFAULT_ASPECT_RATIO);
            Arrays.fill(this.f12842e, CropImageView.DEFAULT_ASPECT_RATIO);
            Arrays.fill(this.f12843f, CropImageView.DEFAULT_ASPECT_RATIO);
            Arrays.fill(this.f12844g, CropImageView.DEFAULT_ASPECT_RATIO);
            Arrays.fill(this.f12845h, 0);
            Arrays.fill(this.f12846i, 0);
            Arrays.fill(this.j, 0);
            this.k = 0;
        }
        VelocityTracker velocityTracker = this.f12847l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f12847l = null;
        }
    }

    public final void c(int i3, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f12857v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f12855t = view;
        this.c = i3;
        this.f12854s.J(i3, view);
        q(1);
    }

    public final boolean d(float f10, int i3, float f11, int i10) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f12845h[i3] & i10) != i10 || (this.f12852q & i10) == 0 || (this.j[i3] & i10) == i10 || (this.f12846i[i3] & i10) == i10) {
            return false;
        }
        float f12 = this.f12840b;
        if (fAbs <= f12 && fAbs2 <= f12) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f12854s.getClass();
        }
        return (this.f12846i[i3] & i10) == 0 && fAbs > ((float) this.f12840b);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0044 A[RETURN] */
    public final boolean e(float f10, float f11, View view) {
        if (view != null) {
            com.th3rdwave.safeareacontext.g gVar = this.f12854s;
            boolean z10 = gVar.B(view) > 0;
            boolean z11 = gVar.C() > 0;
            if (z10 && z11) {
                float f12 = (f11 * f11) + (f10 * f10);
                int i3 = this.f12840b;
                if (f12 > i3 * i3) {
                    return true;
                }
            } else if (!z10 ? !(!z11 || Math.abs(f11) <= this.f12840b) : Math.abs(f10) > this.f12840b) {
                return true;
            }
        }
        return false;
    }

    public final void f(int i3) {
        float[] fArr = this.f12841d;
        if (fArr != null) {
            int i10 = this.k;
            int i11 = 1 << i3;
            if ((i10 & i11) != 0) {
                fArr[i3] = 0.0f;
                this.f12842e[i3] = 0.0f;
                this.f12843f[i3] = 0.0f;
                this.f12844g[i3] = 0.0f;
                this.f12845h[i3] = 0;
                this.f12846i[i3] = 0;
                this.j[i3] = 0;
                this.k = (~i11) & i10;
            }
        }
    }

    public final int g(int i3, int i10, int i11) {
        if (i3 == 0) {
            return 0;
        }
        int width = this.f12857v.getWidth();
        float f10 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i3) / width) - 0.5f) * 0.47123894f)) * f10) + f10;
        int iAbs = Math.abs(i10);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i3) / i11) + 1.0f) * 256.0f), 600);
    }

    public final boolean h() {
        if (this.f12839a == 2) {
            OverScroller overScroller = this.f12853r;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f12855t.getLeft();
            int top = currY - this.f12855t.getTop();
            if (left != 0) {
                View view = this.f12855t;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f12855t;
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f12854s.L(this.f12855t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f12857v.post(this.w);
            }
        }
        return this.f12839a == 2;
    }

    public final View i(int i3, int i10) {
        ViewGroup viewGroup = this.f12857v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f12854s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i3 >= childAt.getLeft() && i3 < childAt.getRight() && i10 >= childAt.getTop() && i10 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean j(int i3, int i10, int i11, int i12) {
        float f10;
        float f11;
        float f12;
        float f13;
        int left = this.f12855t.getLeft();
        int top = this.f12855t.getTop();
        int i13 = i3 - left;
        int i14 = i10 - top;
        OverScroller overScroller = this.f12853r;
        if (i13 == 0 && i14 == 0) {
            overScroller.abortAnimation();
            q(0);
            return false;
        }
        View view = this.f12855t;
        int i15 = (int) this.f12849n;
        int i16 = (int) this.f12848m;
        int iAbs = Math.abs(i11);
        if (iAbs < i15) {
            i11 = 0;
        } else if (iAbs > i16) {
            i11 = i11 > 0 ? i16 : -i16;
        }
        int i17 = (int) this.f12849n;
        int iAbs2 = Math.abs(i12);
        if (iAbs2 < i17) {
            i12 = 0;
        } else if (iAbs2 > i16) {
            i12 = i12 > 0 ? i16 : -i16;
        }
        int iAbs3 = Math.abs(i13);
        int iAbs4 = Math.abs(i14);
        int iAbs5 = Math.abs(i11);
        int iAbs6 = Math.abs(i12);
        int i18 = iAbs5 + iAbs6;
        int i19 = iAbs3 + iAbs4;
        if (i11 != 0) {
            f10 = iAbs5;
            f11 = i18;
        } else {
            f10 = iAbs3;
            f11 = i19;
        }
        float f14 = f10 / f11;
        if (i12 != 0) {
            f12 = iAbs6;
            f13 = i18;
        } else {
            f12 = iAbs4;
            f13 = i19;
        }
        float f15 = f12 / f13;
        com.th3rdwave.safeareacontext.g gVar = this.f12854s;
        overScroller.startScroll(left, top, i13, i14, (int) ((g(i14, i12, gVar.C()) * f15) + (g(i13, i11, gVar.B(view)) * f14)));
        q(2);
        return true;
    }

    public final boolean k(int i3) {
        if ((this.k & (1 << i3)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i3 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void l(MotionEvent motionEvent) {
        int i3;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f12847l == null) {
            this.f12847l = VelocityTracker.obtain();
        }
        this.f12847l.addMovement(motionEvent);
        com.th3rdwave.safeareacontext.g gVar = this.f12854s;
        int i10 = 0;
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewI = i((int) x8, (int) y6);
            o(pointerId, x8, y6);
            u(pointerId, viewI);
            if ((this.f12845h[pointerId] & this.f12852q) != 0) {
                gVar.I();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f12839a == 1) {
                m();
            }
            b();
            return;
        }
        if (actionMasked == 2) {
            if (this.f12839a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                while (i10 < pointerCount) {
                    int pointerId2 = motionEvent.getPointerId(i10);
                    if (k(pointerId2)) {
                        float x10 = motionEvent.getX(i10);
                        float y10 = motionEvent.getY(i10);
                        float f10 = x10 - this.f12841d[pointerId2];
                        float f11 = y10 - this.f12842e[pointerId2];
                        n(pointerId2, f10, f11);
                        if (this.f12839a != 1) {
                            View viewI2 = i((int) x10, (int) y10);
                            if (e(f10, f11, viewI2) && u(pointerId2, viewI2)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i10++;
                }
                p(motionEvent);
                return;
            }
            if (k(this.c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.c);
                float x11 = motionEvent.getX(iFindPointerIndex);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f12843f;
                int i11 = this.c;
                int i12 = (int) (x11 - fArr[i11]);
                int i13 = (int) (y11 - this.f12844g[i11]);
                int left = this.f12855t.getLeft() + i12;
                int top = this.f12855t.getTop() + i13;
                int left2 = this.f12855t.getLeft();
                int top2 = this.f12855t.getTop();
                if (i12 != 0) {
                    left = gVar.f(this.f12855t, left, i12);
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    this.f12855t.offsetLeftAndRight(left - left2);
                }
                int i14 = left;
                if (i13 != 0) {
                    top = gVar.g(top, this.f12855t);
                    WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                    this.f12855t.offsetTopAndBottom(top - top2);
                }
                int i15 = top;
                if (i12 != 0 || i13 != 0) {
                    this.f12854s.L(this.f12855t, i14, i15, i14 - left2, i15 - top2);
                }
                p(motionEvent);
                return;
            }
            return;
        }
        if (actionMasked == 3) {
            if (this.f12839a == 1) {
                this.f12856u = true;
                gVar.M(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, this.f12855t);
                this.f12856u = false;
                if (this.f12839a == 1) {
                    q(0);
                }
            }
            b();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f12839a == 1 && pointerId3 == this.c) {
                int pointerCount2 = motionEvent.getPointerCount();
                while (true) {
                    if (i10 >= pointerCount2) {
                        i3 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i10);
                    if (pointerId4 != this.c) {
                        View viewI3 = i((int) motionEvent.getX(i10), (int) motionEvent.getY(i10));
                        View view = this.f12855t;
                        if (viewI3 == view && u(pointerId4, view)) {
                            i3 = this.c;
                            break;
                        }
                    }
                    i10++;
                }
                if (i3 == -1) {
                    m();
                }
            }
            f(pointerId3);
            return;
        }
        int pointerId5 = motionEvent.getPointerId(actionIndex);
        float x12 = motionEvent.getX(actionIndex);
        float y12 = motionEvent.getY(actionIndex);
        o(pointerId5, x12, y12);
        if (this.f12839a == 0) {
            u(pointerId5, i((int) x12, (int) y12));
            if ((this.f12845h[pointerId5] & this.f12852q) != 0) {
                gVar.I();
                return;
            }
            return;
        }
        int i16 = (int) x12;
        int i17 = (int) y12;
        View view2 = this.f12855t;
        if (view2 != null && i16 >= view2.getLeft() && i16 < view2.getRight() && i17 >= view2.getTop() && i17 < view2.getBottom()) {
            i10 = 1;
        }
        if (i10 != 0) {
            u(pointerId5, this.f12855t);
        }
    }

    public final void m() {
        VelocityTracker velocityTracker = this.f12847l;
        float f10 = this.f12848m;
        velocityTracker.computeCurrentVelocity(1000, f10);
        float xVelocity = this.f12847l.getXVelocity(this.c);
        float f11 = this.f12849n;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f11) {
            xVelocity = 0.0f;
        } else if (fAbs > f10) {
            xVelocity = xVelocity > CropImageView.DEFAULT_ASPECT_RATIO ? f10 : -f10;
        }
        float yVelocity = this.f12847l.getYVelocity(this.c);
        float f12 = this.f12849n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f12) {
            f10 = 0.0f;
        } else if (fAbs2 <= f10) {
            f10 = yVelocity;
        } else if (yVelocity <= CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = -f10;
        }
        this.f12856u = true;
        this.f12854s.M(xVelocity, f10, this.f12855t);
        this.f12856u = false;
        if (this.f12839a == 1) {
            q(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.th3rdwave.safeareacontext.g] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void n(int i3, float f10, float f11) {
        int i10;
        boolean zD = d(f10, i3, f11, 1);
        ?? r3 = zD;
        if (d(f11, i3, f10, 4)) {
            r3 = (zD ? 1 : 0) | 4;
        }
        ?? r5 = r3;
        if (d(f10, i3, f11, 2)) {
            r5 = (r3 == true ? 1 : 0) | 2;
        }
        ?? r8 = r5;
        if (d(f11, i3, f10, 8)) {
            i10 = (r5 == true ? 1 : 0) | 8;
        }
        if (r8 == 0) {
            r8 = i10;
            return;
        }
        r8 = i10;
        int[] iArr = this.f12846i;
        iArr[i3] = (iArr[i3] | r8) == true ? 1 : 0;
        this.f12854s.H(r8, i3);
    }

    public final void o(int i3, float f10, float f11) {
        float[] fArr = this.f12841d;
        if (fArr == null || fArr.length <= i3) {
            int i10 = i3 + 1;
            float[] fArr2 = new float[i10];
            float[] fArr3 = new float[i10];
            float[] fArr4 = new float[i10];
            float[] fArr5 = new float[i10];
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f12842e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f12843f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f12844g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f12845h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f12846i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f12841d = fArr2;
            this.f12842e = fArr3;
            this.f12843f = fArr4;
            this.f12844g = fArr5;
            this.f12845h = iArr;
            this.f12846i = iArr2;
            this.j = iArr3;
        }
        float[] fArr9 = this.f12841d;
        this.f12843f[i3] = f10;
        fArr9[i3] = f10;
        float[] fArr10 = this.f12842e;
        this.f12844g[i3] = f11;
        fArr10[i3] = f11;
        int[] iArr7 = this.f12845h;
        int i11 = (int) f10;
        int i12 = (int) f11;
        ViewGroup viewGroup = this.f12857v;
        int i13 = i11 < viewGroup.getLeft() + this.f12850o ? 1 : 0;
        if (i12 < viewGroup.getTop() + this.f12850o) {
            i13 |= 4;
        }
        if (i11 > viewGroup.getRight() - this.f12850o) {
            i13 |= 2;
        }
        if (i12 > viewGroup.getBottom() - this.f12850o) {
            i13 |= 8;
        }
        iArr7[i3] = i13;
        this.k = (1 << i3) | this.k;
    }

    public final void p(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i3 = 0; i3 < pointerCount; i3++) {
            int pointerId = motionEvent.getPointerId(i3);
            if (k(pointerId)) {
                float x8 = motionEvent.getX(i3);
                float y6 = motionEvent.getY(i3);
                this.f12843f[pointerId] = x8;
                this.f12844g[pointerId] = y6;
            }
        }
    }

    public final void q(int i3) {
        this.f12857v.removeCallbacks(this.w);
        if (this.f12839a != i3) {
            this.f12839a = i3;
            this.f12854s.K(i3);
            if (this.f12839a == 0) {
                this.f12855t = null;
            }
        }
    }

    public final boolean r(int i3, int i10) {
        if (this.f12856u) {
            return j(i3, i10, (int) this.f12847l.getXVelocity(this.c), (int) this.f12847l.getYVelocity(this.c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00de  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    public final boolean s(MotionEvent motionEvent) {
        View viewI;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            b();
        }
        if (this.f12847l == null) {
            this.f12847l = VelocityTracker.obtain();
        }
        this.f12847l.addMovement(motionEvent);
        com.th3rdwave.safeareacontext.g gVar = this.f12854s;
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            o(pointerId, x8, y6);
            View viewI2 = i((int) x8, (int) y6);
            if (viewI2 == this.f12855t && this.f12839a == 2) {
                u(pointerId, viewI2);
            }
            if ((this.f12845h[pointerId] & this.f12852q) != 0) {
                gVar.I();
            }
        } else if (actionMasked == 1) {
            b();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                b();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x10 = motionEvent.getX(actionIndex);
                float y10 = motionEvent.getY(actionIndex);
                o(pointerId2, x10, y10);
                int i3 = this.f12839a;
                if (i3 == 0) {
                    if ((this.f12845h[pointerId2] & this.f12852q) != 0) {
                        gVar.I();
                    }
                } else if (i3 == 2 && (viewI = i((int) x10, (int) y10)) == this.f12855t) {
                    u(pointerId2, viewI);
                }
            } else if (actionMasked == 6) {
                f(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f12841d != null && this.f12842e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 0; i10 < pointerCount; i10++) {
                int pointerId3 = motionEvent.getPointerId(i10);
                if (k(pointerId3)) {
                    float x11 = motionEvent.getX(i10);
                    float y11 = motionEvent.getY(i10);
                    float f10 = x11 - this.f12841d[pointerId3];
                    float f11 = y11 - this.f12842e[pointerId3];
                    View viewI3 = i((int) x11, (int) y11);
                    boolean z10 = viewI3 != null && e(f10, f11, viewI3);
                    if (!z10) {
                        n(pointerId3, f10, f11);
                        if (this.f12839a != 1) {
                            break;
                        }
                    } else {
                        int left = viewI3.getLeft();
                        int i11 = (int) f10;
                        int iF = gVar.f(viewI3, left + i11, i11);
                        int top = viewI3.getTop();
                        int iG = gVar.g(((int) f11) + top, viewI3);
                        int iB = gVar.B(viewI3);
                        int iC = gVar.C();
                        if ((iB == 0 || (iB > 0 && iF == left)) && (iC == 0 || (iC > 0 && iG == top))) {
                            break;
                        }
                        n(pointerId3, f10, f11);
                        if (this.f12839a != 1 || (z10 && u(pointerId3, viewI3))) {
                            break;
                        }
                    }
                }
            }
            p(motionEvent);
        }
        return this.f12839a == 1;
    }

    public final boolean t(View view, int i3, int i10) {
        this.f12855t = view;
        this.c = -1;
        boolean zJ = j(i3, i10, 0, 0);
        if (!zJ && this.f12839a == 0 && this.f12855t != null) {
            this.f12855t = null;
        }
        return zJ;
    }

    public final boolean u(int i3, View view) {
        if (view == this.f12855t && this.c == i3) {
            return true;
        }
        if (view == null || !this.f12854s.a0(i3, view)) {
            return false;
        }
        this.c = i3;
        c(i3, view);
        return true;
    }
}
