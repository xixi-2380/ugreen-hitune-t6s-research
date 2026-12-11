package com.scwang.smart.refresh.layout;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.Scroller;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.A;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0899w;
import androidx.core.view.InterfaceC0898v;
import androidx.core.view.InterfaceC0902z;
import androidx.core.view.W;
import com.google.android.material.appbar.AppBarLayout;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.fragment.datamanager.a;
import com.ugreen.unisdk.h6magic.utlis.g;
import com.yalantis.ucrop.view.CropImageView;
import ga.f;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.LinkedList;
import java.util.WeakHashMap;
import kotlinx.coroutines.rx3.j;
import p234s7.e;
import p234s7.i;
import p234s7.k;
import p245t7.b;
import p245t7.c;
import p245t7.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements d, InterfaceC0902z {

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public static final ViewGroup.MarginLayoutParams f25882N1 = new ViewGroup.MarginLayoutParams(-1, -1);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int[] f25883A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f25884B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f25885C;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public boolean f25886C1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final boolean f25887D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f25888E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final boolean f25889F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final boolean f25890G;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public long f25891G1;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final boolean f25892H;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public float f25893H1;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final boolean f25894I;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public float f25895I1;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final boolean f25896J;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public boolean f25897J1;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final boolean f25898K;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public MotionEvent f25899K1;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f25900L;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public Runnable f25901L1;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f25902M;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public ValueAnimator f25903M1;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final boolean f25904N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final boolean f25905O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final boolean f25906P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f25907Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final boolean f25908R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final boolean f25909S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f25910T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f25911U;
    public boolean V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public w7.d f25912W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25913a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public a f25914a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25915b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f25916b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final g f25917b1;
    public int c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f25918c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25919d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int[] f25920d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25921e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final C0899w f25922e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25923f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final A f25924f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25925g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f25926g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f25927h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public p255u7.a f25928h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25929i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f25930i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public RefreshState f25931i1;
    public float j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public p255u7.a f25932j0;
    public float k;
    public final int k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public RefreshState f25933k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f25934l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f25935l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public char f25936m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final float f25937m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25938n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final float f25939n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25940o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final float f25941o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f25942p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final float f25943p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public long f25944p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f25945q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final float f25946q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f25947r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public c f25948r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f25949s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public b f25950s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f25951t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public z7.a f25952t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f25953u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public Paint f25954u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f25955v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final Handler f25956v0;
    public int v1;
    public int w;
    public final Scroller x;
    public int x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final VelocityTracker f25957y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public boolean f25958y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final y7.a f25959z;

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25921e = 300;
        this.f25923f = 300;
        this.f25934l = 0.5f;
        this.f25936m = 'n';
        this.f25945q = -1;
        this.f25947r = -1;
        this.f25949s = -1;
        this.f25951t = -1;
        this.f25884B = true;
        this.f25885C = false;
        this.f25887D = true;
        this.f25888E = true;
        this.f25889F = true;
        this.f25890G = true;
        this.f25892H = false;
        this.f25894I = true;
        this.f25896J = true;
        this.f25898K = false;
        this.f25900L = true;
        this.f25902M = false;
        this.f25904N = true;
        this.f25905O = true;
        this.f25906P = true;
        this.f25907Q = true;
        this.f25908R = false;
        this.f25909S = false;
        this.f25910T = false;
        this.f25911U = false;
        this.V = false;
        this.f25920d0 = new int[2];
        C0899w c0899w = new C0899w(this);
        this.f25922e0 = c0899w;
        this.f25924f0 = new A();
        p255u7.a aVar = p255u7.a.c;
        this.f25928h0 = aVar;
        this.f25932j0 = aVar;
        this.f25937m0 = 2.5f;
        this.f25939n0 = 2.5f;
        this.f25941o0 = 1.0f;
        this.f25943p0 = 1.0f;
        this.f25946q0 = 0.16666667f;
        this.f25917b1 = new g(this, 15);
        RefreshState refreshState = RefreshState.None;
        this.f25931i1 = refreshState;
        this.f25933k1 = refreshState;
        this.f25944p1 = 0L;
        this.v1 = 0;
        this.x1 = 0;
        this.f25886C1 = false;
        this.f25891G1 = 0L;
        this.f25893H1 = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f25895I1 = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f25897J1 = false;
        this.f25899K1 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f25956v0 = new Handler(Looper.getMainLooper());
        this.x = new Scroller(context);
        this.f25957y = VelocityTracker.obtain();
        this.f25925g = context.getResources().getDisplayMetrics().heightPixels;
        this.f25959z = new y7.a();
        this.f25913a = viewConfiguration.getScaledTouchSlop();
        this.f25953u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f25955v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f25930i0 = y7.a.c(60.0f);
        this.f25926g0 = y7.a.c(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p263v7.a.f37951a);
        if (!typedArrayObtainStyledAttributes.hasValue(1)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(0)) {
            super.setClipChildren(false);
        }
        this.f25934l = typedArrayObtainStyledAttributes.getFloat(5, 0.5f);
        this.f25937m0 = typedArrayObtainStyledAttributes.getFloat(32, 2.5f);
        this.f25939n0 = typedArrayObtainStyledAttributes.getFloat(27, 2.5f);
        this.f25941o0 = typedArrayObtainStyledAttributes.getFloat(34, 1.0f);
        this.f25943p0 = typedArrayObtainStyledAttributes.getFloat(29, 1.0f);
        this.f25884B = typedArrayObtainStyledAttributes.getBoolean(20, this.f25884B);
        this.f25923f = typedArrayObtainStyledAttributes.getInt(36, 300);
        this.f25885C = typedArrayObtainStyledAttributes.getBoolean(13, this.f25885C);
        this.f25926g0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(30, this.f25926g0);
        this.f25930i0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(25, this.f25930i0);
        this.k0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(31, this.k0);
        this.f25935l0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(26, this.f25935l0);
        this.f25908R = typedArrayObtainStyledAttributes.getBoolean(4, false);
        this.f25909S = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.f25889F = typedArrayObtainStyledAttributes.getBoolean(12, true);
        this.f25890G = typedArrayObtainStyledAttributes.getBoolean(11, true);
        this.f25894I = typedArrayObtainStyledAttributes.getBoolean(18, true);
        this.f25900L = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f25896J = typedArrayObtainStyledAttributes.getBoolean(16, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.f25902M = z10;
        this.f25904N = typedArrayObtainStyledAttributes.getBoolean(21, true);
        this.f25905O = typedArrayObtainStyledAttributes.getBoolean(22, true);
        this.f25906P = typedArrayObtainStyledAttributes.getBoolean(14, true);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.f25892H = z11;
        this.f25892H = typedArrayObtainStyledAttributes.getBoolean(10, z11);
        this.f25887D = typedArrayObtainStyledAttributes.getBoolean(8, true);
        this.f25888E = typedArrayObtainStyledAttributes.getBoolean(7, true);
        this.f25898K = typedArrayObtainStyledAttributes.getBoolean(17, false);
        this.f25945q = typedArrayObtainStyledAttributes.getResourceId(24, -1);
        this.f25947r = typedArrayObtainStyledAttributes.getResourceId(23, -1);
        this.f25949s = typedArrayObtainStyledAttributes.getResourceId(33, -1);
        this.f25951t = typedArrayObtainStyledAttributes.getResourceId(28, -1);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(15, this.f25907Q);
        this.f25907Q = z12;
        c0899w.g(z12);
        this.V = this.V || typedArrayObtainStyledAttributes.hasValue(13);
        typedArrayObtainStyledAttributes.hasValue(12);
        typedArrayObtainStyledAttributes.hasValue(11);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(30);
        p255u7.a aVar2 = p255u7.a.f37812f;
        this.f25928h0 = zHasValue ? aVar2 : this.f25928h0;
        this.f25932j0 = typedArrayObtainStyledAttributes.hasValue(25) ? aVar2 : this.f25932j0;
        int color = typedArrayObtainStyledAttributes.getColor(2, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(35, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.f25883A = new int[]{color2, color};
            } else {
                this.f25883A = new int[]{color2};
            }
        } else if (color != 0) {
            this.f25883A = new int[]{0, color};
        }
        if (z10 && !this.V && !this.f25885C) {
            this.f25885C = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void computeScroll() {
        RefreshState refreshState;
        Scroller scroller = this.x;
        scroller.getCurrY();
        if (scroller.computeScrollOffset()) {
            int finalY = scroller.getFinalY();
            boolean z10 = this.f25898K;
            if ((finalY >= 0 || !((this.f25884B || z10) && this.f25952t0.b())) && (finalY <= 0 || !((this.f25885C || z10) && this.f25952t0.a()))) {
                this.f25897J1 = true;
                invalidate();
                return;
            }
            if (this.f25897J1) {
                float currVelocity = finalY > 0 ? -scroller.getCurrVelocity() : scroller.getCurrVelocity();
                if (this.f25903M1 == null) {
                    if (currVelocity > CropImageView.DEFAULT_ASPECT_RATIO && ((refreshState = this.f25931i1) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                        this.f25901L1 = new i(currVelocity, this.f25926g0, this);
                    } else if (currVelocity < CropImageView.DEFAULT_ASPECT_RATIO && (this.f25931i1 == RefreshState.Loading || ((this.f25892H && this.f25910T && this.f25911U && n(this.f25885C)) || (this.f25900L && !this.f25910T && n(this.f25885C) && this.f25931i1 != RefreshState.Refreshing)))) {
                        this.f25901L1 = new i(currVelocity, -this.f25930i0, this);
                    } else if (this.f25915b == 0 && this.f25896J) {
                        this.f25901L1 = new i(currVelocity, 0, this);
                    }
                }
            }
            scroller.forceFinished(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        RefreshState refreshState;
        RefreshState refreshState2;
        float f10;
        char c;
        p245t7.a aVar;
        p245t7.a aVar2;
        int actionMasked = motionEvent.getActionMasked();
        int i3 = 0;
        boolean z10 = actionMasked == 6;
        int actionIndex = z10 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float x = CropImageView.DEFAULT_ASPECT_RATIO;
        float y6 = CropImageView.DEFAULT_ASPECT_RATIO;
        for (int i10 = 0; i10 < pointerCount; i10++) {
            if (actionIndex != i10) {
                x += motionEvent.getX(i10);
                y6 += motionEvent.getY(i10);
            }
        }
        if (z10) {
            pointerCount--;
        }
        float f11 = pointerCount;
        float f12 = x / f11;
        float f13 = y6 / f11;
        if ((actionMasked == 6 || actionMasked == 5) && this.f25938n) {
            this.f25929i = (f13 - this.k) + this.f25929i;
        }
        this.j = f12;
        this.k = f13;
        if (actionMasked == 0) {
            this.f25893H1 = f12;
            this.f25895I1 = f13;
            this.f25891G1 = System.currentTimeMillis();
        }
        if (this.f25918c0) {
            int i11 = this.f25916b0;
            boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked == 2 && i11 == this.f25916b0) {
                int i12 = (int) this.j;
                int width = getWidth();
                float f14 = this.j / (width != 0 ? width : 1);
                if (n(this.f25884B) && this.f25915b > 0 && (aVar2 = this.f25948r0) != null && ((x7.a) aVar2).g()) {
                    ((x7.a) this.f25948r0).h(i12, f14, width);
                    return zDispatchTouchEvent;
                }
                if (n(this.f25885C) && this.f25915b < 0 && (aVar = this.f25950s0) != null && ((x7.a) aVar).g()) {
                    ((x7.a) this.f25950s0).h(i12, f14, width);
                }
            }
            return zDispatchTouchEvent;
        }
        if (isEnabled()) {
            boolean z11 = this.f25884B;
            boolean z12 = this.f25898K;
            if (z11 || this.f25885C || z12) {
                boolean z13 = this.f25931i1.isFinishing;
                int i13 = this.f25913a;
                if (!z13) {
                    if (m(actionMasked) || (((refreshState = this.f25931i1) == (refreshState2 = RefreshState.Loading) && this.f25909S) || (refreshState == RefreshState.Refreshing && this.f25908R))) {
                        return false;
                    }
                    VelocityTracker velocityTracker = this.f25957y;
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            if (actionMasked == 2) {
                                float f15 = f12 - this.f25927h;
                                float f16 = f13 - this.f25929i;
                                velocityTracker.addMovement(motionEvent);
                                boolean z14 = this.f25938n;
                                g gVar = this.f25917b1;
                                if (z14 || this.f25942p || (c = this.f25936m) == 'h' || this.f25952t0 == null) {
                                    f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                                } else {
                                    if (c != 'v') {
                                        float fAbs = Math.abs(f16);
                                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                                        float f17 = i13;
                                        if (fAbs < f17 || Math.abs(f15) >= Math.abs(f16)) {
                                            if (Math.abs(f15) >= f17 && Math.abs(f15) > Math.abs(f16) && this.f25936m != 'v') {
                                                this.f25936m = 'h';
                                            }
                                        }
                                    } else {
                                        f10 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    }
                                    this.f25936m = 'v';
                                    if (f16 > f10 && (this.f25915b < 0 || ((z12 || this.f25884B) && this.f25952t0.b()))) {
                                        this.f25938n = true;
                                        this.f25929i = f13 - i13;
                                    } else if (f16 < f10 && (this.f25915b > 0 || ((z12 || this.f25885C) && ((this.f25931i1 == refreshState2 && this.f25886C1) || this.f25952t0.a())))) {
                                        this.f25938n = true;
                                        this.f25929i = i13 + f13;
                                    }
                                    if (this.f25938n) {
                                        f16 = f13 - this.f25929i;
                                        if (this.f25940o) {
                                            motionEvent.setAction(3);
                                            super.dispatchTouchEvent(motionEvent);
                                        }
                                        int i14 = this.f25915b;
                                        gVar.g((i14 > 0 || (i14 == 0 && f16 > f10)) ? RefreshState.PullDownToRefresh : RefreshState.PullUpToLoad);
                                        ViewParent parent = getParent();
                                        if (parent instanceof ViewGroup) {
                                            ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                                        }
                                    }
                                }
                                if (this.f25938n) {
                                    int i15 = ((int) f16) + this.f25919d;
                                    RefreshState refreshState3 = this.f25933k1;
                                    if ((refreshState3.isHeader && (i15 < 0 || this.c < 0)) || (refreshState3.isFooter && (i15 > 0 || this.c > 0))) {
                                        this.c = i15;
                                        long eventTime = motionEvent.getEventTime();
                                        if (this.f25899K1 == null) {
                                            MotionEvent motionEventObtain = MotionEvent.obtain(eventTime, eventTime, 0, this.f25927h + f15, this.f25929i, 0);
                                            this.f25899K1 = motionEventObtain;
                                            super.dispatchTouchEvent(motionEventObtain);
                                        }
                                        MotionEvent motionEventObtain2 = MotionEvent.obtain(eventTime, eventTime, 2, this.f25927h + f15, this.f25929i + i15, 0);
                                        super.dispatchTouchEvent(motionEventObtain2);
                                        if (this.f25886C1 && f16 > i13 && this.f25915b < 0) {
                                            this.f25886C1 = false;
                                        }
                                        if (i15 > 0 && ((z12 || this.f25884B) && this.f25952t0.b())) {
                                            this.k = f13;
                                            this.f25929i = f13;
                                            this.f25919d = 0;
                                            gVar.g(RefreshState.PullDownToRefresh);
                                        } else if (i15 >= 0 || !((z12 || this.f25885C) && this.f25952t0.a())) {
                                            i3 = i15;
                                        } else {
                                            this.k = f13;
                                            this.f25929i = f13;
                                            this.f25919d = 0;
                                            gVar.g(RefreshState.PullUpToLoad);
                                        }
                                        RefreshState refreshState4 = this.f25933k1;
                                        if ((!refreshState4.isHeader || i3 >= 0) && (!refreshState4.isFooter || i3 <= 0)) {
                                            if (this.f25899K1 != null) {
                                                this.f25899K1 = null;
                                                motionEventObtain2.setAction(3);
                                                super.dispatchTouchEvent(motionEventObtain2);
                                            }
                                            motionEventObtain2.recycle();
                                            i15 = i3;
                                        } else if (this.f25915b != 0) {
                                            p(f10);
                                            return true;
                                        }
                                    }
                                    p(i15);
                                    return true;
                                }
                                if (this.f25886C1 && f16 > i13 && this.f25915b < 0) {
                                    this.f25886C1 = false;
                                }
                            } else if (actionMasked == 3) {
                            }
                            return super.dispatchTouchEvent(motionEvent);
                        }
                        velocityTracker.addMovement(motionEvent);
                        velocityTracker.computeCurrentVelocity(1000, this.f25955v);
                        this.w = (int) velocityTracker.getYVelocity();
                        u(CropImageView.DEFAULT_ASPECT_RATIO);
                        velocityTracker.clear();
                        this.f25936m = 'n';
                        MotionEvent motionEvent2 = this.f25899K1;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                            this.f25899K1 = null;
                            long eventTime2 = motionEvent.getEventTime();
                            MotionEvent motionEventObtain3 = MotionEvent.obtain(eventTime2, eventTime2, actionMasked, this.f25927h, f13, 0);
                            super.dispatchTouchEvent(motionEventObtain3);
                            motionEventObtain3.recycle();
                        }
                        r();
                        if (this.f25938n) {
                            this.f25938n = false;
                            return true;
                        }
                        return super.dispatchTouchEvent(motionEvent);
                    }
                    this.w = 0;
                    velocityTracker.addMovement(motionEvent);
                    this.x.forceFinished(true);
                    this.f25927h = f12;
                    this.f25929i = f13;
                    this.c = 0;
                    this.f25919d = this.f25915b;
                    this.f25938n = false;
                    this.f25942p = false;
                    this.f25940o = super.dispatchTouchEvent(motionEvent);
                    if (this.f25931i1 == RefreshState.TwoLevel) {
                        if (this.f25929i < (1.0f - this.f25946q0) * getMeasuredHeight()) {
                            this.f25936m = 'h';
                            return this.f25940o;
                        }
                    }
                    z7.a aVar3 = this.f25952t0;
                    if (aVar3 != null) {
                        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
                        pointF.offset(-aVar3.f39593a.getLeft(), -aVar3.f39593a.getTop());
                        View view = aVar3.c;
                        View view2 = aVar3.f39593a;
                        if (view != view2) {
                            aVar3.c = z7.a.c(view2, pointF, view);
                        }
                        if (aVar3.c == aVar3.f39593a) {
                            aVar3.f39600i.c = null;
                            return true;
                        }
                        aVar3.f39600i.c = pointF;
                    }
                } else if (actionMasked == 1 && System.currentTimeMillis() - this.f25891G1 < 500) {
                    float f18 = f12 - this.f25893H1;
                    float f19 = f13 - this.f25895I1;
                    float f20 = i13;
                    if (Math.abs(f18) < f20 && Math.abs(f19) < f20) {
                        motionEvent.setAction(0);
                        super.dispatchTouchEvent(motionEvent);
                        motionEvent.setAction(1);
                        return super.dispatchTouchEvent(motionEvent);
                    }
                }
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        z7.a aVar = this.f25952t0;
        View view2 = aVar != null ? aVar.f39593a : null;
        p245t7.a aVar2 = this.f25948r0;
        p255u7.b bVar = p255u7.b.f37818e;
        p255u7.b bVar2 = p255u7.b.f37817d;
        boolean z10 = this.f25894I;
        if (aVar2 != null && ((x7.a) aVar2).getView() == view) {
            if (!n(this.f25884B)) {
                return true;
            }
            if (!z10 && isInEditMode()) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getPaddingTop() + view2.getTop() + this.f25915b, view.getTop());
                int i3 = this.v1;
                if (i3 != 0 && (paint2 = this.f25954u0) != null) {
                    paint2.setColor(i3);
                    if (((x7.a) this.f25948r0).getSpinnerStyle().c) {
                        iMax = view.getBottom();
                    } else if (((x7.a) this.f25948r0).getSpinnerStyle() == bVar2) {
                        iMax = view.getBottom() + this.f25915b;
                    }
                    int i10 = iMax;
                    canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, view.getTop(), getWidth(), i10, this.f25954u0);
                    iMax = i10;
                }
                if ((this.f25887D && ((x7.a) this.f25948r0).getSpinnerStyle() == bVar) || ((x7.a) this.f25948r0).getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        b bVar3 = this.f25950s0;
        if (bVar3 != null && bVar3.getView() == view) {
            if (!n(this.f25885C)) {
                return true;
            }
            if (!z10 && isInEditMode()) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.f25915b, view.getBottom());
                int i11 = this.x1;
                if (i11 != 0 && (paint = this.f25954u0) != null) {
                    paint.setColor(i11);
                    if (this.f25950s0.getSpinnerStyle().c) {
                        iMin = view.getTop();
                    } else if (this.f25950s0.getSpinnerStyle() == bVar2) {
                        iMin = view.getTop() + this.f25915b;
                    }
                    int i12 = iMin;
                    canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, i12, getWidth(), view.getBottom(), this.f25954u0);
                    iMin = i12;
                }
                if ((this.f25888E && this.f25950s0.getSpinnerStyle() == bVar) || this.f25950s0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final ValueAnimator g(int i3, int i10, y7.a aVar, int i11) {
        if (this.f25915b == i3) {
            return null;
        }
        ValueAnimator valueAnimator = this.f25903M1;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.f25903M1.cancel();
            this.f25903M1 = null;
        }
        this.f25901L1 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f25915b, i3);
        this.f25903M1 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i11);
        this.f25903M1.setInterpolator(aVar);
        int i12 = 0;
        this.f25903M1.addListener(new p234s7.d(this, i12));
        this.f25903M1.addUpdateListener(new p234s7.a(this, i12));
        this.f25903M1.setStartDelay(i10);
        this.f25903M1.start();
        return this.f25903M1;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        k kVar = new k(context, attributeSet);
        kVar.f37635a = 0;
        kVar.f37636b = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p263v7.a.f37952b);
        kVar.f37635a = typedArrayObtainStyledAttributes.getColor(0, 0);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            kVar.f37636b = p255u7.b.f37821h[typedArrayObtainStyledAttributes.getInt(1, 0)];
        }
        typedArrayObtainStyledAttributes.recycle();
        return kVar;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f25924f0.a();
    }

    public b getRefreshFooter() {
        b bVar = this.f25950s0;
        if (bVar != null) {
            return bVar;
        }
        return null;
    }

    public c getRefreshHeader() {
        c cVar = this.f25948r0;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    public RefreshState getState() {
        return this.f25931i1;
    }

    public final void h() {
        int i3 = this.f25958y1 ? 0 : 400;
        final float f10 = (this.f25937m0 + this.f25941o0) / 2.0f;
        if (this.f25931i1 == RefreshState.None && n(this.f25884B)) {
            final int i10 = this.f25923f;
            Runnable runnable = new Runnable() { // from class: s7.b
                @Override // java.lang.Runnable
                public final void run() {
                    SmartRefreshLayout smartRefreshLayout = this;
                    if (smartRefreshLayout.f25933k1 != RefreshState.Refreshing) {
                        return;
                    }
                    ValueAnimator valueAnimator = smartRefreshLayout.f25903M1;
                    if (valueAnimator != null) {
                        valueAnimator.setDuration(0L);
                        smartRefreshLayout.f25903M1.cancel();
                        smartRefreshLayout.f25903M1 = null;
                    }
                    smartRefreshLayout.j = smartRefreshLayout.getMeasuredWidth() / 2.0f;
                    smartRefreshLayout.f25917b1.g(RefreshState.PullDownToRefresh);
                    int i11 = smartRefreshLayout.f25926g0;
                    float f11 = i11 == 0 ? smartRefreshLayout.f25941o0 : i11;
                    float f12 = f10;
                    if (f12 < 10.0f) {
                        f12 *= f11;
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(smartRefreshLayout.f25915b, (int) f12);
                    smartRefreshLayout.f25903M1 = valueAnimatorOfInt;
                    valueAnimatorOfInt.setDuration(i10);
                    smartRefreshLayout.f25903M1.setInterpolator(new y7.a());
                    smartRefreshLayout.f25903M1.addUpdateListener(new a(smartRefreshLayout, 1));
                    smartRefreshLayout.f25903M1.addListener(new d(smartRefreshLayout, 1));
                    smartRefreshLayout.f25903M1.start();
                }
            };
            setViceState(RefreshState.Refreshing);
            if (i3 > 0) {
                this.f25956v0.postDelayed(runnable, i3);
            } else {
                runnable.run();
            }
        }
    }

    public final void i(int i3, boolean z10, boolean z11) {
        int i10 = i3 >> 16;
        int i11 = (i3 << 16) >> 16;
        p234s7.g gVar = new p234s7.g(this, i10, z11, z10);
        if (i11 > 0) {
            this.f25956v0.postDelayed(gVar, i11);
        } else {
            gVar.run();
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        if (this.f25907Q) {
            return this.f25898K || this.f25884B || this.f25885C;
        }
        return false;
    }

    public final void j(boolean z10) {
        i(z10 ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f25944p1))), 300) << 16 : 0, z10, false);
    }

    public final void k() {
        l(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f25944p1))), 300) << 16, true, Boolean.FALSE);
    }

    public final void l(int i3, boolean z10, Boolean bool) {
        int i10 = i3 >> 16;
        int i11 = (i3 << 16) >> 16;
        e eVar = new e(this, i10, bool, z10);
        if (i11 > 0) {
            this.f25956v0.postDelayed(eVar, i11);
        } else {
            eVar.run();
        }
    }

    public final boolean m(int i3) {
        if (i3 == 0) {
            if (this.f25903M1 != null) {
                RefreshState refreshState = this.f25931i1;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                RefreshState refreshState2 = RefreshState.PullDownCanceled;
                g gVar = this.f25917b1;
                if (refreshState == refreshState2) {
                    gVar.g(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    gVar.g(RefreshState.PullUpToLoad);
                }
                this.f25903M1.setDuration(0L);
                this.f25903M1.cancel();
                this.f25903M1 = null;
            }
            this.f25901L1 = null;
        }
        return this.f25903M1 != null;
    }

    public final boolean n(boolean z10) {
        return z10 && !this.f25902M;
    }

    public final boolean o(boolean z10, p245t7.a aVar) {
        return z10 || this.f25902M || aVar == null || aVar.getSpinnerStyle() == p255u7.b.f37818e;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0202  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        g gVar;
        boolean z10;
        b bVar;
        super.onAttachedToWindow();
        boolean z11 = true;
        this.f25958y1 = true;
        if (!isInEditMode()) {
            if (this.f25950s0 != null) {
                this.f25885C = this.f25885C || !this.V;
            }
            if (this.f25952t0 == null) {
                int childCount = getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    p245t7.a aVar = this.f25948r0;
                    if ((aVar == null || childAt != ((x7.a) aVar).getView()) && ((bVar = this.f25950s0) == null || childAt != bVar.getView())) {
                        this.f25952t0 = new z7.a(childAt);
                    }
                }
            }
            View view = null;
            if (this.f25952t0 == null) {
                int iC = y7.a.c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.srl_content_empty);
                k kVar = new k(-1, -1);
                kVar.f37635a = 0;
                kVar.f37636b = null;
                super.addView(textView, 0, kVar);
                this.f25952t0 = new z7.a(textView);
                textView.setPadding(iC, iC, iC, iC);
            }
            View viewFindViewById = findViewById(this.f25945q);
            View viewFindViewById2 = findViewById(this.f25947r);
            z7.a aVar2 = this.f25952t0;
            aVar2.f39600i.f600b = this.f25906P;
            View view2 = aVar2.f39593a;
            boolean zIsInEditMode = view2.isInEditMode();
            View view3 = null;
            while (true) {
                gVar = this.f25917b1;
                if (view3 != null && (!(view3 instanceof InterfaceC0902z) || (view3 instanceof InterfaceC0898v))) {
                    break;
                }
                boolean z12 = view3 == null ? z11 : false;
                LinkedList linkedList = new LinkedList();
                linkedList.add(view2);
                View view4 = view;
                while (linkedList.size() > 0 && view4 == null) {
                    View view5 = (View) linkedList.poll();
                    if (view5 != null) {
                        if ((z12 || view5 != view2) && y7.a.d(view5)) {
                            view4 = view5;
                        } else if (view5 instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view5;
                            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                                linkedList.add(viewGroup.getChildAt(i10));
                            }
                        }
                    }
                }
                if (view4 == null) {
                    view4 = view2;
                }
                if (view4 == view3) {
                    break;
                }
                if (zIsInEditMode) {
                    z10 = true;
                } else {
                    try {
                        if (view4 instanceof CoordinatorLayout) {
                            ((SmartRefreshLayout) gVar.f29948b).setNestedScrollingEnabled(false);
                            ViewGroup viewGroup2 = (ViewGroup) view4;
                            z10 = true;
                            for (int childCount2 = viewGroup2.getChildCount() - 1; childCount2 >= 0; childCount2--) {
                                try {
                                    View childAt2 = viewGroup2.getChildAt(childCount2);
                                    if (childAt2 instanceof AppBarLayout) {
                                        ((AppBarLayout) childAt2).a(new f(aVar2, 1));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    th.printStackTrace();
                                    view2 = view4;
                                    view3 = view2;
                                    z11 = z10;
                                    view = null;
                                }
                            }
                        } else {
                            z10 = true;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z10 = true;
                    }
                }
                view2 = view4;
                view3 = view2;
                z11 = z10;
                view = null;
            }
            if (view3 != null) {
                aVar2.c = view3;
            }
            if (viewFindViewById != null || viewFindViewById2 != null) {
                aVar2.f39595d = viewFindViewById;
                aVar2.f39596e = viewFindViewById2;
                FrameLayout frameLayout = new FrameLayout(aVar2.f39593a.getContext());
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) gVar.f29948b;
                int iIndexOfChild = smartRefreshLayout.getLayout().indexOfChild(aVar2.f39593a);
                smartRefreshLayout.getLayout().removeView(aVar2.f39593a);
                frameLayout.addView(aVar2.f39593a, 0, new ViewGroup.LayoutParams(-1, -1));
                smartRefreshLayout.getLayout().addView(frameLayout, iIndexOfChild, aVar2.f39593a.getLayoutParams());
                aVar2.f39593a = frameLayout;
                if (viewFindViewById != null) {
                    viewFindViewById.setTag(R.id.srl_tag, "fixed-top");
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    ViewGroup viewGroup3 = (ViewGroup) viewFindViewById.getParent();
                    int iIndexOfChild2 = viewGroup3.indexOfChild(viewFindViewById);
                    viewGroup3.removeView(viewFindViewById);
                    layoutParams.height = y7.a.g(viewFindViewById);
                    viewGroup3.addView(new Space(aVar2.f39593a.getContext()), iIndexOfChild2, layoutParams);
                    frameLayout.addView(viewFindViewById, 1, layoutParams);
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setTag(R.id.srl_tag, "fixed-bottom");
                    ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
                    ViewGroup viewGroup4 = (ViewGroup) viewFindViewById2.getParent();
                    int iIndexOfChild3 = viewGroup4.indexOfChild(viewFindViewById2);
                    viewGroup4.removeView(viewFindViewById2);
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
                    layoutParams2.height = y7.a.g(viewFindViewById2);
                    viewGroup4.addView(new Space(aVar2.f39593a.getContext()), iIndexOfChild3, layoutParams2);
                    layoutParams3.gravity = 80;
                    frameLayout.addView(viewFindViewById2, 1, layoutParams3);
                }
            }
            if (this.f25915b != 0) {
                q(RefreshState.None);
                z7.a aVar3 = this.f25952t0;
                this.f25915b = 0;
                aVar3.d(0, this.f25949s, this.f25951t);
            }
        }
        int[] iArr = this.f25883A;
        if (iArr != null) {
            p245t7.a aVar4 = this.f25948r0;
            if (aVar4 != null) {
                ((x7.a) aVar4).setPrimaryColors(iArr);
            }
            b bVar2 = this.f25950s0;
            if (bVar2 != null) {
                bVar2.setPrimaryColors(iArr);
            }
        }
        z7.a aVar5 = this.f25952t0;
        if (aVar5 != null) {
            super.bringChildToFront(aVar5.f39593a);
        }
        p245t7.a aVar6 = this.f25948r0;
        if (aVar6 != null && ((x7.a) aVar6).getSpinnerStyle().f37823b) {
            super.bringChildToFront(((x7.a) this.f25948r0).getView());
        }
        b bVar3 = this.f25950s0;
        if (bVar3 == null || !bVar3.getSpinnerStyle().f37823b) {
            return;
        }
        super.bringChildToFront(this.f25950s0.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25958y1 = false;
        this.V = true;
        this.f25901L1 = null;
        ValueAnimator valueAnimator = this.f25903M1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f25903M1.removeAllUpdateListeners();
            this.f25903M1.setDuration(0L);
            this.f25903M1.cancel();
            this.f25903M1 = null;
        }
        p245t7.a aVar = this.f25948r0;
        if (aVar != null && this.f25931i1 == RefreshState.Refreshing) {
            ((x7.a) aVar).d(this, false);
        }
        b bVar = this.f25950s0;
        if (bVar != null && this.f25931i1 == RefreshState.Loading) {
            bVar.d(this, false);
        }
        if (this.f25915b != 0) {
            this.f25917b1.d(0, true);
        }
        RefreshState refreshState = this.f25931i1;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            q(refreshState2);
        }
        Handler handler = this.f25956v0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.f25886C1 = false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onFinishInflate() {
        int i3;
        int i10;
        super.onFinishInflate();
        int childCount = super.getChildCount();
        if (childCount > 3) {
            throw new RuntimeException("最多只支持3个子View，Most only support three sub view");
        }
        int i11 = -1;
        int i12 = 0;
        char c = 0;
        while (true) {
            if (i12 >= childCount) {
                break;
            }
            View childAt = super.getChildAt(i12);
            if (y7.a.d(childAt) && (c < 2 || i12 == 1)) {
                i11 = i12;
                c = 2;
            } else if (!(childAt instanceof p245t7.a) && c < 1) {
                c = i12 > 0 ? (char) 1 : (char) 0;
                i11 = i12;
            }
            i12++;
        }
        if (i11 >= 0) {
            this.f25952t0 = new z7.a(super.getChildAt(i11));
            if (i11 == 1) {
                i10 = childCount != 3 ? -1 : 2;
                i3 = 0;
            } else if (childCount == 2) {
                i3 = -1;
                i10 = 1;
            } else {
                i3 = -1;
                i10 = -1;
            }
        } else {
            i3 = -1;
            i10 = -1;
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = super.getChildAt(i13);
            if (i13 == i3 || (i13 != i10 && i3 == -1 && this.f25948r0 == null && (childAt2 instanceof c))) {
                this.f25948r0 = childAt2 instanceof c ? (c) childAt2 : new z7.c(childAt2);
            } else if (i13 == i10 || (i10 == -1 && (childAt2 instanceof b))) {
                this.f25885C = this.f25885C || !this.V;
                this.f25950s0 = childAt2 instanceof b ? (b) childAt2 : new z7.b(childAt2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int iMax;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = super.getChildAt(i13);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R.id.srl_tag))) {
                z7.a aVar = this.f25952t0;
                ViewGroup.MarginLayoutParams marginLayoutParams = f25882N1;
                boolean z11 = this.f25894I;
                if (aVar != null && aVar.f39593a == childAt) {
                    boolean z12 = isInEditMode() && z11 && n(this.f25884B) && this.f25948r0 != null;
                    View view = this.f25952t0.f39593a;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : marginLayoutParams;
                    int i14 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i15 = marginLayoutParams2.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i14;
                    int measuredHeight = view.getMeasuredHeight() + i15;
                    if (z12 && o(this.f25889F, this.f25948r0)) {
                        int i16 = this.f25926g0;
                        i15 += i16;
                        measuredHeight += i16;
                    }
                    view.layout(i14, i15, measuredWidth, measuredHeight);
                }
                p245t7.a aVar2 = this.f25948r0;
                p255u7.b bVar = p255u7.b.f37817d;
                if (aVar2 != null && ((x7.a) aVar2).getView() == childAt) {
                    boolean z13 = isInEditMode() && z11 && n(this.f25884B);
                    View view2 = ((x7.a) this.f25948r0).getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : marginLayoutParams;
                    int i17 = marginLayoutParams3.leftMargin;
                    int i18 = marginLayoutParams3.topMargin + this.k0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i17;
                    int measuredHeight2 = view2.getMeasuredHeight() + i18;
                    if (!z13 && ((x7.a) this.f25948r0).getSpinnerStyle() == bVar) {
                        int i19 = this.f25926g0;
                        i18 -= i19;
                        measuredHeight2 -= i19;
                    }
                    view2.layout(i17, i18, measuredWidth2, measuredHeight2);
                }
                b bVar2 = this.f25950s0;
                if (bVar2 != null && bVar2.getView() == childAt) {
                    boolean z14 = isInEditMode() && z11 && n(this.f25885C);
                    View view3 = this.f25950s0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    }
                    p255u7.b spinnerStyle = this.f25950s0.getSpinnerStyle();
                    int i20 = marginLayoutParams.leftMargin;
                    int measuredHeight3 = getMeasuredHeight() + marginLayoutParams.topMargin;
                    int i21 = this.f25935l0;
                    int measuredHeight4 = measuredHeight3 - i21;
                    if (this.f25910T && this.f25911U && this.f25892H && this.f25952t0 != null && this.f25950s0.getSpinnerStyle() == bVar && n(this.f25885C)) {
                        View view4 = this.f25952t0.f39593a;
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight4 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == p255u7.b.f37820g) {
                        measuredHeight4 = marginLayoutParams.topMargin - i21;
                    } else {
                        if (z14 || spinnerStyle == p255u7.b.f37819f || spinnerStyle == p255u7.b.f37818e) {
                            iMax = this.f25930i0;
                        } else if (spinnerStyle.c && this.f25915b < 0) {
                            iMax = Math.max(n(this.f25885C) ? -this.f25915b : 0, 0);
                        }
                        measuredHeight4 -= iMax;
                    }
                    view3.layout(i20, measuredHeight4, view3.getMeasuredWidth() + i20, view3.getMeasuredHeight() + measuredHeight4);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0230  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:137:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:175:0x0360 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        boolean z10;
        int i11;
        int i12;
        int measuredWidth;
        int i13;
        int i14;
        int measuredWidth2;
        int measuredHeight;
        b bVar;
        int i15;
        int i16;
        int i17;
        z7.a aVar;
        View view;
        int iMax;
        int i18;
        int iMax2;
        int i19;
        int i20;
        boolean z11 = isInEditMode() && this.f25894I;
        int childCount = super.getChildCount();
        int i21 = 0;
        int i22 = 0;
        int measuredHeight2 = 0;
        while (i21 < childCount) {
            View childAt = super.getChildAt(i21);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(R.id.srl_tag))) {
                z10 = z11;
                i11 = childCount;
                i12 = i21;
                measuredWidth = i22;
                measuredHeight2 = measuredHeight2;
            } else {
                p245t7.a aVar2 = this.f25948r0;
                p255u7.a[] aVarArr = p255u7.a.f37814h;
                g gVar = this.f25917b1;
                p255u7.a aVar3 = p255u7.a.f37810d;
                p255u7.a aVar4 = p255u7.a.f37811e;
                ViewGroup.MarginLayoutParams marginLayoutParams = f25882N1;
                p255u7.b bVar2 = p255u7.b.f37820g;
                if (aVar2 == null || ((x7.a) aVar2).getView() != childAt) {
                    z10 = z11;
                    i11 = childCount;
                    i12 = i21;
                    i13 = i22;
                    i14 = measuredHeight2;
                } else {
                    View view2 = ((x7.a) this.f25948r0).getView();
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    z10 = z11;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : marginLayoutParams;
                    i11 = childCount;
                    i12 = i21;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams.width);
                    int i23 = this.f25926g0;
                    p255u7.a aVar5 = this.f25928h0;
                    i13 = i22;
                    i14 = measuredHeight2;
                    if (aVar5.f37815a >= 6) {
                        iMax2 = i23;
                    } else {
                        int i24 = layoutParams.height;
                        if (i24 > 0) {
                            iMax2 = i24 + marginLayoutParams2.bottomMargin + marginLayoutParams2.topMargin;
                            if (aVar5.a(aVar4)) {
                                this.f25926g0 = layoutParams.height + marginLayoutParams2.bottomMargin + marginLayoutParams2.topMargin;
                                this.f25928h0 = aVar4;
                            }
                        } else if (i24 != -2 || (((x7.a) this.f25948r0).getSpinnerStyle() == bVar2 && this.f25928h0.f37816b)) {
                            iMax2 = i23;
                        } else {
                            int iMax3 = Math.max((View.MeasureSpec.getSize(i10) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax3, Integer.MIN_VALUE));
                            int measuredHeight3 = view2.getMeasuredHeight();
                            if (measuredHeight3 > 0) {
                                if (measuredHeight3 != iMax3 && this.f25928h0.a(aVar3)) {
                                    this.f25926g0 = measuredHeight3 + marginLayoutParams2.bottomMargin + marginLayoutParams2.topMargin;
                                    this.f25928h0 = aVar3;
                                }
                                iMax2 = -1;
                            } else {
                                iMax2 = i23;
                            }
                        }
                    }
                    if (((x7.a) this.f25948r0).getSpinnerStyle() == bVar2) {
                        iMax2 = View.MeasureSpec.getSize(i10);
                        i20 = -1;
                        i19 = 0;
                    } else {
                        if (!((x7.a) this.f25948r0).getSpinnerStyle().c || z10) {
                            i19 = 0;
                        } else {
                            i19 = 0;
                            iMax2 = Math.max(0, n(this.f25884B) ? this.f25915b : 0);
                        }
                        i20 = -1;
                    }
                    if (iMax2 != i20) {
                        view2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((iMax2 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i19), Pow2.MAX_POW2));
                    }
                    p255u7.a aVar6 = this.f25928h0;
                    boolean z12 = aVar6.f37816b;
                    if (!z12) {
                        float f10 = this.f25937m0;
                        if (f10 < 10.0f) {
                            f10 *= this.f25926g0;
                        }
                        if (!z12) {
                            aVar6 = aVarArr[aVar6.f37815a + 1];
                        }
                        this.f25928h0 = aVar6;
                        ((x7.a) this.f25948r0).e(gVar, this.f25926g0, (int) f10);
                    }
                    if (z10 && n(this.f25884B)) {
                        measuredWidth2 = view2.getMeasuredWidth() + i13;
                        measuredHeight = view2.getMeasuredHeight() + i14;
                    }
                    bVar = this.f25950s0;
                    if (bVar == null && bVar.getView() == childAt) {
                        View view3 = this.f25950s0.getView();
                        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : marginLayoutParams;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams2.width);
                        int i25 = this.f25930i0;
                        i15 = measuredWidth2;
                        p255u7.a aVar7 = this.f25932j0;
                        i16 = measuredHeight;
                        if (aVar7.f37815a >= 6) {
                            iMax = i25;
                        } else {
                            int i26 = layoutParams2.height;
                            if (i26 > 0) {
                                int i27 = marginLayoutParams3.bottomMargin + i26 + marginLayoutParams3.topMargin;
                                if (aVar7.a(aVar4)) {
                                    this.f25930i0 = layoutParams2.height + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                                    this.f25932j0 = aVar4;
                                }
                                iMax = i27;
                            } else if (i26 != -2 || (this.f25950s0.getSpinnerStyle() == bVar2 && this.f25932j0.f37816b)) {
                                iMax = i25;
                            } else {
                                int iMax4 = Math.max((View.MeasureSpec.getSize(i10) - marginLayoutParams3.bottomMargin) - marginLayoutParams3.topMargin, 0);
                                view3.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(iMax4, Integer.MIN_VALUE));
                                int measuredHeight4 = view3.getMeasuredHeight();
                                if (measuredHeight4 > 0) {
                                    if (measuredHeight4 != iMax4 && this.f25932j0.a(aVar3)) {
                                        this.f25930i0 = measuredHeight4 + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                                        this.f25932j0 = aVar3;
                                    }
                                    iMax = -1;
                                } else {
                                    iMax = i25;
                                }
                            }
                        }
                        if (this.f25950s0.getSpinnerStyle() == bVar2) {
                            iMax = View.MeasureSpec.getSize(i10);
                            i18 = -1;
                            i17 = 0;
                        } else {
                            if (!this.f25950s0.getSpinnerStyle().c || z10) {
                                i17 = 0;
                            } else {
                                i17 = 0;
                                iMax = Math.max(0, n(this.f25885C) ? -this.f25915b : 0);
                            }
                            i18 = -1;
                        }
                        if (iMax != i18) {
                            view3.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams3.bottomMargin) - marginLayoutParams3.topMargin, i17), Pow2.MAX_POW2));
                        }
                        p255u7.a aVar8 = this.f25932j0;
                        boolean z13 = aVar8.f37816b;
                        if (!z13) {
                            float f11 = this.f25939n0;
                            if (f11 < 10.0f) {
                                f11 *= this.f25930i0;
                            }
                            if (!z13) {
                                aVar8 = aVarArr[aVar8.f37815a + 1];
                            }
                            this.f25932j0 = aVar8;
                            this.f25950s0.e(gVar, this.f25930i0, (int) f11);
                        }
                        if (z10 && n(this.f25885C)) {
                            measuredWidth = view3.getMeasuredWidth() + i15;
                            measuredHeight2 = view3.getMeasuredHeight() + i16;
                        }
                        aVar = this.f25952t0;
                        if (aVar == null && (view = aVar.f39593a) == childAt) {
                            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                            if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                            }
                            ViewGroup.MarginLayoutParams marginLayoutParams4 = marginLayoutParams;
                            view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin + ((!z10 || ((this.f25948r0 == null || !n(this.f25884B) || !o(this.f25889F, this.f25948r0)) ? i17 : 1) == 0) ? i17 : this.f25926g0) + ((!z10 || ((this.f25950s0 == null || !n(this.f25885C) || !o(this.f25890G, this.f25950s0)) ? i17 : 1) == 0) ? i17 : this.f25930i0), layoutParams3.height));
                            measuredWidth += view.getMeasuredWidth() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin;
                            measuredHeight2 += view.getMeasuredHeight() + marginLayoutParams4.topMargin + marginLayoutParams4.bottomMargin;
                        }
                    } else {
                        i15 = measuredWidth2;
                        i16 = measuredHeight;
                        i17 = 0;
                    }
                    measuredWidth = i15;
                    measuredHeight2 = i16;
                    aVar = this.f25952t0;
                    if (aVar == null) {
                    }
                }
                measuredWidth2 = i13;
                measuredHeight = i14;
                bVar = this.f25950s0;
                if (bVar == null) {
                    i15 = measuredWidth2;
                    i16 = measuredHeight;
                    i17 = 0;
                    measuredWidth = i15;
                    measuredHeight2 = i16;
                } else {
                    i15 = measuredWidth2;
                    i16 = measuredHeight;
                    i17 = 0;
                    measuredWidth = i15;
                    measuredHeight2 = i16;
                }
                aVar = this.f25952t0;
                if (aVar == null) {
                }
            }
            i21 = i12 + 1;
            i22 = measuredWidth;
            z11 = z10;
            childCount = i11;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(getPaddingRight() + getPaddingLeft() + i22, super.getSuggestedMinimumWidth()), i3), View.resolveSize(Math.max(getPaddingBottom() + getPaddingTop() + measuredHeight2, super.getSuggestedMinimumHeight()), i10));
        this.j = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return this.f25922e0.a(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return (this.f25886C1 && f11 > CropImageView.DEFAULT_ASPECT_RATIO) || u(-f11) || this.f25922e0.b(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i10, int[] iArr) {
        int i11 = this.f25916b0;
        int i12 = 0;
        if (i10 * i11 > 0) {
            if (Math.abs(i10) > Math.abs(this.f25916b0)) {
                int i13 = this.f25916b0;
                this.f25916b0 = 0;
                i12 = i13;
            } else {
                this.f25916b0 -= i10;
                i12 = i10;
            }
            p(this.f25916b0);
        } else if (i10 > 0 && this.f25886C1) {
            int i14 = i11 - i10;
            this.f25916b0 = i14;
            p(i14);
            i12 = i10;
        }
        this.f25922e0.c(i3, i10 - i12, iArr, null, 0);
        iArr[1] = iArr[1] + i12;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12) {
        ViewParent parent;
        boolean zD = this.f25922e0.d(i3, i10, i11, i12, this.f25920d0, 0, null);
        int i13 = i12 + this.f25920d0[1];
        boolean z10 = this.f25898K;
        if ((i13 < 0 && (this.f25884B || z10)) || (i13 > 0 && (this.f25885C || z10))) {
            RefreshState refreshState = this.f25933k1;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.f25917b1.g(i13 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!zD && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i14 = this.f25916b0 - i13;
            this.f25916b0 = i14;
            p(i14);
        }
        if (!this.f25886C1 || i10 >= 0) {
            return;
        }
        this.f25886C1 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        this.f25924f0.f12685a = i3;
        this.f25922e0.h(i3 & 2, 0);
        this.f25916b0 = this.f25915b;
        this.f25918c0 = true;
        m(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        if (isEnabled() && isNestedScrollingEnabled() && (i3 & 2) != 0) {
            return this.f25898K || this.f25884B || this.f25885C;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f25924f0.f12685a = 0;
        this.f25918c0 = false;
        this.f25916b0 = 0;
        r();
        this.f25922e0.i(0);
    }

    public final void p(float f10) {
        g gVar;
        RefreshState refreshState;
        float f11 = (!this.f25918c0 || this.f25906P || f10 >= CropImageView.DEFAULT_ASPECT_RATIO || this.f25952t0.a()) ? f10 : 0.0f;
        int i3 = this.f25925g;
        if (f11 > i3 * 5 && getTag() == null && getTag(R.id.srl_tag) == null) {
            float f12 = i3;
            if (this.k < f12 / 6.0f && this.j < f12 / 16.0f) {
                Toast.makeText(getContext(), "不要再拉了，臣妾做不到啊！", 0).show();
                setTag(R.id.srl_tag, "不要再拉了，臣妾做不到啊！");
            }
        }
        RefreshState refreshState2 = this.f25931i1;
        RefreshState refreshState3 = RefreshState.TwoLevel;
        boolean z10 = this.f25900L;
        g gVar2 = this.f25917b1;
        if (refreshState2 != refreshState3 || f11 <= CropImageView.DEFAULT_ASPECT_RATIO) {
            RefreshState refreshState4 = RefreshState.Refreshing;
            float f13 = this.f25937m0;
            float f14 = this.f25934l;
            if (refreshState2 != refreshState4 || f11 < CropImageView.DEFAULT_ASPECT_RATIO) {
                gVar = gVar2;
                float f15 = this.f25939n0;
                if (f11 < CropImageView.DEFAULT_ASPECT_RATIO && (refreshState2 == RefreshState.Loading || ((this.f25892H && this.f25910T && this.f25911U && n(this.f25885C)) || (z10 && !this.f25910T && n(this.f25885C))))) {
                    int i10 = this.f25930i0;
                    if (f11 > (-i10)) {
                        gVar.d((int) f11, true);
                    } else {
                        if (f15 < 10.0f) {
                            f15 *= i10;
                        }
                        double d10 = f15 - i10;
                        int iMax = Math.max((i3 * 4) / 3, getHeight());
                        int i11 = this.f25930i0;
                        double d11 = iMax - i11;
                        double d12 = -Math.min(CropImageView.DEFAULT_ASPECT_RATIO, (i11 + f11) * f14);
                        double d13 = -d12;
                        if (d11 == 0.0d) {
                            d11 = 1.0d;
                        }
                        gVar.d(((int) (-Math.min(d10 * (1.0d - Math.pow(100.0d, d13 / d11)), d12))) - this.f25930i0, true);
                    }
                } else if (f11 >= CropImageView.DEFAULT_ASPECT_RATIO) {
                    double d14 = f13 < 10.0f ? this.f25926g0 * f13 : f13;
                    double dMax = Math.max(i3 / 2, getHeight());
                    double dMax2 = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, f14 * f11);
                    double d15 = -dMax2;
                    if (dMax == 0.0d) {
                        dMax = 1.0d;
                    }
                    gVar.d((int) Math.min((1.0d - Math.pow(100.0d, d15 / dMax)) * d14, dMax2), true);
                } else {
                    double d16 = f15 < 10.0f ? this.f25930i0 * f15 : f15;
                    double dMax3 = Math.max(i3 / 2, getHeight());
                    double d17 = -Math.min(CropImageView.DEFAULT_ASPECT_RATIO, f14 * f11);
                    double d18 = -d17;
                    if (dMax3 == 0.0d) {
                        dMax3 = 1.0d;
                    }
                    gVar.d((int) (-Math.min((1.0d - Math.pow(100.0d, d18 / dMax3)) * d16, d17)), true);
                }
            } else {
                float f16 = this.f25926g0;
                if (f11 < f16) {
                    gVar2.d((int) f11, true);
                } else {
                    if (f13 < 10.0f) {
                        f13 *= f16;
                    }
                    double d19 = f13 - f16;
                    int iMax2 = Math.max((i3 * 4) / 3, getHeight());
                    int i12 = this.f25926g0;
                    double d20 = iMax2 - i12;
                    double dMax4 = Math.max(CropImageView.DEFAULT_ASPECT_RATIO, (f11 - i12) * f14);
                    double d21 = -dMax4;
                    if (d20 == 0.0d) {
                        d20 = 1.0d;
                    }
                    int iMin = ((int) Math.min((1.0d - Math.pow(100.0d, d21 / d20)) * d19, dMax4)) + this.f25926g0;
                    gVar = gVar2;
                    gVar.d(iMin, true);
                }
            }
            if (z10 || this.f25910T || !n(this.f25885C) || f11 >= CropImageView.DEFAULT_ASPECT_RATIO || (refreshState = this.f25931i1) == RefreshState.Refreshing || refreshState == RefreshState.Loading || refreshState == RefreshState.LoadFinish) {
                return;
            }
            if (this.f25909S) {
                this.f25901L1 = null;
                gVar.a(-this.f25930i0);
            }
            setStateDirectLoading(false);
            this.f25956v0.postDelayed(new j(this, 5), this.f25923f);
            return;
        }
        gVar2.d(Math.min((int) f11, getMeasuredHeight()), true);
        gVar = gVar2;
        if (z10) {
        }
    }

    public final void q(RefreshState refreshState) {
        RefreshState refreshState2 = this.f25931i1;
        if (refreshState2 == refreshState) {
            if (this.f25933k1 != refreshState2) {
                this.f25933k1 = refreshState2;
                return;
            }
            return;
        }
        this.f25931i1 = refreshState;
        this.f25933k1 = refreshState;
        p245t7.a aVar = this.f25948r0;
        b bVar = this.f25950s0;
        if (aVar != null) {
            ((x7.a) aVar).f(this, refreshState2, refreshState);
        }
        if (bVar != null) {
            bVar.f(this, refreshState2, refreshState);
        }
        if (refreshState == RefreshState.LoadFinish) {
            this.f25886C1 = false;
        }
    }

    public final void r() {
        RefreshState refreshState = this.f25931i1;
        RefreshState refreshState2 = RefreshState.TwoLevel;
        g gVar = this.f25917b1;
        if (refreshState == refreshState2) {
            if (this.w > -1000 && this.f25915b > getHeight() / 2) {
                ValueAnimator valueAnimatorA = gVar.a(getHeight());
                if (valueAnimatorA != null) {
                    valueAnimatorA.setDuration(this.f25921e);
                    return;
                }
                return;
            }
            if (this.f25938n) {
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) gVar.f29948b;
                if (smartRefreshLayout.f25931i1 == refreshState2) {
                    smartRefreshLayout.f25917b1.g(RefreshState.TwoLevelFinish);
                    if (smartRefreshLayout.f25915b != 0) {
                        gVar.a(0).setDuration(smartRefreshLayout.f25921e);
                        return;
                    } else {
                        gVar.d(0, false);
                        smartRefreshLayout.q(RefreshState.None);
                        return;
                    }
                }
                return;
            }
            return;
        }
        RefreshState refreshState3 = RefreshState.Loading;
        if (refreshState == refreshState3 || (this.f25892H && this.f25910T && this.f25911U && this.f25915b < 0 && n(this.f25885C))) {
            int i3 = this.f25915b;
            int i10 = -this.f25930i0;
            if (i3 < i10) {
                gVar.a(i10);
                return;
            } else {
                if (i3 > 0) {
                    gVar.a(0);
                    return;
                }
                return;
            }
        }
        RefreshState refreshState4 = this.f25931i1;
        RefreshState refreshState5 = RefreshState.Refreshing;
        if (refreshState4 == refreshState5) {
            int i11 = this.f25915b;
            int i12 = this.f25926g0;
            if (i11 > i12) {
                gVar.a(i12);
                return;
            } else {
                if (i11 < 0) {
                    gVar.a(0);
                    return;
                }
                return;
            }
        }
        if (refreshState4 == RefreshState.PullDownToRefresh) {
            gVar.g(RefreshState.PullDownCanceled);
            return;
        }
        if (refreshState4 == RefreshState.PullUpToLoad) {
            gVar.g(RefreshState.PullUpCanceled);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToRefresh) {
            gVar.g(refreshState5);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToLoad) {
            gVar.g(refreshState3);
            return;
        }
        if (refreshState4 == RefreshState.ReleaseToTwoLevel) {
            gVar.g(RefreshState.TwoLevelReleased);
            return;
        }
        if (refreshState4 == RefreshState.RefreshReleased) {
            if (this.f25903M1 == null) {
                gVar.a(this.f25926g0);
            }
        } else if (refreshState4 == RefreshState.LoadReleased) {
            if (this.f25903M1 == null) {
                gVar.a(-this.f25930i0);
            }
        } else if (refreshState4 == RefreshState.LoadFinish) {
            Log.d("SmartRefreshLayout", "overSpinner 时 LoadFinish 状态无任何操作即可");
        } else if (this.f25915b != 0) {
            gVar.a(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        View view = this.f25952t0.c;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (W.h(view)) {
            this.f25942p = z10;
            super.requestDisallowInterceptTouchEvent(z10);
        }
    }

    public final void s(boolean z10) {
        this.V = true;
        this.f25885C = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f25907Q = z10;
        this.f25922e0.g(z10);
    }

    public void setStateDirectLoading(boolean z10) {
        RefreshState refreshState = this.f25931i1;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.f25944p1 = System.currentTimeMillis();
            this.f25886C1 = true;
            q(refreshState2);
            a aVar = this.f25914a0;
            if (aVar == null) {
                i(2000, true, false);
            } else if (z10) {
                aVar.b(this);
            }
            b bVar = this.f25950s0;
            if (bVar != null) {
                float f10 = this.f25939n0;
                if (f10 < 10.0f) {
                    f10 *= this.f25930i0;
                }
                bVar.a(this, this.f25930i0, (int) f10);
            }
        }
    }

    public void setStateLoading(boolean z10) {
        p234s7.c cVar = new p234s7.c(this, z10, 0);
        q(RefreshState.LoadReleased);
        ValueAnimator valueAnimatorA = this.f25917b1.a(-this.f25930i0);
        if (valueAnimatorA != null) {
            valueAnimatorA.addListener(cVar);
        }
        b bVar = this.f25950s0;
        if (bVar != null) {
            float f10 = this.f25939n0;
            if (f10 < 10.0f) {
                f10 *= this.f25930i0;
            }
            bVar.b(this, this.f25930i0, (int) f10);
        }
        if (valueAnimatorA == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z10) {
        p234s7.c cVar = new p234s7.c(this, z10, 1);
        q(RefreshState.RefreshReleased);
        ValueAnimator valueAnimatorA = this.f25917b1.a(this.f25926g0);
        if (valueAnimatorA != null) {
            valueAnimatorA.addListener(cVar);
        }
        p245t7.a aVar = this.f25948r0;
        if (aVar != null) {
            float f10 = this.f25937m0;
            if (f10 < 10.0f) {
                f10 *= this.f25926g0;
            }
            ((x7.a) aVar).b(this, this.f25926g0, (int) f10);
        }
        if (valueAnimatorA == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.f25931i1;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            q(RefreshState.None);
        }
        if (this.f25933k1 != refreshState) {
            this.f25933k1 = refreshState;
        }
    }

    public final void t(boolean z10) {
        RefreshState refreshState = this.f25931i1;
        if (refreshState == RefreshState.Refreshing && z10) {
            l(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f25944p1))), 300) << 16, true, Boolean.TRUE);
            return;
        }
        if (refreshState == RefreshState.Loading && z10) {
            i(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.f25944p1))), 300) << 16, true, true);
            return;
        }
        if (this.f25910T != z10) {
            this.f25910T = z10;
            b bVar = this.f25950s0;
            if (bVar != null) {
                if (!bVar.c(z10)) {
                    this.f25911U = false;
                    new RuntimeException("Footer:" + this.f25950s0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                    return;
                }
                this.f25911U = true;
                if (this.f25910T && this.f25892H && this.f25915b > 0 && this.f25950s0.getSpinnerStyle() == p255u7.b.f37817d && n(this.f25885C) && o(this.f25884B, this.f25948r0)) {
                    this.f25950s0.getView().setTranslationY(this.f25915b);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    public final boolean u(float f10) {
        RefreshState refreshState;
        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO) {
            f10 = this.w;
        }
        int i3 = 0;
        if (Math.abs(f10) > this.f25953u) {
            int i10 = this.f25915b;
            if (i10 * f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
                RefreshState refreshState2 = this.f25931i1;
                RefreshState refreshState3 = RefreshState.Refreshing;
                if (refreshState2 == refreshState3 || refreshState2 == RefreshState.Loading || (i10 < 0 && this.f25910T)) {
                    p234s7.j jVar = new p234s7.j(this, f10);
                    RefreshState refreshState4 = this.f25931i1;
                    if (refreshState4.isFinishing) {
                        jVar = null;
                    } else {
                        if (this.f25915b != 0) {
                            boolean z10 = refreshState4.isOpening;
                            boolean z11 = this.f25892H;
                            if ((!z10 && (!this.f25910T || !z11 || !this.f25911U || !n(this.f25885C))) || (((this.f25931i1 == RefreshState.Loading || (this.f25910T && z11 && this.f25911U && n(this.f25885C))) && this.f25915b < (-this.f25930i0)) || (this.f25931i1 == refreshState3 && this.f25915b > this.f25926g0))) {
                                int i11 = this.f25915b;
                                float fPow = jVar.f37632b;
                                int i12 = i11;
                                while (true) {
                                    if (i11 * i12 > 0) {
                                        i3++;
                                        fPow = (float) (Math.pow(0.98f, (i3 * 10) / 10.0f) * ((double) fPow));
                                        float f11 = ((10 * 1.0f) / 1000.0f) * fPow;
                                        if (Math.abs(f11) < 1.0f) {
                                            RefreshState refreshState5 = this.f25931i1;
                                            if (!refreshState5.isOpening || ((refreshState5 == (refreshState = RefreshState.Refreshing) && i12 > this.f25926g0) || (refreshState5 != refreshState && i12 < (-this.f25930i0)))) {
                                                jVar = null;
                                            }
                                        } else {
                                            i12 = (int) (i12 + f11);
                                        }
                                    }
                                }
                            }
                        }
                        jVar.c = AnimationUtils.currentAnimationTimeMillis();
                        this.f25956v0.postDelayed(jVar, 10);
                    }
                    this.f25901L1 = jVar;
                    return true;
                }
                if (refreshState2.isReleaseToOpening) {
                    return true;
                }
            }
            boolean z12 = this.f25898K;
            boolean z13 = this.f25896J;
            if ((f10 < CropImageView.DEFAULT_ASPECT_RATIO && ((z13 && (this.f25885C || z12)) || ((this.f25931i1 == RefreshState.Loading && i10 >= 0) || (this.f25900L && n(this.f25885C))))) || (f10 > CropImageView.DEFAULT_ASPECT_RATIO && ((z13 && this.f25884B) || z12 || (this.f25931i1 == RefreshState.Refreshing && this.f25915b <= 0)))) {
                this.f25897J1 = false;
                Scroller scroller = this.x;
                scroller.fling(0, 0, 0, (int) (-f10), 0, 0, -2147483647, Integer.MAX_VALUE);
                scroller.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // p245t7.d
    public ViewGroup getLayout() {
        return this;
    }

    public static void setDefaultRefreshFooterCreator(w7.a aVar) {
    }

    public static void setDefaultRefreshHeaderCreator(w7.b bVar) {
    }

    public static void setDefaultRefreshInitializer(w7.c cVar) {
    }
}
