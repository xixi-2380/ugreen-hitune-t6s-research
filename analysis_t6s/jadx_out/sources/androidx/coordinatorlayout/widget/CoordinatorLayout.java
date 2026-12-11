package androidx.coordinatorlayout.widget;

import H4.c;
import P0.a;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.D;
import androidx.core.util.e;
import androidx.core.view.A;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.InterfaceC0900x;
import androidx.core.view.InterfaceC0901y;
import androidx.core.view.L0;
import androidx.core.view.U;
import androidx.core.view.W;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p026c0.b;
import p026c0.d;
import p026c0.f;
import p026c0.g;
import p026c0.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0900x, InterfaceC0901y {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f12643s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Class[] f12644t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ThreadLocal f12645u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f12646v;
    public static final e w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f12647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.e f12648b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f12649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f12650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f12653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f12654i;
    public View j;
    public f k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f12655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public L0 f12656m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f12657n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f12658o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f12659p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f12660q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final A f12661r;

    static {
        Package r3 = CoordinatorLayout.class.getPackage();
        f12643s = r3 != null ? r3.getName() : null;
        f12646v = new a(5);
        f12644t = new Class[]{Context.class, AttributeSet.class};
        f12645u = new ThreadLocal();
        w = new e(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    public static Rect a() {
        Rect rect = (Rect) w.acquire();
        return rect == null ? new Rect() : rect;
    }

    public static void f(int i3, Rect rect, Rect rect2, p026c0.e eVar, int i10, int i11) {
        int iWidth;
        int iHeight;
        int i12 = eVar.c;
        if (i12 == 0) {
            i12 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i12, i3);
        int i13 = eVar.f13953d;
        if ((i13 & 7) == 0) {
            i13 |= 8388611;
        }
        if ((i13 & 112) == 0) {
            i13 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i13, i3);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & 112;
        int i16 = absoluteGravity2 & 7;
        int i17 = absoluteGravity2 & 112;
        if (i16 != 1) {
            iWidth = i16 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i17 != 16) {
            iHeight = i17 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i14 == 1) {
            iWidth -= i10 / 2;
        } else if (i14 != 5) {
            iWidth -= i10;
        }
        if (i15 == 16) {
            iHeight -= i11 / 2;
        } else if (i15 != 80) {
            iHeight -= i11;
        }
        rect2.set(iWidth, iHeight, i10 + iWidth, i11 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static p026c0.e h(View view) {
        p026c0.e eVar = (p026c0.e) view.getLayoutParams();
        if (!eVar.f13952b) {
            if (view instanceof p026c0.a) {
                b behavior = ((p026c0.a) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                eVar.b(behavior);
                eVar.f13952b = true;
                return eVar;
            }
            p026c0.c cVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                cVar = (p026c0.c) superclass.getAnnotation(p026c0.c.class);
                if (cVar != null) {
                    break;
                }
            }
            if (cVar != null) {
                try {
                    eVar.b((b) cVar.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e10) {
                    Log.e("CoordinatorLayout", "Default behavior class " + cVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                }
            }
            eVar.f13952b = true;
        }
        return eVar;
    }

    public static void q(int i3, View view) {
        p026c0.e eVar = (p026c0.e) view.getLayoutParams();
        int i10 = eVar.f13958i;
        if (i10 != i3) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            view.offsetLeftAndRight(i3 - i10);
            eVar.f13958i = i3;
        }
    }

    public static void r(int i3, View view) {
        p026c0.e eVar = (p026c0.e) view.getLayoutParams();
        int i10 = eVar.j;
        if (i10 != i3) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            view.offsetTopAndBottom(i3 - i10);
            eVar.j = i3;
        }
    }

    public final void b(p026c0.e eVar, Rect rect, int i3, int i10) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i3) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i10) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin));
        rect.set(iMax, iMax2, i3 + iMax, i10 + iMax2);
    }

    public final void c(View view, Rect rect, boolean z10) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            e(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof p026c0.e) && super.checkLayoutParams(layoutParams);
    }

    public final List d(View view) {
        D d10 = (D) this.f12648b.c;
        int i3 = d10.c;
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < i3; i10++) {
            ArrayList arrayList2 = (ArrayList) d10.j(i10);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(d10.f(i10));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b bVar = ((p026c0.e) view.getLayoutParams()).f13951a;
        if (bVar != null) {
            bVar.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f12658o;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final void e(View view, Rect rect) {
        ThreadLocal threadLocal = h.f13966a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = h.f13966a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        h.a(this, view, matrix);
        ThreadLocal threadLocal3 = h.f13967b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int g(int i3) {
        int[] iArr = this.f12653h;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i3);
            return 0;
        }
        if (i3 >= 0 && i3 < iArr.length) {
            return iArr[i3];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i3 + " out of range for " + this);
        return 0;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new p026c0.e(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new p026c0.e(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        o();
        return Collections.unmodifiableList(this.f12647a);
    }

    public final L0 getLastWindowInsets() {
        return this.f12656m;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f12661r.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f12658o;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final boolean i(View view, int i3, int i10) {
        e eVar = w;
        Rect rectA = a();
        e(view, rectA);
        try {
            return rectA.contains(i3, i10);
        } finally {
            rectA.setEmpty();
            eVar.release(rectA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    public final void j(int i3) {
        int i10;
        Rect rect;
        int i11;
        ArrayList arrayList;
        boolean zH;
        boolean z10;
        boolean z11;
        int width;
        int i12;
        int i13;
        int i14;
        int height;
        int i15;
        int i16;
        int i17;
        p026c0.e eVar;
        int i18;
        View view;
        b bVar;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList2 = this.f12647a;
        int size = arrayList2.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        int i19 = 0;
        while (true) {
            e eVar2 = w;
            if (i19 >= size) {
                Rect rect2 = rectA3;
                rectA.setEmpty();
                eVar2.release(rectA);
                rectA2.setEmpty();
                eVar2.release(rectA2);
                rect2.setEmpty();
                eVar2.release(rect2);
                return;
            }
            View view2 = (View) arrayList2.get(i19);
            p026c0.e eVar3 = (p026c0.e) view2.getLayoutParams();
            if (i3 != 0 || view2.getVisibility() != 8) {
                int i20 = 0;
                while (i20 < i19) {
                    if (eVar3.f13959l == ((View) arrayList2.get(i20))) {
                        p026c0.e eVar4 = (p026c0.e) view2.getLayoutParams();
                        if (eVar4.k != null) {
                            Rect rectA4 = a();
                            Rect rectA5 = a();
                            p026c0.e eVar5 = eVar3;
                            Rect rectA6 = a();
                            e(eVar4.k, rectA4);
                            c(view2, rectA5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            eVar = eVar5;
                            i18 = i20;
                            layoutDirection = layoutDirection;
                            view = view3;
                            f(layoutDirection, rectA4, rectA6, eVar4, measuredWidth, measuredHeight);
                            boolean z12 = (rectA6.left == rectA5.left && rectA6.top == rectA5.top) ? false : true;
                            b(eVar4, rectA6, measuredWidth, measuredHeight);
                            int i21 = rectA6.left - rectA5.left;
                            int i22 = rectA6.top - rectA5.top;
                            if (i21 != 0) {
                                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                                view.offsetLeftAndRight(i21);
                            }
                            if (i22 != 0) {
                                WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                                view.offsetTopAndBottom(i22);
                            }
                            if (z12 && (bVar = eVar4.f13951a) != null) {
                                bVar.h(this, view, eVar4.k);
                            }
                            rectA4.setEmpty();
                            eVar2.release(rectA4);
                            rectA5.setEmpty();
                            eVar2.release(rectA5);
                            rectA6.setEmpty();
                            eVar2.release(rectA6);
                        } else {
                            eVar = eVar3;
                            i18 = i20;
                            view = view2;
                        }
                    } else {
                        eVar = eVar3;
                        i18 = i20;
                        view = view2;
                    }
                    i20 = i18 + 1;
                    eVar3 = eVar;
                    view2 = view;
                    arrayList2 = arrayList2;
                    size = size;
                    i19 = i19;
                    rectA3 = rectA3;
                }
                ArrayList arrayList3 = arrayList2;
                p026c0.e eVar6 = eVar3;
                int i23 = size;
                Rect rect3 = rectA3;
                i10 = i19;
                View view4 = view2;
                c(view4, rectA2, true);
                if (eVar6.f13956g != 0 && !rectA2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(eVar6.f13956g, layoutDirection);
                    int i24 = absoluteGravity & 112;
                    if (i24 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i24 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i25 = absoluteGravity & 7;
                    if (i25 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i25 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (eVar6.f13957h != 0 && view4.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = AbstractC0872f0.f12745a;
                    if (view4.isLaidOut() && view4.getWidth() > 0 && view4.getHeight() > 0) {
                        p026c0.e eVar7 = (p026c0.e) view4.getLayoutParams();
                        b bVar2 = eVar7.f13951a;
                        Rect rectA7 = a();
                        Rect rectA8 = a();
                        rectA8.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                        if (bVar2 == null || !bVar2.e(view4)) {
                            rectA7.set(rectA8);
                        } else if (!rectA8.contains(rectA7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA7.toShortString() + " | Bounds:" + rectA8.toShortString());
                        }
                        rectA8.setEmpty();
                        eVar2.release(rectA8);
                        if (rectA7.isEmpty()) {
                            rectA7.setEmpty();
                            eVar2.release(rectA7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(eVar7.f13957h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i16 = (rectA7.top - ((ViewGroup.MarginLayoutParams) eVar7).topMargin) - eVar7.j) >= (i17 = rectA.top)) {
                                z10 = false;
                            } else {
                                r(i17 - i16, view4);
                                z10 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectA7.bottom) - ((ViewGroup.MarginLayoutParams) eVar7).bottomMargin) + eVar7.j) < (i15 = rectA.bottom)) {
                                r(height - i15, view4);
                                z10 = true;
                            }
                            if (!z10) {
                                r(0, view4);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i13 = (rectA7.left - ((ViewGroup.MarginLayoutParams) eVar7).leftMargin) - eVar7.f13958i) >= (i14 = rectA.left)) {
                                z11 = false;
                            } else {
                                q(i14 - i13, view4);
                                z11 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - rectA7.right) - ((ViewGroup.MarginLayoutParams) eVar7).rightMargin) + eVar7.f13958i) < (i12 = rectA.right)) {
                                q(width - i12, view4);
                                z11 = true;
                            }
                            if (!z11) {
                                q(0, view4);
                            }
                            rectA7.setEmpty();
                            eVar2.release(rectA7);
                        }
                    }
                }
                if (i3 != 2) {
                    rect = rect3;
                    rect.set(((p026c0.e) view4.getLayoutParams()).f13963p);
                    if (rect.equals(rectA2)) {
                        arrayList = arrayList3;
                        i11 = i23;
                    } else {
                        ((p026c0.e) view4.getLayoutParams()).f13963p.set(rectA2);
                    }
                } else {
                    rect = rect3;
                }
                int i26 = i10 + 1;
                i11 = i23;
                while (true) {
                    arrayList = arrayList3;
                    if (i26 >= i11) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i26);
                    p026c0.e eVar8 = (p026c0.e) view5.getLayoutParams();
                    b bVar3 = eVar8.f13951a;
                    if (bVar3 != null && bVar3.f(view5, view4)) {
                        if (i3 == 0 && eVar8.f13962o) {
                            eVar8.f13962o = false;
                        } else {
                            if (i3 != 2) {
                                zH = bVar3.h(this, view5, view4);
                            } else {
                                bVar3.i(this, view4);
                                zH = true;
                            }
                            if (i3 == 1) {
                                eVar8.f13962o = zH;
                            }
                        }
                    }
                    i26++;
                    arrayList3 = arrayList;
                }
            } else {
                arrayList = arrayList2;
                i11 = size;
                rect = rectA3;
                i10 = i19;
            }
            i19 = i10 + 1;
            rectA3 = rect;
            size = i11;
            arrayList2 = arrayList;
        }
    }

    public final void k(int i3, View view) {
        int i10;
        p026c0.e eVar = (p026c0.e) view.getLayoutParams();
        View view2 = eVar.k;
        if (view2 == null && eVar.f13955f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        e eVar2 = w;
        if (view2 != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            try {
                e(view2, rectA);
                p026c0.e eVar3 = (p026c0.e) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                f(i3, rectA, rectA2, eVar3, measuredWidth, measuredHeight);
                b(eVar3, rectA2, measuredWidth, measuredHeight);
                view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
                return;
            } finally {
                rectA.setEmpty();
                eVar2.release(rectA);
                rectA2.setEmpty();
                eVar2.release(rectA2);
            }
        }
        int i11 = eVar.f13954e;
        if (i11 < 0) {
            p026c0.e eVar4 = (p026c0.e) view.getLayoutParams();
            Rect rectA3 = a();
            rectA3.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar4).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar4).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar4).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin);
            if (this.f12656m != null) {
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectA3.left = this.f12656m.b() + rectA3.left;
                    rectA3.top = this.f12656m.d() + rectA3.top;
                    rectA3.right -= this.f12656m.c();
                    rectA3.bottom -= this.f12656m.a();
                }
            }
            Rect rectA4 = a();
            int i12 = eVar4.c;
            if ((i12 & 7) == 0) {
                i12 |= 8388611;
            }
            if ((i12 & 112) == 0) {
                i12 |= 48;
            }
            Gravity.apply(i12, view.getMeasuredWidth(), view.getMeasuredHeight(), rectA3, rectA4, i3);
            view.layout(rectA4.left, rectA4.top, rectA4.right, rectA4.bottom);
            rectA3.setEmpty();
            eVar2.release(rectA3);
            rectA4.setEmpty();
            eVar2.release(rectA4);
            return;
        }
        p026c0.e eVar5 = (p026c0.e) view.getLayoutParams();
        int i13 = eVar5.c;
        if (i13 == 0) {
            i13 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i3);
        int i14 = absoluteGravity & 7;
        int i15 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i3 == 1) {
            i11 = width - i11;
        }
        int iG = g(i11) - measuredWidth2;
        if (i14 == 1) {
            iG += measuredWidth2 / 2;
        } else if (i14 == 5) {
            iG += measuredWidth2;
        }
        if (i15 != 16) {
            i10 = i15 != 80 ? 0 : measuredHeight2;
        } else {
            i10 = measuredHeight2 / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar5).leftMargin, Math.min(iG, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) eVar5).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar5).topMargin, Math.min(i10, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    public final void l(View view, int i3, int i10, int i11) {
        measureChildWithMargins(view, i3, i10, i11, 0);
    }

    public final boolean m(b bVar, View view, MotionEvent motionEvent, int i3) {
        if (i3 == 0) {
            return bVar.k(this, view, motionEvent);
        }
        if (i3 == 1) {
            return bVar.v(this, view, motionEvent);
        }
        throw new IllegalArgumentException();
    }

    public final boolean n(MotionEvent motionEvent, int i3) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.c;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        a aVar = f12646v;
        if (aVar != null) {
            Collections.sort(arrayList, aVar);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zM = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) arrayList.get(i11);
            b bVar = ((p026c0.e) view.getLayoutParams()).f13951a;
            if (zM && actionMasked != 0) {
                if (bVar != null) {
                    if (motionEventObtain == null) {
                        motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(3);
                    }
                    m(bVar, view, motionEventObtain, i3);
                }
            } else if (!zM && bVar != null && (zM = m(bVar, view, motionEvent, i3))) {
                this.f12654i = view;
                if (actionMasked != 3 && actionMasked != 1) {
                    for (int i12 = 0; i12 < i11; i12++) {
                        View view2 = (View) arrayList.get(i12);
                        b bVar2 = ((p026c0.e) view2.getLayoutParams()).f13951a;
                        if (bVar2 != null) {
                            if (motionEventObtain == null) {
                                motionEventObtain = MotionEvent.obtain(motionEvent);
                                motionEventObtain.setAction(3);
                            }
                            m(bVar2, view2, motionEventObtain, i3);
                        }
                    }
                }
            }
        }
        arrayList.clear();
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        return zM;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:38:0x0095
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:162)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final void o() {
        /*
            Method dump skipped, instruction units count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.o():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        p();
        if (this.f12655l) {
            if (this.k == null) {
                this.k = new f(this, 0);
            }
            getViewTreeObserver().addOnPreDrawListener(this.k);
        }
        if (this.f12656m == null) {
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            if (getFitsSystemWindows()) {
                U.c(this);
            }
        }
        this.f12652g = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        p();
        if (this.f12655l && this.k != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.k);
        }
        View view = this.j;
        if (view != null) {
            onStopNestedScroll(view, 0);
        }
        this.f12652g = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f12657n || this.f12658o == null) {
            return;
        }
        L0 l3 = this.f12656m;
        int iD = l3 != null ? l3.d() : 0;
        if (iD > 0) {
            this.f12658o.setBounds(0, 0, getWidth(), iD);
            this.f12658o.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            p();
        }
        boolean zN = n(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zN;
        }
        this.f12654i = null;
        p();
        return zN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        b bVar;
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f12647a;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            View view = (View) arrayList.get(i13);
            if (view.getVisibility() != 8 && ((bVar = ((p026c0.e) view.getLayoutParams()).f13951a) == null || !bVar.l(this, view, layoutDirection))) {
                k(layoutDirection, view);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x012e  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0169  */
    /* JADX WARN: Code duplicated, block: B:79:0x0188  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        boolean z10;
        int i11;
        int i12;
        int i13;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        b bVar;
        int i14;
        int i15;
        boolean z11;
        int i16;
        int i17;
        ArrayList arrayList;
        int i18;
        View view;
        int i19;
        boolean zM;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.o();
        int childCount = coordinatorLayout.getChildCount();
        int i20 = 0;
        int i21 = 0;
        loop0: while (true) {
            if (i21 >= childCount) {
                z10 = false;
                break;
            }
            View childAt = coordinatorLayout.getChildAt(i21);
            D d10 = (D) coordinatorLayout.f12648b.c;
            int i22 = d10.c;
            for (int i23 = 0; i23 < i22; i23++) {
                ArrayList arrayList2 = (ArrayList) d10.j(i23);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z10 = true;
                    break loop0;
                }
            }
            i21++;
        }
        if (z10 != coordinatorLayout.f12655l) {
            if (z10) {
                if (coordinatorLayout.f12652g) {
                    if (coordinatorLayout.k == null) {
                        coordinatorLayout.k = new f(coordinatorLayout, i20);
                    }
                    coordinatorLayout.getViewTreeObserver().addOnPreDrawListener(coordinatorLayout.k);
                }
                coordinatorLayout.f12655l = true;
            } else {
                if (coordinatorLayout.f12652g && coordinatorLayout.k != null) {
                    coordinatorLayout.getViewTreeObserver().removeOnPreDrawListener(coordinatorLayout.k);
                }
                coordinatorLayout.f12655l = false;
            }
        }
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        int layoutDirection = coordinatorLayout.getLayoutDirection();
        boolean z12 = layoutDirection == 1;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        int i24 = paddingLeft + paddingRight;
        int i25 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z13 = coordinatorLayout.f12656m != null && coordinatorLayout.getFitsSystemWindows();
        ArrayList arrayList3 = coordinatorLayout.f12647a;
        int size3 = arrayList3.size();
        int i26 = 0;
        int iCombineMeasuredStates = 0;
        while (i26 < size3) {
            View view2 = (View) arrayList3.get(i26);
            int i27 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                arrayList = arrayList3;
                i12 = size3;
                i19 = i26;
                i14 = paddingLeft;
                suggestedMinimumWidth = i27;
                z11 = false;
                i16 = paddingRight;
            } else {
                p026c0.e eVar = (p026c0.e) view2.getLayoutParams();
                int i28 = eVar.f13954e;
                if (i28 < 0 || mode == 0) {
                    i11 = suggestedMinimumHeight;
                } else {
                    int iG = coordinatorLayout.g(i28);
                    int i29 = eVar.c;
                    if (i29 == 0) {
                        i29 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i29, layoutDirection) & 7;
                    i11 = suggestedMinimumHeight;
                    if ((absoluteGravity != 3 || z12) && !(absoluteGravity == 5 && z12)) {
                        if ((absoluteGravity == 5 && !z12) || (absoluteGravity == 3 && z12)) {
                            iMax = Math.max(0, iG - paddingLeft);
                        }
                        if (z13 || view2.getFitsSystemWindows()) {
                            iMakeMeasureSpec = i3;
                            iMakeMeasureSpec2 = i10;
                        } else {
                            int iC = coordinatorLayout.f12656m.c() + coordinatorLayout.f12656m.b();
                            int iA = coordinatorLayout.f12656m.a() + coordinatorLayout.f12656m.d();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iC, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iA, mode2);
                        }
                        bVar = eVar.f13951a;
                        if (bVar != null) {
                            z11 = false;
                            i14 = paddingLeft;
                            i15 = i27;
                            i16 = paddingRight;
                            i17 = i11;
                            arrayList = arrayList3;
                            int i30 = iMakeMeasureSpec;
                            i19 = i26;
                            int i31 = iMakeMeasureSpec2;
                            zM = bVar.m(this, view2, i30, i13, i31);
                            view = view2;
                            iMakeMeasureSpec = i30;
                            i18 = i31;
                            if (zM) {
                                coordinatorLayout = this;
                            }
                            int iMax2 = Math.max(i15, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                            int iMax3 = Math.max(i17, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            suggestedMinimumWidth = iMax2;
                            suggestedMinimumHeight = iMax3;
                        } else {
                            i14 = paddingLeft;
                            i15 = i27;
                            z11 = false;
                            i16 = paddingRight;
                            i17 = i11;
                            arrayList = arrayList3;
                            i18 = iMakeMeasureSpec2;
                            view = view2;
                            i19 = i26;
                        }
                        coordinatorLayout = this;
                        coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i13, i18, 0);
                        int iMax4 = Math.max(i15, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax5 = Math.max(i17, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax4;
                        suggestedMinimumHeight = iMax5;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iG);
                    }
                    int i32 = size3;
                    i13 = iMax;
                    i12 = i32;
                    if (z13) {
                        iMakeMeasureSpec = i3;
                        iMakeMeasureSpec2 = i10;
                    } else {
                        iMakeMeasureSpec = i3;
                        iMakeMeasureSpec2 = i10;
                    }
                    bVar = eVar.f13951a;
                    if (bVar != null) {
                        z11 = false;
                        i14 = paddingLeft;
                        i15 = i27;
                        i16 = paddingRight;
                        i17 = i11;
                        arrayList = arrayList3;
                        int i33 = iMakeMeasureSpec;
                        i19 = i26;
                        int i34 = iMakeMeasureSpec2;
                        zM = bVar.m(this, view2, i33, i13, i34);
                        view = view2;
                        iMakeMeasureSpec = i33;
                        i18 = i34;
                        if (zM) {
                            coordinatorLayout = this;
                        }
                        int iMax6 = Math.max(i15, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                        int iMax7 = Math.max(i17, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        suggestedMinimumWidth = iMax6;
                        suggestedMinimumHeight = iMax7;
                    } else {
                        i14 = paddingLeft;
                        i15 = i27;
                        z11 = false;
                        i16 = paddingRight;
                        i17 = i11;
                        arrayList = arrayList3;
                        i18 = iMakeMeasureSpec2;
                        view = view2;
                        i19 = i26;
                    }
                    coordinatorLayout = this;
                    coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i13, i18, 0);
                    int iMax8 = Math.max(i15, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax9 = Math.max(i17, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax8;
                    suggestedMinimumHeight = iMax9;
                }
                i12 = size3;
                i13 = 0;
                if (z13) {
                    iMakeMeasureSpec = i3;
                    iMakeMeasureSpec2 = i10;
                } else {
                    iMakeMeasureSpec = i3;
                    iMakeMeasureSpec2 = i10;
                }
                bVar = eVar.f13951a;
                if (bVar != null) {
                    z11 = false;
                    i14 = paddingLeft;
                    i15 = i27;
                    i16 = paddingRight;
                    i17 = i11;
                    arrayList = arrayList3;
                    int i35 = iMakeMeasureSpec;
                    i19 = i26;
                    int i36 = iMakeMeasureSpec2;
                    zM = bVar.m(this, view2, i35, i13, i36);
                    view = view2;
                    iMakeMeasureSpec = i35;
                    i18 = i36;
                    if (zM) {
                        coordinatorLayout = this;
                    }
                    int iMax10 = Math.max(i15, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                    int iMax11 = Math.max(i17, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    suggestedMinimumWidth = iMax10;
                    suggestedMinimumHeight = iMax11;
                } else {
                    i14 = paddingLeft;
                    i15 = i27;
                    z11 = false;
                    i16 = paddingRight;
                    i17 = i11;
                    arrayList = arrayList3;
                    i18 = iMakeMeasureSpec2;
                    view = view2;
                    i19 = i26;
                }
                coordinatorLayout = this;
                coordinatorLayout.measureChildWithMargins(view, iMakeMeasureSpec, i13, i18, 0);
                int iMax12 = Math.max(i15, view.getMeasuredWidth() + i24 + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
                int iMax13 = Math.max(i17, view.getMeasuredHeight() + i25 + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                suggestedMinimumWidth = iMax12;
                suggestedMinimumHeight = iMax13;
            }
            i26 = i19 + 1;
            paddingLeft = i14;
            paddingRight = i16;
            size3 = i12;
            arrayList3 = arrayList;
        }
        int i37 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i3, (-16777216) & i37), View.resolveSizeAndState(suggestedMinimumHeight, i10, i37 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                p026c0.e eVar = (p026c0.e) childAt.getLayoutParams();
                if (eVar.a(0)) {
                    b bVar = eVar.f13951a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        b bVar;
        int childCount = getChildCount();
        boolean zN = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                p026c0.e eVar = (p026c0.e) childAt.getLayoutParams();
                if (eVar.a(0) && (bVar = eVar.f13951a) != null) {
                    zN |= bVar.n(view);
                }
            }
        }
        return zN;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i3, int i10, int[] iArr) {
        onNestedPreScroll(view, i3, i10, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12) {
        onNestedScroll(view, i3, i10, i11, i12, 0);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedScrollAccepted(View view, View view2, int i3, int i10) {
        A a2 = this.f12661r;
        if (i10 == 1) {
            a2.f12686b = i3;
        } else {
            a2.f12685a = i3;
        }
        this.j = view2;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            ((p026c0.e) getChildAt(i11).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.f37714a);
        SparseArray sparseArray = gVar.c;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id2 = childAt.getId();
            b bVar = h(childAt).f13951a;
            if (id2 != -1 && bVar != null && (parcelable2 = (Parcelable) sparseArray.get(id2)) != null) {
                bVar.r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableS;
        g gVar = new g(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id2 = childAt.getId();
            b bVar = ((p026c0.e) childAt.getLayoutParams()).f13951a;
            if (id2 != -1 && bVar != null && (parcelableS = bVar.s(childAt)) != null) {
                sparseArray.append(id2, parcelableS);
            }
        }
        gVar.c = sparseArray;
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i3) {
        return onStartNestedScroll(view, view2, i3, 0);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public void onStopNestedScroll(View view, int i3) {
        A a2 = this.f12661r;
        if (i3 == 1) {
            a2.f12686b = 0;
        } else {
            a2.f12685a = 0;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            p026c0.e eVar = (p026c0.e) childAt.getLayoutParams();
            if (eVar.a(i3)) {
                b bVar = eVar.f13951a;
                if (bVar != null) {
                    bVar.u(this, childAt, view, i3);
                }
                if (i3 == 0) {
                    eVar.f13960m = false;
                } else if (i3 == 1) {
                    eVar.f13961n = false;
                }
                eVar.f13962o = false;
            }
        }
        this.j = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zN;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f12654i;
        boolean z10 = false;
        if (view != null) {
            b bVar = ((p026c0.e) view.getLayoutParams()).f13951a;
            zN = bVar != null ? bVar.v(this, this.f12654i, motionEvent) : false;
        } else {
            zN = n(motionEvent, 1);
            if (actionMasked != 0 && zN) {
                z10 = true;
            }
        }
        if (this.f12654i == null || actionMasked == 3) {
            zN |= super.onTouchEvent(motionEvent);
        } else if (z10) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(3);
            super.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zN;
        }
        this.f12654i = null;
        p();
        return zN;
    }

    public final void p() {
        View view = this.f12654i;
        if (view != null) {
            b bVar = ((p026c0.e) view.getLayoutParams()).f13951a;
            if (bVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
                bVar.v(this, this.f12654i, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.f12654i = null;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((p026c0.e) getChildAt(i3).getLayoutParams()).getClass();
        }
        this.f12651f = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        b bVar = ((p026c0.e) view.getLayoutParams()).f13951a;
        if (bVar == null || !bVar.q(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f12651f) {
            return;
        }
        if (this.f12654i == null) {
            int childCount = getChildCount();
            MotionEvent motionEventObtain = null;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                b bVar = ((p026c0.e) childAt.getLayoutParams()).f13951a;
                if (bVar != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
                    }
                    bVar.k(this, childAt, motionEventObtain);
                }
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
        p();
        this.f12651f = true;
    }

    public final void s() {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (!getFitsSystemWindows()) {
            W.m(this, null);
            return;
        }
        if (this.f12660q == null) {
            this.f12660q = new c(this, 3);
        }
        W.m(this, this.f12660q);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        s();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f12659p = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f12658o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f12658o = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f12658o.setState(getDrawableState());
                }
                Drawable drawable3 = this.f12658o;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f12658o.setVisible(getVisibility() == 0, false);
                this.f12658o.setCallback(this);
            }
            WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i3) {
        setStatusBarBackground(new ColorDrawable(i3));
    }

    public void setStatusBarBackgroundResource(int i3) {
        setStatusBarBackground(i3 != 0 ? getContext().getDrawable(i3) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z10 = i3 == 0;
        Drawable drawable = this.f12658o;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f12658o.setVisible(z10, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f12658o;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i3) {
        Context context2;
        CoordinatorLayout coordinatorLayout;
        super(context, attributeSet, i3);
        this.f12647a = new ArrayList();
        this.f12648b = new D1.e(9);
        this.c = new ArrayList();
        this.f12649d = new int[2];
        this.f12650e = new int[2];
        this.f12661r = new A();
        int[] iArr = p014b0.a.f13787a;
        TypedArray typedArrayObtainStyledAttributes = i3 == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.Widget_Support_CoordinatorLayout) : context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        if (i3 == 0) {
            coordinatorLayout = this;
            context2 = context;
            AbstractC0872f0.n(coordinatorLayout, context2, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            context2 = context;
            coordinatorLayout = this;
            AbstractC0872f0.n(coordinatorLayout, context2, iArr, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f12653h = intArray;
            float f10 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i10 = 0; i10 < length; i10++) {
                int[] iArr2 = coordinatorLayout.f12653h;
                iArr2[i10] = (int) (iArr2[i10] * f10);
            }
        }
        coordinatorLayout.f12658o = typedArrayObtainStyledAttributes.getDrawable(1);
        typedArrayObtainStyledAttributes.recycle();
        s();
        super.setOnHierarchyChangeListener(new d(this));
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof p026c0.e) {
            return new p026c0.e((p026c0.e) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new p026c0.e((ViewGroup.MarginLayoutParams) layoutParams) : new p026c0.e(layoutParams);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public void onNestedPreScroll(View view, int i3, int i10, int[] iArr, int i11) {
        b bVar;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                p026c0.e eVar = (p026c0.e) childAt.getLayoutParams();
                if (eVar.a(i11) && (bVar = eVar.f13951a) != null) {
                    int[] iArr2 = this.f12649d;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.o(this, childAt, view, i3, i10, iArr2, i11);
                    iMax = i3 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i10 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            j(1);
        }
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i3, i10, i11, i12, 0, this.f12650e);
    }

    @Override // androidx.core.view.InterfaceC0900x
    public boolean onStartNestedScroll(View view, View view2, int i3, int i10) {
        View view3;
        int i11;
        int i12;
        int childCount = getChildCount();
        int i13 = 0;
        boolean z10 = false;
        while (i13 < childCount) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() == 8) {
                view3 = view;
                i11 = i3;
                i12 = i10;
            } else {
                p026c0.e eVar = (p026c0.e) childAt.getLayoutParams();
                b bVar = eVar.f13951a;
                if (bVar != null) {
                    view3 = view;
                    i11 = i3;
                    i12 = i10;
                    boolean zT = bVar.t(this, childAt, view3, i11, i12);
                    z10 |= zT;
                    if (i12 == 0) {
                        eVar.f13960m = zT;
                    } else if (i12 == 1) {
                        eVar.f13961n = zT;
                    }
                } else {
                    view3 = view;
                    i11 = i3;
                    i12 = i10;
                    if (i12 == 0) {
                        eVar.f13960m = false;
                    } else if (i12 == 1) {
                        eVar.f13961n = false;
                    }
                }
            }
            i13++;
            view = view3;
            i3 = i11;
            i10 = i12;
        }
        return z10;
    }

    @Override // androidx.core.view.InterfaceC0901y
    public void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13, int[] iArr) {
        b bVar;
        int childCount = getChildCount();
        int iMin = 0;
        int iMin2 = 0;
        boolean z10 = false;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                p026c0.e eVar = (p026c0.e) childAt.getLayoutParams();
                if (eVar.a(i13) && (bVar = eVar.f13951a) != null) {
                    int[] iArr2 = this.f12649d;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    bVar.p(this, childAt, i10, i11, i12, iArr2);
                    if (i11 > 0) {
                        iMin = Math.max(iMin, iArr2[0]);
                    } else {
                        iMin = Math.min(iMin, iArr2[0]);
                    }
                    if (i12 > 0) {
                        iMin2 = Math.max(iMin2, iArr2[1]);
                    } else {
                        iMin2 = Math.min(iMin2, iArr2[1]);
                    }
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMin;
        iArr[1] = iArr[1] + iMin2;
        if (z10) {
            j(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i3) {
        onNestedScrollAccepted(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }
}
