package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.cardview.widget.CardView;
import androidx.core.view.A;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.C0877i;
import androidx.core.view.C0899w;
import androidx.core.view.G;
import androidx.core.view.H;
import androidx.core.view.InterfaceC0898v;
import androidx.core.view.InterfaceC0901y;
import com.google.android.material.datepicker.g;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.profile.onboarding.OnboardingFragment;
import io.mimi.sdk.ux.widget.StyledNumberPicker;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import kotlin.jvm.internal.h;
import kotlin.reflect.y;
import p078fc.b;
import p085g5.j;
import p204q0.c;
import p204q0.e;
import p204q0.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC0901y, InterfaceC0898v, H {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final float f12808D = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final g f12809E = new g(3);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f12810F = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f12811A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public f f12812B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final C0877i f12813C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f12814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12815b;
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OverScroller f12816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EdgeEffect f12817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EdgeEffect f12818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public G f12819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12821i;
    public boolean j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public VelocityTracker f12823m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12824n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f12826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f12827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f12828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12829s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int[] f12830t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f12831u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f12832v;
    public int w;
    public p204q0.g x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final A f12833y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0899w f12834z;

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.ugreen.iot.R.attr.nestedScrollViewStyle);
        this.c = new Rect();
        this.f12821i = true;
        this.j = false;
        this.k = null;
        this.f12822l = false;
        this.f12825o = true;
        this.f12829s = -1;
        this.f12830t = new int[2];
        this.f12831u = new int[2];
        this.f12813C = new C0877i(getContext(), new com.ugreen.unisdk.h6magic.utlis.f(this, 18));
        int i3 = Build.VERSION.SDK_INT;
        this.f12817e = i3 >= 31 ? c.a(context, attributeSet) : new EdgeEffect(context);
        this.f12818f = i3 >= 31 ? c.a(context, attributeSet) : new EdgeEffect(context);
        this.f12814a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f12816d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f12826p = viewConfiguration.getScaledTouchSlop();
        this.f12827q = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f12828r = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f12810F, com.ugreen.iot.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f12833y = new A();
        this.f12834z = new C0899w(this);
        setNestedScrollingEnabled(true);
        AbstractC0872f0.o(this, f12809E);
    }

    public static boolean g(View view, NestedScrollView nestedScrollView) {
        if (view == nestedScrollView) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && g((View) parent, nestedScrollView);
    }

    private G getScrollFeedbackProvider() {
        if (this.f12819g == null) {
            this.f12819g = new G(this);
        }
        return this.f12819g;
    }

    public final boolean a(int i3) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View view = viewFindFocus;
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i3);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !h(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i3 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i3 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i3 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            n(maxScrollAmount, -1, null, 0, 1, true);
        } else {
            Rect rect = this.c;
            viewFindNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, rect);
            n(b(rect), -1, null, 0, 1, true);
            viewFindNextFocus.requestFocus(i3);
        }
        if (view != null && view.isFocused() && !h(view, 0, getHeight())) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public final int b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i3 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i10 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i3 - verticalFadingEdgeLength : i3;
        int i11 = rect.bottom;
        if (i11 > i10 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i10, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        }
        if (rect.top >= scrollY || i11 >= i10) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i10 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    public final boolean c(int i3, int i10, int[] iArr, int[] iArr2, int i11) {
        return this.f12834z.c(i3, i10, iArr, null, i11);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0083  */
    /* JADX WARN: Code duplicated, block: B:23:0x0092  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fc  */
    @Override // android.view.View
    public final void computeScroll() {
        int iRound;
        int[] iArr;
        int i3;
        int scrollRange;
        int i10;
        int overScrollMode;
        if (this.f12816d.isFinished()) {
            return;
        }
        this.f12816d.computeScrollOffset();
        int currY = this.f12816d.getCurrY();
        int i11 = currY - this.w;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f12817e;
        EdgeEffect edgeEffect2 = this.f12818f;
        if (i11 <= 0 || b.z(edgeEffect) == CropImageView.DEFAULT_ASPECT_RATIO) {
            if (i11 < 0 && b.z(edgeEffect2) != CropImageView.DEFAULT_ASPECT_RATIO) {
                float f10 = height;
                iRound = Math.round(b.S(edgeEffect2, (i11 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
                if (iRound != i11) {
                    edgeEffect2.finish();
                }
            }
            this.w = currY;
            iArr = this.f12831u;
            iArr[1] = 0;
            c(0, i11, iArr, null, 1);
            i3 = i11 - iArr[1];
            scrollRange = getScrollRange();
            if (Build.VERSION.SDK_INT >= 35) {
                e.a(this, Math.abs(this.f12816d.getCurrVelocity()));
            }
            if (i3 != 0) {
                int scrollY = getScrollY();
                k(i3, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i12 = i3 - scrollY2;
                iArr[1] = 0;
                i10 = 1;
                this.f12834z.d(0, scrollY2, 0, i12, this.f12830t, 1, iArr);
                i3 = i12 - iArr[1];
            } else {
                i10 = 1;
            }
            if (i3 != 0) {
                overScrollMode = getOverScrollMode();
                if (overScrollMode != 0 || (overScrollMode == i10 && scrollRange > 0)) {
                    if (i3 < 0) {
                        if (edgeEffect.isFinished()) {
                            edgeEffect.onAbsorb((int) this.f12816d.getCurrVelocity());
                        }
                    } else if (edgeEffect2.isFinished()) {
                        edgeEffect2.onAbsorb((int) this.f12816d.getCurrVelocity());
                    }
                }
                this.f12816d.abortAnimation();
                s(i10);
            }
            if (this.f12816d.isFinished()) {
                s(i10);
            } else {
                postInvalidateOnAnimation();
            }
        }
        iRound = Math.round(b.S(edgeEffect, ((-i11) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
        if (iRound != i11) {
            edgeEffect.finish();
        }
        i11 -= iRound;
        this.w = currY;
        iArr = this.f12831u;
        iArr[1] = 0;
        c(0, i11, iArr, null, 1);
        i3 = i11 - iArr[1];
        scrollRange = getScrollRange();
        if (Build.VERSION.SDK_INT >= 35) {
            e.a(this, Math.abs(this.f12816d.getCurrVelocity()));
        }
        if (i3 != 0) {
            int scrollY3 = getScrollY();
            k(i3, getScrollX(), scrollY3, scrollRange);
            int scrollY4 = getScrollY() - scrollY3;
            int i13 = i3 - scrollY4;
            iArr[1] = 0;
            i10 = 1;
            this.f12834z.d(0, scrollY4, 0, i13, this.f12830t, 1, iArr);
            i3 = i13 - iArr[1];
        } else {
            i10 = 1;
        }
        if (i3 != 0) {
            overScrollMode = getOverScrollMode();
            if (overScrollMode != 0) {
                if (i3 < 0) {
                    if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f12816d.getCurrVelocity());
                    }
                } else if (edgeEffect2.isFinished()) {
                    edgeEffect2.onAbsorb((int) this.f12816d.getCurrVelocity());
                }
            } else if (i3 < 0) {
                if (edgeEffect.isFinished()) {
                    edgeEffect.onAbsorb((int) this.f12816d.getCurrVelocity());
                }
            } else if (edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb((int) this.f12816d.getCurrVelocity());
            }
            this.f12816d.abortAnimation();
            s(i10);
        }
        if (this.f12816d.isFinished()) {
            postInvalidateOnAnimation();
        } else {
            s(i10);
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    public final boolean d(KeyEvent keyEvent) {
        this.c.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() == 0) {
                    int keyCode = keyEvent.getKeyCode();
                    if (keyCode == 19) {
                        return keyEvent.isAltPressed() ? f(33) : a(33);
                    }
                    if (keyCode == 20) {
                        return keyEvent.isAltPressed() ? f(130) : a(130);
                    }
                    if (keyCode == 62) {
                        l(keyEvent.isShiftPressed() ? 33 : 130);
                        return false;
                    }
                    if (keyCode == 92) {
                        return f(33);
                    }
                    if (keyCode == 93) {
                        return f(130);
                    }
                    if (keyCode == 122) {
                        l(33);
                        return false;
                    }
                    if (keyCode == 123) {
                        l(130);
                        return false;
                    }
                }
                return false;
            }
        }
        if (isFocused() && keyEvent.getKeyCode() != 4) {
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, 130);
            if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(130)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || d(keyEvent);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f12834z.a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f12834z.b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i3, int i10, int[] iArr, int[] iArr2) {
        return this.f12834z.c(i3, i10, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i3, int i10, int i11, int i12, int[] iArr) {
        return this.f12834z.d(i3, i10, i11, i12, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f12817e;
        int paddingLeft2 = 0;
        if (!edgeEffect.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect2 = this.f12818f;
        if (edgeEffect2.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (getClipToPadding()) {
            width2 -= getPaddingRight() + getPaddingLeft();
            paddingLeft2 = getPaddingLeft();
        }
        if (getClipToPadding()) {
            height2 -= getPaddingBottom() + getPaddingTop();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, CropImageView.DEFAULT_ASPECT_RATIO);
        edgeEffect2.setSize(width2, height2);
        if (edgeEffect2.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    public final void e(int i3) {
        if (getChildCount() > 0) {
            this.f12816d.fling(getScrollX(), getScrollY(), 0, i3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            q(2, 1);
            this.w = getScrollY();
            postInvalidateOnAnimation();
            if (Build.VERSION.SDK_INT >= 35) {
                e.a(this, Math.abs(this.f12816d.getCurrVelocity()));
            }
        }
    }

    public final boolean f(int i3) {
        int childCount;
        boolean z10 = i3 == 130;
        int height = getHeight();
        Rect rect = this.c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m(i3, rect.top, rect.bottom);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f12833y.a();
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return CropImageView.DEFAULT_ASPECT_RATIO;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f12811A == CropImageView.DEFAULT_ASPECT_RATIO) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f12811A = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f12811A;
    }

    public final boolean h(View view, int i3, int i10) {
        Rect rect = this.c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i3 >= getScrollY() && rect.top - i3 <= getScrollY() + i10;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f12834z.f(0);
    }

    public final void i(int i3, int i10, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i3);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f12834z.d(0, scrollY2, 0, i3 - scrollY2, null, i10, iArr);
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f12834z.f12800d;
    }

    public final void j(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f12829s) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f12820h = (int) motionEvent.getY(i3);
            this.f12829s = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f12823m;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean k(int i3, int i10, int i11, int i12) {
        int i13;
        boolean z10;
        int i14;
        boolean z11;
        getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i15 = i11 + i3;
        if (i10 <= 0 && i10 >= 0) {
            i13 = i10;
            z10 = false;
        } else {
            i13 = 0;
            z10 = true;
        }
        if (i15 <= i12) {
            if (i15 < 0) {
                i14 = 0;
            } else {
                i14 = i15;
                z11 = false;
            }
            if (z11 && !this.f12834z.f(1)) {
                this.f12816d.springBack(i13, i14, 0, 0, 0, getScrollRange());
            }
            super.scrollTo(i13, i14);
            return !z10 || z11;
        }
        i14 = i12;
        z11 = true;
        if (z11) {
            this.f12816d.springBack(i13, i14, 0, 0, 0, getScrollRange());
        }
        super.scrollTo(i13, i14);
        if (z10) {
        }
    }

    public final boolean l(int i3) {
        boolean z10 = i3 == 130;
        int height = getHeight();
        Rect rect = this.c;
        if (z10) {
            rect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            rect.top = getScrollY() - height;
            if (rect.top < 0) {
                rect.top = 0;
            }
        }
        int i10 = rect.top;
        int i11 = height + i10;
        rect.bottom = i11;
        return m(i3, i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    public final boolean m(int i3, int i10, int i11) {
        boolean z10;
        int height = getHeight();
        int scrollY = getScrollY();
        int i12 = height + scrollY;
        boolean z11 = i3 == 33;
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z12 = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = focusables.get(i13);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i10 < bottom && top < i11) {
                boolean z13 = i10 < top && bottom < i11;
                if (view == null) {
                    view = view2;
                    z12 = z13;
                } else {
                    boolean z14 = (z11 && top < view.getTop()) || (!z11 && bottom > view.getBottom());
                    if (z12) {
                        if (z13 && z14) {
                            view = view2;
                        }
                    } else if (z13) {
                        view = view2;
                        z12 = true;
                    } else if (z14) {
                        view = view2;
                    }
                }
            }
        }
        View view3 = view == null ? this : view;
        if (i10 < scrollY || i11 > i12) {
            n(z11 ? i10 - scrollY : i11 - i12, -1, null, 0, 1, true);
            z10 = true;
        } else {
            z10 = false;
        }
        if (view3 != findFocus()) {
            view3.requestFocus(i3);
        }
        return z10;
    }

    @Override // android.view.ViewGroup
    public final void measureChild(View view, int i3, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i3, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i10, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0115  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    public final int n(int i3, int i10, MotionEvent motionEvent, int i11, int i12, boolean z10) {
        int i13;
        int i14;
        boolean z11;
        boolean z12;
        VelocityTracker velocityTracker;
        if (i12 == 1) {
            q(2, i12);
        }
        boolean zC = this.f12834z.c(0, i3, this.f12831u, this.f12830t, i12);
        int[] iArr = this.f12830t;
        int[] iArr2 = this.f12831u;
        if (zC) {
            i13 = i3 - iArr2[1];
            i14 = iArr[1];
        } else {
            i13 = i3;
            i14 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        boolean z13 = (overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z10;
        boolean z14 = k(i13, 0, scrollY, scrollRange) && !this.f12834z.f(i12);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            getScrollFeedbackProvider().f12704a.onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i10, scrollY2);
        }
        iArr2[1] = 0;
        this.f12834z.d(0, scrollY2, 0, i13 - scrollY2, this.f12830t, i12, iArr2);
        int i15 = i14 + iArr[1];
        int i16 = i13 - iArr2[1];
        int i17 = scrollY + i16;
        EdgeEffect edgeEffect = this.f12818f;
        EdgeEffect edgeEffect2 = this.f12817e;
        if (i17 >= 0) {
            if (i17 > scrollRange && z13) {
                b.S(edgeEffect, i16 / getHeight(), 1.0f - (i11 / getWidth()));
                if (motionEvent != null) {
                    z11 = false;
                    getScrollFeedbackProvider().f12704a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i10, false);
                } else {
                    z11 = false;
                }
                if (!edgeEffect2.isFinished()) {
                    edgeEffect2.onRelease();
                }
            }
            if (edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
                postInvalidateOnAnimation();
                z12 = z11;
            } else {
                z12 = z14;
            }
            if (z12 && i12 == 0 && (velocityTracker = this.f12823m) != null) {
                velocityTracker.clear();
            }
            if (i12 == 1) {
                s(i12);
                edgeEffect2.onRelease();
                edgeEffect.onRelease();
            }
            return i15;
        }
        if (z13) {
            b.S(edgeEffect2, (-i16) / getHeight(), i11 / getWidth());
            if (motionEvent != null) {
                getScrollFeedbackProvider().f12704a.onScrollLimit(motionEvent.getDeviceId(), motionEvent.getSource(), i10, true);
            }
            if (!edgeEffect.isFinished()) {
                edgeEffect.onRelease();
            }
        }
        z11 = false;
        if (edgeEffect2.isFinished()) {
            postInvalidateOnAnimation();
            z12 = z11;
        } else {
            postInvalidateOnAnimation();
            z12 = z11;
        }
        if (z12) {
            velocityTracker.clear();
        }
        if (i12 == 1) {
            s(i12);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i15;
    }

    public final boolean o(EdgeEffect edgeEffect, int i3) {
        if (i3 > 0) {
            return true;
        }
        float fZ = b.z(edgeEffect) * getHeight();
        float fAbs = Math.abs(-i3) * 0.35f;
        float f10 = this.f12814a * 0.015f;
        double dLog = Math.log(fAbs / f10);
        double d10 = f12808D;
        return ((float) (Math.exp((d10 / (d10 - 1.0d)) * dLog) * ((double) f10))) < fZ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = false;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i3;
        int width;
        float axisValue;
        if (motionEvent.getAction() == 8 && !this.f12822l) {
            if (AbstractC0880j0.h(motionEvent, 2)) {
                axisValue = motionEvent.getAxisValue(9);
                i3 = 9;
                width = (int) motionEvent.getX();
            } else if (AbstractC0880j0.h(motionEvent, 4194304)) {
                float axisValue2 = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i3 = 26;
                axisValue = axisValue2;
            } else {
                i3 = 0;
                width = 0;
                axisValue = 0.0f;
            }
            if (axisValue != CropImageView.DEFAULT_ASPECT_RATIO) {
                n(-((int) (getVerticalScrollFactorCompat() * axisValue)), i3, motionEvent, width, 1, AbstractC0880j0.h(motionEvent, 8194));
                if (i3 == 0) {
                    return true;
                }
                this.f12813C.a(motionEvent, i3);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x012d  */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int action = motionEvent.getAction();
        boolean z10 = true;
        if (action == 2 && this.f12822l) {
            return true;
        }
        int i3 = action & 255;
        if (i3 == 0) {
            int y6 = (int) motionEvent.getY();
            int x = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y6 < childAt.getTop() - scrollY || y6 >= childAt.getBottom() - scrollY || x < childAt.getLeft() || x >= childAt.getRight()) {
                    if (!r(motionEvent) && this.f12816d.isFinished()) {
                        z10 = false;
                    }
                    this.f12822l = z10;
                    velocityTracker = this.f12823m;
                    if (velocityTracker != null) {
                        velocityTracker.recycle();
                        this.f12823m = null;
                    }
                } else {
                    this.f12820h = y6;
                    this.f12829s = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker3 = this.f12823m;
                    if (velocityTracker3 == null) {
                        this.f12823m = VelocityTracker.obtain();
                    } else {
                        velocityTracker3.clear();
                    }
                    this.f12823m.addMovement(motionEvent);
                    this.f12816d.computeScrollOffset();
                    if (!r(motionEvent) && this.f12816d.isFinished()) {
                        z10 = false;
                    }
                    this.f12822l = z10;
                    q(2, 0);
                }
            } else {
                if (!r(motionEvent)) {
                    z10 = false;
                }
                this.f12822l = z10;
                velocityTracker = this.f12823m;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f12823m = null;
                }
            }
        } else if (i3 == 1) {
            this.f12822l = false;
            this.f12829s = -1;
            velocityTracker2 = this.f12823m;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f12823m = null;
            }
            if (this.f12816d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            s(0);
        } else if (i3 == 2) {
            int i10 = this.f12829s;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i10 + " in onInterceptTouchEvent");
                } else {
                    int y10 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y10 - this.f12820h) > this.f12826p && (2 & getNestedScrollAxes()) == 0) {
                        this.f12822l = true;
                        this.f12820h = y10;
                        if (this.f12823m == null) {
                            this.f12823m = VelocityTracker.obtain();
                        }
                        this.f12823m.addMovement(motionEvent);
                        this.f12832v = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i3 == 3) {
            this.f12822l = false;
            this.f12829s = -1;
            velocityTracker2 = this.f12823m;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f12823m = null;
            }
            if (this.f12816d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            s(0);
        } else if (i3 == 6) {
            j(motionEvent);
        }
        return this.f12822l;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int measuredHeight;
        super.onLayout(z10, i3, i10, i11, i12);
        int i13 = 0;
        this.f12821i = false;
        View view = this.k;
        if (view != null && g(view, this)) {
            View view2 = this.k;
            Rect rect = this.c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        this.k = null;
        if (!this.j) {
            if (this.x != null) {
                scrollTo(getScrollX(), this.x.f37348a);
                this.x = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i12 - i10) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < measuredHeight && scrollY >= 0) {
                i13 = paddingTop + scrollY > measuredHeight ? measuredHeight - paddingTop : scrollY;
            }
            if (i13 != scrollY) {
                scrollTo(getScrollX(), i13);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.j = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
        if (this.f12824n && View.MeasureSpec.getMode(i10) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, Pow2.MAX_POW2));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (z10) {
            return false;
        }
        dispatchNestedFling(CropImageView.DEFAULT_ASPECT_RATIO, f11, true);
        e((int) f11);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return this.f12834z.b(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i10, int[] iArr) {
        c(i3, i10, iArr, null, 0);
    }

    @Override // androidx.core.view.InterfaceC0901y
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13, int[] iArr) {
        i(i12, i13, iArr);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedScrollAccepted(View view, View view2, int i3, int i10) {
        A a2 = this.f12833y;
        if (i10 == 1) {
            a2.f12686b = i3;
        } else {
            a2.f12685a = i3;
        }
        q(2, i10);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i3, int i10, boolean z10, boolean z11) {
        super.scrollTo(i3, i10);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (i3 == 2) {
            i3 = 130;
        } else if (i3 == 1) {
            i3 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i3) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i3);
        if (viewFindNextFocus != null && h(viewFindNextFocus, 0, getHeight())) {
            return viewFindNextFocus.requestFocus(i3, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p204q0.g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p204q0.g gVar = (p204q0.g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        this.x = gVar;
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        p204q0.g gVar = new p204q0.g(super.onSaveInstanceState());
        gVar.f37348a = getScrollY();
        return gVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i3, int i10, int i11, int i12) {
        super.onScrollChanged(i3, i10, i11, i12);
        f fVar = this.f12812B;
        if (fVar != null) {
            OnboardingFragment this$0 = (OnboardingFragment) ((j) fVar).f30506b;
            y[] yVarArr = OnboardingFragment.k;
            h.g(this$0, "this$0");
            CardView cardView = this$0.f31794e;
            if (cardView == null) {
                h.n("createHearingIdCard");
                throw null;
            }
            ViewParent parent = cardView.getParent();
            h.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            int height = (((ViewGroup) parent).getHeight() - this$0.l().f36341b.getHeight()) - getHeight();
            if (i10 <= height) {
                float f10 = 0;
                float f11 = (((i10 - f10) * (-0.7f)) / (height - f10)) + 1.0f;
                float f12 = 1.3f - f11;
                CardView cardView2 = this$0.f31794e;
                if (cardView2 == null) {
                    h.n("createHearingIdCard");
                    throw null;
                }
                cardView2.setAlpha(f11);
                CardView cardView3 = this$0.f31795f;
                if (cardView3 == null) {
                    h.n("estimateHearingCard");
                    throw null;
                }
                cardView3.setAlpha(f12);
            } else {
                CardView cardView4 = this$0.f31794e;
                if (cardView4 == null) {
                    h.n("createHearingIdCard");
                    throw null;
                }
                cardView4.setAlpha(0.3f);
                CardView cardView5 = this$0.f31795f;
                if (cardView5 == null) {
                    h.n("estimateHearingCard");
                    throw null;
                }
                cardView5.setAlpha(1.0f);
            }
            Button button = this$0.f31796g;
            if (button == null) {
                h.n("testEarsBtn");
                throw null;
            }
            button.setClickable(i10 == 0);
            StyledNumberPicker styledNumberPicker = this$0.f31797h;
            if (styledNumberPicker == null) {
                h.n("numberPicker");
                throw null;
            }
            styledNumberPicker.setEnabled(i10 >= height);
            Button button2 = this$0.f31798i;
            if (button2 != null) {
                button2.setClickable(i10 >= height);
            } else {
                h.n("saveEstimateQuickly");
                throw null;
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i10, int i11, int i12) {
        super.onSizeChanged(i3, i10, i11, i12);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !h(viewFindFocus, 0, i12)) {
            return;
        }
        Rect rect = this.c;
        viewFindFocus.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(viewFindFocus, rect);
        int iB = b(rect);
        if (iB != 0) {
            if (this.f12825o) {
                p(0, iB, false);
            } else {
                scrollBy(0, iB);
            }
        }
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final boolean onStartNestedScroll(View view, View view2, int i3, int i10) {
        return (i3 & 2) != 0;
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onStopNestedScroll(View view, int i3) {
        A a2 = this.f12833y;
        if (i3 == 1) {
            a2.f12686b = 0;
        } else {
            a2.f12685a = 0;
        }
        s(i3);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x011d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0133  */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:60:0x013e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        float fS;
        int iRound;
        int i3;
        ViewParent parent2;
        if (this.f12823m == null) {
            this.f12823m = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f12832v = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float f10 = this.f12832v;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        motionEventObtain.offsetLocation(CropImageView.DEFAULT_ASPECT_RATIO, f10);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f12817e;
            EdgeEffect edgeEffect2 = this.f12818f;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f12823m;
                velocityTracker.computeCurrentVelocity(1000, this.f12828r);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f12829s);
                if (Math.abs(yVelocity) >= this.f12827q) {
                    if (b.z(edgeEffect) != CropImageView.DEFAULT_ASPECT_RATIO) {
                        if (o(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            e(-yVelocity);
                        }
                    } else if (b.z(edgeEffect2) != CropImageView.DEFAULT_ASPECT_RATIO) {
                        int i10 = -yVelocity;
                        if (o(edgeEffect2, i10)) {
                            edgeEffect2.onAbsorb(i10);
                        } else {
                            e(i10);
                        }
                    } else {
                        int i11 = -yVelocity;
                        float f12 = i11;
                        if (!this.f12834z.b(CropImageView.DEFAULT_ASPECT_RATIO, f12)) {
                            dispatchNestedFling(CropImageView.DEFAULT_ASPECT_RATIO, f12, true);
                            e(i11);
                        }
                    }
                } else if (this.f12816d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f12829s = -1;
                this.f12822l = false;
                VelocityTracker velocityTracker2 = this.f12823m;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f12823m = null;
                }
                s(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f12829s);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f12829s + " in onTouchEvent");
                } else {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i12 = this.f12820h - y6;
                    float x = motionEvent.getX(iFindPointerIndex) / getWidth();
                    float height = i12 / getHeight();
                    if (b.z(edgeEffect) != CropImageView.DEFAULT_ASPECT_RATIO) {
                        fS = -b.S(edgeEffect, -height, x);
                        if (b.z(edgeEffect) == CropImageView.DEFAULT_ASPECT_RATIO) {
                            edgeEffect.onRelease();
                        }
                    } else if (b.z(edgeEffect2) != CropImageView.DEFAULT_ASPECT_RATIO) {
                        fS = b.S(edgeEffect2, height, 1.0f - x);
                        if (b.z(edgeEffect2) == CropImageView.DEFAULT_ASPECT_RATIO) {
                            edgeEffect2.onRelease();
                        }
                    } else {
                        iRound = Math.round(f11 * getHeight());
                        if (iRound != 0) {
                            invalidate();
                        }
                        i3 = i12 - iRound;
                        if (!this.f12822l && Math.abs(i3) > this.f12826p) {
                            parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                            this.f12822l = true;
                            if (i3 > 0) {
                                i3 -= this.f12826p;
                            } else {
                                i3 += this.f12826p;
                            }
                        }
                        if (this.f12822l) {
                            int iN = n(i3, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                            this.f12820h = y6 - iN;
                            this.f12832v += iN;
                        }
                    }
                    f11 = fS;
                    iRound = Math.round(f11 * getHeight());
                    if (iRound != 0) {
                        invalidate();
                    }
                    i3 = i12 - iRound;
                    if (!this.f12822l) {
                        parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f12822l = true;
                        if (i3 > 0) {
                            i3 -= this.f12826p;
                        } else {
                            i3 += this.f12826p;
                        }
                    }
                    if (this.f12822l) {
                        int iN2 = n(i3, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f12820h = y6 - iN2;
                        this.f12832v += iN2;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f12822l && getChildCount() > 0) {
                    if (this.f12816d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        postInvalidateOnAnimation();
                    }
                }
                this.f12829s = -1;
                this.f12822l = false;
                VelocityTracker velocityTracker3 = this.f12823m;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f12823m = null;
                }
                s(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f12820h = (int) motionEvent.getY(actionIndex);
                this.f12829s = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                j(motionEvent);
                this.f12820h = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f12829s));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f12822l && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f12816d.isFinished()) {
                this.f12816d.abortAnimation();
                s(1);
            }
            int y10 = (int) motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            this.f12820h = y10;
            this.f12829s = pointerId;
            q(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f12823m;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public final void p(int i3, int i10, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f12815b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i10 + scrollY, Math.max(0, height - height2))) - scrollY;
            this.f12816d.startScroll(getScrollX(), scrollY, 0, iMax, 250);
            if (z10) {
                q(2, 1);
            } else {
                s(1);
            }
            this.w = getScrollY();
            postInvalidateOnAnimation();
        } else {
            if (!this.f12816d.isFinished()) {
                this.f12816d.abortAnimation();
                s(1);
            }
            scrollBy(i3, i10);
        }
        this.f12815b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean q(int i3, int i10) {
        return this.f12834z.h(2, i10);
    }

    public final boolean r(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f12817e;
        if (b.z(edgeEffect) != CropImageView.DEFAULT_ASPECT_RATIO) {
            b.S(edgeEffect, CropImageView.DEFAULT_ASPECT_RATIO, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.f12818f;
        if (b.z(edgeEffect2) == CropImageView.DEFAULT_ASPECT_RATIO) {
            return z10;
        }
        b.S(edgeEffect2, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (this.f12821i) {
            this.k = view2;
        } else {
            Rect rect = this.c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int iB = b(rect);
            if (iB != 0) {
                scrollBy(0, iB);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int iB = b(rect);
        boolean z11 = iB != 0;
        if (z11) {
            if (z10) {
                scrollBy(0, iB);
                return z11;
            }
            p(0, iB, false);
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f12823m) != null) {
            velocityTracker.recycle();
            this.f12823m = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f12821i = true;
        super.requestLayout();
    }

    public final void s(int i3) {
        this.f12834z.i(i3);
    }

    @Override // android.view.View
    public final void scrollTo(int i3, int i10) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i3 < 0) {
                i3 = 0;
            } else if (width + i3 > width2) {
                i3 = width2 - width;
            }
            if (height >= height2 || i10 < 0) {
                i10 = 0;
            } else if (height + i10 > height2) {
                i10 = height2 - height;
            }
            if (i3 == getScrollX() && i10 == getScrollY()) {
                return;
            }
            super.scrollTo(i3, i10);
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.f12824n) {
            this.f12824n = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f12834z.g(z10);
    }

    public void setOnScrollChangeListener(f fVar) {
        this.f12812B = fVar;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f12825o = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i3) {
        return this.f12834z.h(i3, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        s(0);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedPreScroll(View view, int i3, int i10, int[] iArr, int i11) {
        c(i3, i10, iArr, null, i11);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13) {
        i(i12, i13, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        return onStartNestedScroll(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12) {
        i(i12, 0, null);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3) {
        if (getChildCount() <= 0) {
            super.addView(view, i3);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        onNestedScrollAccepted(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i3, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }
}
