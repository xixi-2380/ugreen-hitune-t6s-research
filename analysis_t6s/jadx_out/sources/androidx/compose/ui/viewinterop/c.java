package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.AbstractC0695p;
import androidx.compose.runtime.InterfaceC0679h;
import androidx.compose.ui.graphics.AbstractC0722e;
import androidx.compose.ui.graphics.InterfaceC0735s;
import androidx.compose.ui.layout.AbstractC0760q;
import androidx.compose.ui.layout.InterfaceC0759p;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.g0;
import androidx.compose.ui.node.h0;
import androidx.compose.ui.p;
import androidx.compose.ui.platform.C0822o;
import androidx.compose.ui.platform.F;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.r;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.v;
import androidx.core.view.A;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.InterfaceC0901y;
import androidx.p011lifecycle.C;
import androidx.p012savedstate.h;
import androidx.p012savedstate.i;
import com.ugreen.iot.R;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends ViewGroup implements InterfaceC0901y, InterfaceC0679h, g0 {
    public static final Function1 w = AndroidViewHolder$Companion$OnCommitAffectingUpdate$1.INSTANCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.input.nestedscroll.b f12483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f12484b;
    public final f0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p051dc.a f12485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p051dc.a f12487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p051dc.a f12488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f12489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f12490i;
    public T.b j;
    public Function1 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C f12491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f12492m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p051dc.a f12493n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p051dc.a f12494o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Function1 f12495p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int[] f12496q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12497r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12498s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final A f12499t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12500u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final B f12501v;

    public c(Context context, AbstractC0695p abstractC0695p, int i3, androidx.compose.ui.input.nestedscroll.b bVar, View view, f0 f0Var) {
        super(context);
        this.f12483a = bVar;
        this.f12484b = view;
        this.c = f0Var;
        if (abstractC0695p != null) {
            LinkedHashMap linkedHashMap = g1.f11954a;
            setTag(R.id.androidx_compose_ui_view_composition_context, abstractC0695p);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        this.f12485d = new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$update$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m365invoke() {
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m365invoke();
                return m.f33901a;
            }
        };
        this.f12487f = new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$reset$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m362invoke() {
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m362invoke();
                return m.f33901a;
            }
        };
        this.f12488g = new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$release$1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m361invoke() {
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m361invoke();
                return m.f33901a;
            }
        };
        androidx.compose.ui.m mVar = androidx.compose.ui.m.f11532a;
        this.f12489h = mVar;
        this.j = new T.c(1.0f, 1.0f);
        this.f12493n = new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$runUpdate$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m364invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m364invoke() {
                c cVar = this.this$0;
                if (cVar.f12486e && cVar.isAttachedToWindow()) {
                    h0 snapshotObserver = this.this$0.getSnapshotObserver();
                    c cVar2 = this.this$0;
                    snapshotObserver.b(cVar2, c.w, cVar2.getUpdate());
                }
            }
        };
        this.f12494o = new p051dc.a() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$runInvalidate$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m363invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m363invoke() {
                this.this$0.getLayoutNode().v();
            }
        };
        this.f12496q = new int[2];
        this.f12497r = Integer.MIN_VALUE;
        this.f12498s = Integer.MIN_VALUE;
        this.f12499t = new A();
        final B b10 = new B(3);
        b10.k = this;
        final p pVarM = AbstractC0760q.m(androidx.compose.ui.draw.f.d(androidx.compose.ui.input.pointer.m.f(n.b(androidx.compose.ui.input.nestedscroll.c.a(mVar, e.f12502a, bVar), true, new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$1
            public final void invoke(v vVar) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((v) obj);
                return m.f33901a;
            }
        }), this), new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((G.e) obj);
                return m.f33901a;
            }

            public final void invoke(G.e eVar) {
                c cVar = this.$this_run;
                B b11 = b10;
                c cVar2 = this;
                InterfaceC0735s interfaceC0735sB0 = eVar.n0().B0();
                if (cVar.getView().getVisibility() != 8) {
                    cVar.f12500u = true;
                    f0 f0Var2 = b11.j;
                    r rVar = f0Var2 instanceof r ? (r) f0Var2 : null;
                    if (rVar != null) {
                        Canvas canvasA = AbstractC0722e.a(interfaceC0735sB0);
                        rVar.getAndroidViewsHandler$ui_release().getClass();
                        cVar2.draw(canvasA);
                    }
                    cVar.f12500u = false;
                }
            }
        }), new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InterfaceC0759p) obj);
                return m.f33901a;
            }

            public final void invoke(InterfaceC0759p interfaceC0759p) {
                e.a(this.$this_run, b10);
            }
        });
        b10.X(this.f12489h.f0(pVarM));
        this.f12490i = new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((p) obj);
                return m.f33901a;
            }

            public final void invoke(p pVar) {
                b10.X(pVar.f0(pVarM));
            }
        };
        b10.U(this.j);
        this.k = new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((T.b) obj);
                return m.f33901a;
            }

            public final void invoke(T.b bVar2) {
                b10.U(bVar2);
            }
        };
        b10.f11553F = new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f0) obj);
                return m.f33901a;
            }

            public final void invoke(f0 f0Var2) {
                r rVar = f0Var2 instanceof r ? (r) f0Var2 : null;
                if (rVar != null) {
                    c cVar = this.$this_run;
                    B b11 = b10;
                    rVar.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(cVar, b11);
                    rVar.getAndroidViewsHandler$ui_release().addView(cVar);
                    rVar.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(b11, cVar);
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    cVar.setImportantForAccessibility(1);
                    AbstractC0872f0.o(cVar, new C0822o(rVar, b11, rVar));
                }
                ViewParent parent = this.$this_run.getView().getParent();
                c cVar2 = this.$this_run;
                if (parent != cVar2) {
                    cVar2.addView(cVar2.getView());
                }
            }
        };
        b10.f11554G = new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f0) obj);
                return m.f33901a;
            }

            public final void invoke(f0 f0Var2) {
                r rVar = f0Var2 instanceof r ? (r) f0Var2 : null;
                if (rVar != null) {
                    rVar.z(this.$this_run);
                }
                this.$this_run.removeAllViewsInLayout();
            }
        };
        b10.W(new b(this, b10));
        this.f12501v = b10;
    }

    public static final int d(c cVar, int i3, int i10, int i11) {
        if (i11 >= 0 || i3 == i10) {
            return View.MeasureSpec.makeMeasureSpec(p000a.a.p(i11, i3, i10), Pow2.MAX_POW2);
        }
        if (i11 != -2 || i10 == Integer.MAX_VALUE) {
            return (i11 != -1 || i10 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i10, Pow2.MAX_POW2);
        }
        return View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h0 getSnapshotObserver() {
        if (isAttachedToWindow()) {
            return ((r) this.c).getSnapshotObserver();
        }
        throw new IllegalStateException("Expected AndroidViewHolder to be attached when observing reads.");
    }

    @Override // androidx.compose.ui.node.g0
    public final boolean R() {
        return isAttachedToWindow();
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void a() {
        this.f12487f.invoke();
        removeAllViewsInLayout();
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void b() {
        View view = this.f12484b;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.f12487f.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f12496q;
        getLocationInWindow(iArr);
        int i3 = iArr[0];
        region.op(i3, iArr[1], getWidth() + i3, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final T.b getDensity() {
        return this.j;
    }

    public final View getInteropView() {
        return this.f12484b;
    }

    public final B getLayoutNode() {
        return this.f12501v;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f12484b.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final C getLifecycleOwner() {
        return this.f12491l;
    }

    public final p getModifier() {
        return this.f12489h;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f12499t.a();
    }

    public final Function1 getOnDensityChanged$ui_release() {
        return this.k;
    }

    public final Function1 getOnModifierChanged$ui_release() {
        return this.f12490i;
    }

    public final Function1 getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.f12495p;
    }

    public final p051dc.a getRelease() {
        return this.f12488g;
    }

    public final p051dc.a getReset() {
        return this.f12487f;
    }

    public final h getSavedStateRegistryOwner() {
        return this.f12492m;
    }

    public final p051dc.a getUpdate() {
        return this.f12485d;
    }

    public final View getView() {
        return this.f12484b;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f12500u) {
            this.f12501v.v();
            return null;
        }
        this.f12484b.postOnAnimation(new a(this.f12494o, 1));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f12484b.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f12493n.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f12500u) {
            this.f12501v.v();
        } else {
            this.f12484b.postOnAnimation(new a(this.f12494o, 1));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().f11725a.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        this.f12484b.layout(0, 0, i11 - i3, i12 - i10);
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        View view = this.f12484b;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i3), View.MeasureSpec.getSize(i10));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i3, i10);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.f12497r = i3;
        this.f12498s = i10;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f12484b.isNestedScrollingEnabled()) {
            return false;
        }
        D.A(this.f12483a.c(), null, null, new AndroidViewHolder$onNestedFling$1(z10, this, J.c.a(f10 * (-1.0f), f11 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        if (!this.f12484b.isNestedScrollingEnabled()) {
            return false;
        }
        D.A(this.f12483a.c(), null, null, new AndroidViewHolder$onNestedPreFling$1(this, J.c.a(f10 * (-1.0f), f11 * (-1.0f)), null), 3);
        return false;
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedPreScroll(View view, int i3, int i10, int[] iArr, int i11) {
        if (this.f12484b.isNestedScrollingEnabled()) {
            float f10 = i3;
            float f11 = -1;
            long jB = p000a.a.b(f10 * f11, i10 * f11);
            int i12 = i11 == 0 ? 1 : 2;
            androidx.compose.ui.input.nestedscroll.d dVarD = this.f12483a.d();
            long jA = dVarD != null ? dVarD.A(i12, jB) : F.c.f1550b;
            iArr[0] = F.d(F.c.d(jA));
            iArr[1] = F.d(F.c.e(jA));
        }
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13) {
        if (this.f12484b.isNestedScrollingEnabled()) {
            float f10 = i3;
            float f11 = -1;
            long jB = p000a.a.b(f10 * f11, i10 * f11);
            long jB2 = p000a.a.b(i11 * f11, i12 * f11);
            int i14 = i13 == 0 ? 1 : 2;
            androidx.compose.ui.input.nestedscroll.d dVarD = this.f12483a.d();
            if (dVarD != null) {
                dVarD.K(i14, jB, jB2);
            } else {
                int i15 = F.c.f1552e;
            }
        }
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onNestedScrollAccepted(View view, View view2, int i3, int i10) {
        A a2 = this.f12499t;
        if (i10 == 1) {
            a2.f12686b = i3;
        } else {
            a2.f12685a = i3;
        }
    }

    @Override // androidx.compose.runtime.InterfaceC0679h
    public final void onRelease() {
        this.f12488g.invoke();
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final boolean onStartNestedScroll(View view, View view2, int i3, int i10) {
        return ((i3 & 2) == 0 && (i3 & 1) == 0) ? false : true;
    }

    @Override // androidx.core.view.InterfaceC0900x
    public final void onStopNestedScroll(View view, int i3) {
        A a2 = this.f12499t;
        if (i3 == 1) {
            a2.f12686b = 0;
        } else {
            a2.f12685a = 0;
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        Function1 function1 = this.f12495p;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z10));
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public final void setDensity(T.b bVar) {
        if (bVar != this.j) {
            this.j = bVar;
            Function1 function1 = this.k;
            if (function1 != null) {
                function1.invoke(bVar);
            }
        }
    }

    public final void setLifecycleOwner(C c) {
        if (c != this.f12491l) {
            this.f12491l = c;
            androidx.p011lifecycle.A.m(this, c);
        }
    }

    public final void setModifier(p pVar) {
        if (pVar != this.f12489h) {
            this.f12489h = pVar;
            Function1 function1 = this.f12490i;
            if (function1 != null) {
                function1.invoke(pVar);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(Function1 function1) {
        this.k = function1;
    }

    public final void setOnModifierChanged$ui_release(Function1 function1) {
        this.f12490i = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(Function1 function1) {
        this.f12495p = function1;
    }

    public final void setRelease(p051dc.a aVar) {
        this.f12488g = aVar;
    }

    public final void setReset(p051dc.a aVar) {
        this.f12487f = aVar;
    }

    public final void setSavedStateRegistryOwner(h hVar) {
        if (hVar != this.f12492m) {
            this.f12492m = hVar;
            i.b(this, hVar);
        }
    }

    public final void setUpdate(p051dc.a aVar) {
        this.f12485d = aVar;
        this.f12486e = true;
        this.f12493n.invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // androidx.core.view.InterfaceC0901y
    public final void onNestedScroll(View view, int i3, int i10, int i11, int i12, int i13, int[] iArr) {
        long jK;
        if (this.f12484b.isNestedScrollingEnabled()) {
            float f10 = i3;
            float f11 = -1;
            long jB = p000a.a.b(f10 * f11, i10 * f11);
            long jB2 = p000a.a.b(i11 * f11, i12 * f11);
            int i14 = i13 == 0 ? 1 : 2;
            androidx.compose.ui.input.nestedscroll.d dVarD = this.f12483a.d();
            if (dVarD != null) {
                jK = dVarD.K(i14, jB, jB2);
            } else {
                jK = F.c.f1550b;
            }
            iArr[0] = F.d(F.c.d(jK));
            iArr[1] = F.d(F.c.e(jK));
        }
    }
}
