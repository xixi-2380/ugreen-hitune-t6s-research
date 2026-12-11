package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.AbstractC0695p;
import androidx.compose.runtime.C0684j0;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0701s0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.Recomposer$State;
import androidx.p011lifecycle.AbstractC0960s;
import com.ugreen.iot.R;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: androidx.compose.ui.platform.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0794a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f11907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IBinder f11908b;
    public h1 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC0695p f11909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p051dc.a f11910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11913h;

    public AbstractC0794a(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        O0 o3 = new O0(this);
        addOnAttachStateChangeListener(o3);
        N0 n6 = new N0(this);
        com.bumptech.glide.d.J(this).f37571a.add(n6);
        this.f11910e = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1(this, o3, n6);
    }

    private final void setParentContext(AbstractC0695p abstractC0695p) {
        if (this.f11909d != abstractC0695p) {
            this.f11909d = abstractC0695p;
            if (abstractC0695p != null) {
                this.f11907a = null;
            }
            h1 h1Var = this.c;
            if (h1Var != null) {
                h1Var.b();
                this.c = null;
                if (isAttachedToWindow()) {
                    d();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f11908b != iBinder) {
            this.f11908b = iBinder;
            this.f11907a = null;
        }
    }

    public abstract void a(InterfaceC0683j interfaceC0683j, int i3);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i3, layoutParams);
    }

    public final void b() {
        if (this.f11912g) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        h1 h1Var = this.c;
        if (h1Var != null) {
            h1Var.b();
        }
        this.c = null;
        requestLayout();
    }

    public final void d() {
        if (this.c == null) {
            try {
                this.f11912g = true;
                this.c = j1.a(this, g(), new androidx.compose.runtime.internal.a(-656146368, new Function2() { // from class: androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) {
                        if ((i3 & 11) == 2) {
                            C0691n c0691n = (C0691n) interfaceC0683j;
                            if (c0691n.z()) {
                                c0691n.N();
                                return;
                            }
                        }
                        this.this$0.a(interfaceC0683j, 8);
                    }
                }, true));
            } finally {
                this.f11912g = false;
            }
        }
    }

    public void e(int i3, int i10, int i11, int i12, boolean z10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i11 - i3) - getPaddingRight(), (i12 - i10) - getPaddingBottom());
        }
    }

    public void f(int i3, int i10) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i3, i10);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i3)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i10)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [kotlin.coroutines.h] */
    /* JADX WARN: Type inference failed for: r3v11, types: [T, androidx.compose.ui.platform.s0] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7, types: [kotlin.coroutines.h] */
    public final AbstractC0695p g() {
        C0701s0 c0701s0;
        kotlin.coroutines.h hVar;
        kotlin.coroutines.h hVarPlus;
        C0684j0 c0684j0;
        int i3;
        ?? c0830s0;
        AbstractC0695p abstractC0695pB = this.f11909d;
        if (abstractC0695pB == null) {
            abstractC0695pB = g1.b(this);
            if (abstractC0695pB == null) {
                for (ViewParent parent = getParent(); abstractC0695pB == null && (parent instanceof View); parent = parent.getParent()) {
                    abstractC0695pB = g1.b((View) parent);
                }
            }
            if (abstractC0695pB != null) {
                AbstractC0695p abstractC0695p = (!(abstractC0695pB instanceof C0701s0) || ((Recomposer$State) ((C0701s0) abstractC0695pB).f10876t.getValue()).compareTo(Recomposer$State.ShuttingDown) > 0) ? abstractC0695pB : null;
                if (abstractC0695p != null) {
                    this.f11907a = new WeakReference(abstractC0695p);
                }
            } else {
                abstractC0695pB = null;
            }
            if (abstractC0695pB == null) {
                WeakReference weakReference = this.f11907a;
                if (weakReference == null || (abstractC0695pB = (AbstractC0695p) weakReference.get()) == null || ((abstractC0695pB instanceof C0701s0) && ((Recomposer$State) ((C0701s0) abstractC0695pB).f10876t.getValue()).compareTo(Recomposer$State.ShuttingDown) <= 0)) {
                    abstractC0695pB = null;
                }
                if (abstractC0695pB == null) {
                    if (!isAttachedToWindow()) {
                        throw new IllegalStateException(("Cannot locate windowRecomposer; View " + this + " is not attached to a window").toString());
                    }
                    Object parent2 = getParent();
                    View view = this;
                    while (parent2 instanceof View) {
                        View view2 = (View) parent2;
                        if (view2.getId() == 16908290) {
                            break;
                        }
                        view = view2;
                        parent2 = view2.getParent();
                    }
                    AbstractC0695p abstractC0695pB2 = g1.b(view);
                    if (abstractC0695pB2 == null) {
                        ((a1) b1.f11919a.get()).getClass();
                        kotlin.coroutines.h hVar2 = EmptyCoroutineContext.INSTANCE;
                        if (hVar2.get(kotlin.coroutines.c.f33864a) == null || hVar2.get(androidx.compose.runtime.T.f10668b) == null) {
                            Lazy lazy = S.f11865m;
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                hVar = (kotlin.coroutines.h) S.f11865m.getValue();
                            } else {
                                hVar = (kotlin.coroutines.h) S.f11866n.get();
                                if (hVar == null) {
                                    throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                                }
                            }
                            hVarPlus = hVar.plus(hVar2);
                        } else {
                            hVarPlus = hVar2;
                        }
                        androidx.compose.runtime.U u3 = (androidx.compose.runtime.U) hVarPlus.get(androidx.compose.runtime.T.f10668b);
                        int i10 = 0;
                        if (u3 != null) {
                            c0684j0 = new C0684j0(u3);
                            androidx.compose.runtime.P p3 = c0684j0.f10767b;
                            synchronized (p3.f10659a) {
                                p3.f10661d = false;
                            }
                        } else {
                            c0684j0 = null;
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        androidx.compose.ui.q qVar = (androidx.compose.ui.q) hVarPlus.get(androidx.compose.ui.b.f11028o);
                        ?? r3 = qVar;
                        if (qVar == null) {
                            c0830s0 = new C0830s0();
                            ref$ObjectRef.element = c0830s0;
                        }
                        if (c0684j0 != null) {
                            r3 = c0830s0;
                            hVar2 = c0684j0;
                        }
                        r3 = c0830s0;
                        kotlin.coroutines.h hVarPlus2 = hVarPlus.plus(hVar2).plus(r3);
                        c0701s0 = new C0701s0(hVarPlus2);
                        synchronized (c0701s0.f10861b) {
                            i3 = 1;
                            c0701s0.f10875s = true;
                        }
                        kotlinx.coroutines.internal.e eVarC = kotlinx.coroutines.D.c(hVarPlus2);
                        androidx.p011lifecycle.C cE = androidx.p011lifecycle.A.e(view);
                        AbstractC0960s lifecycle = cE != null ? cE.getLifecycle() : null;
                        if (lifecycle == null) {
                            throw new IllegalStateException(("ViewTreeLifecycleOwner not found from " + view).toString());
                        }
                        view.addOnAttachStateChangeListener(new c1(c0701s0, i10, view));
                        lifecycle.a(new e1(eVarC, c0684j0, c0701s0, ref$ObjectRef, view));
                        view.setTag(R.id.androidx_compose_ui_view_composition_context, c0701s0);
                        kotlinx.coroutines.Z z10 = kotlinx.coroutines.Z.f35069a;
                        Handler handler = view.getHandler();
                        int i11 = kotlinx.coroutines.android.e.f35076a;
                        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0835v(kotlinx.coroutines.D.A(z10, new kotlinx.coroutines.android.d(handler, "windowRecomposer cleanup", false).f35075f, null, new WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1(c0701s0, view, null), 2), i3));
                    } else {
                        if (!(abstractC0695pB2 instanceof C0701s0)) {
                            throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                        }
                        c0701s0 = (C0701s0) abstractC0695pB2;
                    }
                    C0701s0 c0701s1 = ((Recomposer$State) c0701s0.f10876t.getValue()).compareTo(Recomposer$State.ShuttingDown) > 0 ? c0701s0 : null;
                    if (c0701s1 != null) {
                        this.f11907a = new WeakReference(c0701s1);
                    }
                    return c0701s0;
                }
            }
        }
        return abstractC0695pB;
    }

    public final boolean getHasComposition() {
        return this.c != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f11911f;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f11913h || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            d();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        e(i3, i10, i11, i12, z10);
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        d();
        f(i3, i10);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        childAt.setLayoutDirection(i3);
    }

    public final void setParentCompositionContext(AbstractC0695p abstractC0695p) {
        setParentContext(abstractC0695p);
    }

    public final void setShowLayoutBounds(boolean z10) {
        this.f11911f = z10;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((r) ((androidx.compose.ui.node.f0) childAt)).setShowLayoutBounds(z10);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z10) {
        super.setTransitionGroup(z10);
        this.f11913h = true;
    }

    public final void setViewCompositionStrategy(Q0 q3) {
        p051dc.a aVar = this.f11910e;
        if (aVar != null) {
            aVar.invoke();
        }
        ((F) q3).getClass();
        O0 o3 = new O0(this);
        addOnAttachStateChangeListener(o3);
        N0 n6 = new N0(this);
        com.bumptech.glide.d.J(this).f37571a.add(n6);
        this.f11910e = new ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1(this, o3, n6);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3) {
        b();
        super.addView(view, i3);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z10) {
        b();
        return super.addViewInLayout(view, i3, layoutParams, z10);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, int i10) {
        b();
        super.addView(view, i3, i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i3, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
