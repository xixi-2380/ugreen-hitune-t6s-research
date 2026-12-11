package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Set f13303l = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13305b;
    public int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View[] f13306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseIntArray f13307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SparseIntArray f13308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S1.c f13309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f13310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13311i;
    public int j;
    public int k;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i10) {
        super(context, attributeSet, i3, i10);
        this.f13304a = false;
        this.f13305b = -1;
        this.f13307e = new SparseIntArray();
        this.f13308f = new SparseIntArray();
        this.f13309g = new D(3, false);
        this.f13310h = new Rect();
        this.f13311i = -1;
        this.j = -1;
        this.k = -1;
        C(AbstractC1004s0.getProperties(context, attributeSet, i3, i10).f13526b);
    }

    public final int A(int i3, A0 a2, I0 i10) {
        if (!i10.f13318g) {
            return this.f13309g.l(i3);
        }
        int i11 = this.f13307e.get(i3, -1);
        if (i11 != -1) {
            return i11;
        }
        int iB = a2.b(i3);
        if (iB != -1) {
            return this.f13309g.l(iB);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 1;
    }

    public final void B(View view, int i3, boolean z10) {
        int childMeasureSpec;
        int childMeasureSpec2;
        E e10 = (E) view.getLayoutParams();
        Rect rect = e10.f13537b;
        int i10 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) e10).topMargin + ((ViewGroup.MarginLayoutParams) e10).bottomMargin;
        int i11 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) e10).leftMargin + ((ViewGroup.MarginLayoutParams) e10).rightMargin;
        int iX = x(e10.f13281e, e10.f13282f);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = AbstractC1004s0.getChildMeasureSpec(iX, i3, i11, ((ViewGroup.MarginLayoutParams) e10).width, false);
            childMeasureSpec = AbstractC1004s0.getChildMeasureSpec(this.mOrientationHelper.l(), getHeightMode(), i10, ((ViewGroup.MarginLayoutParams) e10).height, true);
        } else {
            int childMeasureSpec3 = AbstractC1004s0.getChildMeasureSpec(iX, i3, i10, ((ViewGroup.MarginLayoutParams) e10).height, false);
            int childMeasureSpec4 = AbstractC1004s0.getChildMeasureSpec(this.mOrientationHelper.l(), getWidthMode(), i11, ((ViewGroup.MarginLayoutParams) e10).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        C1006t0 c1006t0 = (C1006t0) view.getLayoutParams();
        if (z10 ? shouldReMeasureChild(view, childMeasureSpec2, childMeasureSpec, c1006t0) : shouldMeasureChild(view, childMeasureSpec2, childMeasureSpec, c1006t0)) {
            view.measure(childMeasureSpec2, childMeasureSpec);
        }
    }

    public final void C(int i3) {
        if (i3 == this.f13305b) {
            return;
        }
        this.f13304a = true;
        if (i3 < 1) {
            throw new IllegalArgumentException(p167n.B.b(i3, "Span count should be at least 1. Provided "));
        }
        this.f13305b = i3;
        this.f13309g.n();
        requestLayout();
    }

    public final void D() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        r(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final boolean checkLayoutParams(C1006t0 c1006t0) {
        return c1006t0 instanceof E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void collectPrefetchPositionsForLayoutState(I0 i3, Q q3, InterfaceC1001q0 interfaceC1001q0) {
        int i10;
        int iL = this.f13305b;
        for (int i11 = 0; i11 < this.f13305b && (i10 = q3.f13379d) >= 0 && i10 < i3.b() && iL > 0; i11++) {
            int i12 = q3.f13379d;
            ((A) interfaceC1001q0).a(i12, Math.max(0, q3.f13382g));
            iL -= this.f13309g.l(i12);
            q3.f13379d += q3.f13380e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View findReferenceChild(A0 a2, I0 i3, boolean z10, boolean z11) {
        int i10;
        int childCount;
        int childCount2 = getChildCount();
        int i11 = 1;
        if (z11) {
            childCount = getChildCount() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = childCount2;
            childCount = 0;
        }
        int iB = i3.b();
        ensureLayoutState();
        int iK = this.mOrientationHelper.k();
        int iG = this.mOrientationHelper.g();
        View view = null;
        View view2 = null;
        while (childCount != i10) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < iB && z(position, a2, i3) == 0) {
                if (((C1006t0) childAt.getLayoutParams()).f13536a.isRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.e(childAt) < iG && this.mOrientationHelper.b(childAt) >= iK) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i11;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final C1006t0 generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new E(-2, -1) : new E(-1, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final C1006t0 generateLayoutParams(Context context, AttributeSet attributeSet) {
        E e10 = new E(context, attributeSet);
        e10.f13281e = -1;
        e10.f13282f = 0;
        return e10;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int getColumnCountForAccessibility(A0 a2, I0 i3) {
        if (this.mOrientation == 1) {
            return Math.min(this.f13305b, getItemCount());
        }
        if (i3.b() < 1) {
            return 0;
        }
        return y(i3.b() - 1, a2, i3) + 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final int getRowCountForAccessibility(A0 a2, I0 i3) {
        if (this.mOrientation == 0) {
            return Math.min(this.f13305b, getItemCount());
        }
        if (i3.b() < 1) {
            return 0;
        }
        return y(i3.b() - 1, a2, i3) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void layoutChunk(A0 a2, I0 i3, Q q3, P p3) {
        int i10;
        int i11;
        int i12;
        int iD;
        int paddingLeft;
        int paddingTop;
        int iD2;
        int childMeasureSpec;
        int childMeasureSpec2;
        boolean z10;
        int i13;
        View viewB;
        int iJ = this.mOrientationHelper.j();
        boolean z11 = iJ != 1073741824;
        int i14 = getChildCount() > 0 ? this.c[this.f13305b] : 0;
        if (z11) {
            D();
        }
        boolean z12 = q3.f13380e == 1;
        int iZ = this.f13305b;
        if (!z12) {
            iZ = z(q3.f13379d, a2, i3) + A(q3.f13379d, a2, i3);
        }
        int i15 = 0;
        while (i15 < this.f13305b && (i13 = q3.f13379d) >= 0 && i13 < i3.b() && iZ > 0) {
            int i16 = q3.f13379d;
            int iA = A(i16, a2, i3);
            if (iA > this.f13305b) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.o.p(androidx.media3.common.d.l(i16, iA, "Item at position ", " requires ", " spans but GridLayoutManager has only "), this.f13305b, " spans."));
            }
            iZ -= iA;
            if (iZ < 0 || (viewB = q3.b(a2)) == null) {
                break;
            }
            this.f13306d[i15] = viewB;
            i15++;
        }
        if (i15 == 0) {
            p3.f13373b = true;
            return;
        }
        if (z12) {
            i12 = 1;
            i11 = i15;
            i10 = 0;
        } else {
            i10 = i15 - 1;
            i11 = -1;
            i12 = -1;
        }
        int i17 = 0;
        while (i10 != i11) {
            View view = this.f13306d[i10];
            E e10 = (E) view.getLayoutParams();
            int iA2 = A(getPosition(view), a2, i3);
            e10.f13282f = iA2;
            e10.f13281e = i17;
            i17 += iA2;
            i10 += i12;
        }
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        int i18 = 0;
        for (int i19 = 0; i19 < i15; i19++) {
            View view2 = this.f13306d[i19];
            if (q3.k != null) {
                z10 = false;
                if (z12) {
                    addDisappearingView(view2);
                } else {
                    addDisappearingView(view2, 0);
                }
            } else if (z12) {
                addView(view2);
                z10 = false;
            } else {
                z10 = false;
                addView(view2, 0);
            }
            calculateItemDecorationsForChild(view2, this.f13310h);
            B(view2, iJ, z10);
            int iC = this.mOrientationHelper.c(view2);
            if (iC > i18) {
                i18 = iC;
            }
            float fD = (this.mOrientationHelper.d(view2) * 1.0f) / ((E) view2.getLayoutParams()).f13282f;
            if (fD > f10) {
                f10 = fD;
            }
        }
        if (z11) {
            r(Math.max(Math.round(f10 * this.f13305b), i14));
            i18 = 0;
            for (int i20 = 0; i20 < i15; i20++) {
                View view3 = this.f13306d[i20];
                B(view3, Pow2.MAX_POW2, true);
                int iC2 = this.mOrientationHelper.c(view3);
                if (iC2 > i18) {
                    i18 = iC2;
                }
            }
        }
        for (int i21 = 0; i21 < i15; i21++) {
            View view4 = this.f13306d[i21];
            if (this.mOrientationHelper.c(view4) != i18) {
                E e11 = (E) view4.getLayoutParams();
                Rect rect = e11.f13537b;
                int i22 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) e11).topMargin + ((ViewGroup.MarginLayoutParams) e11).bottomMargin;
                int i23 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) e11).leftMargin + ((ViewGroup.MarginLayoutParams) e11).rightMargin;
                int iX = x(e11.f13281e, e11.f13282f);
                if (this.mOrientation == 1) {
                    childMeasureSpec2 = AbstractC1004s0.getChildMeasureSpec(iX, Pow2.MAX_POW2, i23, ((ViewGroup.MarginLayoutParams) e11).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - i22, Pow2.MAX_POW2);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18 - i23, Pow2.MAX_POW2);
                    childMeasureSpec = AbstractC1004s0.getChildMeasureSpec(iX, Pow2.MAX_POW2, i22, ((ViewGroup.MarginLayoutParams) e11).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                if (shouldReMeasureChild(view4, childMeasureSpec2, childMeasureSpec, (C1006t0) view4.getLayoutParams())) {
                    view4.measure(childMeasureSpec2, childMeasureSpec);
                }
            }
        }
        p3.f13372a = i18;
        if (this.mOrientation != 1) {
            if (q3.f13381f == -1) {
                int i24 = q3.f13378b;
                paddingLeft = i24 - i18;
                iD = i24;
            } else {
                int i25 = q3.f13378b;
                iD = i25 + i18;
                paddingLeft = i25;
            }
            paddingTop = 0;
            iD2 = 0;
        } else if (q3.f13381f == -1) {
            iD2 = q3.f13378b;
            paddingTop = iD2 - i18;
            paddingLeft = 0;
            iD = 0;
        } else {
            int i26 = q3.f13378b;
            paddingTop = i26;
            iD = 0;
            iD2 = i26 + i18;
            paddingLeft = 0;
        }
        for (int i27 = 0; i27 < i15; i27++) {
            View view5 = this.f13306d[i27];
            E e12 = (E) view5.getLayoutParams();
            if (this.mOrientation != 1) {
                paddingTop = getPaddingTop() + this.c[e12.f13281e];
                iD2 = this.mOrientationHelper.d(view5) + paddingTop;
            } else if (isLayoutRTL()) {
                iD = this.c[this.f13305b - e12.f13281e] + getPaddingLeft();
                paddingLeft = iD - this.mOrientationHelper.d(view5);
            } else {
                paddingLeft = getPaddingLeft() + this.c[e12.f13281e];
                iD = this.mOrientationHelper.d(view5) + paddingLeft;
            }
            int i28 = iD;
            int i29 = paddingLeft;
            int i30 = iD2;
            layoutDecoratedWithMargins(view5, i29, paddingTop, i28, i30);
            paddingLeft = i29;
            iD = i28;
            iD2 = i30;
            if (e12.f13536a.isRemoved() || e12.f13536a.isUpdated()) {
                p3.c = true;
            }
            p3.f13374d = view5.hasFocusable() | p3.f13374d;
        }
        Arrays.fill(this.f13306d, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void onAnchorReady(A0 a2, I0 i3, O o3, int i10) {
        super.onAnchorReady(a2, i3, o3, i10);
        D();
        if (i3.b() > 0 && !i3.f13318g) {
            boolean z10 = i10 == 1;
            int iZ = z(o3.f13367b, a2, i3);
            if (z10) {
                while (iZ > 0) {
                    int i11 = o3.f13367b;
                    if (i11 <= 0) {
                        break;
                    }
                    int i12 = i11 - 1;
                    o3.f13367b = i12;
                    iZ = z(i12, a2, i3);
                }
            } else {
                int iB = i3.b() - 1;
                int i13 = o3.f13367b;
                while (i13 < iB) {
                    int i14 = i13 + 1;
                    int iZ2 = z(i14, a2, i3);
                    if (iZ2 <= iZ) {
                        break;
                    }
                    i13 = i14;
                    iZ = iZ2;
                }
                o3.f13367b = i13;
            }
        }
        s();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.A0 r26, androidx.recyclerview.widget.I0 r27) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.A0, androidx.recyclerview.widget.I0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final void onInitializeAccessibilityNodeInfo(A0 a2, I0 i3, o0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(a2, i3, eVar);
        eVar.p(GridView.class.getName());
        AbstractC0979f0 abstractC0979f0 = this.mRecyclerView.mAdapter;
        if (abstractC0979f0 == null || abstractC0979f0.getItemCount() <= 1) {
            return;
        }
        eVar.b(o0.d.f36223u);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onInitializeAccessibilityNodeInfoForItem(A0 a2, I0 i3, View view, o0.e eVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof E)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, eVar);
            return;
        }
        E e10 = (E) layoutParams;
        int iY = y(e10.f13536a.getLayoutPosition(), a2, i3);
        if (this.mOrientation == 0) {
            eVar.s(we.h.a(e10.f13281e, e10.f13282f, iY, 1, false));
        } else {
            eVar.s(we.h.a(iY, 1, e10.f13281e, e10.f13282f, false));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsAdded(RecyclerView recyclerView, int i3, int i10) {
        this.f13309g.n();
        ((SparseIntArray) this.f13309g.f4634b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsChanged(RecyclerView recyclerView) {
        this.f13309g.n();
        ((SparseIntArray) this.f13309g.f4634b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsMoved(RecyclerView recyclerView, int i3, int i10, int i11) {
        this.f13309g.n();
        ((SparseIntArray) this.f13309g.f4634b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsRemoved(RecyclerView recyclerView, int i3, int i10) {
        this.f13309g.n();
        ((SparseIntArray) this.f13309g.f4634b).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void onItemsUpdated(RecyclerView recyclerView, int i3, int i10, Object obj) {
        this.f13309g.n();
        ((SparseIntArray) this.f13309g.f4634b).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final void onLayoutChildren(A0 a2, I0 i3) {
        boolean z10 = i3.f13318g;
        SparseIntArray sparseIntArray = this.f13308f;
        SparseIntArray sparseIntArray2 = this.f13307e;
        if (z10) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                E e10 = (E) getChildAt(i10).getLayoutParams();
                int layoutPosition = e10.f13536a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, e10.f13282f);
                sparseIntArray.put(layoutPosition, e10.f13281e);
            }
        }
        super.onLayoutChildren(a2, i3);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final void onLayoutCompleted(I0 i3) {
        View viewFindViewByPosition;
        super.onLayoutCompleted(i3);
        this.f13304a = false;
        int i10 = this.f13311i;
        if (i10 == -1 || (viewFindViewByPosition = findViewByPosition(i10)) == null) {
            return;
        }
        viewFindViewByPosition.sendAccessibilityEvent(67108864);
        this.f13311i = -1;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a9 A[EDGE_INSN: B:122:0x01a9->B:166:0x027c BREAK  A[LOOP:2: B:126:0x01b9->B:135:0x01e2, LOOP_LABEL: LOOP:2: B:126:0x01b9->B:135:0x01e2]] */
    /* JADX WARN: Code duplicated, block: B:123:0x01ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:131:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:134:0x01da A[LOOP:3: B:129:0x01c7->B:134:0x01da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:139:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:142:0x0213  */
    /* JADX WARN: Code duplicated, block: B:143:0x0215  */
    /* JADX WARN: Code duplicated, block: B:145:0x0218 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x0227  */
    /* JADX WARN: Code duplicated, block: B:153:0x0235  */
    /* JADX WARN: Code duplicated, block: B:156:0x0243  */
    /* JADX WARN: Code duplicated, block: B:163:0x0262  */
    /* JADX WARN: Code duplicated, block: B:167:0x027e  */
    /* JADX WARN: Code duplicated, block: B:206:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[LOOP:4: B:137:0x01ed->B:211:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[LOOP:7: B:161:0x025c->B:221:?, LOOP_END, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final boolean performAccessibilityAction(int i3, Bundle bundle) {
        View childAt;
        M0 childViewHolder;
        int iIntValue;
        int i10;
        TreeMap treeMap;
        int i11;
        Iterator it;
        Integer num;
        int iIntValue2;
        Iterator it2;
        Integer num2;
        TreeMap treeMap2;
        int i12;
        Iterator it3;
        Integer num3;
        int iIntValue3;
        Iterator it4;
        Integer num4;
        if (i3 == o0.d.f36223u.a() && i3 != -1) {
            int i13 = 0;
            while (true) {
                if (i13 >= getChildCount()) {
                    childAt = null;
                    break;
                }
                View childAt2 = getChildAt(i13);
                Objects.requireNonNull(childAt2);
                if (childAt2.isAccessibilityFocused()) {
                    childAt = getChildAt(i13);
                    break;
                }
                i13++;
            }
            if (childAt != null && bundle != null) {
                int i14 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
                if (f13303l.contains(Integer.valueOf(i14)) && (childViewHolder = this.mRecyclerView.getChildViewHolder(childAt)) != null) {
                    int absoluteAdapterPosition = childViewHolder.getAbsoluteAdapterPosition();
                    int iU = u(absoluteAdapterPosition);
                    int iT = t(absoluteAdapterPosition);
                    if (iU >= 0 && iT >= 0) {
                        if (!v(absoluteAdapterPosition).contains(Integer.valueOf(this.j)) || !w(t(absoluteAdapterPosition), absoluteAdapterPosition).contains(Integer.valueOf(this.k))) {
                            this.j = iU;
                            this.k = iT;
                        }
                        int i15 = this.j;
                        if (i15 == -1) {
                            i15 = iU;
                        }
                        int i16 = this.k;
                        if (i16 != -1) {
                            iT = i16;
                        }
                        if (i14 == 17) {
                            iIntValue = absoluteAdapterPosition - 1;
                            while (true) {
                                if (iIntValue >= 0) {
                                    int iU2 = u(iIntValue);
                                    int iT2 = t(iIntValue);
                                    if (iU2 >= 0 && iT2 >= 0) {
                                        if (this.mOrientation != 1) {
                                            if (v(iIntValue).contains(Integer.valueOf(i15)) && iT2 < iT) {
                                                this.k = iT2;
                                                break;
                                            }
                                            iIntValue--;
                                        } else {
                                            if ((iU2 == i15 && iT2 < iT) || iU2 < i15) {
                                                this.j = iU2;
                                                this.k = iT2;
                                                break;
                                            }
                                            iIntValue--;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i14 == 17) {
                                    if (i14 == 66) {
                                        if (iU < 0) {
                                            treeMap = new TreeMap();
                                            i11 = 0;
                                            loop5: while (true) {
                                                if (i11 < getItemCount()) {
                                                    it2 = v(i11).iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            num2 = (Integer) it2.next();
                                                            if (num2.intValue() < 0) {
                                                                if (!treeMap.containsKey(num2)) {
                                                                    treeMap.put(num2, Integer.valueOf(i11));
                                                                }
                                                            }
                                                        } else {
                                                            i11++;
                                                        }
                                                    }
                                                } else {
                                                    it = treeMap.keySet().iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            iIntValue2 = num.intValue();
                                                            if (iIntValue2 > iU) {
                                                                iIntValue = ((Integer) treeMap.get(num)).intValue();
                                                                this.j = iIntValue2;
                                                                this.k = 0;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                iIntValue = -1;
                                                break loop2;
                                            }
                                        }
                                        iIntValue = -1;
                                        break loop2;
                                    }
                                } else {
                                    if (iU < 0) {
                                        treeMap2 = new TreeMap(Collections.reverseOrder());
                                        i12 = 0;
                                        loop2: while (true) {
                                            if (i12 < getItemCount()) {
                                                it4 = v(i12).iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        num4 = (Integer) it4.next();
                                                        if (num4.intValue() < 0) {
                                                            treeMap2.put(num4, Integer.valueOf(i12));
                                                        }
                                                    } else {
                                                        i12++;
                                                    }
                                                }
                                            } else {
                                                it3 = treeMap2.keySet().iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        num3 = (Integer) it3.next();
                                                        iIntValue3 = num3.intValue();
                                                        if (iIntValue3 < iU) {
                                                            iIntValue = ((Integer) treeMap2.get(num3)).intValue();
                                                            this.j = iIntValue3;
                                                            this.k = t(iIntValue);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break loop2;
                                        }
                                    }
                                    iIntValue = -1;
                                    break loop2;
                                }
                            }
                            if (iIntValue != -1) {
                                scrollToPosition(iIntValue);
                                this.f13311i = iIntValue;
                                return true;
                            }
                        } else if (i14 == 33) {
                            iIntValue = absoluteAdapterPosition - 1;
                            while (true) {
                                if (iIntValue >= 0) {
                                    int iU3 = u(iIntValue);
                                    int iT3 = t(iIntValue);
                                    if (iU3 >= 0 && iT3 >= 0) {
                                        if (this.mOrientation != 1) {
                                            if (iU3 < i15 && iT3 == iT) {
                                                this.j = ((Integer) Collections.max(v(iIntValue))).intValue();
                                                break;
                                            }
                                            iIntValue--;
                                        } else {
                                            if (iU3 < i15 && w(t(iIntValue), iIntValue).contains(Integer.valueOf(iT))) {
                                                this.j = iU3;
                                                break;
                                            }
                                            iIntValue--;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i14 == 17) {
                                    if (i14 == 66) {
                                        if (iU < 0) {
                                            treeMap = new TreeMap();
                                            i11 = 0;
                                            loop5: while (true) {
                                                if (i11 < getItemCount()) {
                                                    it2 = v(i11).iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            num2 = (Integer) it2.next();
                                                            if (num2.intValue() < 0) {
                                                                if (!treeMap.containsKey(num2)) {
                                                                    treeMap.put(num2, Integer.valueOf(i11));
                                                                }
                                                            }
                                                        } else {
                                                            i11++;
                                                        }
                                                    }
                                                } else {
                                                    it = treeMap.keySet().iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            iIntValue2 = num.intValue();
                                                            if (iIntValue2 > iU) {
                                                                iIntValue = ((Integer) treeMap.get(num)).intValue();
                                                                this.j = iIntValue2;
                                                                this.k = 0;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                iIntValue = -1;
                                                break loop2;
                                            }
                                        }
                                        iIntValue = -1;
                                        break loop2;
                                    }
                                } else {
                                    if (iU < 0) {
                                        treeMap2 = new TreeMap(Collections.reverseOrder());
                                        i12 = 0;
                                        loop2: while (true) {
                                            if (i12 < getItemCount()) {
                                                it4 = v(i12).iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        num4 = (Integer) it4.next();
                                                        if (num4.intValue() < 0) {
                                                            treeMap2.put(num4, Integer.valueOf(i12));
                                                        }
                                                    } else {
                                                        i12++;
                                                    }
                                                }
                                            } else {
                                                it3 = treeMap2.keySet().iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        num3 = (Integer) it3.next();
                                                        iIntValue3 = num3.intValue();
                                                        if (iIntValue3 < iU) {
                                                            iIntValue = ((Integer) treeMap2.get(num3)).intValue();
                                                            this.j = iIntValue3;
                                                            this.k = t(iIntValue);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break loop2;
                                        }
                                    }
                                    iIntValue = -1;
                                    break loop2;
                                }
                            }
                            if (iIntValue != -1) {
                                scrollToPosition(iIntValue);
                                this.f13311i = iIntValue;
                                return true;
                            }
                        } else if (i14 == 66) {
                            iIntValue = absoluteAdapterPosition + 1;
                            while (true) {
                                if (iIntValue < getItemCount()) {
                                    int iU4 = u(iIntValue);
                                    int iT4 = t(iIntValue);
                                    if (iU4 >= 0 && iT4 >= 0) {
                                        if (this.mOrientation != 1) {
                                            if (iT4 > iT && v(iIntValue).contains(Integer.valueOf(i15))) {
                                                this.k = iT4;
                                                break;
                                            }
                                            iIntValue++;
                                        } else {
                                            if ((iU4 == i15 && iT4 > iT) || iU4 > i15) {
                                                this.j = iU4;
                                                this.k = iT4;
                                                break;
                                            }
                                            iIntValue++;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1) {
                                if (i14 == 17) {
                                    if (i14 == 66) {
                                        if (iU < 0) {
                                            treeMap = new TreeMap();
                                            i11 = 0;
                                            loop5: while (true) {
                                                if (i11 < getItemCount()) {
                                                    it2 = v(i11).iterator();
                                                    while (true) {
                                                        if (it2.hasNext()) {
                                                            num2 = (Integer) it2.next();
                                                            if (num2.intValue() < 0) {
                                                                if (!treeMap.containsKey(num2)) {
                                                                    treeMap.put(num2, Integer.valueOf(i11));
                                                                }
                                                            }
                                                        } else {
                                                            i11++;
                                                        }
                                                    }
                                                } else {
                                                    it = treeMap.keySet().iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            num = (Integer) it.next();
                                                            iIntValue2 = num.intValue();
                                                            if (iIntValue2 > iU) {
                                                                iIntValue = ((Integer) treeMap.get(num)).intValue();
                                                                this.j = iIntValue2;
                                                                this.k = 0;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                iIntValue = -1;
                                                break loop2;
                                            }
                                        }
                                        iIntValue = -1;
                                        break loop2;
                                    }
                                } else {
                                    if (iU < 0) {
                                        treeMap2 = new TreeMap(Collections.reverseOrder());
                                        i12 = 0;
                                        loop2: while (true) {
                                            if (i12 < getItemCount()) {
                                                it4 = v(i12).iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        num4 = (Integer) it4.next();
                                                        if (num4.intValue() < 0) {
                                                            treeMap2.put(num4, Integer.valueOf(i12));
                                                        }
                                                    } else {
                                                        i12++;
                                                    }
                                                }
                                            } else {
                                                it3 = treeMap2.keySet().iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        num3 = (Integer) it3.next();
                                                        iIntValue3 = num3.intValue();
                                                        if (iIntValue3 < iU) {
                                                            iIntValue = ((Integer) treeMap2.get(num3)).intValue();
                                                            this.j = iIntValue3;
                                                            this.k = t(iIntValue);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break loop2;
                                        }
                                    }
                                    iIntValue = -1;
                                    break loop2;
                                }
                            }
                            if (iIntValue != -1) {
                                scrollToPosition(iIntValue);
                                this.f13311i = iIntValue;
                                return true;
                            }
                        } else if (i14 == 130) {
                            iIntValue = absoluteAdapterPosition + 1;
                            while (true) {
                                if (iIntValue < getItemCount()) {
                                    int iU5 = u(iIntValue);
                                    int iT5 = t(iIntValue);
                                    if (iU5 >= 0 && iT5 >= 0) {
                                        if (this.mOrientation != 1) {
                                            if (iU5 > i15 && iT5 == iT) {
                                                this.j = u(iIntValue);
                                                break;
                                            }
                                            iIntValue++;
                                        } else {
                                            if (iU5 > i15 && (iT5 == iT || w(t(iIntValue), iIntValue).contains(Integer.valueOf(iT)))) {
                                                this.j = iU5;
                                                break;
                                            }
                                            iIntValue++;
                                        }
                                    }
                                }
                                iIntValue = -1;
                                break;
                            }
                            if (iIntValue == -1 && (i10 = this.mOrientation) == 0) {
                                if (i14 == 17) {
                                    if (i14 == 66) {
                                        if (iU < 0 || i10 == 1) {
                                            iIntValue = -1;
                                            break loop2;
                                        }
                                        treeMap = new TreeMap();
                                        i11 = 0;
                                        loop5: while (true) {
                                            if (i11 < getItemCount()) {
                                                it2 = v(i11).iterator();
                                                while (true) {
                                                    if (it2.hasNext()) {
                                                        num2 = (Integer) it2.next();
                                                        if (num2.intValue() < 0) {
                                                            if (!treeMap.containsKey(num2)) {
                                                                treeMap.put(num2, Integer.valueOf(i11));
                                                            }
                                                        }
                                                    } else {
                                                        i11++;
                                                    }
                                                }
                                            } else {
                                                it = treeMap.keySet().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        num = (Integer) it.next();
                                                        iIntValue2 = num.intValue();
                                                        if (iIntValue2 > iU) {
                                                            iIntValue = ((Integer) treeMap.get(num)).intValue();
                                                            this.j = iIntValue2;
                                                            this.k = 0;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            iIntValue = -1;
                                            break loop2;
                                        }
                                    }
                                } else {
                                    if (iU < 0 || i10 == 1) {
                                        iIntValue = -1;
                                        break loop2;
                                    }
                                    treeMap2 = new TreeMap(Collections.reverseOrder());
                                    i12 = 0;
                                    loop2: while (true) {
                                        if (i12 < getItemCount()) {
                                            it4 = v(i12).iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    num4 = (Integer) it4.next();
                                                    if (num4.intValue() < 0) {
                                                        treeMap2.put(num4, Integer.valueOf(i12));
                                                    }
                                                } else {
                                                    i12++;
                                                }
                                            }
                                        } else {
                                            it3 = treeMap2.keySet().iterator();
                                            while (true) {
                                                if (it3.hasNext()) {
                                                    num3 = (Integer) it3.next();
                                                    iIntValue3 = num3.intValue();
                                                    if (iIntValue3 < iU) {
                                                        iIntValue = ((Integer) treeMap2.get(num3)).intValue();
                                                        this.j = iIntValue3;
                                                        this.k = t(iIntValue);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        iIntValue = -1;
                                        break loop2;
                                    }
                                }
                            }
                            if (iIntValue != -1) {
                                scrollToPosition(iIntValue);
                                this.f13311i = iIntValue;
                                return true;
                            }
                        }
                    }
                }
            }
        } else {
            if (i3 != 16908343 || bundle == null) {
                return super.performAccessibilityAction(i3, bundle);
            }
            int i17 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
            int i18 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
            if (i17 != -1 && i18 != -1) {
                int itemCount = this.mRecyclerView.mAdapter.getItemCount();
                int i19 = 0;
                while (true) {
                    if (i19 >= itemCount) {
                        i19 = -1;
                        break;
                    }
                    RecyclerView recyclerView = this.mRecyclerView;
                    int iZ = z(i19, recyclerView.mRecycler, recyclerView.mState);
                    RecyclerView recyclerView2 = this.mRecyclerView;
                    int iY = y(i19, recyclerView2.mRecycler, recyclerView2.mState);
                    if (this.mOrientation != 1) {
                        if (iZ == i17 && iY == i18) {
                            break;
                        }
                        i19++;
                    } else {
                        if (iZ == i18 && iY == i17) {
                            break;
                        }
                        i19++;
                    }
                }
                if (i19 > -1) {
                    scrollToPositionWithOffset(i19, 0);
                    return true;
                }
            }
        }
        return false;
    }

    public final void r(int i3) {
        int i10;
        int[] iArr = this.c;
        int i11 = this.f13305b;
        if (iArr == null || iArr.length != i11 + 1 || iArr[iArr.length - 1] != i3) {
            iArr = new int[i11 + 1];
        }
        int i12 = 0;
        iArr[0] = 0;
        int i13 = i3 / i11;
        int i14 = i3 % i11;
        int i15 = 0;
        for (int i16 = 1; i16 <= i11; i16++) {
            i12 += i14;
            if (i12 <= 0 || i11 - i12 >= i14) {
                i10 = i13;
            } else {
                i10 = i13 + 1;
                i12 -= i11;
            }
            i15 += i10;
            iArr[i16] = i15;
        }
        this.c = iArr;
    }

    public final void s() {
        View[] viewArr = this.f13306d;
        if (viewArr == null || viewArr.length != this.f13305b) {
            this.f13306d = new View[this.f13305b];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final int scrollHorizontallyBy(int i3, A0 a2, I0 i10) {
        D();
        s();
        return super.scrollHorizontallyBy(i3, a2, i10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final int scrollVerticallyBy(int i3, A0 a2, I0 i10) {
        D();
        s();
        return super.scrollVerticallyBy(i3, a2, i10);
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final void setMeasuredDimension(Rect rect, int i3, int i10) {
        int iChooseSize;
        int iChooseSize2;
        if (this.c == null) {
            super.setMeasuredDimension(rect, i3, i10);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            iChooseSize2 = AbstractC1004s0.chooseSize(i10, rect.height() + paddingBottom, getMinimumHeight());
            int[] iArr = this.c;
            iChooseSize = AbstractC1004s0.chooseSize(i3, iArr[iArr.length - 1] + paddingRight, getMinimumWidth());
        } else {
            iChooseSize = AbstractC1004s0.chooseSize(i3, rect.width() + paddingRight, getMinimumWidth());
            int[] iArr2 = this.c;
            iChooseSize2 = AbstractC1004s0.chooseSize(i10, iArr2[iArr2.length - 1] + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void setStackFromEnd(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1004s0
    public final boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f13304a;
    }

    public final int t(int i3) {
        if (this.mOrientation == 0) {
            RecyclerView recyclerView = this.mRecyclerView;
            return y(i3, recyclerView.mRecycler, recyclerView.mState);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        return z(i3, recyclerView2.mRecycler, recyclerView2.mState);
    }

    public final int u(int i3) {
        if (this.mOrientation == 1) {
            RecyclerView recyclerView = this.mRecyclerView;
            return y(i3, recyclerView.mRecycler, recyclerView.mState);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        return z(i3, recyclerView2.mRecycler, recyclerView2.mState);
    }

    public final HashSet v(int i3) {
        return w(u(i3), i3);
    }

    public final HashSet w(int i3, int i10) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.mRecyclerView;
        int iA = A(i10, recyclerView.mRecycler, recyclerView.mState);
        for (int i11 = i3; i11 < i3 + iA; i11++) {
            hashSet.add(Integer.valueOf(i11));
        }
        return hashSet;
    }

    public final int x(int i3, int i10) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.c;
            return iArr[i10 + i3] - iArr[i3];
        }
        int[] iArr2 = this.c;
        int i11 = this.f13305b;
        return iArr2[i11 - i3] - iArr2[(i11 - i3) - i10];
    }

    public final int y(int i3, A0 a2, I0 i10) {
        if (!i10.f13318g) {
            return this.f13309g.j(i3, this.f13305b);
        }
        int iB = a2.b(i3);
        if (iB != -1) {
            return this.f13309g.j(iB, this.f13305b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i3);
        return 0;
    }

    public final int z(int i3, A0 a2, I0 i10) {
        if (!i10.f13318g) {
            return this.f13309g.k(i3, this.f13305b);
        }
        int i11 = this.f13308f.get(i3, -1);
        if (i11 != -1) {
            return i11;
        }
        int iB = a2.b(i3);
        if (iB != -1) {
            return this.f13309g.k(iB, this.f13305b);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1004s0
    public final C1006t0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            E e10 = new E((ViewGroup.MarginLayoutParams) layoutParams);
            e10.f13281e = -1;
            e10.f13282f = 0;
            return e10;
        }
        E e11 = new E(layoutParams);
        e11.f13281e = -1;
        e11.f13282f = 0;
        return e11;
    }

    public GridLayoutManager(int i3) {
        this.f13304a = false;
        this.f13305b = -1;
        this.f13307e = new SparseIntArray();
        this.f13308f = new SparseIntArray();
        this.f13309g = new D(3, false);
        this.f13310h = new Rect();
        this.f13311i = -1;
        this.j = -1;
        this.k = -1;
        C(i3);
    }

    public GridLayoutManager(int i3, int i10) {
        super(1, false);
        this.f13304a = false;
        this.f13305b = -1;
        this.f13307e = new SparseIntArray();
        this.f13308f = new SparseIntArray();
        this.f13309g = new D(3, false);
        this.f13310h = new Rect();
        this.f13311i = -1;
        this.j = -1;
        this.k = -1;
        C(i3);
    }
}
