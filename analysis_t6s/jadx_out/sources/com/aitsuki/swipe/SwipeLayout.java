package com.aitsuki.swipe;

import K1.a;
import K1.b;
import K1.c;
import K1.d;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.compose.runtime.snapshots.B;
import androidx.core.view.AbstractC0872f0;
import androidx.customview.widget.g;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import com.ugreen.iot.adapter.C1545i;
import com.ugreen.iot.adapter.C1546j;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.h;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u0007\u001d\u001e\u001f !\"#R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006¨\u0006$"}, d2 = {"Lcom/aitsuki/swipe/SwipeLayout;", "Landroid/view/ViewGroup;", "", az.aF, "Z", "getAutoClose", "()Z", "setAutoClose", "(Z)V", "autoClose", "", "m", "F", "getOnScreen$library_release", "()F", "setOnScreen$library_release", "(F)V", "onScreen", "", TmpConstant.PROPERTY_VALUE, az.aH, "I", "getSwipeFlags", "()I", "setSwipeFlags", "(I)V", "swipeFlags", "getSwipeEnable$library_release", "swipeEnable", "ClassicDesigner", "K1/b", "K1/c", "com/ugreen/iot/adapter/i", "OverlayDesigner", "ParallaxDesigner", "K1/d", "library_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SwipeLayout extends ViewGroup {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ThreadLocal f14753u = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14755b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean autoClose;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f14761i;
    public final g j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f14762l;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public float onScreen;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f14764n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f14765o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f14766p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f14767q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f14768r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f14769s;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    public int swipeFlags;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aitsuki/swipe/SwipeLayout$ClassicDesigner;", "LK1/b;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ClassicDesigner implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f14771a;

        @Override // K1.b
        public final void a(SwipeLayout swipeLayout, View view, View view2) {
            this.f14771a = view;
            if (view != null) {
                view.setVisibility(4);
            }
            if (view2 == null) {
                return;
            }
            view2.setVisibility(4);
        }

        @Override // K1.b
        public final void b(View menuView, int i3, int i10) {
            h.g(menuView, "menuView");
            menuView.setVisibility(i10 - i3 > 0 ? 0 : 4);
            if (menuView.equals(this.f14771a)) {
                menuView.layout(i10 - menuView.getWidth(), menuView.getTop(), i10, menuView.getBottom());
            } else {
                menuView.layout(i3, menuView.getTop(), menuView.getWidth() + i3, menuView.getBottom());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aitsuki/swipe/SwipeLayout$OverlayDesigner;", "LK1/b;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class OverlayDesigner implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f14772a;

        @Override // K1.b
        public final void a(SwipeLayout swipeLayout, View view, View view2) {
            this.f14772a = view;
            if (view != null) {
                view.setVisibility(4);
            }
            if (view2 == null) {
                return;
            }
            view2.setVisibility(4);
        }

        @Override // K1.b
        public final void b(View menuView, int i3, int i10) {
            h.g(menuView, "menuView");
            int i11 = i10 - i3;
            menuView.setVisibility(i11 > 0 ? 0 : 4);
            if (menuView.equals(this.f14772a)) {
                if (i11 == 0) {
                    menuView.layout(i3 - menuView.getWidth(), menuView.getTop(), i3, menuView.getBottom());
                    return;
                } else {
                    menuView.layout(i3, menuView.getTop(), menuView.getWidth() + i3, menuView.getBottom());
                    return;
                }
            }
            if (i11 == 0) {
                menuView.layout(i10, menuView.getTop(), menuView.getWidth() + i10, menuView.getBottom());
            } else {
                menuView.layout(i10 - menuView.getWidth(), menuView.getTop(), i10, menuView.getBottom());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aitsuki/swipe/SwipeLayout$ParallaxDesigner;", "LK1/b;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class ParallaxDesigner implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f14773a;

        @Override // K1.b
        public final void a(SwipeLayout swipeLayout, View view, View view2) {
            this.f14773a = view;
            if (view != null) {
                view.setVisibility(4);
            }
            if (view2 == null) {
                return;
            }
            view2.setVisibility(4);
        }

        @Override // K1.b
        public final void b(View menuView, int i3, int i10) {
            h.g(menuView, "menuView");
            int i11 = i10 - i3;
            menuView.setVisibility(i11 > 0 ? 0 : 4);
            int i12 = 1;
            if (menuView.equals(this.f14773a)) {
                if (i11 == 0) {
                    menuView.layout(i3 - menuView.getWidth(), menuView.getTop(), i3, menuView.getBottom());
                    return;
                }
                menuView.layout(i10 - menuView.getWidth(), menuView.getTop(), i10, menuView.getBottom());
                if (menuView instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) menuView;
                    if (viewGroup.getChildCount() > 1) {
                        float width = i11 / viewGroup.getWidth();
                        View childAt = viewGroup.getChildAt(0);
                        int width2 = viewGroup.getWidth();
                        childAt.layout(width2 - childAt.getWidth(), childAt.getTop(), width2, childAt.getBottom());
                        int childCount = viewGroup.getChildCount();
                        while (i12 < childCount) {
                            View childAt2 = viewGroup.getChildAt(i12);
                            int right = (int) (childAt.getRight() - (childAt.getWidth() * width));
                            childAt2.layout(right - childAt2.getWidth(), childAt2.getTop(), right, childAt2.getBottom());
                            i12++;
                            childAt = childAt2;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i11 == 0) {
                menuView.layout(i10, menuView.getTop(), menuView.getWidth() + i10, menuView.getBottom());
                return;
            }
            menuView.layout(i10 - menuView.getWidth(), menuView.getTop(), i10, menuView.getBottom());
            if (!(menuView instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup2 = (ViewGroup) menuView;
            if (viewGroup2.getChildCount() <= 0) {
                return;
            }
            float width3 = i11 / viewGroup2.getWidth();
            View childAt3 = viewGroup2.getChildAt(viewGroup2.getChildCount() - 1);
            int width4 = viewGroup2.getWidth() - ((int) (childAt3.getWidth() * width3));
            childAt3.layout(width4, childAt3.getTop(), childAt3.getWidth() + width4, childAt3.getBottom());
            int childCount2 = viewGroup2.getChildCount() - 2;
            if (childCount2 < 0) {
                return;
            }
            while (true) {
                int i13 = childCount2 - 1;
                View childAt4 = viewGroup2.getChildAt(childCount2);
                int left = (int) (childAt3.getLeft() - (childAt4.getWidth() * width3));
                childAt4.layout(left, childAt4.getTop(), childAt4.getWidth() + left, childAt4.getBottom());
                if (i13 < 0) {
                    return;
                }
                childAt3 = childAt4;
                childCount2 = i13;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        h.g(context, "context");
        this.f14754a = new ArrayList(1);
        this.f14756d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f14757e = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.j = new g(getContext(), this, new d(this, 0));
        this.f14764n = new ArrayList();
        this.swipeFlags = 3;
        b bVar = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f3034a);
            h.f(typedArrayObtainStyledAttributes, "context.obtainStyledAttr… R.styleable.SwipeLayout)");
            this.f14755b = typedArrayObtainStyledAttributes.getInt(2, this.f14755b);
            this.autoClose = typedArrayObtainStyledAttributes.getBoolean(0, this.autoClose);
            String string = typedArrayObtainStyledAttributes.getString(1);
            if (string != null && string.length() != 0) {
                if (x.v0(string, ".", false)) {
                    string = context.getPackageName() + ((Object) string);
                }
                try {
                    Map linkedHashMap = (Map) f14753u.get();
                    linkedHashMap = linkedHashMap == null ? new LinkedHashMap() : linkedHashMap;
                    if (((Constructor) linkedHashMap.get(string)) == null) {
                        Class<?> cls = Class.forName(string, false, context.getClassLoader());
                        if (cls == null) {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<com.aitsuki.swipe.SwipeLayout.Designer>");
                        }
                        Constructor<?> constructor = cls.getConstructor(null);
                        constructor.setAccessible(true);
                        linkedHashMap.put(string, constructor);
                        bVar = (b) constructor.newInstance(null);
                    }
                } catch (Exception e10) {
                    throw new RuntimeException("Could not inflate Designer subclass " + ((Object) string), e10);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f14768r = bVar == null ? new ClassicDesigner() : bVar;
    }

    public final void a() {
        if (this.f14762l == null) {
            this.k = 0;
            return;
        }
        View view = this.f14765o;
        if (view == null) {
            return;
        }
        this.k |= 4;
        this.j.t(view, getPaddingLeft(), view.getTop());
        invalidate();
    }

    public final void b(View menuView, float f10) {
        this.onScreen = f10;
        Iterator it = s.t0(this.f14764n).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((B) it).f10897b;
            if (!listIterator.hasPrevious()) {
                return;
            }
            ((C1545i) listIterator.previous()).getClass();
            h.g(menuView, "menuView");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015 A[PHI: r4
  0x0015: PHI (r4v6 int) = (r4v1 int), (r4v8 int) binds: [B:13:0x0028, B:7:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018 A[PHI: r4
  0x0018: PHI (r4v2 int) = (r4v1 int), (r4v8 int) binds: [B:13:0x0028, B:7:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    public final int c(int i3) {
        int i10;
        if ((i3 & 4096) <= 0) {
            return i3;
        }
        if ((i3 & 4097) == 4097) {
            i10 = i3 & (-4098);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (getLayoutDirection() == 1) {
                i3 = i10 | 2;
            } else {
                i3 = i10 | 1;
            }
        } else if ((i3 & 4098) == 4098) {
            i10 = i3 & (-4099);
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            if (getLayoutDirection() == 1) {
                i3 = i10 | 1;
            } else {
                i3 = i10 | 2;
            }
        }
        return i3 & (-4097);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams p3) {
        h.g(p3, "p");
        return (p3 instanceof c) && super.checkLayoutParams(p3);
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.j.h()) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
    }

    public final void d(boolean z10) {
        int width;
        int paddingLeft;
        View view = this.f14762l;
        if (view == null) {
            this.k = 0;
            return;
        }
        View view2 = this.f14765o;
        if (view2 == null) {
            return;
        }
        if (view.equals(this.f14766p)) {
            width = view.getWidth();
            paddingLeft = getPaddingLeft();
        } else {
            width = -view.getWidth();
            paddingLeft = getPaddingLeft();
        }
        int i3 = paddingLeft + width;
        if (z10) {
            this.k |= 2;
            this.j.t(view2, i3, view2.getTop());
            invalidate();
        } else {
            int left = i3 - view2.getLeft();
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            view2.offsetLeftAndRight(left);
            b(view, 1.0f);
            f(0);
            requestLayout();
        }
    }

    public final void e(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        g gVar = this.j;
        if (actionMasked == 0) {
            this.f14759g = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            this.f14760h = y6;
            if (!this.autoClose) {
                int i3 = this.f14759g;
                View view = this.f14765o;
                if (!(view != null ? view.equals(gVar.i(i3, y6)) : false)) {
                    return;
                }
            }
            this.f14761i = true;
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                boolean z10 = this.f14758f;
                int i10 = this.f14756d;
                if (!z10) {
                    int x = ((int) motionEvent.getX()) - this.f14759g;
                    int y10 = ((int) motionEvent.getY()) - this.f14760h;
                    boolean z11 = x < (-i10) && Math.abs(x) > Math.abs(y10);
                    boolean z12 = x > i10 && x > Math.abs(y10);
                    int iC = c(this.swipeFlags);
                    boolean z13 = (iC & 1) != 0;
                    boolean z14 = (iC & 2) != 0;
                    int i11 = this.k;
                    if ((i11 & 1) == 1 || (i11 & 2) == 2) {
                        int i12 = this.f14759g;
                        int i13 = this.f14760h;
                        View view2 = this.f14765o;
                        if (view2 == null ? false : view2.equals(gVar.i(i12, i13))) {
                            this.f14758f = true;
                        } else {
                            int i14 = this.f14759g;
                            int i15 = this.f14760h;
                            View view3 = this.f14762l;
                            if (view3 == null ? false : view3.equals(gVar.i(i14, i15))) {
                                this.f14758f = z11 || z12;
                            }
                        }
                    } else if (z12 && z14) {
                        View view4 = this.f14766p;
                        this.f14762l = view4;
                        this.f14758f = view4 != null;
                    } else if (z11 && z13) {
                        View view5 = this.f14767q;
                        this.f14762l = view5;
                        this.f14758f = view5 != null;
                    }
                    if (this.f14758f) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(0);
                        gVar.l(motionEventObtain);
                    }
                }
                if (this.f14758f) {
                    gVar.l(motionEvent);
                }
                if (!z10 && this.f14758f) {
                    requestDisallowInterceptTouchEvent(true);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                }
                int x8 = (int) (motionEvent.getX() - this.f14759g);
                int y11 = (int) (motionEvent.getY() - this.f14760h);
                if ((y11 * y11) + (x8 * x8) > i10 * i10) {
                    this.f14761i = false;
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (this.f14758f) {
                    gVar.l(motionEvent);
                    return;
                }
                return;
            }
        }
        if (this.f14758f) {
            gVar.l(motionEvent);
            this.f14758f = false;
            requestDisallowInterceptTouchEvent(false);
        }
        if (this.f14761i) {
            a();
        }
        this.f14761i = false;
    }

    public final void f(int i3) {
        if (this.f14762l == null) {
            return;
        }
        ArrayList arrayList = this.f14764n;
        Iterator it = s.t0(arrayList).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((B) it).f10897b;
            if (!listIterator.hasPrevious()) {
                break;
            } else {
                ((C1545i) listIterator.previous()).getClass();
            }
        }
        if (i3 == 0) {
            if (this.onScreen == 1.0f) {
                if ((this.k & 1) == 0) {
                    Iterator it2 = s.t0(arrayList).iterator();
                    while (true) {
                        ListIterator listIterator2 = (ListIterator) ((B) it2).f10897b;
                        if (!listIterator2.hasPrevious()) {
                            break;
                        } else {
                            ((C1545i) listIterator2.previous()).getClass();
                        }
                    }
                }
                this.k = 1;
                return;
            }
            if ((this.k & 1) == 1) {
                Iterator it3 = s.t0(arrayList).iterator();
                while (true) {
                    ListIterator listIterator3 = (ListIterator) ((B) it3).f10897b;
                    if (!listIterator3.hasPrevious()) {
                        break;
                    }
                    C1545i c1545i = (C1545i) listIterator3.previous();
                    c1545i.getClass();
                    C1546j c1546j = c1545i.f28294a;
                    if (c1546j.f28301i == c1545i.f28295b.getBindingAdapterPosition()) {
                        c1546j.f28301i = -1;
                    }
                }
            }
            this.k = 0;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new c(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p3) {
        h.g(p3, "p");
        if (!(p3 instanceof c)) {
            return new c(p3);
        }
        c cVar = (c) p3;
        c cVar2 = new c(cVar);
        cVar2.f3035a = cVar.f3035a;
        return cVar2;
    }

    public final boolean getAutoClose() {
        return this.autoClose;
    }

    /* JADX INFO: renamed from: getOnScreen$library_release, reason: from getter */
    public final float getOnScreen() {
        return this.onScreen;
    }

    public final boolean getSwipeEnable$library_release() {
        return (this.swipeFlags & 3) != 0;
    }

    public final int getSwipeFlags() {
        return this.swipeFlags;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if ((this.k & 4) == 4) {
            this.j.a();
            View view = this.f14765o;
            if (view != null) {
                setOnScreen$library_release(CropImageView.DEFAULT_ASPECT_RATIO);
                int paddingLeft = getPaddingLeft() - view.getLeft();
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                view.offsetLeftAndRight(paddingLeft);
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        h.g(ev, "ev");
        e(ev);
        return this.f14758f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        int i13;
        int i14;
        View view;
        int i15 = 0;
        if (isInEditMode()) {
            int i16 = this.f14755b;
            if (i16 == 1) {
                view = this.f14766p;
            } else if (i16 == 2) {
                view = this.f14767q;
            } else if (i16 == 3) {
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                view = getLayoutDirection() == 1 ? this.f14767q : this.f14766p;
            } else if (i16 != 4) {
                view = null;
            } else {
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                view = getLayoutDirection() == 1 ? this.f14766p : this.f14767q;
            }
            this.f14762l = view;
            d(false);
        }
        int paddingLeft = getPaddingLeft();
        int paddingRight = (i11 - i3) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = (i12 - i10) - getPaddingBottom();
        int childCount = getChildCount();
        while (i15 < childCount) {
            int i17 = i15 + 1;
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.aitsuki.swipe.SwipeLayout.LayoutParams");
                }
                int i18 = ((c) layoutParams).f3035a;
                WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                int absoluteGravity = Gravity.getAbsoluteGravity(i18, getLayoutDirection());
                int i19 = i18 & 112;
                int i20 = absoluteGravity & 7;
                if (i20 != 3) {
                    i13 = i20 != 5 ? paddingLeft : paddingRight + measuredWidth;
                } else {
                    i13 = paddingLeft - measuredWidth;
                }
                if (i19 != 16) {
                    i14 = i19 != 80 ? paddingTop : paddingBottom - measuredHeight;
                } else {
                    i14 = (((paddingBottom - paddingTop) - measuredHeight) / 2) + paddingTop;
                }
                childAt.layout(i13, i14, measuredWidth + i13, measuredHeight + i14);
            }
            i15 = i17;
        }
        View view2 = this.f14765o;
        if (view2 != null) {
            View view3 = this.f14762l;
            if (view3 != null) {
                int width = (int) (view3.getWidth() * this.onScreen);
                if (!view3.equals(this.f14766p)) {
                    width = -width;
                }
                WeakHashMap weakHashMap4 = AbstractC0872f0.f12745a;
                view2.offsetLeftAndRight(width);
            }
            View view4 = this.f14766p;
            b bVar = this.f14768r;
            if (view4 != null) {
                bVar.b(view4, paddingLeft, view2.getLeft());
            }
            View view5 = this.f14767q;
            if (view5 == null) {
                return;
            }
            bVar.b(view5, view2.getRight(), paddingRight);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        int childMeasureSpec;
        int childMeasureSpec2;
        int childCount = getChildCount();
        boolean z10 = (View.MeasureSpec.getMode(i3) == 1073741824 && View.MeasureSpec.getMode(i10) == 1073741824) ? false : true;
        ArrayList arrayList = this.f14754a;
        arrayList.clear();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int iCombineMeasuredStates = 0;
        while (i11 < childCount) {
            int i14 = i11 + 1;
            View childAt = getChildAt(i11);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.aitsuki.swipe.SwipeLayout.LayoutParams");
            }
            c cVar = (c) layoutParams;
            int i15 = cVar.f3035a;
            if (i15 == 0) {
                this.f14765o = childAt;
            }
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            int absoluteGravity = Gravity.getAbsoluteGravity(i15, childAt.getLayoutDirection()) & 7;
            if (absoluteGravity == 3) {
                this.f14766p = childAt;
            } else if (absoluteGravity == 5) {
                this.f14767q = childAt;
            }
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i3, i10);
                int measuredWidth = childAt.getMeasuredWidth();
                if (i12 < measuredWidth) {
                    i12 = measuredWidth;
                }
                int measuredHeight = childAt.getMeasuredHeight();
                if (i13 < measuredHeight) {
                    i13 = measuredHeight;
                }
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                if (z10 && (((ViewGroup.LayoutParams) cVar).width == -1 || ((ViewGroup.LayoutParams) cVar).height == -1)) {
                    arrayList.add(childAt);
                }
            }
            i11 = i14;
        }
        if (!this.f14769s) {
            this.f14768r.a(this, this.f14766p, this.f14767q);
            this.f14769s = true;
        }
        setMeasuredDimension(View.resolveSizeAndState(getPaddingRight() + getPaddingLeft() + i12, i3, iCombineMeasuredStates), View.resolveSizeAndState(getPaddingBottom() + getPaddingTop() + i13, i10, iCombineMeasuredStates << 16));
        int size = arrayList.size();
        if (size > 1) {
            int i16 = 0;
            while (i16 < size) {
                int i17 = i16 + 1;
                Object obj = arrayList.get(i16);
                h.f(obj, "matchParentChildren[i]");
                View view = (View) obj;
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (layoutParams2.width == -1) {
                    int measuredWidth2 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                    if (measuredWidth2 <= 0) {
                        measuredWidth2 = 0;
                    }
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth2, Pow2.MAX_POW2);
                } else {
                    childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft(), layoutParams2.width);
                }
                if (layoutParams2.height == -1) {
                    int measuredHeight2 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
                    if (measuredHeight2 <= 0) {
                        measuredHeight2 = 0;
                    }
                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, Pow2.MAX_POW2);
                } else {
                    childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop(), layoutParams2.height);
                }
                view.measure(childMeasureSpec, childMeasureSpec2);
                i16 = i17;
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        h.g(ev, "ev");
        e(ev);
        return true;
    }

    public final void setAutoClose(boolean z10) {
        this.autoClose = z10;
    }

    public final void setOnScreen$library_release(float f10) {
        this.onScreen = f10;
    }

    public final void setSwipeFlags(int i3) {
        View view;
        int iC = c(i3);
        if ((iC & 3) == 0) {
            a();
        } else if ((iC & 1) == 0) {
            View view2 = this.f14762l;
            if (view2 != null && view2.equals(this.f14767q)) {
                a();
            }
        } else if ((iC & 2) == 0 && (view = this.f14762l) != null && view.equals(this.f14766p)) {
            a();
        }
        this.swipeFlags = i3;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        h.f(context, "context");
        c cVar = new c(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_gravity});
        h.f(typedArrayObtainStyledAttributes, "c.obtainStyledAttributes…d.R.attr.layout_gravity))");
        cVar.f3035a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return cVar;
    }
}
