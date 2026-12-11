package G7;

import android.R;
import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import androidx.compose.runtime.snapshots.B;
import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.scroll.ReactHorizontalScrollView;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.view.ReactViewGroup;
import com.swmansion.gesturehandler.core.PointerEventsConfig;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final PointF f2191l = new PointF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float[] f2192m = new float[2];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Matrix f2193n = new Matrix();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final float[] f2194o = new float[2];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final A4.f f2195p = new A4.f(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H7.l f2196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H7.i f2197b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f2198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f2199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f2200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f2201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2203i;
    public boolean j;
    public int k;

    public g(H7.l lVar, H7.i handlerRegistry, com.facebook.imagepipeline.cache.g gVar) {
        kotlin.jvm.internal.h.g(handlerRegistry, "handlerRegistry");
        this.f2196a = lVar;
        this.f2197b = handlerRegistry;
        this.f2198d = new ArrayList();
        this.f2199e = new ArrayList();
        this.f2200f = new ArrayList();
        this.f2201g = new HashSet();
    }

    public final void a() {
        ArrayList arrayList = this.f2199e;
        for (e eVar : kotlin.collections.s.e1(arrayList)) {
            if (!eVar.f2167H) {
                arrayList.remove(eVar);
                this.f2201g.remove(Integer.valueOf(eVar.f2171d));
            }
        }
    }

    public final void b() {
        ArrayList arrayList = this.f2198d;
        Iterator it = kotlin.collections.s.t0(arrayList).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((B) it).f10897b;
            if (!listIterator.hasPrevious()) {
                kotlin.collections.y.o0(new F7.c(1), arrayList);
                this.j = false;
                return;
            }
            e eVar = (e) listIterator.previous();
            if (p206q2.a.g(eVar.f2173f) && !eVar.f2167H) {
                eVar.f2172e = null;
                eVar.f2160A = null;
                Arrays.fill(eVar.f2169a, -1);
                eVar.f2170b = 0;
                eVar.f2180o = 0;
                d[] dVarArr = eVar.f2181p;
                kotlin.collections.p.p0(0, dVarArr.length, null, dVarArr);
                eVar.f2179n = 0;
                eVar.y();
                eVar.f2166G = false;
                eVar.f2167H = false;
                eVar.f2165F = Integer.MAX_VALUE;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    public final boolean c(ViewGroup viewGroup, float[] fArr, int i3, MotionEvent motionEvent) {
        View childAt;
        boolean z10;
        boolean zB;
        for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            if (viewGroup instanceof ReactViewGroup) {
                childAt = viewGroup.getChildAt(((ReactViewGroup) viewGroup).getZIndexMappedChildIndex(childCount));
                kotlin.jvm.internal.h.d(childAt);
            } else {
                childAt = viewGroup.getChildAt(childCount);
                kotlin.jvm.internal.h.d(childAt);
            }
            if (childAt.getVisibility() == 0 && childAt.getAlpha() >= this.c) {
                float f10 = fArr[0];
                float f11 = fArr[1];
                float scrollX = (f10 + viewGroup.getScrollX()) - childAt.getLeft();
                float scrollY = (f11 + viewGroup.getScrollY()) - childAt.getTop();
                Matrix matrix = childAt.getMatrix();
                if (!matrix.isIdentity()) {
                    float[] fArr2 = f2192m;
                    fArr2[0] = scrollX;
                    fArr2[1] = scrollY;
                    Matrix matrix2 = f2193n;
                    matrix.invert(matrix2);
                    matrix2.mapPoints(fArr2);
                    scrollX = fArr2[0];
                    scrollY = fArr2[1];
                }
                PointF pointF = f2191l;
                pointF.set(scrollX, scrollY);
                float f12 = fArr[0];
                float f13 = fArr[1];
                fArr[0] = pointF.x;
                fArr[1] = pointF.y;
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) childAt;
                    if (viewGroup2.getClipChildren()) {
                        zB = true;
                    } else if (!(viewGroup2 instanceof ReactScrollView)) {
                        if (viewGroup2 instanceof ReactHorizontalScrollView) {
                            if (!kotlin.jvm.internal.h.b(((ReactHorizontalScrollView) viewGroup2).getOverflow(), "visible")) {
                                zB = true;
                            }
                        } else if (viewGroup2 instanceof ReactViewGroup) {
                            zB = kotlin.jvm.internal.h.b(((ReactViewGroup) viewGroup2).getOverflow(), ViewProps.HIDDEN);
                        }
                        zB = false;
                    } else if (kotlin.jvm.internal.h.b(((ReactScrollView) viewGroup2).getOverflow(), "visible")) {
                        zB = false;
                    } else {
                        zB = true;
                    }
                    if (zB) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = true;
                }
                boolean zH = (!z10 || p206q2.a.o(fArr[0], fArr[1], childAt)) ? h(childAt, fArr, i3, motionEvent) : false;
                fArr[0] = f12;
                fArr[1] = f13;
                if (zH) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void d(e eVar, View view) {
        ArrayList arrayList = this.f2198d;
        if (arrayList.contains(eVar)) {
            return;
        }
        arrayList.add(eVar);
        eVar.f2166G = false;
        eVar.f2167H = false;
        eVar.f2165F = Integer.MAX_VALUE;
        int[] iArr = eVar.c;
        if (eVar.f2172e != null || eVar.f2160A != null) {
            throw new IllegalStateException("Already prepared or hasn't been reset");
        }
        Arrays.fill(eVar.f2169a, -1);
        eVar.f2170b = 0;
        eVar.f2173f = 0;
        eVar.f2172e = view;
        eVar.f2160A = this;
        Activity activityN = e.n(view.getContext());
        View viewFindViewById = activityN != null ? activityN.findViewById(R.id.content) : null;
        if (viewFindViewById != null) {
            viewFindViewById.getLocationOnScreen(iArr);
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        eVar.x();
    }

    public final boolean e(View view, float[] fArr, int i3, MotionEvent motionEvent) {
        boolean z10;
        ArrayList arrayListE = this.f2197b.e(view);
        if (arrayListE != null) {
            synchronized (arrayListE) {
                Iterator it = arrayListE.iterator();
                kotlin.jvm.internal.h.f(it, "iterator(...)");
                z10 = false;
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    if (eVar.j && eVar.r(fArr[0], fArr[1], view)) {
                        int action = motionEvent.getAction();
                        if ((eVar instanceof h) || (eVar instanceof H7.j) || !kotlin.collections.t.b0(10, 9, 7).contains(Integer.valueOf(action))) {
                            d(eVar, view);
                            eVar.H(i3);
                            z10 = true;
                        }
                    }
                }
            }
        } else {
            z10 = false;
        }
        float width = view.getWidth();
        float f10 = fArr[0];
        if (CropImageView.DEFAULT_ASPECT_RATIO <= f10 && f10 <= width) {
            float height = view.getHeight();
            float f11 = fArr[1];
            if (CropImageView.DEFAULT_ASPECT_RATIO <= f11 && f11 <= height) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    Matrix matrix = view.getMatrix();
                    float[] fArr2 = f2192m;
                    fArr2[0] = 0.0f;
                    fArr2[1] = 0.0f;
                    matrix.mapPoints(fArr2);
                    float left = fArr2[0] + view.getLeft();
                    float top = fArr2[1] + view.getTop();
                    if (left < CropImageView.DEFAULT_ASPECT_RATIO || left + view.getWidth() > viewGroup.getWidth() || top < CropImageView.DEFAULT_ASPECT_RATIO || top + view.getHeight() > viewGroup.getHeight()) {
                        boolean z11 = false;
                        for (ViewParent parent2 = view.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                            if (parent2 instanceof ViewGroup) {
                                ViewGroup viewGroup2 = (ViewGroup) parent2;
                                ArrayList arrayListE2 = this.f2197b.e((View) parent2);
                                if (arrayListE2 != null) {
                                    synchronized (arrayListE2) {
                                        Iterator it2 = arrayListE2.iterator();
                                        kotlin.jvm.internal.h.f(it2, "iterator(...)");
                                        while (it2.hasNext()) {
                                            e eVar2 = (e) it2.next();
                                            if (eVar2.j && eVar2.r(fArr[0], fArr[1], view)) {
                                                d(eVar2, viewGroup2);
                                                eVar2.H(i3);
                                                z11 = true;
                                            }
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        if (z11) {
                            return true;
                        }
                    }
                }
            }
        }
        return z10;
    }

    public final void f(View view, MotionEvent motionEvent) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!kotlin.jvm.internal.h.b(viewGroup, this.f2196a)) {
            f(viewGroup, motionEvent);
        }
        if (viewGroup != null) {
            motionEvent.setLocation((motionEvent.getX() + viewGroup.getScrollX()) - view.getLeft(), (motionEvent.getY() + viewGroup.getScrollY()) - view.getTop());
        }
        if (view.getMatrix().isIdentity()) {
            return;
        }
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = f2193n;
        matrix.invert(matrix2);
        motionEvent.transform(matrix2);
    }

    public final void g(View view, PointF pointF) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (!kotlin.jvm.internal.h.b(viewGroup, this.f2196a)) {
            g(viewGroup, pointF);
        }
        if (viewGroup != null) {
            pointF.x += viewGroup.getScrollX() - view.getLeft();
            pointF.y += viewGroup.getScrollY() - view.getTop();
        }
        if (view.getMatrix().isIdentity()) {
            return;
        }
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = f2193n;
        matrix.invert(matrix2);
        float f10 = pointF.x;
        float[] fArr = f2194o;
        fArr[0] = f10;
        fArr[1] = pointF.y;
        matrix2.mapPoints(fArr);
        pointF.x = fArr[0];
        pointF.y = fArr[1];
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0030 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0032 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0034 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h(View view, float[] fArr, int i3, MotionEvent motionEvent) {
        int i10;
        PointerEventsConfig pointerEventsConfig;
        PointerEvents pointerEvents = view instanceof ReactPointerEventsView ? ((ReactPointerEventsView) view).getPointerEvents() : PointerEvents.AUTO;
        if (view.isEnabled()) {
            i10 = H7.p.f2506a[pointerEvents.ordinal()];
            if (i10 != 1) {
                pointerEventsConfig = PointerEventsConfig.BOX_ONLY;
            } else if (i10 != 2) {
                pointerEventsConfig = PointerEventsConfig.BOX_NONE;
            } else if (i10 != 3) {
                pointerEventsConfig = PointerEventsConfig.NONE;
            } else {
                if (i10 == 4) {
                    throw new NoWhenBranchMatchedException();
                }
                pointerEventsConfig = PointerEventsConfig.AUTO;
            }
        } else if (pointerEvents == PointerEvents.AUTO) {
            pointerEventsConfig = PointerEventsConfig.BOX_NONE;
        } else if (pointerEvents == PointerEvents.BOX_ONLY) {
            pointerEventsConfig = PointerEventsConfig.NONE;
        } else {
            i10 = H7.p.f2506a[pointerEvents.ordinal()];
            if (i10 != 1) {
                pointerEventsConfig = PointerEventsConfig.BOX_ONLY;
            } else if (i10 != 2) {
                pointerEventsConfig = PointerEventsConfig.BOX_NONE;
            } else if (i10 != 3) {
                pointerEventsConfig = PointerEventsConfig.NONE;
            } else {
                if (i10 == 4) {
                    throw new NoWhenBranchMatchedException();
                }
                pointerEventsConfig = PointerEventsConfig.AUTO;
            }
        }
        int i11 = f.f2190a[pointerEventsConfig.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    boolean z10 = view instanceof ViewGroup;
                    boolean zC = z10 ? c((ViewGroup) view, fArr, i3, motionEvent) : false;
                    if (e(view, fArr, i3, motionEvent) || zC || ((!z10 || view.getBackground() != null) && p206q2.a.o(fArr[0], fArr[1], view))) {
                        return true;
                    }
                } else {
                    if (view instanceof ViewGroup) {
                        boolean zC2 = c((ViewGroup) view, fArr, i3, motionEvent);
                        if (zC2) {
                            e(view, fArr, i3, motionEvent);
                        }
                        return zC2;
                    }
                    if (view instanceof EditText) {
                        return e(view, fArr, i3, motionEvent);
                    }
                }
            } else if (e(view, fArr, i3, motionEvent) || ((!(view instanceof ViewGroup) || view.getBackground() != null) && p206q2.a.o(fArr[0], fArr[1], view))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0096 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0035 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0031  */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x011b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0138  */
    /* JADX WARN: Code duplicated, block: B:86:0x013d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0106 A[EDGE_INSN: B:90:0x0106->B:72:0x0106 BREAK  A[LOOP:0: B:67:0x00e9->B:92:0x00e9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x012a A[EDGE_INSN: B:95:0x012a->B:78:0x012a BREAK  A[LOOP:1: B:73:0x010e->B:97:0x010e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x006d, code lost:
    
        r5 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(G7.e r10) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G7.g.i(G7.e):void");
    }
}
