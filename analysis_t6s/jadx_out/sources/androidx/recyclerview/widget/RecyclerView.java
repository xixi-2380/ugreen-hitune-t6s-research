package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0874g0;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.AbstractC0895s;
import androidx.core.view.C0877i;
import androidx.core.view.C0899w;
import androidx.core.view.InterfaceC0879j;
import androidx.core.view.InterfaceC0898v;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements androidx.core.view.H, InterfaceC0898v {
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final String LOW_RES_ROTARY_ENCODER_FEATURE = "android.hardware.rotaryencoder.lowres";
    static final int MAX_SCROLL_DURATION = 2000;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    private static final float SCROLL_FRICTION = 0.015f;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static boolean sDebugAssertionsEnabled = false;
    static final J0 sDefaultEdgeEffectFactory;
    static final Interpolator sQuinticInterpolator;
    static boolean sVerboseLoggingEnabled = false;
    O0 mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    AbstractC0979f0 mAdapter;
    C0970b mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private InterfaceC0987j0 mChildDrawingOrderCallback;
    C0984i mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    C0877i mDifferentialMotionFlingController;
    private final InterfaceC0879j mDifferentialMotionFlingTarget;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private AbstractC0989k0 mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    C mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private InterfaceC1012w0 mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    AbstractC0995n0 mItemAnimator;
    private InterfaceC0991l0 mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<AbstractC0997o0> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    AbstractC1004s0 mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    boolean mLowResRotaryEncoderFeature;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final C0 mObserver;
    private List<InterfaceC1008u0> mOnChildAttachStateListeners;
    private AbstractC1010v0 mOnFlingListener;
    private final ArrayList<InterfaceC1012w0> mOnItemTouchListeners;
    final List<M0> mPendingAccessibilityImportanceChange;
    E0 mPendingSavedState;
    private final float mPhysicalCoef;
    boolean mPostedAnimatorRunner;
    A mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final A0 mRecycler;
    B0 mRecyclerListener;
    final List<B0> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    float mScaledHorizontalScrollFactor;
    float mScaledVerticalScrollFactor;
    private AbstractC1014x0 mScrollListener;
    private List<AbstractC1014x0> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private C0899w mScrollingChildHelper;
    final I0 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final L0 mViewFlinger;
    private final Z0 mViewInfoProcessCallback;
    final a1 mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    private static final float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;

    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new H(2);
        sDefaultEdgeEffectFactory = new J0();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    private void addAnimatingView(M0 m2) {
        View view = m2.itemView;
        boolean z10 = view.getParent() == this;
        this.mRecycler.m(getChildViewHolder(view));
        if (m2.isTmpDetached()) {
            this.mChildHelper.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z10) {
            this.mChildHelper.a(view, -1, true);
            return;
        }
        C0984i c0984i = this.mChildHelper;
        int iIndexOfChild = c0984i.f13474a.f13461a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            c0984i.f13475b.w(iIndexOfChild);
            c0984i.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    private void animateChange(M0 m2, M0 m3, C0993m0 c0993m0, C0993m0 c0993m1, boolean z10, boolean z11) {
        m2.setIsRecyclable(false);
        if (z10) {
            addAnimatingView(m2);
        }
        if (m2 != m3) {
            if (z11) {
                addAnimatingView(m3);
            }
            m2.mShadowedHolder = m3;
            addAnimatingView(m2);
            this.mRecycler.m(m2);
            m3.setIsRecyclable(false);
            m3.mShadowingHolder = m2;
        }
        if (this.mItemAnimator.a(m2, m3, c0993m0, c0993m1)) {
            postAnimationRunner();
        }
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    public static void clearNestedRecyclerViewIfNotNested(M0 m2) {
        WeakReference<RecyclerView> weakReference = m2.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == m2.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            m2.mNestedRecyclerView = null;
        }
    }

    private int consumeFlingInStretch(int i3, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i10) {
        if (i3 > 0 && edgeEffect != null && p078fc.b.z(edgeEffect) != CropImageView.DEFAULT_ASPECT_RATIO) {
            int iRound = Math.round(p078fc.b.S(edgeEffect, ((-i3) * 4.0f) / i10, 0.5f) * ((-i10) / 4.0f));
            if (iRound != i3) {
                edgeEffect.finish();
            }
            return i3 - iRound;
        }
        if (i3 >= 0 || edgeEffect2 == null || p078fc.b.z(edgeEffect2) == CropImageView.DEFAULT_ASPECT_RATIO) {
            return i3;
        }
        float f10 = i10;
        int iRound2 = Math.round(p078fc.b.S(edgeEffect2, (i3 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
        if (iRound2 != i3) {
            edgeEffect2.finish();
        }
        return i3 - iRound2;
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i3, int i10) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String fullClassName = getFullClassName(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC1004s0.class);
                try {
                    constructor = clsAsSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i3), Integer.valueOf(i10)};
                } catch (NoSuchMethodException e10) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC1004s0) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + fullClassName, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + fullClassName, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e16);
            }
        }
    }

    private boolean didChildRangeChange(int i3, int i10) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i3 && iArr[1] == i10) ? false : true;
    }

    private void dispatchContentChangedIfNecessary() {
        int i3 = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i3 == 0 || !isAccessibilityEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        accessibilityEventObtain.setContentChangeTypes(i3);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void dispatchLayoutStep1() {
        Y0 y6;
        this.mState.a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f13320i = false;
        startInterceptRequestLayout();
        a1 a1Var = this.mViewInfoStore;
        a1Var.f13446a.clear();
        a1Var.f13447b.b();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        I0 i3 = this.mState;
        i3.f13319h = i3.j && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        i3.f13318g = i3.k;
        i3.f13316e = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.j) {
            int iE = this.mChildHelper.e();
            for (int i10 = 0; i10 < iE; i10++) {
                M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i10));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    AbstractC0995n0 abstractC0995n0 = this.mItemAnimator;
                    AbstractC0995n0.b(childViewHolderInt);
                    childViewHolderInt.getUnmodifiedPayloads();
                    abstractC0995n0.getClass();
                    C0993m0 c0993m0 = new C0993m0();
                    c0993m0.a(childViewHolderInt);
                    androidx.collection.D d10 = this.mViewInfoStore.f13446a;
                    Y0 y0A = (Y0) d10.get(childViewHolderInt);
                    if (y0A == null) {
                        y0A = Y0.a();
                        d10.put(childViewHolderInt, y0A);
                    }
                    y0A.f13439b = c0993m0;
                    y0A.f13438a |= 4;
                    if (this.mState.f13319h && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.f13447b.g(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.k) {
            saveOldPositions();
            I0 i11 = this.mState;
            boolean z10 = i11.f13317f;
            i11.f13317f = false;
            this.mLayout.onLayoutChildren(this.mRecycler, i11);
            this.mState.f13317f = z10;
            for (int i12 = 0; i12 < this.mChildHelper.e(); i12++) {
                M0 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.d(i12));
                if (!childViewHolderInt2.shouldIgnore() && ((y6 = (Y0) this.mViewInfoStore.f13446a.get(childViewHolderInt2)) == null || (y6.f13438a & 4) == 0)) {
                    AbstractC0995n0.b(childViewHolderInt2);
                    boolean zHasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    AbstractC0995n0 abstractC0995n1 = this.mItemAnimator;
                    childViewHolderInt2.getUnmodifiedPayloads();
                    abstractC0995n1.getClass();
                    C0993m0 c0993m1 = new C0993m0();
                    c0993m1.a(childViewHolderInt2);
                    if (zHasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, c0993m1);
                    } else {
                        androidx.collection.D d11 = this.mViewInfoStore.f13446a;
                        Y0 y0A2 = (Y0) d11.get(childViewHolderInt2);
                        if (y0A2 == null) {
                            y0A2 = Y0.a();
                            d11.put(childViewHolderInt2, y0A2);
                        }
                        y0A2.f13438a |= 2;
                        y0A2.f13439b = c0993m1;
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f13315d = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.a(6);
        this.mAdapterHelper.c();
        this.mState.f13316e = this.mAdapter.getItemCount();
        this.mState.c = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.c;
            if (parcelable != null) {
                this.mLayout.onRestoreInstanceState(parcelable);
            }
            this.mPendingSavedState = null;
        }
        I0 i3 = this.mState;
        i3.f13318g = false;
        this.mLayout.onLayoutChildren(this.mRecycler, i3);
        I0 i10 = this.mState;
        i10.f13317f = false;
        i10.j = i10.j && this.mItemAnimator != null;
        i10.f13315d = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0175  */
    /* JADX WARN: Code duplicated, block: B:93:0x019f A[SYNTHETIC] */
    private void dispatchLayoutStep3() {
        boolean z10;
        boolean zG;
        this.mState.a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        I0 i3 = this.mState;
        boolean z11 = true;
        i3.f13315d = 1;
        if (i3.j) {
            for (int iE = this.mChildHelper.e() - 1; iE >= 0; iE--) {
                M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(iE));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    this.mItemAnimator.getClass();
                    C0993m0 c0993m0 = new C0993m0();
                    c0993m0.a(childViewHolderInt);
                    M0 m2 = (M0) this.mViewInfoStore.f13447b.c(changedHolderKey);
                    if (m2 == null || m2.shouldIgnore()) {
                        this.mViewInfoStore.a(childViewHolderInt, c0993m0);
                    } else {
                        Y0 y6 = (Y0) this.mViewInfoStore.f13446a.get(m2);
                        boolean z12 = (y6 == null || (y6.f13438a & 1) == 0) ? false : true;
                        Y0 y10 = (Y0) this.mViewInfoStore.f13446a.get(childViewHolderInt);
                        boolean z13 = (y10 == null || (y10.f13438a & 1) == 0) ? false : true;
                        if (z12 == 0 || m2 != childViewHolderInt) {
                            C0993m0 c0993m0B = this.mViewInfoStore.b(m2, 4);
                            this.mViewInfoStore.a(childViewHolderInt, c0993m0);
                            C0993m0 c0993m0B2 = this.mViewInfoStore.b(childViewHolderInt, 8);
                            if (c0993m0B == null) {
                                handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, m2);
                            } else {
                                animateChange(m2, childViewHolderInt, c0993m0B, c0993m0B2, z12, z13);
                            }
                        } else {
                            this.mViewInfoStore.a(childViewHolderInt, c0993m0);
                        }
                    }
                }
            }
            a1 a1Var = this.mViewInfoStore;
            Z0 z14 = this.mViewInfoProcessCallback;
            androidx.collection.D d10 = a1Var.f13446a;
            int i10 = d10.c - 1;
            while (i10 >= 0) {
                M0 m3 = (M0) d10.f(i10);
                Y0 y11 = (Y0) d10.h(i10);
                int i11 = y11.f13438a;
                if ((i11 & 3) == 3) {
                    RecyclerView recyclerView = ((C0977e0) z14).f13461a;
                    recyclerView.mLayout.removeAndRecycleView(m3.itemView, recyclerView.mRecycler);
                } else if ((i11 & 1) != 0) {
                    C0993m0 c0993m1 = y11.f13439b;
                    if (c0993m1 == null) {
                        RecyclerView recyclerView2 = ((C0977e0) z14).f13461a;
                        recyclerView2.mLayout.removeAndRecycleView(m3.itemView, recyclerView2.mRecycler);
                    } else {
                        C0993m0 c0993m2 = y11.c;
                        RecyclerView recyclerView3 = ((C0977e0) z14).f13461a;
                        recyclerView3.mRecycler.m(m3);
                        recyclerView3.animateDisappearance(m3, c0993m1, c0993m2);
                    }
                } else if ((i11 & 14) == 14) {
                    ((C0977e0) z14).f13461a.animateAppearance(m3, y11.f13439b, y11.c);
                } else {
                    if ((i11 & 12) == 12) {
                        C0993m0 c0993m3 = y11.f13439b;
                        C0993m0 c0993m4 = y11.c;
                        C0977e0 c0977e0 = (C0977e0) z14;
                        c0977e0.getClass();
                        m3.setIsRecyclable(false);
                        RecyclerView recyclerView4 = c0977e0.f13461a;
                        if (!recyclerView4.mDataSetHasChangedAfterLayout) {
                            C0998p c0998p = (C0998p) recyclerView4.mItemAnimator;
                            c0998p.getClass();
                            int i12 = c0993m3.f13493a;
                            int i13 = c0993m4.f13493a;
                            if (i12 == i13) {
                                z10 = z11;
                                if (c0993m3.f13494b == c0993m4.f13494b) {
                                    c0998p.c(m3);
                                    zG = false;
                                }
                                if (zG) {
                                    recyclerView4.postAnimationRunner();
                                }
                            } else {
                                z10 = z11;
                            }
                            zG = c0998p.g(m3, i12, c0993m3.f13494b, i13, c0993m4.f13494b);
                            if (zG) {
                                recyclerView4.postAnimationRunner();
                            }
                        } else if (recyclerView4.mItemAnimator.a(m3, m3, c0993m3, c0993m4)) {
                            recyclerView4.postAnimationRunner();
                        }
                    } else {
                        z10 = z11;
                        if ((i11 & 4) != 0) {
                            C0993m0 c0993m5 = y11.f13439b;
                            RecyclerView recyclerView5 = ((C0977e0) z14).f13461a;
                            recyclerView5.mRecycler.m(m3);
                            recyclerView5.animateDisappearance(m3, c0993m5, null);
                        } else if ((i11 & 8) != 0) {
                            ((C0977e0) z14).f13461a.animateAppearance(m3, y11.f13439b, y11.c);
                        }
                    }
                    y11.f13438a = 0;
                    y11.f13439b = null;
                    y11.c = null;
                    Y0.f13437d.release(y11);
                    i10--;
                    z11 = z10;
                }
                z10 = z11;
                y11.f13438a = 0;
                y11.f13439b = null;
                y11.c = null;
                Y0.f13437d.release(y11);
                i10--;
                z11 = z10;
            }
        }
        boolean z15 = z11;
        this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        I0 i14 = this.mState;
        i14.f13314b = i14.f13316e;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        i14.j = false;
        i14.k = false;
        this.mLayout.mRequestedSimpleAnimations = false;
        ArrayList arrayList = this.mRecycler.f13265b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0.mPrefetchMaxObservedInInitialPrefetch) {
            abstractC1004s0.mPrefetchMaxCountObserved = 0;
            abstractC1004s0.mPrefetchMaxObservedInInitialPrefetch = false;
            this.mRecycler.n();
        }
        this.mLayout.onLayoutCompleted(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        a1 a1Var2 = this.mViewInfoStore;
        a1Var2.f13446a.clear();
        a1Var2.f13447b.b();
        int[] iArr = this.mMinMaxLayoutPositions;
        if (didChildRangeChange(iArr[0], iArr[z15 ? 1 : 0])) {
            dispatchOnScrolled(0, 0);
        }
        recoverFocusFromState();
        resetFocusInfo();
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        InterfaceC1012w0 interfaceC1012w0 = this.mInterceptingOnItemTouchListener;
        if (interfaceC1012w0 == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return findInterceptingOnItemTouchListener(motionEvent);
        }
        interfaceC1012w0.onTouchEvent(this, motionEvent);
        int action = motionEvent.getAction();
        if (action != 3 && action != 1) {
            return true;
        }
        this.mInterceptingOnItemTouchListener = null;
        return true;
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC1012w0 interfaceC1012w0 = this.mOnItemTouchListeners.get(i3);
            if (interfaceC1012w0.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = interfaceC1012w0;
                return true;
            }
        }
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int iE = this.mChildHelper.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i3 = Integer.MAX_VALUE;
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < iE; i11++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i11));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i3) {
                    i3 = layoutPosition;
                }
                if (layoutPosition > i10) {
                    i10 = layoutPosition;
                }
            }
        }
        iArr[0] = i3;
        iArr[1] = i10;
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            RecyclerView recyclerViewFindNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i3));
            if (recyclerViewFindNestedRecyclerView != null) {
                return recyclerViewFindNestedRecyclerView;
            }
        }
        return null;
    }

    private View findNextViewToFocus() {
        M0 m0FindViewHolderForAdapterPosition;
        I0 i3 = this.mState;
        int i10 = i3.f13321l;
        if (i10 == -1) {
            i10 = 0;
        }
        int iB = i3.b();
        for (int i11 = i10; i11 < iB; i11++) {
            M0 m0FindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i11);
            if (m0FindViewHolderForAdapterPosition2 == null) {
                break;
            }
            if (m0FindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return m0FindViewHolderForAdapterPosition2.itemView;
            }
        }
        int iMin = Math.min(iB, i10);
        do {
            iMin--;
            if (iMin < 0 || (m0FindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin)) == null) {
                return null;
            }
        } while (!m0FindViewHolderForAdapterPosition.itemView.hasFocusable());
        return m0FindViewHolderForAdapterPosition.itemView;
    }

    public static M0 getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((C1006t0) view.getLayoutParams()).f13536a;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
        Rect rect2 = c1006t0.f13537b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c1006t0).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c1006t0).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c1006t0).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c1006t0).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private C0899w getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new C0899w(this);
        }
        return this.mScrollingChildHelper;
    }

    private float getSplineFlingDistance(int i3) {
        double dLog = Math.log((Math.abs(i3) * INFLEXION) / (this.mPhysicalCoef * SCROLL_FRICTION));
        float f10 = DECELERATION_RATE;
        return (float) (Math.exp((((double) f10) / (((double) f10) - 1.0d)) * dLog) * ((double) (this.mPhysicalCoef * SCROLL_FRICTION)));
    }

    private void handleMissingPreInfoForChangeError(long j, M0 m2, M0 m3) {
        int iE = this.mChildHelper.e();
        for (int i3 = 0; i3 < iE; i3++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i3));
            if (childViewHolderInt != m2 && getChangedHolderKey(childViewHolderInt) == j) {
                AbstractC0979f0 abstractC0979f0 = this.mAdapter;
                if (abstractC0979f0 == null || !abstractC0979f0.hasStableIds()) {
                    StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb2.append(childViewHolderInt);
                    sb2.append(" \n View Holder 2:");
                    sb2.append(m2);
                    throw new IllegalStateException(androidx.media3.common.d.e(this, sb2));
                }
                StringBuilder sb3 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb3.append(childViewHolderInt);
                sb3.append(" \n View Holder 2:");
                sb3.append(m2);
                throw new IllegalStateException(androidx.media3.common.d.e(this, sb3));
            }
        }
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + m3 + " cannot be found but it is necessary for " + m2 + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int iE = this.mChildHelper.e();
        for (int i3 = 0; i3 < iE; i3++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i3));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int i3 = Build.VERSION.SDK_INT;
        if ((i3 >= 26 ? androidx.core.view.Z.a(this) : 0) != 0 || i3 < 26) {
            return;
        }
        androidx.core.view.Z.b(this, 8);
    }

    private void initChildrenHelper() {
        this.mChildHelper = new C0984i(new C0977e0(this));
    }

    private boolean isPreferredNextFocus(View view, View view2, int i3) {
        int i10;
        if (view2 == null || view2 == this || view2 == view || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        byte b10 = -1;
        int i11 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
        Rect rect = this.mTempRect;
        int i12 = rect.left;
        Rect rect2 = this.mTempRect2;
        int i13 = rect2.left;
        if ((i12 < i13 || rect.right <= i13) && rect.right < rect2.right) {
            i10 = 1;
        } else {
            int i14 = rect.right;
            int i15 = rect2.right;
            i10 = ((i14 > i15 || i12 >= i15) && i12 > i13) ? -1 : 0;
        }
        int i16 = rect.top;
        int i17 = rect2.top;
        if ((i16 < i17 || rect.bottom <= i17) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i18 = rect.bottom;
            int i19 = rect2.bottom;
            if ((i18 <= i19 && i16 < i19) || i16 <= i17) {
                b10 = 0;
            }
        }
        if (i3 == 1) {
            return b10 < 0 || (b10 == 0 && i10 * i11 < 0);
        }
        if (i3 == 2) {
            return b10 > 0 || (b10 == 0 && i10 * i11 > 0);
        }
        if (i3 == 17) {
            return i10 < 0;
        }
        if (i3 == 33) {
            return b10 < 0;
        }
        if (i3 == 66) {
            return i10 > 0;
        }
        if (i3 == 130) {
            return b10 > 0;
        }
        StringBuilder sb2 = new StringBuilder("Invalid direction: ");
        sb2.append(i3);
        throw new IllegalArgumentException(androidx.media3.common.d.e(this, sb2));
    }

    private void nestedScrollByInternal(int i3, int i10, MotionEvent motionEvent, int i11) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zCanScrollHorizontally = abstractC1004s0.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        int i12 = zCanScrollVertically ? (zCanScrollHorizontally ? 1 : 0) | 2 : zCanScrollHorizontally ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iReleaseHorizontalGlow = i3 - releaseHorizontalGlow(i3, height);
        int iReleaseVerticalGlow = i10 - releaseVerticalGlow(i10, width);
        startNestedScroll(i12, i11);
        if (dispatchNestedPreScroll(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, this.mReusableIntPair, this.mScrollOffset, i11)) {
            int[] iArr2 = this.mReusableIntPair;
            iReleaseHorizontalGlow -= iArr2[0];
            iReleaseVerticalGlow -= iArr2[1];
        }
        scrollByInternal(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, motionEvent, i11);
        C c = this.mGapWorker;
        if (c != null && (iReleaseHorizontalGlow != 0 || iReleaseVerticalGlow != 0)) {
            c.a(this, iReleaseHorizontalGlow, iReleaseVerticalGlow);
        }
        stopNestedScroll(i11);
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i3);
            int x = (int) (motionEvent.getX(i3) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y6 = (int) (motionEvent.getY(i3) + 0.5f);
            this.mLastTouchY = y6;
            this.mInitialTouchY = y6;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z10;
        boolean z11 = false;
        if (this.mDataSetHasChangedAfterLayout) {
            C0970b c0970b = this.mAdapterHelper;
            c0970b.k(c0970b.f13449b);
            c0970b.k(c0970b.c);
            c0970b.f13452f = 0;
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.j();
        } else {
            this.mAdapterHelper.c();
        }
        boolean z12 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.j = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z10 = this.mDataSetHasChangedAfterLayout) || z12 || this.mLayout.mRequestedSimpleAnimations) && (!z10 || this.mAdapter.hasStableIds());
        I0 i3 = this.mState;
        if (i3.j && z12 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled()) {
            z11 = true;
        }
        i3.k = z11;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void pullGlows(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= CropImageView.DEFAULT_ASPECT_RATIO) {
            if (f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
                ensureRightGlow();
                p078fc.b.S(this.mRightGlow, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < CropImageView.DEFAULT_ASPECT_RATIO) {
                ensureTopGlow();
                p078fc.b.S(this.mTopGlow, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > CropImageView.DEFAULT_ASPECT_RATIO) {
                ensureBottomGlow();
                p078fc.b.S(this.mBottomGlow, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == CropImageView.DEFAULT_ASPECT_RATIO && f13 == CropImageView.DEFAULT_ASPECT_RATIO) {
                return;
            }
            postInvalidateOnAnimation();
        }
        ensureLeftGlow();
        p078fc.b.S(this.mLeftGlow, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < CropImageView.DEFAULT_ASPECT_RATIO) {
            ensureTopGlow();
            p078fc.b.S(this.mTopGlow, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > CropImageView.DEFAULT_ASPECT_RATIO) {
            ensureBottomGlow();
            p078fc.b.S(this.mBottomGlow, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x007a  */
    private void recoverFocusFromState() {
        View viewFindViewById;
        if (!this.mPreserveFocusAfterLayout || this.mAdapter == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            if (!this.mChildHelper.c.contains(getFocusedChild())) {
                return;
            }
        }
        View viewFindNextViewToFocus = null;
        M0 m0FindViewHolderForItemId = (this.mState.f13322m == -1 || !this.mAdapter.hasStableIds()) ? null : findViewHolderForItemId(this.mState.f13322m);
        if (m0FindViewHolderForItemId != null) {
            if (!this.mChildHelper.c.contains(m0FindViewHolderForItemId.itemView) && m0FindViewHolderForItemId.itemView.hasFocusable()) {
                viewFindNextViewToFocus = m0FindViewHolderForItemId.itemView;
            } else if (this.mChildHelper.e() > 0) {
                viewFindNextViewToFocus = findNextViewToFocus();
            }
        } else if (this.mChildHelper.e() > 0) {
            viewFindNextViewToFocus = findNextViewToFocus();
        }
        if (viewFindNextViewToFocus != null) {
            int i3 = this.mState.f13323n;
            if (i3 != -1 && (viewFindViewById = viewFindNextViewToFocus.findViewById(i3)) != null && viewFindViewById.isFocusable()) {
                viewFindNextViewToFocus = viewFindViewById;
            }
            viewFindNextViewToFocus.requestFocus();
        }
    }

    private void releaseGlows() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    private int releaseHorizontalGlow(int i3, float f10) {
        float height = f10 / getHeight();
        float width = i3 / getWidth();
        EdgeEffect edgeEffect = this.mLeftGlow;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (edgeEffect == null || p078fc.b.z(edgeEffect) == CropImageView.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffect2 = this.mRightGlow;
            if (edgeEffect2 != null && p078fc.b.z(edgeEffect2) != CropImageView.DEFAULT_ASPECT_RATIO) {
                if (canScrollHorizontally(1)) {
                    this.mRightGlow.onRelease();
                } else {
                    float fS = p078fc.b.S(this.mRightGlow, width, height);
                    if (p078fc.b.z(this.mRightGlow) == CropImageView.DEFAULT_ASPECT_RATIO) {
                        this.mRightGlow.onRelease();
                    }
                    f11 = fS;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.mLeftGlow.onRelease();
            } else {
                float f12 = -p078fc.b.S(this.mLeftGlow, -width, 1.0f - height);
                if (p078fc.b.z(this.mLeftGlow) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.mLeftGlow.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getWidth());
    }

    private int releaseVerticalGlow(int i3, float f10) {
        float width = f10 / getWidth();
        float height = i3 / getHeight();
        EdgeEffect edgeEffect = this.mTopGlow;
        float f11 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (edgeEffect == null || p078fc.b.z(edgeEffect) == CropImageView.DEFAULT_ASPECT_RATIO) {
            EdgeEffect edgeEffect2 = this.mBottomGlow;
            if (edgeEffect2 != null && p078fc.b.z(edgeEffect2) != CropImageView.DEFAULT_ASPECT_RATIO) {
                if (canScrollVertically(1)) {
                    this.mBottomGlow.onRelease();
                } else {
                    float fS = p078fc.b.S(this.mBottomGlow, height, 1.0f - width);
                    if (p078fc.b.z(this.mBottomGlow) == CropImageView.DEFAULT_ASPECT_RATIO) {
                        this.mBottomGlow.onRelease();
                    }
                    f11 = fS;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.mTopGlow.onRelease();
            } else {
                float f12 = -p078fc.b.S(this.mTopGlow, -height, width);
                if (p078fc.b.z(this.mTopGlow) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    this.mTopGlow.onRelease();
                }
                f11 = f12;
            }
            invalidate();
        }
        return Math.round(f11 * getHeight());
    }

    private void requestChildOnScreen(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C1006t0) {
            C1006t0 c1006t0 = (C1006t0) layoutParams;
            if (!c1006t0.c) {
                Rect rect = c1006t0.f13537b;
                Rect rect2 = this.mTempRect;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    private void resetFocusInfo() {
        I0 i3 = this.mState;
        i3.f13322m = -1L;
        i3.f13321l = -1;
        i3.f13323n = -1;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        int absoluteAdapterPosition;
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        M0 m0FindContainingViewHolder = focusedChild != null ? findContainingViewHolder(focusedChild) : null;
        if (m0FindContainingViewHolder == null) {
            resetFocusInfo();
            return;
        }
        this.mState.f13322m = this.mAdapter.hasStableIds() ? m0FindContainingViewHolder.getItemId() : -1L;
        I0 i3 = this.mState;
        if (this.mDataSetHasChangedAfterLayout) {
            absoluteAdapterPosition = -1;
        } else {
            absoluteAdapterPosition = m0FindContainingViewHolder.isRemoved() ? m0FindContainingViewHolder.mOldPosition : m0FindContainingViewHolder.getAbsoluteAdapterPosition();
        }
        i3.f13321l = absoluteAdapterPosition;
        this.mState.f13323n = getDeepestFocusedViewWithId(m0FindContainingViewHolder.itemView);
    }

    private void setAdapterInternal(AbstractC0979f0 abstractC0979f0, boolean z10, boolean z11) {
        AbstractC0979f0 abstractC0979f1 = this.mAdapter;
        if (abstractC0979f1 != null) {
            abstractC0979f1.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z10 || z11) {
            removeAndRecycleViews();
        }
        C0970b c0970b = this.mAdapterHelper;
        c0970b.k(c0970b.f13449b);
        c0970b.k(c0970b.c);
        c0970b.f13452f = 0;
        AbstractC0979f0 abstractC0979f2 = this.mAdapter;
        this.mAdapter = abstractC0979f0;
        if (abstractC0979f0 != null) {
            abstractC0979f0.registerAdapterDataObserver(this.mObserver);
            abstractC0979f0.onAttachedToRecyclerView(this);
        }
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.onAdapterChanged(abstractC0979f2, this.mAdapter);
        }
        A0 a2 = this.mRecycler;
        AbstractC0979f0 abstractC0979f3 = this.mAdapter;
        a2.f13264a.clear();
        a2.g();
        a2.f(abstractC0979f2, true);
        C1018z0 c1018z0C = a2.c();
        if (abstractC0979f2 != null) {
            c1018z0C.f13581b--;
        }
        if (!z10 && c1018z0C.f13581b == 0) {
            SparseArray sparseArray = c1018z0C.f13580a;
            for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                C1016y0 c1016y0 = (C1016y0) sparseArray.valueAt(i3);
                Iterator it = c1016y0.f13552a.iterator();
                while (it.hasNext()) {
                    com.bumptech.glide.d.j(((M0) it.next()).itemView);
                }
                c1016y0.f13552a.clear();
            }
        }
        if (abstractC0979f3 != null) {
            c1018z0C.f13581b++;
        } else {
            c1018z0C.getClass();
        }
        a2.e();
        this.mState.f13317f = true;
    }

    public static void setDebugAssertionsEnabled(boolean z10) {
        sDebugAssertionsEnabled = z10;
    }

    public static void setVerboseLoggingEnabled(boolean z10) {
        sVerboseLoggingEnabled = z10;
    }

    private boolean shouldAbsorb(EdgeEffect edgeEffect, int i3, int i10) {
        if (i3 > 0) {
            return true;
        }
        return getSplineFlingDistance(-i3) < p078fc.b.z(edgeEffect) * ((float) i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void startNestedScrollForType(int i3) {
        boolean zCanScrollHorizontally = this.mLayout.canScrollHorizontally();
        int i10 = zCanScrollHorizontally;
        if (this.mLayout.canScrollVertically()) {
            i10 = (zCanScrollHorizontally ? 1 : 0) | 2;
        }
        startNestedScroll(i10, i3);
    }

    private boolean stopGlowAnimations(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || p078fc.b.z(edgeEffect) == CropImageView.DEFAULT_ASPECT_RATIO || canScrollHorizontally(-1)) {
            z10 = false;
        } else {
            p078fc.b.S(this.mLeftGlow, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f - (motionEvent.getY() / getHeight()));
            z10 = true;
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && p078fc.b.z(edgeEffect2) != CropImageView.DEFAULT_ASPECT_RATIO && !canScrollHorizontally(1)) {
            p078fc.b.S(this.mRightGlow, CropImageView.DEFAULT_ASPECT_RATIO, motionEvent.getY() / getHeight());
            z10 = true;
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && p078fc.b.z(edgeEffect3) != CropImageView.DEFAULT_ASPECT_RATIO && !canScrollVertically(-1)) {
            p078fc.b.S(this.mTopGlow, CropImageView.DEFAULT_ASPECT_RATIO, motionEvent.getX() / getWidth());
            z10 = true;
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 == null || p078fc.b.z(edgeEffect4) == CropImageView.DEFAULT_ASPECT_RATIO || canScrollVertically(1)) {
            return z10;
        }
        p078fc.b.S(this.mBottomGlow, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void stopScrollersInternal() {
        L0 l3 = this.mViewFlinger;
        l3.f13354g.removeCallbacks(l3);
        l3.c.abortAnimation();
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.stopSmoothScroller();
        }
    }

    public void absorbGlows(int i3, int i10) {
        if (i3 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i3);
            }
        } else if (i3 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i3);
            }
        }
        if (i10 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i10);
            }
        }
        if (i3 == 0 && i10 == 0) {
            return;
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i3, int i10) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null || !abstractC1004s0.onAddFocusables(this, arrayList, i3, i10)) {
            super.addFocusables(arrayList, i3, i10);
        }
    }

    public void addItemDecoration(AbstractC0997o0 abstractC0997o0, int i3) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i3 < 0) {
            this.mItemDecorations.add(abstractC0997o0);
        } else {
            this.mItemDecorations.add(i3, abstractC0997o0);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(InterfaceC1008u0 interfaceC1008u0) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(interfaceC1008u0);
    }

    public void addOnItemTouchListener(InterfaceC1012w0 interfaceC1012w0) {
        this.mOnItemTouchListeners.add(interfaceC1012w0);
    }

    public void addOnScrollListener(AbstractC1014x0 abstractC1014x0) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(abstractC1014x0);
    }

    public void addRecyclerListener(B0 b10) {
        com.bumptech.glide.e.e(b10 != null, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(b10);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public void animateAppearance(M0 m2, C0993m0 c0993m0, C0993m0 c0993m1) {
        boolean zG;
        m2.setIsRecyclable(false);
        C0998p c0998p = (C0998p) this.mItemAnimator;
        if (c0993m0 != null) {
            c0998p.getClass();
            int i3 = c0993m0.f13493a;
            int i10 = c0993m1.f13493a;
            if (i3 == i10 && c0993m0.f13494b == c0993m1.f13494b) {
                c0998p.l(m2);
                m2.itemView.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                c0998p.f13512i.add(m2);
                zG = true;
            } else {
                zG = c0998p.g(m2, i3, c0993m0.f13494b, i10, c0993m1.f13494b);
            }
        } else {
            c0998p.l(m2);
            m2.itemView.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
            c0998p.f13512i.add(m2);
            zG = true;
        }
        if (zG) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(M0 m2, C0993m0 c0993m0, C0993m0 c0993m1) {
        boolean zG;
        addAnimatingView(m2);
        m2.setIsRecyclable(false);
        C0998p c0998p = (C0998p) this.mItemAnimator;
        c0998p.getClass();
        int i3 = c0993m0.f13493a;
        int i10 = c0993m0.f13494b;
        View view = m2.itemView;
        int left = c0993m1 == null ? view.getLeft() : c0993m1.f13493a;
        int top = c0993m1 == null ? view.getTop() : c0993m1.f13494b;
        if (m2.isRemoved() || (i3 == left && i10 == top)) {
            c0998p.l(m2);
            c0998p.f13511h.add(m2);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = c0998p.g(m2, i3, i10, left, top);
        }
        if (zG) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str != null) {
            throw new IllegalStateException(androidx.media3.common.d.e(this, androidx.compose.foundation.text.o.w(str)));
        }
        throw new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder(""))));
        }
    }

    public boolean canReuseUpdatedViewHolder(M0 m2) {
        AbstractC0995n0 abstractC0995n0 = this.mItemAnimator;
        if (abstractC0995n0 != null) {
            return (m2.getUnmodifiedPayloads().isEmpty() && ((C0998p) abstractC0995n0).f13510g && !m2.isInvalid()) ? false : true;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1006t0) && this.mLayout.checkLayoutParams((C1006t0) layoutParams);
    }

    public void clearOldPositions() {
        int iH = this.mChildHelper.h();
        for (int i3 = 0; i3 < iH; i3++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i3));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        A0 a2 = this.mRecycler;
        ArrayList arrayList = a2.f13264a;
        ArrayList arrayList2 = a2.c;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((M0) arrayList2.get(i10)).clearOldPosition();
        }
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((M0) arrayList.get(i11)).clearOldPosition();
        }
        ArrayList arrayList3 = a2.f13265b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i12 = 0; i12 < size3; i12++) {
                ((M0) a2.f13265b.get(i12)).clearOldPosition();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<InterfaceC1008u0> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<AbstractC1014x0> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null && abstractC1004s0.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null && abstractC1004s0.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null && abstractC1004s0.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null && abstractC1004s0.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null && abstractC1004s0.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null && abstractC1004s0.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i3, int i10) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i3 <= 0) {
            zIsFinished = false;
        } else {
            this.mLeftGlow.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i3 < 0) {
            this.mRightGlow.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i10 > 0) {
            this.mTopGlow.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i10 < 0) {
            this.mBottomGlow.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            postInvalidateOnAnimation();
        }
    }

    public int consumeFlingInHorizontalStretch(int i3) {
        return consumeFlingInStretch(i3, this.mLeftGlow, this.mRightGlow, getWidth());
    }

    public int consumeFlingInVerticalStretch(int i3) {
        return consumeFlingInStretch(i3, this.mTopGlow, this.mBottomGlow, getHeight());
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            Trace.endSection();
            return;
        }
        if (this.mAdapterHelper.g()) {
            C0970b c0970b = this.mAdapterHelper;
            int i3 = c0970b.f13452f;
            if ((i3 & 4) == 0 || (i3 & 11) != 0) {
                if (c0970b.g()) {
                    Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            this.mAdapterHelper.j();
            if (!this.mLayoutWasDefered) {
                if (hasUpdatedView()) {
                    dispatchLayout();
                } else {
                    this.mAdapterHelper.b();
                }
            }
            stopInterceptRequestLayout(true);
            onExitLayoutOrScroll();
            Trace.endSection();
        }
    }

    public void defaultOnMeasure(int i3, int i10) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        setMeasuredDimension(AbstractC1004s0.chooseSize(i3, paddingRight, getMinimumWidth()), AbstractC1004s0.chooseSize(i10, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void dispatchChildAttached(View view) {
        M0 childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        AbstractC0979f0 abstractC0979f0 = this.mAdapter;
        if (abstractC0979f0 != null && childViewHolderInt != null) {
            abstractC0979f0.onViewAttachedToWindow(childViewHolderInt);
        }
        List<InterfaceC1008u0> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).onChildViewAttachedToWindow(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        M0 childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        AbstractC0979f0 abstractC0979f0 = this.mAdapter;
        if (abstractC0979f0 != null && childViewHolderInt != null) {
            abstractC0979f0.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<InterfaceC1008u0> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).onChildViewDetachedFromWindow(view);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        AbstractC1004s0 layoutManager = getLayoutManager();
        int itemCount = 0;
        if (layoutManager != null) {
            if (layoutManager.canScrollVertically()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 92 || keyCode == 93) {
                    int measuredHeight = getMeasuredHeight();
                    if (keyCode == 93) {
                        smoothScrollBy(0, measuredHeight, null, Integer.MIN_VALUE);
                        return true;
                    }
                    smoothScrollBy(0, -measuredHeight, null, Integer.MIN_VALUE);
                    return true;
                }
                if (keyCode == 122 || keyCode == 123) {
                    boolean zIsLayoutReversed = layoutManager.isLayoutReversed();
                    if (keyCode == 122) {
                        if (zIsLayoutReversed) {
                            itemCount = getAdapter().getItemCount();
                        }
                    } else if (!zIsLayoutReversed) {
                        itemCount = getAdapter().getItemCount();
                    }
                    smoothScrollToPosition(itemCount);
                    return true;
                }
            } else if (layoutManager.canScrollHorizontally()) {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 == 92 || keyCode2 == 93) {
                    int measuredWidth = getMeasuredWidth();
                    if (keyCode2 == 93) {
                        smoothScrollBy(measuredWidth, 0, null, Integer.MIN_VALUE);
                        return true;
                    }
                    smoothScrollBy(-measuredWidth, 0, null, Integer.MIN_VALUE);
                    return true;
                }
                if (keyCode2 == 122 || keyCode2 == 123) {
                    boolean zIsLayoutReversed2 = layoutManager.isLayoutReversed();
                    if (keyCode2 == 122) {
                        if (zIsLayoutReversed2) {
                            itemCount = getAdapter().getItemCount();
                        }
                    } else if (!zIsLayoutReversed2) {
                        itemCount = getAdapter().getItemCount();
                    }
                    smoothScrollToPosition(itemCount);
                    return true;
                }
            }
        }
        return false;
    }

    public void dispatchLayout() {
        if (this.mAdapter == null) {
            Log.w(TAG, "No adapter attached; skipping layout");
            return;
        }
        if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
            return;
        }
        this.mState.f13320i = false;
        boolean z10 = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.f13315d == 1) {
            dispatchLayoutStep1();
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else {
            C0970b c0970b = this.mAdapterHelper;
            if ((c0970b.c.isEmpty() || c0970b.f13449b.isEmpty()) && !z10 && this.mLayout.getWidth() == getWidth() && this.mLayout.getHeight() == getHeight()) {
                this.mLayout.setExactMeasureSpecsFrom(this);
            } else {
                this.mLayout.setExactMeasureSpecsFrom(this);
                dispatchLayoutStep2();
            }
        }
        dispatchLayoutStep3();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i3, int i10, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i3, i10, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i3, int i10, int i11, int i12, int[] iArr) {
        return getScrollingChildHelper().d(i3, i10, i11, i12, iArr, 0, null);
    }

    public void dispatchOnScrollStateChanged(int i3) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.onScrollStateChanged(i3);
        }
        onScrollStateChanged(i3);
        AbstractC1014x0 abstractC1014x0 = this.mScrollListener;
        if (abstractC1014x0 != null) {
            abstractC1014x0.onScrollStateChanged(this, i3);
        }
        List<AbstractC1014x0> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i3);
            }
        }
    }

    public void dispatchOnScrolled(int i3, int i10) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i3, scrollY - i10);
        onScrolled(i3, i10);
        AbstractC1014x0 abstractC1014x0 = this.mScrollListener;
        if (abstractC1014x0 != null) {
            abstractC1014x0.onScrolled(this, i3, i10);
        }
        List<AbstractC1014x0> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i3, i10);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i3;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            M0 m2 = this.mPendingAccessibilityImportanceChange.get(size);
            if (m2.itemView.getParent() == this && !m2.shouldIgnore() && (i3 = m2.mPendingAccessibilityState) != -1) {
                m2.itemView.setImportantForAccessibility(i3);
                m2.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z11 = false;
        for (int i3 = 0; i3 < size; i3++) {
            this.mItemDecorations.get(i3).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, CropImageView.DEFAULT_ASPECT_RATIO);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.f()) ? z10 : true) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow != null) {
            return;
        }
        ((J0) this.mEdgeEffectFactory).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mBottomGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow != null) {
            return;
        }
        ((J0) this.mEdgeEffectFactory).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mLeftGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow != null) {
            return;
        }
        ((J0) this.mEdgeEffectFactory).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mRightGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow != null) {
            return;
        }
        ((J0) this.mEdgeEffectFactory).getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mTopGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(I0 i3) {
        if (getScrollState() != 2) {
            i3.getClass();
            return;
        }
        OverScroller overScroller = this.mViewFlinger.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        i3.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View findChildViewUnder(float f10, float f11) {
        for (int iE = this.mChildHelper.e() - 1; iE >= 0; iE--) {
            View viewD = this.mChildHelper.d(iE);
            float translationX = viewD.getTranslationX();
            float translationY = viewD.getTranslationY();
            if (f10 >= viewD.getLeft() + translationX && f10 <= viewD.getRight() + translationX && f11 >= viewD.getTop() + translationY && f11 <= viewD.getBottom() + translationY) {
                return viewD;
            }
        }
        return null;
    }

    public View findContainingItemView(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public M0 findContainingViewHolder(View view) {
        View viewFindContainingItemView = findContainingItemView(view);
        if (viewFindContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(viewFindContainingItemView);
    }

    public M0 findViewHolderForAdapterPosition(int i3) {
        M0 m2 = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int iH = this.mChildHelper.h();
        for (int i10 = 0; i10 < iH; i10++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i10));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i3) {
                C0984i c0984i = this.mChildHelper;
                if (!c0984i.c.contains(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                m2 = childViewHolderInt;
            }
        }
        return m2;
    }

    public M0 findViewHolderForItemId(long j) {
        AbstractC0979f0 abstractC0979f0 = this.mAdapter;
        M0 m2 = null;
        if (abstractC0979f0 != null && abstractC0979f0.hasStableIds()) {
            int iH = this.mChildHelper.h();
            for (int i3 = 0; i3 < iH; i3++) {
                M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i3));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j) {
                    C0984i c0984i = this.mChildHelper;
                    if (!c0984i.c.contains(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    m2 = childViewHolderInt;
                }
            }
        }
        return m2;
    }

    public M0 findViewHolderForLayoutPosition(int i3) {
        return findViewHolderForPosition(i3, false);
    }

    @Deprecated
    public M0 findViewHolderForPosition(int i3) {
        return findViewHolderForPosition(i3, false);
    }

    public boolean fling(int i3, int i10) {
        return fling(i3, i10, this.mMinFlingVelocity, this.mMaxFlingVelocity);
    }

    public boolean flingNoThresholdCheck(int i3, int i10) {
        return fling(i3, i10, 0, Integer.MAX_VALUE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0043  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i3) {
        View viewOnFocusSearchFailed;
        boolean z10;
        View viewOnInterceptFocusSearch = this.mLayout.onInterceptFocusSearch(view, i3);
        if (viewOnInterceptFocusSearch != null) {
            return viewOnInterceptFocusSearch;
        }
        boolean z11 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i3 == 2 || i3 == 1)) {
            if (this.mLayout.canScrollVertically()) {
                if (focusFinder.findNextFocus(this, view, i3 == 2 ? 130 : 33) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.mLayout.canScrollHorizontally()) {
                z10 = focusFinder.findNextFocus(this, view, (this.mLayout.getLayoutDirection() == 1) ^ (i3 == 2) ? 66 : 17) == null;
            }
            if (z10) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.onFocusSearchFailed(view, i3, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            viewOnFocusSearchFailed = focusFinder.findNextFocus(this, view, i3);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i3);
            if (viewFindNextFocus == null && z11) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                viewOnFocusSearchFailed = this.mLayout.onFocusSearchFailed(view, i3, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            } else {
                viewOnFocusSearchFailed = viewFindNextFocus;
            }
        }
        if (viewOnFocusSearchFailed == null || viewOnFocusSearchFailed.hasFocusable()) {
            return isPreferredNextFocus(view, viewOnFocusSearchFailed, i3) ? viewOnFocusSearchFailed : super.focusSearch(view, i3);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i3);
        }
        requestChildOnScreen(viewOnFocusSearchFailed, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            return abstractC1004s0.generateDefaultLayoutParams();
        }
        throw new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            return abstractC1004s0.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC0979f0 getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(M0 m2) {
        if (m2.hasAnyOfTheFlags(524) || !m2.isBound()) {
            return -1;
        }
        C0970b c0970b = this.mAdapterHelper;
        int i3 = m2.mPosition;
        ArrayList arrayList = c0970b.f13449b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0968a c0968a = (C0968a) arrayList.get(i10);
            int i11 = c0968a.f13441a;
            if (i11 != 1) {
                if (i11 == 2) {
                    int i12 = c0968a.f13442b;
                    if (i12 <= i3) {
                        int i13 = c0968a.f13443d;
                        if (i12 + i13 > i3) {
                            return -1;
                        }
                        i3 -= i13;
                    } else {
                        continue;
                    }
                } else if (i11 == 8) {
                    int i14 = c0968a.f13442b;
                    if (i14 == i3) {
                        i3 = c0968a.f13443d;
                    } else {
                        if (i14 < i3) {
                            i3--;
                        }
                        if (c0968a.f13443d <= i3) {
                            i3++;
                        }
                    }
                }
            } else if (c0968a.f13442b <= i3) {
                i3 += c0968a.f13443d;
            }
        }
        return i3;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        return abstractC1004s0 != null ? abstractC1004s0.getBaseline() : super.getBaseline();
    }

    public long getChangedHolderKey(M0 m2) {
        return this.mAdapter.hasStableIds() ? m2.getItemId() : m2.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        M0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i3, int i10) {
        return super.getChildDrawingOrder(i3, i10);
    }

    public long getChildItemId(View view) {
        M0 childViewHolderInt;
        AbstractC0979f0 abstractC0979f0 = this.mAdapter;
        if (abstractC0979f0 == null || !abstractC0979f0.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        M0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public M0 getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public O0 getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public AbstractC0989k0 getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public AbstractC0995n0 getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
        boolean z10 = c1006t0.c;
        Rect rect = c1006t0.f13537b;
        if (!z10 || (this.mState.f13318g && (c1006t0.f13536a.isUpdated() || c1006t0.f13536a.isInvalid()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i3).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i10 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i10 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c1006t0.c = false;
        return rect;
    }

    public AbstractC0997o0 getItemDecorationAt(int i3) {
        int itemDecorationCount = getItemDecorationCount();
        if (i3 >= 0 && i3 < itemDecorationCount) {
            return this.mItemDecorations.get(i3);
        }
        throw new IndexOutOfBoundsException(i3 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public AbstractC1004s0 getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC1010v0 getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public C1018z0 getRecycledViewPool() {
        return this.mRecycler.c();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.g();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new C0970b(new C0977e0(this));
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException(androidx.media3.common.d.e(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
        }
        Resources resources = getContext().getResources();
        new C1017z(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.ugreen.iot.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.ugreen.iot.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.ugreen.iot.R.dimen.fastscroll_margin));
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() == 0) {
            return;
        }
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        AbstractC0995n0 abstractC0995n0 = this.mItemAnimator;
        return abstractC0995n0 != null && abstractC0995n0.f();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f12800d;
    }

    public void jumpToPositionForSmoothScroller(int i3) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.scrollToPosition(i3);
        awakenScrollBars();
    }

    public void markItemDecorInsetsDirty() {
        int iH = this.mChildHelper.h();
        for (int i3 = 0; i3 < iH; i3++) {
            ((C1006t0) this.mChildHelper.g(i3).getLayoutParams()).c = true;
        }
        ArrayList arrayList = this.mRecycler.c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C1006t0 c1006t0 = (C1006t0) ((M0) arrayList.get(i10)).itemView.getLayoutParams();
            if (c1006t0 != null) {
                c1006t0.c = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int iH = this.mChildHelper.h();
        for (int i3 = 0; i3 < iH; i3++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i3));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        A0 a2 = this.mRecycler;
        ArrayList arrayList = a2.c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            M0 m2 = (M0) arrayList.get(i10);
            if (m2 != null) {
                m2.addFlags(6);
                m2.addChangePayload(null);
            }
        }
        AbstractC0979f0 abstractC0979f0 = a2.f13270h.mAdapter;
        if (abstractC0979f0 == null || !abstractC0979f0.hasStableIds()) {
            a2.g();
        }
    }

    public void nestedScrollBy(int i3, int i10) {
        nestedScrollByInternal(i3, i10, null, 1);
    }

    public void offsetChildrenHorizontal(int i3) {
        int iE = this.mChildHelper.e();
        for (int i10 = 0; i10 < iE; i10++) {
            this.mChildHelper.d(i10).offsetLeftAndRight(i3);
        }
    }

    public void offsetChildrenVertical(int i3) {
        int iE = this.mChildHelper.e();
        for (int i10 = 0; i10 < iE; i10++) {
            this.mChildHelper.d(i10).offsetTopAndBottom(i3);
        }
    }

    public void offsetPositionRecordsForInsert(int i3, int i10) {
        int iH = this.mChildHelper.h();
        for (int i11 = 0; i11 < iH; i11++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i11));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i3) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert attached child " + i11 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition + i10));
                }
                childViewHolderInt.offsetPosition(i10, false);
                this.mState.f13317f = true;
            }
        }
        ArrayList arrayList = this.mRecycler.c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            M0 m2 = (M0) arrayList.get(i12);
            if (m2 != null && m2.mPosition >= i3) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert cached " + i12 + " holder " + m2 + " now at position " + (m2.mPosition + i10));
                }
                m2.offsetPosition(i10, false);
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i3, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iH = this.mChildHelper.h();
        int i18 = -1;
        if (i3 < i10) {
            i12 = i3;
            i11 = i10;
            i13 = -1;
        } else {
            i11 = i3;
            i12 = i10;
            i13 = 1;
        }
        for (int i19 = 0; i19 < iH; i19++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i19));
            if (childViewHolderInt != null && (i17 = childViewHolderInt.mPosition) >= i12 && i17 <= i11) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove attached child " + i19 + " holder " + childViewHolderInt);
                }
                if (childViewHolderInt.mPosition == i3) {
                    childViewHolderInt.offsetPosition(i10 - i3, false);
                } else {
                    childViewHolderInt.offsetPosition(i13, false);
                }
                this.mState.f13317f = true;
            }
        }
        ArrayList arrayList = this.mRecycler.c;
        if (i3 < i10) {
            i15 = i3;
            i14 = i10;
        } else {
            i14 = i3;
            i18 = 1;
            i15 = i10;
        }
        int size = arrayList.size();
        for (int i20 = 0; i20 < size; i20++) {
            M0 m2 = (M0) arrayList.get(i20);
            if (m2 != null && (i16 = m2.mPosition) >= i15 && i16 <= i14) {
                if (i16 == i3) {
                    m2.offsetPosition(i10 - i3, false);
                } else {
                    m2.offsetPosition(i18, false);
                }
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove cached child " + i20 + " holder " + m2);
                }
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i3, int i10, boolean z10) {
        int i11 = i3 + i10;
        int iH = this.mChildHelper.h();
        for (int i12 = 0; i12 < iH; i12++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i12));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i13 = childViewHolderInt.mPosition;
                if (i13 >= i11) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i12 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition - i10));
                    }
                    childViewHolderInt.offsetPosition(-i10, z10);
                    this.mState.f13317f = true;
                } else if (i13 >= i3) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i12 + " holder " + childViewHolderInt + " now REMOVED");
                    }
                    childViewHolderInt.flagRemovedAndOffsetPosition(i3 - 1, -i10, z10);
                    this.mState.f13317f = true;
                }
            }
        }
        A0 a2 = this.mRecycler;
        ArrayList arrayList = a2.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            M0 m2 = (M0) arrayList.get(size);
            if (m2 != null) {
                int i14 = m2.mPosition;
                if (i14 >= i11) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove cached " + size + " holder " + m2 + " now at position " + (m2.mPosition - i10));
                    }
                    m2.offsetPosition(-i10, z10);
                } else if (i14 >= i3) {
                    m2.addFlags(8);
                    a2.h(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        this.mIsAttached = true;
        this.mFirstLayoutComplete = this.mFirstLayoutComplete && !isLayoutRequested();
        this.mRecycler.e();
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.dispatchAttachedToWindow(this);
        }
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK) {
            ThreadLocal threadLocal = C.f13275e;
            C c = (C) threadLocal.get();
            this.mGapWorker = c;
            if (c == null) {
                this.mGapWorker = new C();
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                C c10 = this.mGapWorker;
                c10.c = (long) (1.0E9f / refreshRate);
                threadLocal.set(c10);
            }
            ArrayList arrayList = this.mGapWorker.f13277a;
            if (sDebugAssertionsEnabled && arrayList.contains(this)) {
                throw new IllegalStateException("RecyclerView already present in worker list!");
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C c;
        super.onDetachedFromWindow();
        AbstractC0995n0 abstractC0995n0 = this.mItemAnimator;
        if (abstractC0995n0 != null) {
            abstractC0995n0.e();
        }
        stopScroll();
        int i3 = 0;
        this.mIsAttached = false;
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        while (Y0.f13437d.acquire() != null) {
        }
        A0 a2 = this.mRecycler;
        ArrayList arrayList = a2.c;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            com.bumptech.glide.d.j(((M0) arrayList.get(i10)).itemView);
        }
        a2.f(a2.f13270h.mAdapter, false);
        while (i3 < getChildCount()) {
            int i11 = i3 + 1;
            View childAt = getChildAt(i3);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            ArrayList arrayList2 = com.bumptech.glide.d.J(childAt).f37571a;
            for (int iA0 = kotlin.collections.t.a0(arrayList2); -1 < iA0; iA0--) {
                ((androidx.compose.ui.platform.N0) ((p227s0.a) arrayList2.get(iA0))).f11856a.c();
            }
            i3 = i11;
        }
        if (!ALLOW_THREAD_GAP_WORK || (c = this.mGapWorker) == null) {
            return;
        }
        boolean zRemove = c.f13277a.remove(this);
        if (sDebugAssertionsEnabled && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.mItemDecorations.get(i3).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i3;
        boolean z10;
        float axisValue;
        RecyclerView recyclerView;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            int source = motionEvent.getSource() & 2;
            float axisValue2 = CropImageView.DEFAULT_ASPECT_RATIO;
            if (source != 0) {
                float f10 = this.mLayout.canScrollVertically() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.mLayout.canScrollHorizontally()) {
                    axisValue2 = motionEvent.getAxisValue(10);
                }
                z10 = false;
                axisValue = axisValue2;
                axisValue2 = f10;
                i3 = 0;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                i3 = 26;
                axisValue = motionEvent.getAxisValue(26);
                if (this.mLayout.canScrollVertically()) {
                    float f11 = -axisValue;
                    axisValue = 0.0f;
                    axisValue2 = f11;
                } else if (!this.mLayout.canScrollHorizontally()) {
                    axisValue = 0.0f;
                }
                z10 = this.mLowResRotaryEncoderFeature;
            } else {
                i3 = 0;
                z10 = false;
                axisValue = 0.0f;
            }
            int i10 = (int) (axisValue2 * this.mScaledVerticalScrollFactor);
            int i11 = (int) (axisValue * this.mScaledHorizontalScrollFactor);
            if (z10) {
                OverScroller overScroller = this.mViewFlinger.c;
                recyclerView = this;
                recyclerView.smoothScrollBy((overScroller.getFinalX() - overScroller.getCurrX()) + i11, (overScroller.getFinalY() - overScroller.getCurrY()) + i10, null, Integer.MIN_VALUE, true);
            } else {
                recyclerView = this;
                nestedScrollByInternal(i11, i10, motionEvent, 1);
            }
            if (i3 != 0 && !z10) {
                recyclerView.mDifferentialMotionFlingController.a(motionEvent, i3);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            return false;
        }
        boolean zCanScrollHorizontally = abstractC1004s0.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.mIgnoreMotionEventTillDown) {
                this.mIgnoreMotionEventTillDown = false;
            }
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y6 = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y6;
            this.mInitialTouchY = y6;
            if (stopGlowAnimations(motionEvent) || this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            startNestedScrollForType(0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (iFindPointerIndex < 0) {
                Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x8 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i3 = x8 - this.mInitialTouchX;
                int i10 = y10 - this.mInitialTouchY;
                if (!zCanScrollHorizontally || Math.abs(i3) <= this.mTouchSlop) {
                    z10 = false;
                } else {
                    this.mLastTouchX = x8;
                    z10 = true;
                }
                if (zCanScrollVertically && Math.abs(i10) > this.mTouchSlop) {
                    this.mLastTouchY = y10;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x10;
            this.mInitialTouchX = x10;
            int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y11;
            this.mInitialTouchY = y11;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        Trace.beginSection(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        Trace.endSection();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i10) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            defaultOnMeasure(i3, i10);
            return;
        }
        boolean z10 = false;
        if (abstractC1004s0.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i10);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i3, i10);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z10;
            if (z10 || this.mAdapter == null) {
                return;
            }
            if (this.mState.f13315d == 1) {
                dispatchLayoutStep1();
            }
            this.mLayout.setMeasureSpecs(i3, i10);
            this.mState.f13320i = true;
            dispatchLayoutStep2();
            this.mLayout.setMeasuredDimensionFromChildren(i3, i10);
            if (this.mLayout.shouldMeasureTwice()) {
                this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Pow2.MAX_POW2));
                this.mState.f13320i = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i3, i10);
            }
            this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
            this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i3, i10);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            processAdapterUpdatesAndSetAnimationFlags();
            onExitLayoutOrScroll();
            I0 i11 = this.mState;
            if (i11.k) {
                i11.f13318g = true;
            } else {
                this.mAdapterHelper.c();
                this.mState.f13318g = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC0979f0 abstractC0979f0 = this.mAdapter;
        if (abstractC0979f0 != null) {
            this.mState.f13316e = abstractC0979f0.getItemCount();
        } else {
            this.mState.f13316e = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, i3, i10);
        stopInterceptRequestLayout(false);
        this.mState.f13318g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i3, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof E0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        E0 e10 = (E0) parcelable;
        this.mPendingSavedState = e10;
        super.onRestoreInstanceState(e10.f37714a);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        E0 e10 = new E0(super.onSaveInstanceState());
        E0 e11 = this.mPendingSavedState;
        if (e11 != null) {
            e10.c = e11.c;
            return e10;
        }
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            e10.c = abstractC1004s0.onSaveInstanceState();
            return e10;
        }
        e10.c = null;
        return e10;
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i10, int i11, int i12) {
        super.onSizeChanged(i3, i10, i11, i12);
        if (i3 == i11 && i10 == i12) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00dc A[PHI: r1
  0x00dc: PHI (r1v46 int) = (r1v26 int), (r1v50 int) binds: [B:41:0x00c5, B:45:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.mLayoutSuppressed || this.mIgnoreMotionEventTillDown) {
            return false;
        }
        if (dispatchToOnItemTouchListeners(motionEvent)) {
            cancelScroll();
            return true;
        }
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            return false;
        }
        boolean zCanScrollHorizontally = abstractC1004s0.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.mNestedOffsets;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.mVelocityTracker.addMovement(motionEventObtain);
                this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
                float f10 = zCanScrollHorizontally ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                float f11 = zCanScrollVertically ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                if ((f10 == CropImageView.DEFAULT_ASPECT_RATIO && f11 == CropImageView.DEFAULT_ASPECT_RATIO) || !fling((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                resetScroll();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (iFindPointerIndex < 0) {
                    Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.mLastTouchX - x;
                int iMax2 = this.mLastTouchY - y6;
                if (this.mScrollState != 1) {
                    if (zCanScrollHorizontally) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.mTouchSlop) : Math.min(0, iMax + this.mTouchSlop);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zCanScrollVertically) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.mTouchSlop) : Math.min(0, iMax2 + this.mTouchSlop);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                if (this.mScrollState == 1) {
                    int[] iArr3 = this.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    int iReleaseHorizontalGlow = iMax - releaseHorizontalGlow(iMax, motionEvent.getY());
                    int iReleaseVerticalGlow = iMax2 - releaseVerticalGlow(iMax2, motionEvent.getX());
                    if (dispatchNestedPreScroll(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, this.mReusableIntPair, this.mScrollOffset, 0)) {
                        int[] iArr4 = this.mReusableIntPair;
                        iReleaseHorizontalGlow -= iArr4[0];
                        iReleaseVerticalGlow -= iArr4[1];
                        int[] iArr5 = this.mNestedOffsets;
                        int i3 = iArr5[0];
                        int[] iArr6 = this.mScrollOffset;
                        iArr5[0] = i3 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.mScrollOffset;
                    this.mLastTouchX = x - iArr7[0];
                    this.mLastTouchY = y6 - iArr7[1];
                    if (scrollByInternal(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    C c = this.mGapWorker;
                    if (c != null && (iReleaseHorizontalGlow != 0 || iReleaseVerticalGlow != 0)) {
                        c.a(this, iReleaseHorizontalGlow, iReleaseVerticalGlow);
                    }
                }
            } else if (actionMasked == 3) {
                cancelScroll();
            } else if (actionMasked == 5) {
                this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                int x8 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.mLastTouchX = x8;
                this.mInitialTouchX = x8;
                int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.mLastTouchY = y10;
                this.mInitialTouchY = y10;
            } else if (actionMasked == 6) {
                onPointerUp(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.mScrollPointerId = motionEvent.getPointerId(0);
        int x10 = (int) (motionEvent.getX() + 0.5f);
        this.mLastTouchX = x10;
        this.mInitialTouchX = x10;
        int y11 = (int) (motionEvent.getY() + 0.5f);
        this.mLastTouchY = y11;
        this.mInitialTouchY = y11;
        startNestedScrollForType(0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        Runnable runnable = this.mItemAnimatorRunner;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        postOnAnimation(runnable);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z10) {
        this.mDispatchItemsChangedEvent = z10 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(M0 m2, C0993m0 c0993m0) {
        m2.setFlags(0, 8192);
        if (this.mState.f13319h && m2.isUpdated() && !m2.isRemoved() && !m2.shouldIgnore()) {
            this.mViewInfoStore.f13447b.g(getChangedHolderKey(m2), m2);
        }
        androidx.collection.D d10 = this.mViewInfoStore.f13446a;
        Y0 y0A = (Y0) d10.get(m2);
        if (y0A == null) {
            y0A = Y0.a();
            d10.put(m2, y0A);
        }
        y0A.f13439b = c0993m0;
        y0A.f13438a |= 4;
    }

    public void removeAndRecycleViews() {
        AbstractC0995n0 abstractC0995n0 = this.mItemAnimator;
        if (abstractC0995n0 != null) {
            abstractC0995n0.e();
        }
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        A0 a2 = this.mRecycler;
        a2.f13264a.clear();
        a2.g();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        C0984i c0984i = this.mChildHelper;
        Gb.a aVar = c0984i.f13475b;
        C0977e0 c0977e0 = c0984i.f13474a;
        int i3 = c0984i.f13476d;
        boolean z10 = false;
        if (i3 == 1) {
            if (c0984i.f13477e != view) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
        } else {
            if (i3 == 2) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
            }
            try {
                c0984i.f13476d = 2;
                int iIndexOfChild = c0977e0.f13461a.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    c0984i.l(view);
                } else if (aVar.s(iIndexOfChild)) {
                    aVar.u(iIndexOfChild);
                    c0984i.l(view);
                    c0977e0.e(iIndexOfChild);
                } else {
                    c0984i.f13476d = 0;
                }
                c0984i.f13476d = 0;
                z10 = true;
            } catch (Throwable th) {
                c0984i.f13476d = 0;
                throw th;
            }
        }
        if (z10) {
            M0 childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.m(childViewHolderInt);
            this.mRecycler.j(childViewHolderInt);
            if (sVerboseLoggingEnabled) {
                Log.d(TAG, "after removing animated view: " + view + ", " + this);
            }
        }
        stopInterceptRequestLayout(!z10);
        return z10;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z10) {
        M0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb2.append(childViewHolderInt);
                throw new IllegalArgumentException(androidx.media3.common.d.e(this, sb2));
            }
        } else if (sDebugAssertionsEnabled) {
            StringBuilder sb3 = new StringBuilder("No ViewHolder found for child: ");
            sb3.append(view);
            throw new IllegalArgumentException(androidx.media3.common.d.e(this, sb3));
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z10);
    }

    public void removeItemDecoration(AbstractC0997o0 abstractC0997o0) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            abstractC1004s0.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(abstractC0997o0);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i3) {
        int itemDecorationCount = getItemDecorationCount();
        if (i3 >= 0 && i3 < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i3));
            return;
        }
        throw new IndexOutOfBoundsException(i3 + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(InterfaceC1008u0 interfaceC1008u0) {
        List<InterfaceC1008u0> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(interfaceC1008u0);
    }

    public void removeOnItemTouchListener(InterfaceC1012w0 interfaceC1012w0) {
        this.mOnItemTouchListeners.remove(interfaceC1012w0);
        if (this.mInterceptingOnItemTouchListener == interfaceC1012w0) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(AbstractC1014x0 abstractC1014x0) {
        List<AbstractC1014x0> list = this.mScrollListeners;
        if (list != null) {
            list.remove(abstractC1014x0);
        }
    }

    public void removeRecyclerListener(B0 b10) {
        this.mRecyclerListeners.remove(b10);
    }

    public void repositionShadowingViews() {
        M0 m2;
        int iE = this.mChildHelper.e();
        for (int i3 = 0; i3 < iE; i3++) {
            View viewD = this.mChildHelper.d(i3);
            M0 childViewHolder = getChildViewHolder(viewD);
            if (childViewHolder != null && (m2 = childViewHolder.mShadowingHolder) != null) {
                View view = m2.itemView;
                int left = viewD.getLeft();
                int top = viewD.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.mOnItemTouchListeners.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.mOnItemTouchListeners.get(i3).onRequestDisallowInterceptTouchEvent(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int iH = this.mChildHelper.h();
        for (int i3 = 0; i3 < iH; i3++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i3));
            if (sDebugAssertionsEnabled && childViewHolderInt.mPosition == -1 && !childViewHolderInt.isRemoved()) {
                throw new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
            }
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i3, int i10) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zCanScrollHorizontally = abstractC1004s0.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (zCanScrollHorizontally || zCanScrollVertically) {
            if (!zCanScrollHorizontally) {
                i3 = 0;
            }
            if (!zCanScrollVertically) {
                i10 = 0;
            }
            scrollByInternal(i3, i10, null, 0);
        }
    }

    public boolean scrollByInternal(int i3, int i10, MotionEvent motionEvent, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i3, i10, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i16 = iArr2[0];
            int i17 = iArr2[1];
            i14 = i3 - i16;
            i15 = i10 - i17;
            i13 = i17;
            i12 = i16;
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i12, i13, i14, i15, this.mScrollOffset, i11, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i18 = iArr4[0];
        int i19 = i14 - i18;
        int i20 = iArr4[1];
        int i21 = i15 - i20;
        boolean z10 = (i18 == 0 && i20 == 0) ? false : true;
        int i22 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i23 = iArr5[0];
        this.mLastTouchX = i22 - i23;
        int i24 = this.mLastTouchY;
        int i25 = iArr5[1];
        this.mLastTouchY = i24 - i25;
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + i23;
        iArr6[1] = iArr6[1] + i25;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !AbstractC0880j0.h(motionEvent, 8194)) {
                pullGlows(motionEvent.getX(), i19, motionEvent.getY(), i21);
                if (Build.VERSION.SDK_INT >= 31 && AbstractC0880j0.h(motionEvent, 4194304)) {
                    releaseGlows();
                }
            }
            considerReleasingGlowsOnScroll(i3, i10);
        }
        if (i12 != 0 || i13 != 0) {
            dispatchOnScrolled(i12, i13);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i12 == 0 && i13 == 0) ? false : true;
    }

    public void scrollStep(int i3, int i10, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        Trace.beginSection(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int iScrollHorizontallyBy = i3 != 0 ? this.mLayout.scrollHorizontallyBy(i3, this.mRecycler, this.mState) : 0;
        int iScrollVerticallyBy = i10 != 0 ? this.mLayout.scrollVerticallyBy(i10, this.mRecycler, this.mState) : 0;
        Trace.endSection();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iScrollHorizontallyBy;
            iArr[1] = iScrollVerticallyBy;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i3, int i10) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i3) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1004s0.scrollToPosition(i3);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(O0 o3) {
        this.mAccessibilityDelegate = o3;
        AbstractC0872f0.o(this, o3);
    }

    public void setAdapter(AbstractC0979f0 abstractC0979f0) {
        setLayoutFrozen(false);
        setAdapterInternal(abstractC0979f0, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC0987j0 interfaceC0987j0) {
        if (interfaceC0987j0 == this.mChildDrawingOrderCallback) {
            return;
        }
        this.mChildDrawingOrderCallback = interfaceC0987j0;
        setChildrenDrawingOrderEnabled(interfaceC0987j0 != null);
    }

    public boolean setChildImportantForAccessibilityInternal(M0 m2, int i3) {
        if (!isComputingLayout()) {
            m2.itemView.setImportantForAccessibility(i3);
            return true;
        }
        m2.mPendingAccessibilityState = i3;
        this.mPendingAccessibilityImportanceChange.add(m2);
        return false;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z10;
        super.setClipToPadding(z10);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(AbstractC0989k0 abstractC0989k0) {
        abstractC0989k0.getClass();
        this.mEdgeEffectFactory = abstractC0989k0;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z10) {
        this.mHasFixedSize = z10;
    }

    public void setItemAnimator(AbstractC0995n0 abstractC0995n0) {
        AbstractC0995n0 abstractC0995n1 = this.mItemAnimator;
        if (abstractC0995n1 != null) {
            abstractC0995n1.e();
            this.mItemAnimator.f13500a = null;
        }
        this.mItemAnimator = abstractC0995n0;
        if (abstractC0995n0 != null) {
            abstractC0995n0.f13500a = this.mItemAnimatorListener;
        }
    }

    public void setItemViewCacheSize(int i3) {
        A0 a2 = this.mRecycler;
        a2.f13267e = i3;
        a2.n();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(AbstractC1004s0 abstractC1004s0) {
        if (abstractC1004s0 == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            AbstractC0995n0 abstractC0995n0 = this.mItemAnimator;
            if (abstractC0995n0 != null) {
                abstractC0995n0.e();
            }
            this.mLayout.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
            A0 a2 = this.mRecycler;
            a2.f13264a.clear();
            a2.g();
            if (this.mIsAttached) {
                this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
            }
            this.mLayout.setRecyclerView(null);
            this.mLayout = null;
        } else {
            A0 a10 = this.mRecycler;
            a10.f13264a.clear();
            a10.g();
        }
        C0984i c0984i = this.mChildHelper;
        RecyclerView recyclerView = c0984i.f13474a.f13461a;
        c0984i.f13475b.v();
        ArrayList arrayList = c0984i.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            M0 childViewHolderInt = getChildViewHolderInt((View) arrayList.get(size));
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.mLayout = abstractC1004s0;
        if (abstractC1004s0 != null) {
            if (abstractC1004s0.mRecyclerView != null) {
                StringBuilder sb2 = new StringBuilder("LayoutManager ");
                sb2.append(abstractC1004s0);
                sb2.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(androidx.media3.common.d.e(abstractC1004s0.mRecyclerView, sb2));
            }
            abstractC1004s0.setRecyclerView(this);
            if (this.mIsAttached) {
                this.mLayout.dispatchAttachedToWindow(this);
            }
        }
        this.mRecycler.n();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().g(z10);
    }

    public void setOnFlingListener(AbstractC1010v0 abstractC1010v0) {
        this.mOnFlingListener = abstractC1010v0;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC1014x0 abstractC1014x0) {
        this.mScrollListener = abstractC1014x0;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.mPreserveFocusAfterLayout = z10;
    }

    public void setRecycledViewPool(C1018z0 c1018z0) {
        A0 a2 = this.mRecycler;
        RecyclerView recyclerView = a2.f13270h;
        a2.f(recyclerView.mAdapter, false);
        C1018z0 c1018z1 = a2.f13269g;
        if (c1018z1 != null) {
            c1018z1.f13581b--;
        }
        a2.f13269g = c1018z0;
        if (c1018z0 != null && recyclerView.getAdapter() != null) {
            a2.f13269g.f13581b++;
        }
        a2.e();
    }

    public void setScrollState(int i3) {
        if (i3 == this.mScrollState) {
            return;
        }
        if (sVerboseLoggingEnabled) {
            StringBuilder sbP = D0.c.p(i3, "setting scroll state to ", " from ");
            sbP.append(this.mScrollState);
            Log.d(TAG, sbP.toString(), new Exception());
        }
        this.mScrollState = i3;
        if (i3 != 2) {
            stopScrollersInternal();
        }
        dispatchOnScrollStateChanged(i3);
    }

    public void setScrollingTouchSlop(int i3) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i3 != 0) {
            if (i3 == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i3 + "; using default value");
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(K0 k0) {
        this.mRecycler.getClass();
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
        this.mEatenAccessibilityChangeFlags |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        return true;
    }

    public void smoothScrollBy(int i3, int i10) {
        smoothScrollBy(i3, i10, null);
    }

    public void smoothScrollToPosition(int i3) {
        if (this.mLayoutSuppressed) {
            return;
        }
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1004s0.smoothScrollToPosition(this, this.mState, i3);
        }
    }

    public void startInterceptRequestLayout() {
        int i3 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i3;
        if (i3 != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i3) {
        return getScrollingChildHelper().h(i3, 0);
    }

    public void stopInterceptRequestLayout(boolean z10) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            if (sDebugAssertionsEnabled) {
                throw new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z10 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z10 && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(AbstractC0979f0 abstractC0979f0, boolean z10) {
        setLayoutFrozen(false);
        setAdapterInternal(abstractC0979f0, true, z10);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i3, int i10, Object obj) {
        int i11;
        int i12;
        int iH = this.mChildHelper.h();
        int i13 = i10 + i3;
        for (int i14 = 0; i14 < iH; i14++) {
            View viewG = this.mChildHelper.g(i14);
            M0 childViewHolderInt = getChildViewHolderInt(viewG);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i12 = childViewHolderInt.mPosition) >= i3 && i12 < i13) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((C1006t0) viewG.getLayoutParams()).c = true;
            }
        }
        A0 a2 = this.mRecycler;
        ArrayList arrayList = a2.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            M0 m2 = (M0) arrayList.get(size);
            if (m2 != null && (i11 = m2.mPosition) >= i3 && i11 < i13) {
                m2.addFlags(2);
                a2.h(size);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.ugreen.iot.R.attr.recyclerViewStyle);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    private boolean fling(int i3, int i10, int i11, int i12) {
        int iMax;
        int i13;
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.mLayoutSuppressed) {
            return false;
        }
        boolean zCanScrollHorizontally = abstractC1004s0.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (!zCanScrollHorizontally || Math.abs(i3) < i11) {
            i3 = 0;
        }
        if (!zCanScrollVertically || Math.abs(i10) < i11) {
            i10 = 0;
        }
        if (i3 == 0 && i10 == 0) {
            return false;
        }
        if (i3 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.mLeftGlow;
            if (edgeEffect == null || p078fc.b.z(edgeEffect) == CropImageView.DEFAULT_ASPECT_RATIO) {
                EdgeEffect edgeEffect2 = this.mRightGlow;
                if (edgeEffect2 == null || p078fc.b.z(edgeEffect2) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    iMax = 0;
                } else if (shouldAbsorb(this.mRightGlow, i3, getWidth())) {
                    this.mRightGlow.onAbsorb(i3);
                    i3 = 0;
                }
            } else {
                int i14 = -i3;
                if (shouldAbsorb(this.mLeftGlow, i14, getWidth())) {
                    this.mLeftGlow.onAbsorb(i14);
                    i3 = 0;
                }
            }
            iMax = i3;
            i3 = 0;
        }
        if (i10 == 0) {
            i13 = i10;
            i10 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.mTopGlow;
            if (edgeEffect3 == null || p078fc.b.z(edgeEffect3) == CropImageView.DEFAULT_ASPECT_RATIO) {
                EdgeEffect edgeEffect4 = this.mBottomGlow;
                if (edgeEffect4 == null || p078fc.b.z(edgeEffect4) == CropImageView.DEFAULT_ASPECT_RATIO) {
                    i13 = i10;
                    i10 = 0;
                } else if (shouldAbsorb(this.mBottomGlow, i10, getHeight())) {
                    this.mBottomGlow.onAbsorb(i10);
                    i10 = 0;
                }
            } else {
                int i15 = -i10;
                if (shouldAbsorb(this.mTopGlow, i15, getHeight())) {
                    this.mTopGlow.onAbsorb(i15);
                    i10 = 0;
                }
            }
            i13 = 0;
        }
        if (iMax != 0 || i10 != 0) {
            int i16 = -i12;
            iMax = Math.max(i16, Math.min(iMax, i12));
            i10 = Math.max(i16, Math.min(i10, i12));
            startNestedScrollForType(1);
            this.mViewFlinger.a(iMax, i10);
        }
        if (i3 == 0 && i13 == 0) {
            return (iMax == 0 && i10 == 0) ? false : true;
        }
        float f10 = i3;
        float f11 = i13;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = zCanScrollHorizontally || zCanScrollVertically;
            dispatchNestedFling(f10, f11, z10);
            AbstractC1010v0 abstractC1010v0 = this.mOnFlingListener;
            if (abstractC1010v0 != null && abstractC1010v0.onFling(i3, i13)) {
                return true;
            }
            if (z10) {
                startNestedScrollForType(1);
                int i17 = -i12;
                this.mViewFlinger.a(Math.max(i17, Math.min(i3, i12)), Math.max(i17, Math.min(i13, i12)));
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038 A[SYNTHETIC] */
    public M0 findViewHolderForPosition(int i3, boolean z10) {
        C0984i c0984i;
        int iH = this.mChildHelper.h();
        M0 m2 = null;
        for (int i10 = 0; i10 < iH; i10++) {
            M0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i10));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved()) {
                if (z10) {
                    if (childViewHolderInt.mPosition != i3) {
                        continue;
                    } else {
                        c0984i = this.mChildHelper;
                        if (c0984i.c.contains(childViewHolderInt.itemView)) {
                            return childViewHolderInt;
                        }
                        m2 = childViewHolderInt;
                    }
                } else if (childViewHolderInt.getLayoutPosition() != i3) {
                    continue;
                } else {
                    c0984i = this.mChildHelper;
                    if (c0984i.c.contains(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    m2 = childViewHolderInt;
                }
            }
        }
        return m2;
    }

    public void onExitLayoutOrScroll(boolean z10) {
        int i3 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i3;
        if (i3 < 1) {
            if (sDebugAssertionsEnabled && i3 < 0) {
                throw new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
            }
            this.mLayoutOrScrollCounter = 0;
            if (z10) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    public void smoothScrollBy(int i3, int i10, Interpolator interpolator) {
        smoothScrollBy(i3, i10, interpolator, Integer.MIN_VALUE);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i3) {
        float fA;
        float fA2;
        super(context, attributeSet, i3);
        this.mObserver = new C0(this);
        this.mRecycler = new A0(this);
        this.mViewInfoStore = new a1();
        this.mUpdateChildViewsRunnable = new RunnableC0975d0(this, 0);
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = sDefaultEdgeEffectFactory;
        C0998p c0998p = new C0998p();
        c0998p.f13500a = null;
        c0998p.f13501b = new ArrayList();
        c0998p.c = 120L;
        c0998p.f13502d = 120L;
        c0998p.f13503e = 250L;
        c0998p.f13504f = 250L;
        int i10 = 1;
        c0998p.f13510g = true;
        c0998p.f13511h = new ArrayList();
        c0998p.f13512i = new ArrayList();
        c0998p.j = new ArrayList();
        c0998p.k = new ArrayList();
        c0998p.f13513l = new ArrayList();
        c0998p.f13514m = new ArrayList();
        c0998p.f13515n = new ArrayList();
        c0998p.f13516o = new ArrayList();
        c0998p.f13517p = new ArrayList();
        c0998p.f13518q = new ArrayList();
        c0998p.f13519r = new ArrayList();
        this.mItemAnimator = c0998p;
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new L0(this);
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new A() : null;
        I0 i11 = new I0();
        i11.f13313a = -1;
        i11.f13314b = 0;
        i11.c = 0;
        i11.f13315d = 1;
        i11.f13316e = 0;
        i11.f13317f = false;
        i11.f13318g = false;
        i11.f13319h = false;
        i11.f13320i = false;
        i11.j = false;
        i11.k = false;
        this.mState = i11;
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new C0977e0(this);
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new RunnableC0975d0(this, i10);
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new C0977e0(this);
        C0977e0 c0977e0 = new C0977e0(this);
        this.mDifferentialMotionFlingTarget = c0977e0;
        this.mDifferentialMotionFlingController = new C0877i(getContext(), c0977e0);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 26) {
            Method method = AbstractC0874g0.f12750a;
            fA = AbstractC0895s.a(viewConfiguration);
        } else {
            fA = AbstractC0874g0.a(viewConfiguration, context);
        }
        this.mScaledHorizontalScrollFactor = fA;
        if (i12 >= 26) {
            fA2 = AbstractC0895s.b(viewConfiguration);
        } else {
            fA2 = AbstractC0874g0.a(viewConfiguration, context);
        }
        this.mScaledVerticalScrollFactor = fA2;
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mPhysicalCoef = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.f13500a = this.mItemAnimatorListener;
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new O0(this));
        int[] iArr = Q0.a.f4150a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        AbstractC0872f0.n(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.mClipToPadding = typedArrayObtainStyledAttributes.getBoolean(1, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.mEnableFastScroller = z10;
        if (z10) {
            initFastScroller((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6), typedArrayObtainStyledAttributes.getDrawable(7), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4), typedArrayObtainStyledAttributes.getDrawable(5));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mLowResRotaryEncoderFeature = context.getPackageManager().hasSystemFeature(LOW_RES_ROTARY_ENCODER_FEATURE);
        createLayoutManager(context, string, attributeSet, i3, 0);
        int[] iArr2 = NESTED_SCROLLING_ATTRS;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i3, 0);
        AbstractC0872f0.n(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i3, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
        setTag(com.ugreen.iot.R.id.is_pooling_container_tag, Boolean.TRUE);
    }

    public boolean dispatchNestedPreScroll(int i3, int i10, int[] iArr, int[] iArr2, int i11) {
        return getScrollingChildHelper().c(i3, i10, iArr, iArr2, i11);
    }

    public boolean dispatchNestedScroll(int i3, int i10, int i11, int i12, int[] iArr, int i13) {
        return getScrollingChildHelper().d(i3, i10, i11, i12, iArr, i13, null);
    }

    public boolean hasNestedScrollingParent(int i3) {
        return getScrollingChildHelper().f(i3);
    }

    public void smoothScrollBy(int i3, int i10, Interpolator interpolator, int i11) {
        smoothScrollBy(i3, i10, interpolator, i11, false);
    }

    public boolean startNestedScroll(int i3, int i10) {
        return getScrollingChildHelper().h(i3, i10);
    }

    public void stopNestedScroll(int i3) {
        getScrollingChildHelper().i(i3);
    }

    public void smoothScrollBy(int i3, int i10, Interpolator interpolator, int i11, boolean z10) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!abstractC1004s0.canScrollHorizontally()) {
            i3 = 0;
        }
        if (!this.mLayout.canScrollVertically()) {
            i10 = 0;
        }
        if (i3 == 0 && i10 == 0) {
            return;
        }
        if (i11 != Integer.MIN_VALUE && i11 <= 0) {
            scrollBy(i3, i10);
            return;
        }
        if (z10) {
            int i12 = i3 != 0 ? 1 : 0;
            if (i10 != 0) {
                i12 |= 2;
            }
            startNestedScroll(i12, 1);
        }
        this.mViewFlinger.c(i3, i10, interpolator, i11);
    }

    public final void dispatchNestedScroll(int i3, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        getScrollingChildHelper().d(i3, i10, i11, i12, iArr, i13, iArr2);
    }

    public void addItemDecoration(AbstractC0997o0 abstractC0997o0) {
        addItemDecoration(abstractC0997o0, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC1004s0 abstractC1004s0 = this.mLayout;
        if (abstractC1004s0 != null) {
            return abstractC1004s0.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException(androidx.media3.common.d.e(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    public void onScrollStateChanged(int i3) {
    }

    @Deprecated
    public void setRecyclerListener(B0 b10) {
    }

    public void onScrolled(int i3, int i10) {
    }
}
