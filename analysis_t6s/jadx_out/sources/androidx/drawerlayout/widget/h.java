package androidx.drawerlayout.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.L0;
import androidx.core.view.W;
import com.facebook.react.bridge.ReactContext;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import o0.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.drawerlayout.widget.DrawerLayout";
    private static final boolean ALLOW_EDGE_LOCK = false;
    static final boolean CAN_HIDE_DESCENDANTS;
    private static final boolean CHILDREN_DISALLOW_INTERCEPT = true;
    private static final int DEFAULT_SCRIM_COLOR = -1728053248;
    public static final int LOCK_MODE_LOCKED_CLOSED = 1;
    public static final int LOCK_MODE_LOCKED_OPEN = 2;
    public static final int LOCK_MODE_UNDEFINED = 3;
    public static final int LOCK_MODE_UNLOCKED = 0;
    private static final int MIN_DRAWER_MARGIN = 64;
    private static final int MIN_FLING_VELOCITY = 400;
    private static final int PEEK_DELAY = 160;
    private static final boolean SET_DRAWER_SHADOW_FROM_ELEVATION;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "DrawerLayout";
    private static final float TOUCH_SLOP_SENSITIVITY = 1.0f;
    private static boolean sEdgeSizeUsingSystemGestureInsets;
    private final q mActionDismiss;
    private final c mChildAccessibilityDelegate;
    private Rect mChildHitRect;
    private Matrix mChildInvertedMatrix;
    private boolean mChildrenCanceledTouch;
    private boolean mDrawStatusBarBackground;
    private float mDrawerElevation;
    private int mDrawerState;
    private boolean mFirstLayout;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private Object mLastInsets;
    private final g mLeftCallback;
    private final androidx.customview.widget.g mLeftDragger;
    private d mListener;
    private List<d> mListeners;
    private int mLockModeEnd;
    private int mLockModeLeft;
    private int mLockModeRight;
    private int mLockModeStart;
    private int mMinDrawerMargin;
    private final ArrayList<View> mNonDrawerViews;
    private final g mRightCallback;
    private final androidx.customview.widget.g mRightDragger;
    private int mScrimColor;
    private float mScrimOpacity;
    private Paint mScrimPaint;
    private Drawable mShadowEnd;
    private Drawable mShadowLeft;
    private Drawable mShadowLeftResolved;
    private Drawable mShadowRight;
    private Drawable mShadowRightResolved;
    private Drawable mShadowStart;
    private Drawable mStatusBarBackground;
    private CharSequence mTitleLeft;
    private CharSequence mTitleRight;
    private static final int[] THEME_ATTRS = {R.attr.colorPrimaryDark};
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};

    static {
        int i3 = Build.VERSION.SDK_INT;
        CAN_HIDE_DESCENDANTS = true;
        SET_DRAWER_SHADOW_FROM_ELEVATION = true;
        sEdgeSizeUsingSystemGestureInsets = i3 >= 29;
    }

    public h(ReactContext reactContext) {
        super(reactContext, null, com.ugreen.iot.R.attr.drawerLayoutStyle);
        this.mChildAccessibilityDelegate = new c();
        this.mScrimColor = DEFAULT_SCRIM_COLOR;
        this.mScrimPaint = new Paint();
        this.mFirstLayout = true;
        this.mLockModeLeft = 3;
        this.mLockModeRight = 3;
        this.mLockModeStart = 3;
        this.mLockModeEnd = 3;
        this.mShadowStart = null;
        this.mShadowEnd = null;
        this.mShadowLeft = null;
        this.mShadowRight = null;
        this.mActionDismiss = new G1.d(this, 25);
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.mMinDrawerMargin = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        g gVar = new g(this, 3);
        this.mLeftCallback = gVar;
        g gVar2 = new g(this, 5);
        this.mRightCallback = gVar2;
        androidx.customview.widget.g gVar3 = new androidx.customview.widget.g(getContext(), this, gVar);
        gVar3.f12840b = (int) (gVar3.f12840b * TOUCH_SLOP_SENSITIVITY);
        this.mLeftDragger = gVar3;
        gVar3.f12852q = 1;
        gVar3.f12849n = f11;
        gVar.f12867l = gVar3;
        androidx.customview.widget.g gVar4 = new androidx.customview.widget.g(getContext(), this, gVar2);
        gVar4.f12840b = (int) (TOUCH_SLOP_SENSITIVITY * gVar4.f12840b);
        this.mRightDragger = gVar4;
        gVar4.f12852q = 2;
        gVar4.f12849n = f11;
        gVar2.f12867l = gVar4;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setImportantForAccessibility(1);
        AbstractC0872f0.o(this, new b(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = reactContext.obtainStyledAttributes(THEME_ATTRS);
            try {
                this.mStatusBarBackground = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = reactContext.obtainStyledAttributes(null, p250u0.a.f37769a, com.ugreen.iot.R.attr.drawerLayoutStyle, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.mDrawerElevation = typedArrayObtainStyledAttributes2.getDimension(0, CropImageView.DEFAULT_ASPECT_RATIO);
            } else {
                this.mDrawerElevation = getResources().getDimension(com.ugreen.iot.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.mNonDrawerViews = new ArrayList<>();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public static String gravityToString(int i3) {
        if ((i3 & 3) == 3) {
            return "LEFT";
        }
        return (i3 & 5) == 5 ? "RIGHT" : Integer.toHexString(i3);
    }

    public static boolean includeChildForAccessibility(View view) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    public final void a() {
        Drawable drawable;
        Drawable drawable2;
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int layoutDirection = getLayoutDirection();
        if (layoutDirection == 0) {
            Drawable drawable3 = this.mShadowStart;
            if (drawable3 != null) {
                if (drawable3.isAutoMirrored()) {
                    drawable3.setLayoutDirection(layoutDirection);
                }
                drawable = this.mShadowStart;
            } else {
                drawable = this.mShadowLeft;
            }
        } else {
            Drawable drawable4 = this.mShadowEnd;
            if (drawable4 != null) {
                if (drawable4.isAutoMirrored()) {
                    drawable4.setLayoutDirection(layoutDirection);
                }
                drawable = this.mShadowEnd;
            } else {
                drawable = this.mShadowLeft;
            }
        }
        this.mShadowLeftResolved = drawable;
        int layoutDirection2 = getLayoutDirection();
        if (layoutDirection2 == 0) {
            Drawable drawable5 = this.mShadowEnd;
            if (drawable5 != null) {
                if (drawable5.isAutoMirrored()) {
                    drawable5.setLayoutDirection(layoutDirection2);
                }
                drawable2 = this.mShadowEnd;
            } else {
                drawable2 = this.mShadowRight;
            }
        } else {
            Drawable drawable6 = this.mShadowStart;
            if (drawable6 != null) {
                if (drawable6.isAutoMirrored()) {
                    drawable6.setLayoutDirection(layoutDirection2);
                }
                drawable2 = this.mShadowStart;
            } else {
                drawable2 = this.mShadowRight;
            }
        }
        this.mShadowRightResolved = drawable2;
    }

    public void addDrawerListener(d dVar) {
        if (dVar == null) {
            return;
        }
        if (this.mListeners == null) {
            this.mListeners = new ArrayList();
        }
        this.mListeners.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i3, int i10) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (!isDrawerView(childAt)) {
                this.mNonDrawerViews.add(childAt);
            } else if (isDrawerOpen(childAt)) {
                childAt.addFocusables(arrayList, i3, i10);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.mNonDrawerViews.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = this.mNonDrawerViews.get(i12);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i3, i10);
                }
            }
        }
        this.mNonDrawerViews.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
        if (findOpenDrawer() != null || isDrawerView(view)) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            view.setImportantForAccessibility(1);
        }
        if (CAN_HIDE_DESCENDANTS) {
            return;
        }
        AbstractC0872f0.o(view, this.mChildAccessibilityDelegate);
    }

    public final void b(View view) {
        o0.d dVar = o0.d.f36217o;
        AbstractC0872f0.l(dVar.a(), view);
        AbstractC0872f0.i(0, view);
        if (!isDrawerOpen(view) || getDrawerLockMode(view) == 2) {
            return;
        }
        AbstractC0872f0.m(view, dVar, this.mActionDismiss);
    }

    public final void c(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((z10 || isDrawerView(childAt)) && !(z10 && childAt == view)) {
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    public void cancelChildViewTouch() {
        if (this.mChildrenCanceledTouch) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.mChildrenCanceledTouch = true;
    }

    public boolean checkDrawerViewAbsoluteGravity(View view, int i3) {
        return (getDrawerViewAbsoluteGravity(view) & i3) == i3;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof e) && super.checkLayoutParams(layoutParams);
    }

    public void close() {
        closeDrawer(8388611);
    }

    public void closeDrawer(View view) {
        closeDrawer(view, true);
    }

    public void closeDrawers() {
        closeDrawers(false);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = CropImageView.DEFAULT_ASPECT_RATIO;
        for (int i3 = 0; i3 < childCount; i3++) {
            fMax = Math.max(fMax, ((e) getChildAt(i3).getLayoutParams()).f12861b);
        }
        this.mScrimOpacity = fMax;
        boolean zH = this.mLeftDragger.h();
        boolean zH2 = this.mRightDragger.h();
        if (zH || zH2) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.mScrimOpacity <= CropImageView.DEFAULT_ASPECT_RATIO) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt = getChildAt(i3);
            if (this.mChildHitRect == null) {
                this.mChildHitRect = new Rect();
            }
            childAt.getHitRect(this.mChildHitRect);
            if (this.mChildHitRect.contains((int) x, (int) y6) && !isContentView(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.mChildInvertedMatrix == null) {
                            this.mChildInvertedMatrix = new Matrix();
                        }
                        matrix.invert(this.mChildInvertedMatrix);
                        motionEventObtain.transform(this.mChildInvertedMatrix);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    public void dispatchOnDrawerClosed(View view) {
        View rootView;
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f12862d & 1) == 1) {
            eVar.f12862d = 0;
            List<d> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerClosed(view);
                }
            }
            c(view, false);
            b(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    public void dispatchOnDrawerOpened(View view) {
        e eVar = (e) view.getLayoutParams();
        if ((eVar.f12862d & 1) == 0) {
            eVar.f12862d = 1;
            List<d> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerOpened(view);
                }
            }
            c(view, true);
            b(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void dispatchOnDrawerSlide(View view, float f10) {
        List<d> list = this.mListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mListeners.get(size).onDrawerSlide(view, f10);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        boolean zIsContentView = isContentView(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i3 = 0;
        if (zIsContentView) {
            int childCount = getChildCount();
            int i10 = 0;
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && isDrawerView(childAt) && childAt.getHeight() >= height) {
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i10) {
                            i10 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i10, 0, width, getHeight());
            i3 = i10;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f10 = this.mScrimOpacity;
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO && zIsContentView) {
            int i12 = this.mScrimColor;
            this.mScrimPaint.setColor((i12 & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND) | (((int) ((((-16777216) & i12) >>> 24) * f10)) << 24));
            canvas.drawRect(i3, CropImageView.DEFAULT_ASPECT_RATIO, width, getHeight(), this.mScrimPaint);
            return zDrawChild;
        }
        if (this.mShadowLeftResolved != null && checkDrawerViewAbsoluteGravity(view, 3)) {
            int intrinsicWidth = this.mShadowLeftResolved.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min(right2 / this.mLeftDragger.f12850o, TOUCH_SLOP_SENSITIVITY));
            this.mShadowLeftResolved.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.mShadowLeftResolved.setAlpha((int) (fMax * 255.0f));
            this.mShadowLeftResolved.draw(canvas);
            return zDrawChild;
        }
        if (this.mShadowRightResolved != null && checkDrawerViewAbsoluteGravity(view, 5)) {
            int intrinsicWidth2 = this.mShadowRightResolved.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, Math.min((getWidth() - left2) / this.mRightDragger.f12850o, TOUCH_SLOP_SENSITIVITY));
            this.mShadowRightResolved.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.mShadowRightResolved.setAlpha((int) (fMax2 * 255.0f));
            this.mShadowRightResolved.draw(canvas);
        }
        return zDrawChild;
    }

    public View findDrawerWithGravity(int i3) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((getDrawerViewAbsoluteGravity(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    public View findOpenDrawer() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if ((((e) childAt.getLayoutParams()).f12862d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View findVisibleDrawer() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (isDrawerView(childAt) && isDrawerVisible(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        e eVar = new e(-1, -1);
        eVar.f12860a = 0;
        return eVar;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof e) {
            e eVar = (e) layoutParams;
            e eVar2 = new e(eVar);
            eVar2.f12860a = 0;
            eVar2.f12860a = eVar.f12860a;
            return eVar2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            e eVar3 = new e((ViewGroup.MarginLayoutParams) layoutParams);
            eVar3.f12860a = 0;
            return eVar3;
        }
        e eVar4 = new e(layoutParams);
        eVar4.f12860a = 0;
        return eVar4;
    }

    public float getDrawerElevation() {
        return SET_DRAWER_SHADOW_FROM_ELEVATION ? this.mDrawerElevation : CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public int getDrawerLockMode(int i3) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int layoutDirection = getLayoutDirection();
        if (i3 == 3) {
            int i10 = this.mLockModeLeft;
            if (i10 != 3) {
                return i10;
            }
            int i11 = layoutDirection == 0 ? this.mLockModeStart : this.mLockModeEnd;
            if (i11 != 3) {
                return i11;
            }
            return 0;
        }
        if (i3 == 5) {
            int i12 = this.mLockModeRight;
            if (i12 != 3) {
                return i12;
            }
            int i13 = layoutDirection == 0 ? this.mLockModeEnd : this.mLockModeStart;
            if (i13 != 3) {
                return i13;
            }
            return 0;
        }
        if (i3 == 8388611) {
            int i14 = this.mLockModeStart;
            if (i14 != 3) {
                return i14;
            }
            int i15 = layoutDirection == 0 ? this.mLockModeLeft : this.mLockModeRight;
            if (i15 != 3) {
                return i15;
            }
            return 0;
        }
        if (i3 != 8388613) {
            return 0;
        }
        int i16 = this.mLockModeEnd;
        if (i16 != 3) {
            return i16;
        }
        int i17 = layoutDirection == 0 ? this.mLockModeRight : this.mLockModeLeft;
        if (i17 != 3) {
            return i17;
        }
        return 0;
    }

    public CharSequence getDrawerTitle(int i3) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection());
        if (absoluteGravity == 3) {
            return this.mTitleLeft;
        }
        if (absoluteGravity == 5) {
            return this.mTitleRight;
        }
        return null;
    }

    public int getDrawerViewAbsoluteGravity(View view) {
        int i3 = ((e) view.getLayoutParams()).f12860a;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        return Gravity.getAbsoluteGravity(i3, getLayoutDirection());
    }

    public float getDrawerViewOffset(View view) {
        return ((e) view.getLayoutParams()).f12861b;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.mStatusBarBackground;
    }

    public boolean isContentView(View view) {
        return ((e) view.getLayoutParams()).f12860a == 0;
    }

    public boolean isDrawerOpen(View view) {
        if (isDrawerView(view)) {
            return (((e) view.getLayoutParams()).f12862d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean isDrawerView(View view) {
        int i3 = ((e) view.getLayoutParams()).f12860a;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    public boolean isDrawerVisible(View view) {
        if (isDrawerView(view)) {
            return ((e) view.getLayoutParams()).f12861b > CropImageView.DEFAULT_ASPECT_RATIO;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean isOpen() {
        return isDrawerOpen(8388611);
    }

    public void moveDrawerToOffset(View view, float f10) {
        float drawerViewOffset = getDrawerViewOffset(view);
        float width = view.getWidth();
        int i3 = ((int) (width * f10)) - ((int) (drawerViewOffset * width));
        if (!checkDrawerViewAbsoluteGravity(view, 3)) {
            i3 = -i3;
        }
        view.offsetLeftAndRight(i3);
        setDrawerViewOffset(view, f10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.mDrawStatusBarBackground || this.mStatusBarBackground == null) {
            return;
        }
        Object obj = this.mLastInsets;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.mStatusBarBackground.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.mStatusBarBackground.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewI;
        int actionMasked = motionEvent.getActionMasked();
        boolean zS = this.mLeftDragger.s(motionEvent) | this.mRightDragger.s(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                closeDrawers(true);
                this.mChildrenCanceledTouch = false;
            } else if (actionMasked == 2) {
                androidx.customview.widget.g gVar = this.mLeftDragger;
                int length = gVar.f12841d.length;
                for (int i3 = 0; i3 < length; i3++) {
                    if ((gVar.k & (1 << i3)) != 0) {
                        float f10 = gVar.f12843f[i3] - gVar.f12841d[i3];
                        float f11 = gVar.f12844g[i3] - gVar.f12842e[i3];
                        float f12 = (f11 * f11) + (f10 * f10);
                        int i10 = gVar.f12840b;
                        if (f12 > i10 * i10) {
                            g gVar2 = this.mLeftCallback;
                            gVar2.f12869n.removeCallbacks(gVar2.f12868m);
                            g gVar3 = this.mRightCallback;
                            gVar3.f12869n.removeCallbacks(gVar3.f12868m);
                            break;
                        }
                    }
                }
            } else if (actionMasked == 3) {
                closeDrawers(true);
                this.mChildrenCanceledTouch = false;
            }
            z10 = false;
        } else {
            float x = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.mInitialMotionX = x;
            this.mInitialMotionY = y6;
            z10 = this.mScrimOpacity > CropImageView.DEFAULT_ASPECT_RATIO && (viewI = this.mLeftDragger.i((int) x, (int) y6)) != null && isContentView(viewI);
            this.mChildrenCanceledTouch = false;
        }
        if (!zS && !z10) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (!((e) getChildAt(i11).getLayoutParams()).c) {
                }
            }
            if (!this.mChildrenCanceledTouch) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 != 4 || findVisibleDrawer() == null) {
            return super.onKeyDown(i3, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        if (i3 != 4) {
            return super.onKeyUp(i3, keyEvent);
        }
        View viewFindVisibleDrawer = findVisibleDrawer();
        if (viewFindVisibleDrawer != null && getDrawerLockMode(viewFindVisibleDrawer) == 0) {
            closeDrawers();
        }
        return viewFindVisibleDrawer != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        WindowInsets rootWindowInsets;
        float f10;
        int i13;
        boolean z11 = true;
        this.mInLayout = true;
        int i14 = i11 - i3;
        int childCount = getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (isContentView(childAt)) {
                    int i16 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
                    childAt.layout(i16, ((ViewGroup.MarginLayoutParams) eVar).topMargin, childAt.getMeasuredWidth() + i16, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (checkDrawerViewAbsoluteGravity(childAt, 3)) {
                        float f11 = measuredWidth;
                        i13 = (-measuredWidth) + ((int) (eVar.f12861b * f11));
                        f10 = (measuredWidth + i13) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i17 = i14 - ((int) (eVar.f12861b * f12));
                        f10 = (i14 - i17) / f12;
                        i13 = i17;
                    }
                    boolean z12 = f10 != eVar.f12861b ? z11 : false;
                    int i18 = eVar.f12860a & 112;
                    if (i18 == 16) {
                        int i19 = i12 - i10;
                        int i20 = (i19 - measuredHeight) / 2;
                        int i21 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        if (i20 < i21) {
                            i20 = i21;
                        } else {
                            int i22 = i20 + measuredHeight;
                            int i23 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                            if (i22 > i19 - i23) {
                                i20 = (i19 - i23) - measuredHeight;
                            }
                        }
                        childAt.layout(i13, i20, measuredWidth + i13, measuredHeight + i20);
                    } else if (i18 != 80) {
                        int i24 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
                        childAt.layout(i13, i24, measuredWidth + i13, measuredHeight + i24);
                    } else {
                        int i25 = i12 - i10;
                        childAt.layout(i13, (i25 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i13, i25 - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    }
                    if (z12) {
                        setDrawerViewOffset(childAt, f10);
                    }
                    int i26 = eVar.f12861b > CropImageView.DEFAULT_ASPECT_RATIO ? 0 : 4;
                    if (childAt.getVisibility() != i26) {
                        childAt.setVisibility(i26);
                    }
                }
            }
            i15++;
            z11 = true;
        }
        if (sEdgeSizeUsingSystemGestureInsets && (rootWindowInsets = getRootWindowInsets()) != null) {
            p093h0.c cVarK = L0.g(null, rootWindowInsets).f12715a.k();
            androidx.customview.widget.g gVar = this.mLeftDragger;
            gVar.f12850o = Math.max(gVar.f12851p, cVarK.f30715a);
            androidx.customview.widget.g gVar2 = this.mRightDragger;
            gVar2.f12850o = Math.max(gVar2.f12851p, cVarK.c);
        }
        this.mInLayout = false;
        this.mFirstLayout = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    public void onMeasure(int i3, int i10) {
        boolean z10;
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i10);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        if (this.mLastInsets != null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (getFitsSystemWindows()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
        int layoutDirection = getLayoutDirection();
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                if (z10) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar.f12860a, layoutDirection);
                    if (childAt.getFitsSystemWindows()) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.mLastInsets;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.mLastInsets;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) eVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) eVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (isContentView(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) eVar).leftMargin) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) eVar).topMargin) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, Pow2.MAX_POW2));
                } else {
                    if (!isDrawerView(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i11 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
                        float fE = W.e(childAt);
                        float f10 = this.mDrawerElevation;
                        if (fE != f10) {
                            W.k(childAt, f10);
                        }
                    }
                    int drawerViewAbsoluteGravity = getDrawerViewAbsoluteGravity(childAt) & 7;
                    boolean z13 = drawerViewAbsoluteGravity == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + gravityToString(drawerViewAbsoluteGravity) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i3, this.mMinDrawerMargin + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((ViewGroup.MarginLayoutParams) eVar).width), ViewGroup.getChildMeasureSpec(i10, ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin, ((ViewGroup.MarginLayoutParams) eVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewFindDrawerWithGravity;
        if (!(parcelable instanceof f)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.f37714a);
        int i3 = fVar.c;
        if (i3 != 0 && (viewFindDrawerWithGravity = findDrawerWithGravity(i3)) != null) {
            openDrawer(viewFindDrawerWithGravity);
        }
        int i10 = fVar.f12863d;
        if (i10 != 3) {
            setDrawerLockMode(i10, 3);
        }
        int i11 = fVar.f12864e;
        if (i11 != 3) {
            setDrawerLockMode(i11, 5);
        }
        int i12 = fVar.f12865f;
        if (i12 != 3) {
            setDrawerLockMode(i12, 8388611);
        }
        int i13 = fVar.f12866g;
        if (i13 != 3) {
            setDrawerLockMode(i13, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        a();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        fVar.c = 0;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            e eVar = (e) getChildAt(i3).getLayoutParams();
            int i10 = eVar.f12862d;
            boolean z10 = i10 == 1;
            boolean z11 = i10 == 2;
            if (z10 || z11) {
                fVar.c = eVar.f12860a;
                break;
            }
        }
        fVar.f12863d = this.mLockModeLeft;
        fVar.f12864e = this.mLockModeRight;
        fVar.f12865f = this.mLockModeStart;
        fVar.f12866g = this.mLockModeEnd;
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewFindOpenDrawer;
        this.mLeftDragger.l(motionEvent);
        this.mRightDragger.l(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y6 = motionEvent.getY();
            this.mInitialMotionX = x;
            this.mInitialMotionY = y6;
            this.mChildrenCanceledTouch = false;
        } else if (action == 1) {
            float x8 = motionEvent.getX();
            float y10 = motionEvent.getY();
            View viewI = this.mLeftDragger.i((int) x8, (int) y10);
            if (viewI != null && isContentView(viewI)) {
                float f10 = x8 - this.mInitialMotionX;
                float f11 = y10 - this.mInitialMotionY;
                int i3 = this.mLeftDragger.f12840b;
                z10 = (f11 * f11) + (f10 * f10) >= ((float) (i3 * i3)) || (viewFindOpenDrawer = findOpenDrawer()) == null || getDrawerLockMode(viewFindOpenDrawer) == 2;
            }
            closeDrawers(z10);
        } else if (action == 3) {
            closeDrawers(true);
            this.mChildrenCanceledTouch = false;
        }
        return true;
    }

    public void open() {
        openDrawer(8388611);
    }

    public void openDrawer(View view) {
        openDrawer(view, true);
    }

    public void removeDrawerListener(d dVar) {
        List<d> list;
        if (dVar == null || (list = this.mListeners) == null) {
            return;
        }
        list.remove(dVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            closeDrawers(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInLayout) {
            return;
        }
        super.requestLayout();
    }

    public void setChildInsets(Object obj, boolean z10) {
        this.mLastInsets = obj;
        this.mDrawStatusBarBackground = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f10) {
        this.mDrawerElevation = f10;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (isDrawerView(childAt)) {
                float f11 = this.mDrawerElevation;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                W.k(childAt, f11);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        d dVar2 = this.mListener;
        if (dVar2 != null) {
            removeDrawerListener(dVar2);
        }
        if (dVar != null) {
            addDrawerListener(dVar);
        }
        this.mListener = dVar;
    }

    public void setDrawerLockMode(int i3) {
        setDrawerLockMode(i3, 3);
        setDrawerLockMode(i3, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i3) {
        if (SET_DRAWER_SHADOW_FROM_ELEVATION) {
            return;
        }
        if ((i3 & 8388611) == 8388611) {
            this.mShadowStart = drawable;
        } else if ((i3 & 8388613) == 8388613) {
            this.mShadowEnd = drawable;
        } else if ((i3 & 3) == 3) {
            this.mShadowLeft = drawable;
        } else if ((i3 & 5) != 5) {
            return;
        } else {
            this.mShadowRight = drawable;
        }
        a();
        invalidate();
    }

    public void setDrawerTitle(int i3, CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, getLayoutDirection());
        if (absoluteGravity == 3) {
            this.mTitleLeft = charSequence;
        } else if (absoluteGravity == 5) {
            this.mTitleRight = charSequence;
        }
    }

    public void setDrawerViewOffset(View view, float f10) {
        e eVar = (e) view.getLayoutParams();
        if (f10 == eVar.f12861b) {
            return;
        }
        eVar.f12861b = f10;
        dispatchOnDrawerSlide(view, f10);
    }

    public void setScrimColor(int i3) {
        this.mScrimColor = i3;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.mStatusBarBackground = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i3) {
        this.mStatusBarBackground = new ColorDrawable(i3);
        invalidate();
    }

    public void updateDrawerState(int i3, View view) {
        int i10;
        int i11 = this.mLeftDragger.f12839a;
        int i12 = this.mRightDragger.f12839a;
        if (i11 == 1 || i12 == 1) {
            i10 = 1;
        } else {
            i10 = 2;
            if (i11 != 2 && i12 != 2) {
                i10 = 0;
            }
        }
        if (view != null && i3 == 0) {
            float f10 = ((e) view.getLayoutParams()).f12861b;
            if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
                dispatchOnDrawerClosed(view);
            } else if (f10 == TOUCH_SLOP_SENSITIVITY) {
                dispatchOnDrawerOpened(view);
            }
        }
        if (i10 != this.mDrawerState) {
            this.mDrawerState = i10;
            List<d> list = this.mListeners;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.mListeners.get(size).onDrawerStateChanged(i10);
                }
            }
        }
    }

    public void closeDrawer(View view, boolean z10) {
        if (!isDrawerView(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.mFirstLayout) {
            eVar.f12861b = CropImageView.DEFAULT_ASPECT_RATIO;
            eVar.f12862d = 0;
        } else if (z10) {
            eVar.f12862d |= 4;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.mLeftDragger.t(view, -view.getWidth(), view.getTop());
            } else {
                this.mRightDragger.t(view, getWidth(), view.getTop());
            }
        } else {
            moveDrawerToOffset(view, CropImageView.DEFAULT_ASPECT_RATIO);
            updateDrawerState(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void closeDrawers(boolean z10) {
        int childCount = getChildCount();
        boolean zT = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            e eVar = (e) childAt.getLayoutParams();
            if (isDrawerView(childAt) && (!z10 || eVar.c)) {
                zT |= checkDrawerViewAbsoluteGravity(childAt, 3) ? this.mLeftDragger.t(childAt, -childAt.getWidth(), childAt.getTop()) : this.mRightDragger.t(childAt, getWidth(), childAt.getTop());
                eVar.c = false;
            }
        }
        g gVar = this.mLeftCallback;
        gVar.f12869n.removeCallbacks(gVar.f12868m);
        g gVar2 = this.mRightCallback;
        gVar2.f12869n.removeCallbacks(gVar2.f12868m);
        if (zT) {
            invalidate();
        }
    }

    public void openDrawer(View view, boolean z10) {
        if (!isDrawerView(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        e eVar = (e) view.getLayoutParams();
        if (this.mFirstLayout) {
            eVar.f12861b = TOUCH_SLOP_SENSITIVITY;
            eVar.f12862d = 1;
            c(view, true);
            b(view);
        } else if (z10) {
            eVar.f12862d |= 2;
            if (checkDrawerViewAbsoluteGravity(view, 3)) {
                this.mLeftDragger.t(view, 0, view.getTop());
            } else {
                this.mRightDragger.t(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            moveDrawerToOffset(view, TOUCH_SLOP_SENSITIVITY);
            updateDrawerState(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void setDrawerLockMode(int i3, int i10) {
        View viewFindDrawerWithGravity;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
        if (i10 == 3) {
            this.mLockModeLeft = i3;
        } else if (i10 == 5) {
            this.mLockModeRight = i3;
        } else if (i10 == 8388611) {
            this.mLockModeStart = i3;
        } else if (i10 == 8388613) {
            this.mLockModeEnd = i3;
        }
        if (i3 != 0) {
            (absoluteGravity == 3 ? this.mLeftDragger : this.mRightDragger).b();
        }
        if (i3 != 1) {
            if (i3 == 2 && (viewFindDrawerWithGravity = findDrawerWithGravity(absoluteGravity)) != null) {
                openDrawer(viewFindDrawerWithGravity);
                return;
            }
            return;
        }
        View viewFindDrawerWithGravity2 = findDrawerWithGravity(absoluteGravity);
        if (viewFindDrawerWithGravity2 != null) {
            closeDrawer(viewFindDrawerWithGravity2);
        }
    }

    public void setStatusBarBackground(int i3) {
        this.mStatusBarBackground = i3 != 0 ? getContext().getDrawable(i3) : null;
        invalidate();
    }

    public boolean isDrawerVisible(int i3) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i3);
        if (viewFindDrawerWithGravity != null) {
            return isDrawerVisible(viewFindDrawerWithGravity);
        }
        return false;
    }

    public boolean isDrawerOpen(int i3) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i3);
        if (viewFindDrawerWithGravity != null) {
            return isDrawerOpen(viewFindDrawerWithGravity);
        }
        return false;
    }

    public void setDrawerShadow(int i3, int i10) {
        setDrawerShadow(getContext().getDrawable(i3), i10);
    }

    public int getDrawerLockMode(View view) {
        if (isDrawerView(view)) {
            return getDrawerLockMode(((e) view.getLayoutParams()).f12860a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        e eVar = new e(context, attributeSet);
        eVar.f12860a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LAYOUT_ATTRS);
        eVar.f12860a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return eVar;
    }

    public void setDrawerLockMode(int i3, View view) {
        if (isDrawerView(view)) {
            setDrawerLockMode(i3, ((e) view.getLayoutParams()).f12860a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void closeDrawer(int i3) {
        closeDrawer(i3, true);
    }

    public void closeDrawer(int i3, boolean z10) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i3);
        if (viewFindDrawerWithGravity != null) {
            closeDrawer(viewFindDrawerWithGravity, z10);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i3));
        }
    }

    public void openDrawer(int i3) {
        openDrawer(i3, true);
    }

    public void openDrawer(int i3, boolean z10) {
        View viewFindDrawerWithGravity = findDrawerWithGravity(i3);
        if (viewFindDrawerWithGravity != null) {
            openDrawer(viewFindDrawerWithGravity, z10);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + gravityToString(i3));
        }
    }
}
