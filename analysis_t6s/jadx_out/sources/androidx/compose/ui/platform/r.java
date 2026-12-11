package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.foundation.text2.input.internal.C0527a;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.snapshots.C0702a;
import androidx.compose.ui.focus.AbstractC0716a;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.graphics.C0721d;
import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.C0784p;
import androidx.compose.ui.node.C0792y;
import androidx.compose.ui.node.InterfaceC0778j;
import androidx.compose.ui.node.LayoutNode$UsageByParent;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.compose.ui.text.font.C0850a;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0874g0;
import androidx.core.view.AbstractC0895s;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0949g;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends ViewGroup implements androidx.compose.ui.node.f0, androidx.compose.ui.node.k0, InterfaceC0949g {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static Method f11985b1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static Class f11986v0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public W f11987A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0813j0 f11988B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public T.a f11989C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f11990D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final androidx.compose.ui.node.P f11991E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final V f11992F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f11993G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int[] f11994H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final float[] f11995I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final float[] f11996J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final float[] f11997K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f11998L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f11999M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public long f12000N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f12001O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final C0682i0 f12002P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final androidx.compose.runtime.D f12003Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public Function1 f12004R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0812j f12005S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final ViewTreeObserverOnScrollChangedListenerC0814k f12006T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final ViewTreeObserverOnTouchModeChangeListenerC0816l f12007U;
    public final androidx.compose.ui.text.input.A V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final androidx.compose.ui.text.input.x f12008W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.coroutines.h f12009a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AtomicReference f12010a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12011b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final C0803e0 f12012b0;
    public final boolean c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final C0817l0 f12013c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.node.D f12014d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final C0682i0 f12015d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T.d f12016e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f12017e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.focus.l f12018f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final C0682i0 f12019f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewOnDragListenerC0811i0 f12020g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final H.b f12021g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Y0 f12022h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final I.c f12023h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G1.d f12024i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final androidx.compose.ui.modifier.d f12025i0;
    public final androidx.compose.ui.node.B j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final P f12026j0;
    public final r k;
    public MotionEvent k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final androidx.compose.ui.semantics.q f12027l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f12028l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final E f12029m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final X1.b f12030m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final E.g f12031n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f12032n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f12033o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final B4.z f12034o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f12035p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final RunnableC0826q f12036p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12037q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f12038q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.compose.ui.input.pointer.e f12039r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final p051dc.a f12040r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final androidx.compose.ui.input.pointer.r f12041s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final X f12042s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Function1 f12043t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f12044t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final E.a f12045u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final C0824p f12046u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f12047v;
    public final C0810i w;
    public final C0808h x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.compose.ui.node.h0 f12048y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f12049z;

    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.ui.platform.j] */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.ui.platform.k] */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.platform.l] */
    public r(Context context, kotlin.coroutines.h hVar) {
        super(context);
        this.f12009a = hVar;
        this.f12011b = F.c.f1551d;
        this.c = true;
        this.f12014d = new androidx.compose.ui.node.D();
        this.f12016e = p095h3.d.i(context);
        EmptySemanticsElement emptySemanticsElement = EmptySemanticsElement.f12089a;
        this.f12018f = new androidx.compose.ui.focus.l(new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$focusOwner$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((p051dc.a) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(p051dc.a aVar) {
                androidx.compose.runtime.collection.d dVar = this.this$0.f12032n0;
                if (dVar.g(aVar)) {
                    return;
                }
                dVar.b(aVar);
            }
        });
        new AndroidComposeView$dragAndDropModifierOnDragListener$1(this);
        ViewOnDragListenerC0811i0 viewOnDragListenerC0811i0 = new ViewOnDragListenerC0811i0();
        this.f12020g = viewOnDragListenerC0811i0;
        this.f12022h = new Y0();
        androidx.compose.ui.p pVarA = androidx.compose.ui.input.key.a.a(androidx.compose.ui.m.f11532a, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return m329invokeZmokQxo(((J.b) obj).f2837a);
            }

            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m329invokeZmokQxo(KeyEvent keyEvent) {
                androidx.compose.ui.focus.c cVar;
                this.this$0.getClass();
                long jD = J.c.D(keyEvent);
                if (J.a.a(jD, J.a.f2831h)) {
                    cVar = new androidx.compose.ui.focus.c(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (J.a.a(jD, J.a.f2829f)) {
                    cVar = new androidx.compose.ui.focus.c(4);
                } else if (J.a.a(jD, J.a.f2828e)) {
                    cVar = new androidx.compose.ui.focus.c(3);
                } else {
                    if (J.a.a(jD, J.a.c) ? true : J.a.a(jD, J.a.k)) {
                        cVar = new androidx.compose.ui.focus.c(5);
                    } else {
                        if (J.a.a(jD, J.a.f2827d) ? true : J.a.a(jD, J.a.f2833l)) {
                            cVar = new androidx.compose.ui.focus.c(6);
                        } else {
                            if (J.a.a(jD, J.a.f2830g) ? true : J.a.a(jD, J.a.f2832i) ? true : J.a.a(jD, J.a.f2834m)) {
                                cVar = new androidx.compose.ui.focus.c(7);
                            } else {
                                cVar = J.a.a(jD, J.a.f2826b) ? true : J.a.a(jD, J.a.j) ? new androidx.compose.ui.focus.c(8) : null;
                            }
                        }
                    }
                }
                if (cVar != null) {
                    if (J.c.G(keyEvent) == 2) {
                        return Boolean.valueOf(((androidx.compose.ui.focus.l) this.this$0.getFocusOwner()).c(cVar.f11069a));
                    }
                }
                return Boolean.FALSE;
            }
        });
        androidx.compose.ui.p pVarA2 = androidx.compose.ui.input.rotary.a.a(new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$rotaryInputModifier$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(L.b bVar) {
                return Boolean.FALSE;
            }
        });
        this.f12024i = new G1.d(23);
        androidx.compose.ui.node.B b10 = new androidx.compose.ui.node.B(3);
        b10.W(androidx.compose.ui.layout.Y.f11489b);
        b10.U(getDensity());
        b10.X(emptySemanticsElement.f0(pVarA2).f0(((androidx.compose.ui.focus.l) getFocusOwner()).f11080d).f0(pVarA).f0(viewOnDragListenerC0811i0.c));
        this.j = b10;
        this.k = this;
        this.f12027l = new androidx.compose.ui.semantics.q(getRoot());
        E e10 = new E(this);
        this.f12029m = e10;
        this.f12031n = new E.g();
        this.f12033o = new ArrayList();
        this.f12039r = new androidx.compose.ui.input.pointer.e();
        androidx.compose.ui.node.B root = getRoot();
        androidx.compose.ui.input.pointer.r rVar = new androidx.compose.ui.input.pointer.r();
        rVar.f11432b = root;
        rVar.c = new X1.b((androidx.compose.ui.node.r) root.f11577z.c);
        rVar.f11433d = new org.bouncycastle.jcajce.util.a(20);
        rVar.f11434e = new C0784p();
        this.f12041s = rVar;
        this.f12043t = new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$configurationChangeObserver$1
            public final void invoke(Configuration configuration) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Configuration) obj);
                return kotlin.m.f33901a;
            }
        };
        int i3 = Build.VERSION.SDK_INT;
        this.f12045u = i3 >= 26 ? new E.a(this, getAutofillTree()) : null;
        this.w = new C0810i(context);
        C0808h c0808h = new C0808h();
        Object systemService = context.getSystemService("accessibility");
        kotlin.jvm.internal.h.e(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.x = c0808h;
        this.f12048y = new androidx.compose.ui.node.h0(new AndroidComposeView$snapshotObserver$1(this));
        this.f11991E = new androidx.compose.ui.node.P(getRoot());
        this.f11992F = new V(ViewConfiguration.get(context));
        this.f11993G = ve.a.k(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.f11994H = new int[]{0, 0};
        float[] fArrA = androidx.compose.ui.graphics.I.a();
        this.f11995I = fArrA;
        this.f11996J = androidx.compose.ui.graphics.I.a();
        this.f11997K = androidx.compose.ui.graphics.I.a();
        this.f11998L = -1L;
        this.f12000N = F.c.c;
        this.f12001O = true;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f12002P = C0663c.J(null, t3);
        this.f12003Q = C0663c.A(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidComposeView$viewTreeOwners$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0820n invoke() {
                return this.this$0.get_viewTreeOwners();
            }
        });
        this.f12005S = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.j
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f11964a.F();
            }
        };
        this.f12006T = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.k
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f11967a.F();
            }
        };
        this.f12007U = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.l
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z10) {
                this.f11970a.f12023h0.f2559b.setValue(new I.a(z10 ? 1 : 2));
            }
        };
        androidx.compose.ui.text.input.A a2 = new androidx.compose.ui.text.input.A(getView(), this);
        this.V = a2;
        this.f12008W = new androidx.compose.ui.text.input.x((androidx.compose.ui.text.input.r) L.f11848a.invoke(a2));
        this.f12010a0 = new AtomicReference(null);
        this.f12012b0 = new C0803e0(getTextInputService());
        this.f12013c0 = new C0817l0();
        C0850a c0850a = new C0850a();
        context.getApplicationContext();
        this.f12015d0 = C0663c.J(new androidx.compose.ui.text.font.l(c0850a, Z4.f.a(context)), androidx.compose.runtime.T.f10669d);
        this.f12017e0 = i3 >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        LayoutDirection layoutDirection2 = (layoutDirection == 0 || layoutDirection != 1) ? LayoutDirection.Ltr : LayoutDirection.Rtl;
        this.f12019f0 = C0663c.J(layoutDirection2, t3);
        this.f12021g0 = new H.b(this);
        this.f12023h0 = new I.c(new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$_inputModeManager$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                return m327invokeiuPiT84(((I.a) obj).f2557a);
            }

            /* JADX INFO: renamed from: invoke-iuPiT84, reason: not valid java name */
            public final Boolean m327invokeiuPiT84(int i10) {
                boolean zRequestFocusFromTouch = true;
                if (i10 == 1) {
                    zRequestFocusFromTouch = this.this$0.isInTouchMode();
                } else if (i10 != 2) {
                    zRequestFocusFromTouch = false;
                } else if (this.this$0.isInTouchMode()) {
                    zRequestFocusFromTouch = this.this$0.requestFocusFromTouch();
                }
                return Boolean.valueOf(zRequestFocusFromTouch);
            }
        }, isInTouchMode() ? 1 : 2);
        this.f12025i0 = new androidx.compose.ui.modifier.d(this);
        this.f12026j0 = new P(this);
        this.f12030m0 = new X1.b(18);
        this.f12032n0 = new androidx.compose.runtime.collection.d(new p051dc.a[16]);
        this.f12034o0 = new B4.z(this, 14);
        this.f12036p0 = new RunnableC0826q(this, 2);
        this.f12040r0 = new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidComposeView$resendMotionEventOnLayout$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m332invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m332invoke() {
                MotionEvent motionEvent = this.this$0.k0;
                if (motionEvent != null) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 7 || actionMasked == 9) {
                        this.this$0.f12028l0 = SystemClock.uptimeMillis();
                        r rVar2 = this.this$0;
                        rVar2.post(rVar2.f12034o0);
                    }
                }
            }
        };
        this.f12042s0 = i3 >= 29 ? new Z() : new Y(fArrA);
        setWillNotDraw(false);
        setFocusable(true);
        if (i3 >= 26) {
            K.f11846a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        AbstractC0872f0.o(this, e10);
        setOnDragListener(viewOnDragListenerC0811i0);
        getRoot().c(this);
        if (i3 >= 29) {
            G.f11835a.a(this);
        }
        this.f12046u0 = new C0824p(this);
    }

    public static final void b(r rVar, int i3, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        Integer num;
        E e10 = rVar.f12029m;
        if (kotlin.jvm.internal.h.b(str, e10.f11801E)) {
            Integer num2 = (Integer) e10.f11799C.get(Integer.valueOf(i3));
            if (num2 != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num2.intValue());
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.h.b(str, e10.f11802F) || (num = (Integer) e10.f11800D.get(Integer.valueOf(i3))) == null) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
    }

    public static void f(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof r) {
                ((r) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                f((ViewGroup) childAt);
            }
        }
    }

    public static long g(int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == Integer.MIN_VALUE) {
            return (((long) 0) << 32) | ((long) size);
        }
        if (mode == 0) {
            return (((long) 0) << 32) | ((long) Integer.MAX_VALUE);
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return j | (j << 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C0820n get_viewTreeOwners() {
        return (C0820n) this.f12002P.getValue();
    }

    public static View h(int i3, View view) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (kotlin.jvm.internal.h.b(declaredMethod.invoke(view, null), Integer.valueOf(i3))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View viewH = h(i3, viewGroup.getChildAt(i10));
                    if (viewH != null) {
                        return viewH;
                    }
                }
            }
        }
        return null;
    }

    public static void k(androidx.compose.ui.node.B b10) {
        b10.w();
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i3 = dVarS.c;
        if (i3 > 0) {
            Object[] objArr = dVarS.f10719a;
            int i10 = 0;
            do {
                k((androidx.compose.ui.node.B) objArr[i10]);
                i10++;
            } while (i10 < i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    public static boolean n(MotionEvent motionEvent) {
        boolean z10;
        float x = motionEvent.getX();
        if (Float.isInfinite(x) || Float.isNaN(x)) {
            z10 = true;
        } else {
            float y6 = motionEvent.getY();
            if (Float.isInfinite(y6) || Float.isNaN(y6)) {
                z10 = true;
            } else {
                float rawX = motionEvent.getRawX();
                if (Float.isInfinite(rawX) || Float.isNaN(rawX)) {
                    z10 = true;
                } else {
                    float rawY = motionEvent.getRawY();
                    if (Float.isInfinite(rawY) || Float.isNaN(rawY)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
        }
        if (!z10) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i3 = 1; i3 < pointerCount; i3++) {
                float x8 = motionEvent.getX(i3);
                if (Float.isInfinite(x8) || Float.isNaN(x8)) {
                    z10 = true;
                } else {
                    float y10 = motionEvent.getY(i3);
                    if (Float.isInfinite(y10) || Float.isNaN(y10) || (Build.VERSION.SDK_INT >= 29 && !C0832t0.f12060a.a(motionEvent, i3))) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    break;
                }
            }
        }
        return z10;
    }

    private void setFontFamilyResolver(androidx.compose.ui.text.font.j jVar) {
        this.f12015d0.setValue(jVar);
    }

    private void setLayoutDirection(LayoutDirection layoutDirection) {
        this.f12019f0.setValue(layoutDirection);
    }

    private final void set_viewTreeOwners(C0820n c0820n) {
        this.f12002P.setValue(c0820n);
    }

    public final void A(androidx.compose.ui.node.B b10) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (b10 != null) {
            while (b10 != null && b10.f11548A.f11634o.k == LayoutNode$UsageByParent.InMeasureBlock) {
                if (!this.f11990D) {
                    androidx.compose.ui.node.B bP = b10.p();
                    if (bP == null) {
                        break;
                    }
                    long j = ((androidx.compose.ui.node.r) bP.f11577z.c).f11485d;
                    if (T.a.g(j) && T.a.f(j)) {
                        break;
                    }
                }
                b10 = b10.p();
            }
            if (b10 == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long B(long j) {
        y();
        float fD = F.c.d(j) - F.c.d(this.f12000N);
        float fE = F.c.e(j) - F.c.e(this.f12000N);
        return androidx.compose.ui.graphics.I.b(p000a.a.b(fD, fE), this.f11997K);
    }

    public final int C(MotionEvent motionEvent) {
        Object obj;
        if (this.f12044t0) {
            this.f12044t0 = false;
            int metaState = motionEvent.getMetaState();
            this.f12022h.getClass();
            Y0.f11901b.setValue(new androidx.compose.ui.input.pointer.v(metaState));
        }
        androidx.compose.ui.input.pointer.e eVar = this.f12039r;
        X1.b bVarA = eVar.a(motionEvent, this);
        androidx.compose.ui.input.pointer.r rVar = this.f12041s;
        if (bVarA == null) {
            rVar.d();
            return 0;
        }
        List list = (List) bVarA.f5600b;
        int size = list.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i3 = size - 1;
            obj = list.get(size);
            if (((androidx.compose.ui.input.pointer.q) obj).f11426e) {
                break;
            }
            if (i3 < 0) {
                obj = null;
                break;
            }
            size = i3;
        }
        androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) obj;
        if (qVar != null) {
            this.f12011b = qVar.f11425d;
        }
        int iC = rVar.c(bVarA, this, o(motionEvent));
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iC & 1) != 0) {
            return iC;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        eVar.c.delete(pointerId);
        eVar.f11391b.delete(pointerId);
        return iC;
    }

    public final void D(MotionEvent motionEvent, int i3, long j, boolean z10) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i3 != 9 && i3 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i10 = 0; i10 < pointerCount; i10++) {
            pointerPropertiesArr[i10] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i11 = 0; i11 < pointerCount; i11++) {
            pointerCoordsArr[i11] = new MotionEvent.PointerCoords();
        }
        int i12 = 0;
        while (i12 < pointerCount) {
            int i13 = ((actionIndex < 0 || i12 < actionIndex) ? 0 : 1) + i12;
            motionEvent.getPointerProperties(i13, pointerPropertiesArr[i12]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i12];
            motionEvent.getPointerCoords(i13, pointerCoords);
            long jQ = q(p000a.a.b(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = F.c.d(jQ);
            pointerCoords.y = F.c.e(jQ);
            i12++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i3, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z10 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        X1.b bVarA = this.f12039r.a(motionEventObtain, this);
        kotlin.jvm.internal.h.d(bVarA);
        this.f12041s.c(bVarA, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final CoroutineSingletons E(Function2 function2, ContinuationImpl continuationImpl) {
        AndroidComposeView$textInputSession$1 androidComposeView$textInputSession$1;
        if (continuationImpl instanceof AndroidComposeView$textInputSession$1) {
            androidComposeView$textInputSession$1 = (AndroidComposeView$textInputSession$1) continuationImpl;
            int i3 = androidComposeView$textInputSession$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                androidComposeView$textInputSession$1.label = i3 - Integer.MIN_VALUE;
            } else {
                androidComposeView$textInputSession$1 = new AndroidComposeView$textInputSession$1(this, continuationImpl);
            }
        } else {
            androidComposeView$textInputSession$1 = new AndroidComposeView$textInputSession$1(this, continuationImpl);
        }
        Object obj = androidComposeView$textInputSession$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = androidComposeView$textInputSession$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            Function1 function1 = new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$textInputSession$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final O invoke(kotlinx.coroutines.B b10) {
                    r rVar = this.this$0;
                    return new O(rVar, rVar.getTextInputService(), b10);
                }
            };
            androidComposeView$textInputSession$1.label = 1;
            if (androidx.compose.ui.a.d(this.f12010a0, function1, function2, androidComposeView$textInputSession$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final void F() {
        int[] iArr = this.f11994H;
        getLocationOnScreen(iArr);
        long j = this.f11993G;
        int i3 = T.i.c;
        int i10 = (int) (j >> 32);
        int i11 = (int) (j & 4294967295L);
        boolean z10 = false;
        int i12 = iArr[0];
        if (i10 != i12 || i11 != iArr[1]) {
            this.f11993G = ve.a.k(i12, iArr[1]);
            if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
                getRoot().f11548A.f11634o.w0();
                z10 = true;
            }
        }
        this.f11991E.b(z10);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        E.a aVar;
        if (Build.VERSION.SDK_INT < 26 || (aVar = this.f12045u) == null) {
            return;
        }
        A6.a.g(aVar, sparseArray);
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void c(androidx.p011lifecycle.C c) {
        setShowLayoutBounds(C0817l0.a());
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i3) {
        return this.f12029m.g(i3, this.f12011b, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i3) {
        return this.f12029m.g(i3, this.f12011b, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z10;
        if (!isAttachedToWindow()) {
            k(getRoot());
        }
        r(true);
        synchronized (androidx.compose.runtime.snapshots.l.c) {
            androidx.collection.w wVar = ((C0702a) androidx.compose.runtime.snapshots.l.j.get()).f10914h;
            z10 = wVar != null && wVar.c();
        }
        if (z10) {
            androidx.compose.runtime.snapshots.l.a();
        }
        this.f12037q = true;
        G1.d dVar = this.f12024i;
        C0721d c0721d = (C0721d) dVar.f2105b;
        Canvas canvas2 = c0721d.f11234a;
        c0721d.f11234a = canvas;
        getRoot().h(c0721d);
        ((C0721d) dVar.f2105b).f11234a = canvas2;
        if (!this.f12033o.isEmpty()) {
            int size = this.f12033o.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((androidx.compose.ui.node.d0) this.f12033o.get(i3)).k();
            }
        }
        if (T0.f11881u) {
            int iSave = canvas.save();
            canvas.clipRect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.f12033o.clear();
        this.f12037q = false;
        ArrayList arrayList = this.f12035p;
        if (arrayList != null) {
            this.f12033o.addAll(arrayList);
            arrayList.clear();
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        float fA;
        L.a aVar;
        int size;
        androidx.compose.ui.node.U u3;
        androidx.compose.ui.o oVarE;
        androidx.compose.ui.node.U u5;
        if (motionEvent.getActionMasked() != 8) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            if (n(motionEvent) || !isAttachedToWindow()) {
                return super.dispatchGenericMotionEvent(motionEvent);
            }
            return (j(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f10 = -motionEvent.getAxisValue(26);
        Context context = getContext();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            Method method = AbstractC0874g0.f12750a;
            fA = AbstractC0895s.b(viewConfiguration);
        } else {
            fA = AbstractC0874g0.a(viewConfiguration, context);
        }
        L.b bVar = new L.b(motionEvent.getEventTime(), motionEvent.getDeviceId(), fA * f10, (i3 >= 26 ? AbstractC0895s.a(viewConfiguration) : AbstractC0874g0.a(viewConfiguration, getContext())) * f10);
        androidx.compose.ui.focus.w wVarF = AbstractC0716a.f(((androidx.compose.ui.focus.l) getFocusOwner()).f11078a);
        if (wVarF != null) {
            androidx.compose.ui.o oVar = wVarF.f11757a;
            if (!oVar.f11766m) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.o oVar2 = oVar.f11760e;
            androidx.compose.ui.node.B bZ = androidx.compose.ui.node.E.z(wVarF);
            loop0: while (true) {
                if (bZ == null) {
                    oVarE = null;
                    break;
                }
                if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 16384) != 0) {
                    while (oVar2 != null) {
                        if ((oVar2.c & 16384) != 0) {
                            androidx.compose.runtime.collection.d dVar = null;
                            oVarE = oVar2;
                            while (oVarE != null) {
                                if (oVarE instanceof L.a) {
                                    break loop0;
                                }
                                if ((oVarE.c & 16384) != 0 && (oVarE instanceof AbstractC0779k)) {
                                    int i10 = 0;
                                    for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                        if ((oVar3.c & 16384) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                oVarE = oVar3;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (oVarE != null) {
                                                    dVar.b(oVarE);
                                                    oVarE = null;
                                                }
                                                dVar.b(oVar3);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                oVarE = androidx.compose.ui.node.E.e(dVar);
                            }
                        }
                        oVar2 = oVar2.f11760e;
                    }
                }
                bZ = bZ.p();
                oVar2 = (bZ == null || (u5 = bZ.f11577z) == null) ? null : (androidx.compose.ui.node.m0) u5.f11668e;
            }
            aVar = (L.a) oVarE;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            L.a aVar2 = aVar;
            androidx.compose.ui.o oVar4 = aVar2.f11757a;
            if (!oVar4.f11766m) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.o oVar5 = oVar4.f11760e;
            androidx.compose.ui.node.B bZ2 = androidx.compose.ui.node.E.z(aVar);
            ArrayList arrayList = null;
            while (bZ2 != null) {
                if ((((androidx.compose.ui.o) bZ2.f11577z.f11669f).f11759d & 16384) != 0) {
                    while (oVar5 != null) {
                        if ((oVar5.c & 16384) != 0) {
                            androidx.compose.ui.o oVarE2 = oVar5;
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (oVarE2 != null) {
                                if (oVarE2 instanceof L.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(oVarE2);
                                } else if ((oVarE2.c & 16384) != 0 && (oVarE2 instanceof AbstractC0779k)) {
                                    int i11 = 0;
                                    for (androidx.compose.ui.o oVar6 = ((AbstractC0779k) oVarE2).f11733o; oVar6 != null; oVar6 = oVar6.f11761f) {
                                        if ((oVar6.c & 16384) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                oVarE2 = oVar6;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (oVarE2 != null) {
                                                    dVar2.b(oVarE2);
                                                    oVarE2 = null;
                                                }
                                                dVar2.b(oVar6);
                                            }
                                        }
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                oVarE2 = androidx.compose.ui.node.E.e(dVar2);
                            }
                        }
                        oVar5 = oVar5.f11760e;
                    }
                }
                bZ2 = bZ2.p();
                oVar5 = (bZ2 == null || (u3 = bZ2.f11577z) == null) ? null : (androidx.compose.ui.node.m0) u3.f11668e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i12 = size - 1;
                    ((L.a) arrayList.get(size)).getClass();
                    if (i12 < 0) {
                        break;
                    }
                    size = i12;
                }
            }
            androidx.compose.ui.o oVarE3 = aVar2.f11757a;
            androidx.compose.runtime.collection.d dVar3 = null;
            while (oVarE3 != null) {
                if (oVarE3 instanceof L.a) {
                } else if ((oVarE3.c & 16384) != 0 && (oVarE3 instanceof AbstractC0779k)) {
                    int i13 = 0;
                    for (androidx.compose.ui.o oVar7 = ((AbstractC0779k) oVarE3).f11733o; oVar7 != null; oVar7 = oVar7.f11761f) {
                        if ((oVar7.c & 16384) != 0) {
                            i13++;
                            if (i13 == 1) {
                                oVarE3 = oVar7;
                            } else {
                                if (dVar3 == null) {
                                    dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                }
                                if (oVarE3 != null) {
                                    dVar3.b(oVarE3);
                                    oVarE3 = null;
                                }
                                dVar3.b(oVar7);
                            }
                        }
                    }
                    if (i13 == 1) {
                    }
                }
                oVarE3 = androidx.compose.ui.node.E.e(dVar3);
            }
            androidx.compose.ui.o oVarE4 = aVar2.f11757a;
            androidx.compose.runtime.collection.d dVar4 = null;
            while (oVarE4 != null) {
                if (oVarE4 instanceof L.a) {
                    Function1 function1 = ((L.a) oVarE4).f3141n;
                    if (function1 != null ? ((Boolean) function1.invoke(bVar)).booleanValue() : false) {
                        return true;
                    }
                } else if ((oVarE4.c & 16384) != 0 && (oVarE4 instanceof AbstractC0779k)) {
                    int i14 = 0;
                    for (androidx.compose.ui.o oVar8 = ((AbstractC0779k) oVarE4).f11733o; oVar8 != null; oVar8 = oVar8.f11761f) {
                        if ((oVar8.c & 16384) != 0) {
                            i14++;
                            if (i14 == 1) {
                                oVarE4 = oVar8;
                            } else {
                                if (dVar4 == null) {
                                    dVar4 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                }
                                if (oVarE4 != null) {
                                    dVar4.b(oVarE4);
                                    oVarE4 = null;
                                }
                                dVar4.b(oVar8);
                            }
                        }
                    }
                    if (i14 == 1) {
                    }
                }
                oVarE4 = androidx.compose.ui.node.E.e(dVar4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    Function1 function2 = ((L.a) arrayList.get(i15)).f3141n;
                    if (function2 != null ? ((Boolean) function2.invoke(bVar)).booleanValue() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:73:0x0140  */
    /* JADX WARN: Code duplicated, block: B:75:0x0147 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int iA;
        androidx.compose.ui.node.U u3;
        boolean z10;
        boolean z11 = this.f12038q0;
        RunnableC0826q runnableC0826q = this.f12036p0;
        if (z11) {
            removeCallbacks(runnableC0826q);
            runnableC0826q.run();
        }
        if (!n(motionEvent) && isAttachedToWindow()) {
            E e10 = this.f12029m;
            r rVar = e10.f11810a;
            AccessibilityManager accessibilityManager = e10.f11812d;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    rVar.r(true);
                    C0784p c0784p = new C0784p();
                    androidx.compose.ui.node.B root = rVar.getRoot();
                    long jB = p000a.a.b(x, y6);
                    C0792y c0792y = androidx.compose.ui.node.B.f11544J;
                    androidx.compose.ui.node.U u5 = root.f11577z;
                    ((androidx.compose.ui.node.Y) u5.f11667d).R0(androidx.compose.ui.node.Y.f11680H, ((androidx.compose.ui.node.Y) u5.f11667d).L0(jB), c0784p, true, true);
                    androidx.compose.ui.o oVar = (androidx.compose.ui.o) kotlin.collections.s.M0(c0784p);
                    androidx.compose.ui.node.B bZ = oVar != null ? androidx.compose.ui.node.E.z(oVar) : null;
                    if (bZ == null || (u3 = bZ.f11577z) == null || !u3.h(8)) {
                        iA = Integer.MIN_VALUE;
                    } else {
                        androidx.compose.ui.semantics.p pVarA = androidx.compose.ui.semantics.l.a(bZ, false);
                        androidx.compose.ui.node.Y yC = pVarA.c();
                        if (yC != null ? yC.U0() : false) {
                            z10 = false;
                        } else {
                            if (pVarA.f12132d.f12126a.containsKey(androidx.compose.ui.semantics.r.f12151m)) {
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        }
                        if (z10 && rVar.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(bZ) == null) {
                            iA = e10.A(bZ.f11558b);
                        } else {
                            iA = Integer.MIN_VALUE;
                        }
                    }
                    rVar.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    int i3 = e10.f11811b;
                    if (i3 != iA) {
                        e10.f11811b = iA;
                        E.F(e10, iA, 128, null, 12);
                        E.F(e10, i3, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i10 = e10.f11811b;
                    if (i10 == Integer.MIN_VALUE) {
                        rVar.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
                    } else if (i10 != Integer.MIN_VALUE) {
                        e10.f11811b = Integer.MIN_VALUE;
                        E.F(e10, Integer.MIN_VALUE, 128, null, 12);
                        E.F(e10, i10, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && o(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.k0;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.k0 = MotionEvent.obtainNoHistory(motionEvent);
                        this.f12038q0 = true;
                        post(runnableC0826q);
                        return false;
                    }
                } else if ((j(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (p(motionEvent)) {
                if ((j(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:192:0x046a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:265:0x053d A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v13, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v14, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r6v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v93 */
    /* JADX WARN: Type inference failed for: r7v94 */
    /* JADX WARN: Type inference failed for: r7v95 */
    /* JADX WARN: Type inference failed for: r7v96 */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        androidx.compose.ui.o oVar;
        int size;
        androidx.compose.ui.node.U u3;
        ?? E6;
        androidx.compose.ui.node.U u5;
        long j;
        int iNumberOfTrailingZeros2;
        long j2;
        long[] jArr;
        int i3;
        if (!isFocused()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int metaState = keyEvent.getMetaState();
        this.f12022h.getClass();
        Y0.f11901b.setValue(new androidx.compose.ui.input.pointer.v(metaState));
        androidx.compose.ui.focus.l lVar = (androidx.compose.ui.focus.l) getFocusOwner();
        lVar.getClass();
        long j3 = p095h3.d.j(keyEvent.getKeyCode());
        int iG = J.c.G(keyEvent);
        int i10 = 1;
        int i11 = -862048943;
        if (iG != 2) {
            if (iG == 1) {
                androidx.collection.q qVar = lVar.f11082f;
                if (qVar != null && qVar.a(j3)) {
                    androidx.collection.q qVar2 = lVar.f11082f;
                    if (qVar2 != null) {
                        int iHashCode = Long.hashCode(j3) * (-862048943);
                        int i12 = iHashCode ^ (iHashCode << 16);
                        int i13 = i12 & 127;
                        int i14 = qVar2.c;
                        int i15 = (i12 >>> 7) & i14;
                        int i16 = 0;
                        loop19: while (true) {
                            long[] jArr2 = qVar2.f8077a;
                            int i17 = i15 >> 3;
                            int i18 = (i15 & 7) << 3;
                            long j9 = ((jArr2[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr2[i17] >>> i18);
                            long j10 = (((long) i13) * 72340172838076673L) ^ j9;
                            for (long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j11) >> 3) + i15) & i14;
                                if (qVar2.f8078b[iNumberOfTrailingZeros] == j3) {
                                    break loop19;
                                }
                            }
                            if ((j9 & ((~j9) << 6) & (-9187201950435737472L)) != 0) {
                                iNumberOfTrailingZeros = -1;
                                break;
                            }
                            i16 += 8;
                            i15 = (i15 + i16) & i14;
                        }
                        if (iNumberOfTrailingZeros >= 0) {
                            qVar2.f8079d--;
                            long[] jArr3 = qVar2.f8077a;
                            int i19 = iNumberOfTrailingZeros >> 3;
                            int i20 = (iNumberOfTrailingZeros & 7) << 3;
                            jArr3[i19] = (jArr3[i19] & (~(255 << i20))) | (254 << i20);
                            int i21 = qVar2.c;
                            int i22 = ((iNumberOfTrailingZeros - 7) & i21) + (i21 & 7);
                            int i23 = i22 >> 3;
                            int i24 = (i22 & 7) << 3;
                            jArr3[i23] = (jArr3[i23] & (~(255 << i24))) | (254 << i24);
                        }
                    }
                }
            }
            if (super.dispatchKeyEvent(keyEvent)) {
                return true;
            }
            return false;
        }
        androidx.collection.q qVar3 = lVar.f11082f;
        if (qVar3 == null) {
            qVar3 = new androidx.collection.q(3);
            lVar.f11082f = qVar3;
        }
        androidx.collection.q qVar4 = qVar3;
        int iHashCode2 = Long.hashCode(j3) * (-862048943);
        int i25 = iHashCode2 ^ (iHashCode2 << 16);
        int i26 = i25 >>> 7;
        int i27 = i25 & 127;
        int i28 = qVar4.c;
        int i29 = i26 & i28;
        int i30 = 0;
        loop0: while (true) {
            long[] jArr4 = qVar4.f8077a;
            int i31 = i29 >> 3;
            int i32 = (i29 & 7) << 3;
            int i33 = i11;
            long j12 = (jArr4[i31] >>> i32) | ((jArr4[i31 + i10] << (64 - i32)) & ((-i32) >> 63));
            long j13 = i27;
            int i34 = i10;
            long j14 = j12 ^ (j13 * 72340172838076673L);
            for (long j15 = (~j14) & (j14 - 72340172838076673L) & (-9187201950435737472L); j15 != 0; j15 &= j15 - 1) {
                iNumberOfTrailingZeros2 = (i29 + (Long.numberOfTrailingZeros(j15) >> 3)) & i28;
                if (qVar4.f8078b[iNumberOfTrailingZeros2] == j3) {
                    break loop0;
                }
            }
            if ((((~j12) << 6) & j12 & (-9187201950435737472L)) != 0) {
                int iB = qVar4.b(i26);
                if (qVar4.f8080e != 0 || ((qVar4.f8077a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    j = 128;
                } else {
                    int i35 = qVar4.c;
                    if (i35 > 8) {
                        j2 = 128;
                        if (Long.compare((((long) qVar4.f8079d) * 32) ^ Long.MIN_VALUE, (((long) i35) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr5 = qVar4.f8077a;
                            int i36 = qVar4.c;
                            int i37 = 0;
                            int i38 = 0;
                            while (i37 < i36) {
                                int i39 = i37 >> 3;
                                int i40 = (i37 & 7) << 3;
                                if (((jArr5[i39] >> i40) & 255) == 254) {
                                    long[] jArr6 = qVar4.f8077a;
                                    i3 = i37;
                                    int i41 = i38;
                                    jArr6[i39] = (jArr6[i39] & (~(255 << i40))) | (128 << i40);
                                    int i42 = qVar4.c;
                                    int i43 = ((i3 - 7) & i42) + (i42 & 7);
                                    int i44 = i43 >> 3;
                                    int i45 = (i43 & 7) << 3;
                                    jArr6[i44] = (jArr6[i44] & (~(255 << i45))) | (128 << i45);
                                    i38 = i41 + 1;
                                } else {
                                    i3 = i37;
                                }
                                i37 = i3 + 1;
                            }
                            qVar4.f8080e += i38;
                        }
                        j = j2;
                        iB = qVar4.b(i26);
                    } else {
                        j2 = 128;
                    }
                    int iB2 = androidx.collection.A.b(qVar4.c);
                    long[] jArr7 = qVar4.f8077a;
                    long[] jArr8 = qVar4.f8078b;
                    qVar4.c(iB2);
                    long[] jArr9 = qVar4.f8078b;
                    int i46 = 0;
                    for (int i47 = qVar4.c; i46 < i47; i47 = i47) {
                        if (((jArr7[i46 >> 3] >> ((i46 & 7) << 3)) & 255) < j2) {
                            long j16 = jArr8[i46];
                            int iHashCode3 = Long.hashCode(j16) * i33;
                            int i48 = iHashCode3 ^ (iHashCode3 << 16);
                            int iB3 = qVar4.b(i48 >>> 7);
                            jArr = jArr9;
                            long j17 = i48 & 127;
                            long[] jArr10 = qVar4.f8077a;
                            int i49 = iB3 >> 3;
                            int i50 = (iB3 & 7) << 3;
                            jArr10[i49] = (jArr10[i49] & (~(255 << i50))) | (j17 << i50);
                            int i51 = qVar4.c;
                            int i52 = ((iB3 - 7) & i51) + (i51 & 7);
                            int i53 = i52 >> 3;
                            int i54 = (i52 & 7) << 3;
                            jArr10[i53] = (jArr10[i53] & (~(255 << i54))) | (j17 << i54);
                            jArr[iB3] = j16;
                        } else {
                            jArr = jArr9;
                        }
                        i46++;
                        jArr9 = jArr;
                        jArr8 = jArr8;
                        j2 = j2;
                    }
                    j = j2;
                    iB = qVar4.b(i26);
                }
                iNumberOfTrailingZeros2 = iB;
                qVar4.f8079d++;
                int i55 = qVar4.f8080e;
                long[] jArr11 = qVar4.f8077a;
                int i56 = iNumberOfTrailingZeros2 >> 3;
                long j18 = jArr11[i56];
                int i57 = (iNumberOfTrailingZeros2 & 7) << 3;
                qVar4.f8080e = i55 - (((j18 >> i57) & 255) == j ? i34 : 0);
                jArr11[i56] = (j18 & (~(255 << i57))) | (j13 << i57);
                int i58 = qVar4.c;
                int i59 = ((iNumberOfTrailingZeros2 - 7) & i58) + (i58 & 7);
                int i60 = i59 >> 3;
                int i61 = (i59 & 7) << 3;
                jArr11[i60] = (jArr11[i60] & (~(255 << i61))) | (j13 << i61);
                break;
            }
            i30 += 8;
            i29 = (i29 + i30) & i28;
            i11 = i33;
            i10 = i34;
        }
        qVar4.f8078b[iNumberOfTrailingZeros2] = j3;
        androidx.compose.ui.focus.w wVarF = AbstractC0716a.f(lVar.f11078a);
        if (wVarF == null) {
            throw new IllegalStateException("Event can't be processed because we do not have an active focus target.");
        }
        androidx.compose.ui.o oVar2 = wVarF.f11757a;
        if (!oVar2.f11766m) {
            throw new IllegalStateException("visitLocalDescendants called on an unattached node");
        }
        if ((oVar2.f11759d & 9216) != 0) {
            oVar = null;
            for (androidx.compose.ui.o oVar3 = oVar2.f11761f; oVar3 != null; oVar3 = oVar3.f11761f) {
                int i62 = oVar3.c;
                if ((i62 & 9216) != 0) {
                    if ((i62 & 1024) != 0) {
                        break;
                    }
                    oVar = oVar3;
                }
            }
        } else {
            oVar = null;
        }
        if (oVar == null) {
            androidx.compose.ui.o oVar4 = wVarF.f11757a;
            if (!oVar4.f11766m) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.o oVar5 = oVar4.f11760e;
            androidx.compose.ui.node.B bZ = androidx.compose.ui.node.E.z(wVarF);
            loop3: while (true) {
                if (bZ == null) {
                    E6 = 0;
                    break;
                }
                if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 8192) != 0) {
                    while (oVar5 != null) {
                        if ((oVar5.c & 8192) != 0) {
                            E6 = oVar5;
                            ?? dVar = 0;
                            while (E6 != 0) {
                                if (E6 instanceof J.d) {
                                    break loop3;
                                }
                                if ((E6.c & 8192) != 0 && (E6 instanceof AbstractC0779k)) {
                                    androidx.compose.ui.o oVar6 = ((AbstractC0779k) E6).f11733o;
                                    int i63 = 0;
                                    while (oVar6 != null) {
                                        if ((oVar6.c & 8192) != 0) {
                                            i63++;
                                            if (i63 == 1) {
                                                E6 = E6;
                                                dVar = dVar;
                                                dVar = dVar;
                                                E6 = oVar6;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (E6 != 0) {
                                                    dVar.b(E6);
                                                    E6 = 0;
                                                }
                                                dVar.b(oVar6);
                                            }
                                        } else {
                                            E6 = E6;
                                            dVar = dVar;
                                        }
                                        oVar6 = oVar6.f11761f;
                                        E6 = E6;
                                        dVar = dVar;
                                    }
                                    E6 = E6;
                                    dVar = dVar;
                                    if (i63 == 1) {
                                    }
                                }
                                E6 = androidx.compose.ui.node.E.e(dVar);
                            }
                        }
                        oVar5 = oVar5.f11760e;
                    }
                }
                bZ = bZ.p();
                oVar5 = (bZ == null || (u5 = bZ.f11577z) == null) ? null : (androidx.compose.ui.node.m0) u5.f11668e;
            }
            InterfaceC0778j interfaceC0778j = (J.d) E6;
            oVar = interfaceC0778j != null ? ((androidx.compose.ui.o) interfaceC0778j).f11757a : null;
        }
        if (oVar != null) {
            androidx.compose.ui.o oVar7 = oVar.f11757a;
            if (!oVar7.f11766m) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.o oVar8 = oVar7.f11760e;
            androidx.compose.ui.node.B bZ2 = androidx.compose.ui.node.E.z(oVar);
            ArrayList arrayList = null;
            while (bZ2 != null) {
                if ((((androidx.compose.ui.o) bZ2.f11577z.f11669f).f11759d & 8192) != 0) {
                    while (oVar8 != null) {
                        if ((oVar8.c & 8192) != 0) {
                            androidx.compose.ui.o oVarE = oVar8;
                            androidx.compose.runtime.collection.d dVar2 = null;
                            while (oVarE != null) {
                                if (oVarE instanceof J.d) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(oVarE);
                                } else if ((oVarE.c & 8192) != 0 && (oVarE instanceof AbstractC0779k)) {
                                    int i64 = 0;
                                    for (androidx.compose.ui.o oVar9 = ((AbstractC0779k) oVarE).f11733o; oVar9 != null; oVar9 = oVar9.f11761f) {
                                        if ((oVar9.c & 8192) != 0) {
                                            i64++;
                                            if (i64 == 1) {
                                                oVarE = oVar9;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (oVarE != null) {
                                                    dVar2.b(oVarE);
                                                    oVarE = null;
                                                }
                                                dVar2.b(oVar9);
                                            }
                                        }
                                    }
                                    if (i64 == 1) {
                                    }
                                }
                                oVarE = androidx.compose.ui.node.E.e(dVar2);
                            }
                        }
                        oVar8 = oVar8.f11760e;
                    }
                }
                bZ2 = bZ2.p();
                oVar8 = (bZ2 == null || (u3 = bZ2.f11577z) == null) ? null : (androidx.compose.ui.node.m0) u3.f11668e;
            }
            if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                while (true) {
                    int i65 = size - 1;
                    if (((J.d) arrayList.get(size)).P(keyEvent)) {
                        return true;
                    }
                    if (i65 < 0) {
                        break;
                    }
                    size = i65;
                }
            }
            ?? E10 = oVar.f11757a;
            ?? dVar3 = 0;
            while (E10 != 0) {
                if (E10 instanceof J.d) {
                    if (((J.d) E10).P(keyEvent)) {
                        return true;
                    }
                } else if ((E10.c & 8192) != 0 && (E10 instanceof AbstractC0779k)) {
                    androidx.compose.ui.o oVar10 = ((AbstractC0779k) E10).f11733o;
                    int i66 = 0;
                    while (oVar10 != null) {
                        if ((oVar10.c & 8192) != 0) {
                            i66++;
                            if (i66 == 1) {
                                E10 = E10;
                                dVar3 = dVar3;
                                dVar3 = dVar3;
                                E10 = oVar10;
                            } else {
                                if (dVar3 == 0) {
                                    dVar3 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                }
                                if (E10 != 0) {
                                    dVar3.b(E10);
                                    E10 = 0;
                                }
                                dVar3.b(oVar10);
                            }
                        } else {
                            E10 = E10;
                            dVar3 = dVar3;
                        }
                        oVar10 = oVar10.f11761f;
                        E10 = E10;
                        dVar3 = dVar3;
                    }
                    E10 = E10;
                    dVar3 = dVar3;
                    if (i66 == 1) {
                    }
                }
                E10 = androidx.compose.ui.node.E.e(dVar3);
            }
            ?? E11 = oVar.f11757a;
            ?? dVar4 = 0;
            while (E11 != 0) {
                if (E11 instanceof J.d) {
                    if (((J.d) E11).W(keyEvent)) {
                        return true;
                    }
                } else if ((E11.c & 8192) != 0 && (E11 instanceof AbstractC0779k)) {
                    androidx.compose.ui.o oVar11 = ((AbstractC0779k) E11).f11733o;
                    int i67 = 0;
                    while (oVar11 != null) {
                        if ((oVar11.c & 8192) != 0) {
                            i67++;
                            if (i67 == 1) {
                                E11 = E11;
                                dVar4 = dVar4;
                                dVar4 = dVar4;
                                E11 = oVar11;
                            } else {
                                if (dVar4 == 0) {
                                    dVar4 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                }
                                if (E11 != 0) {
                                    dVar4.b(E11);
                                    E11 = 0;
                                }
                                dVar4.b(oVar11);
                            }
                        } else {
                            E11 = E11;
                            dVar4 = dVar4;
                        }
                        oVar11 = oVar11.f11761f;
                        E11 = E11;
                        dVar4 = dVar4;
                    }
                    E11 = E11;
                    dVar4 = dVar4;
                    if (i67 == 1) {
                    }
                }
                E11 = androidx.compose.ui.node.E.e(dVar4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i68 = 0; i68 < size2; i68++) {
                    if (((J.d) arrayList.get(i68)).W(keyEvent)) {
                        return true;
                    }
                }
            }
        }
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        androidx.compose.ui.focus.w wVarF;
        androidx.compose.ui.node.U u3;
        if (isFocused() && (wVarF = AbstractC0716a.f(((androidx.compose.ui.focus.l) getFocusOwner()).f11078a)) != null) {
            androidx.compose.ui.o oVar = wVarF.f11757a;
            if (!oVar.f11766m) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            androidx.compose.ui.o oVar2 = oVar.f11760e;
            androidx.compose.ui.node.B bZ = androidx.compose.ui.node.E.z(wVarF);
            while (bZ != null) {
                if ((((androidx.compose.ui.o) bZ.f11577z.f11669f).f11759d & 131072) != 0) {
                    while (oVar2 != null) {
                        if ((oVar2.c & 131072) != 0) {
                            androidx.compose.ui.o oVarE = oVar2;
                            androidx.compose.runtime.collection.d dVar = null;
                            while (oVarE != null) {
                                if ((oVarE.c & 131072) != 0 && (oVarE instanceof AbstractC0779k)) {
                                    int i3 = 0;
                                    for (androidx.compose.ui.o oVar3 = ((AbstractC0779k) oVarE).f11733o; oVar3 != null; oVar3 = oVar3.f11761f) {
                                        if ((oVar3.c & 131072) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                oVarE = oVar3;
                                            } else {
                                                if (dVar == null) {
                                                    dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                                }
                                                if (oVarE != null) {
                                                    dVar.b(oVarE);
                                                    oVarE = null;
                                                }
                                                dVar.b(oVar3);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                oVarE = androidx.compose.ui.node.E.e(dVar);
                            }
                        }
                        oVar2 = oVar2.f11760e;
                    }
                }
                bZ = bZ.p();
                oVar2 = (bZ == null || (u3 = bZ.f11577z) == null) ? null : (androidx.compose.ui.node.m0) u3.f11668e;
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f12038q0) {
            RunnableC0826q runnableC0826q = this.f12036p0;
            removeCallbacks(runnableC0826q);
            MotionEvent motionEvent2 = this.k0;
            kotlin.jvm.internal.h.d(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f12038q0 = false;
            } else {
                runnableC0826q.run();
            }
        }
        if (!n(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || p(motionEvent))) {
            int iJ = j(motionEvent);
            if ((iJ & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iJ & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i3) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return h(i3, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i3));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public final W getAndroidViewsHandler$ui_release() {
        if (this.f11987A == null) {
            W w = new W(getContext());
            this.f11987A = w;
            addView(w);
        }
        W w3 = this.f11987A;
        kotlin.jvm.internal.h.d(w3);
        return w3;
    }

    public E.c getAutofill() {
        return this.f12045u;
    }

    public E.g getAutofillTree() {
        return this.f12031n;
    }

    public final Function1 getConfigurationChangeObserver() {
        return this.f12043t;
    }

    public kotlin.coroutines.h getCoroutineContext() {
        return this.f12009a;
    }

    public T.b getDensity() {
        return this.f12016e;
    }

    public androidx.compose.ui.draganddrop.c getDragAndDropManager() {
        return this.f12020g;
    }

    public androidx.compose.ui.focus.i getFocusOwner() {
        return this.f12018f;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        androidx.compose.ui.focus.w wVarF = AbstractC0716a.f(((androidx.compose.ui.focus.l) getFocusOwner()).f11078a);
        kotlin.m mVar = null;
        F.d dVarI = wVarF != null ? AbstractC0716a.i(wVarF) : null;
        if (dVarI != null) {
            rect.left = p078fc.b.X(dVarI.f1555a);
            rect.top = p078fc.b.X(dVarI.f1556b);
            rect.right = p078fc.b.X(dVarI.c);
            rect.bottom = p078fc.b.X(dVarI.f1557d);
            mVar = kotlin.m.f33901a;
        }
        if (mVar == null) {
            super.getFocusedRect(rect);
        }
    }

    public androidx.compose.ui.text.font.j getFontFamilyResolver() {
        return (androidx.compose.ui.text.font.j) this.f12015d0.getValue();
    }

    public androidx.compose.ui.text.font.h getFontLoader() {
        return this.f12013c0;
    }

    public H.a getHapticFeedBack() {
        return this.f12021g0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f11991E.f11653b.d();
    }

    public I.b getInputModeManager() {
        return this.f12023h0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f11998L;
    }

    @Override // android.view.View, android.view.ViewParent
    public LayoutDirection getLayoutDirection() {
        return (LayoutDirection) this.f12019f0.getValue();
    }

    public long getMeasureIteration() {
        androidx.compose.ui.node.P p3 = this.f11991E;
        if (p3.c) {
            return p3.f11656f;
        }
        throw new IllegalArgumentException("measureIteration should be only used during the measure/layout pass");
    }

    public androidx.compose.ui.modifier.d getModifierLocalManager() {
        return this.f12025i0;
    }

    public androidx.compose.ui.layout.U getPlacementScope() {
        Function1 function1 = androidx.compose.ui.layout.W.f11487a;
        return new androidx.compose.ui.layout.D(this, 1);
    }

    public androidx.compose.ui.input.pointer.l getPointerIconService() {
        return this.f12046u0;
    }

    public androidx.compose.ui.node.B getRoot() {
        return this.j;
    }

    public androidx.compose.ui.node.k0 getRootForTest() {
        return this.k;
    }

    public androidx.compose.ui.semantics.q getSemanticsOwner() {
        return this.f12027l;
    }

    public androidx.compose.ui.node.D getSharedDrawScope() {
        return this.f12014d;
    }

    public boolean getShowLayoutBounds() {
        return this.f12049z;
    }

    public androidx.compose.ui.node.h0 getSnapshotObserver() {
        return this.f12048y;
    }

    public I0 getSoftwareKeyboardController() {
        return this.f12012b0;
    }

    public androidx.compose.ui.text.input.x getTextInputService() {
        return this.f12008W;
    }

    public J0 getTextToolbar() {
        return this.f12026j0;
    }

    public R0 getViewConfiguration() {
        return this.f11992F;
    }

    public final C0820n getViewTreeOwners() {
        return (C0820n) this.f12003Q.getValue();
    }

    public X0 getWindowInfo() {
        return this.f12022h;
    }

    public final void i(androidx.compose.ui.node.B b10, boolean z10) {
        this.f11991E.e(b10, z10);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    public final int j(MotionEvent motionEvent) {
        int actionMasked;
        float[] fArr = this.f11996J;
        removeCallbacks(this.f12034o0);
        try {
            this.f11998L = AnimationUtils.currentAnimationTimeMillis();
            this.f12042s0.a(this, fArr);
            F.g(fArr, this.f11997K);
            long jB = androidx.compose.ui.graphics.I.b(p000a.a.b(motionEvent.getX(), motionEvent.getY()), fArr);
            this.f12000N = p000a.a.b(motionEvent.getRawX() - F.c.d(jB), motionEvent.getRawY() - F.c.e(jB));
            boolean z10 = true;
            this.f11999M = true;
            r(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.k0;
                boolean z11 = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            this.f12041s.d();
                        } else if (motionEvent2.getActionMasked() != 10 && z11) {
                            D(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                if (motionEvent.getToolType(0) != 3) {
                    z10 = false;
                }
                if (!z11 && z10 && actionMasked2 != 3 && actionMasked2 != 9 && o(motionEvent)) {
                    D(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != 0) {
                    motionEvent2.recycle();
                }
                this.k0 = MotionEvent.obtainNoHistory(motionEvent);
                int iC = C(motionEvent);
                Trace.endSection();
                this.f11999M = false;
                return iC;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            this.f11999M = false;
            throw th2;
        }
    }

    public final void m(androidx.compose.ui.node.B b10) {
        int i3 = 0;
        this.f11991E.q(b10, false);
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i10 = dVarS.c;
        if (i10 > 0) {
            Object[] objArr = dVarS.f10719a;
            do {
                m((androidx.compose.ui.node.B) objArr[i3]);
                i3++;
            } while (i3 < i10);
        }
    }

    public final boolean o(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        return CropImageView.DEFAULT_ASPECT_RATIO <= x && x <= ((float) getWidth()) && CropImageView.DEFAULT_ASPECT_RATIO <= y6 && y6 <= ((float) getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractC0960s lifecycle;
        androidx.p011lifecycle.C c;
        E.a aVar;
        super.onAttachedToWindow();
        m(getRoot());
        k(getRoot());
        getSnapshotObserver().f11725a.e();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && (aVar = this.f12045u) != null) {
            E.f.f1164a.a(aVar);
        }
        androidx.p011lifecycle.C cE = androidx.p011lifecycle.A.e(this);
        androidx.p012savedstate.h hVarA = androidx.p012savedstate.i.a(this);
        C0820n viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (cE != null && hVarA != null && (cE != (c = viewTreeOwners.f11977a) || hVarA != c))) {
            if (cE == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (hVarA == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.f11977a.getLifecycle()) != null) {
                lifecycle.c(this);
            }
            cE.getLifecycle().a(this);
            C0820n c0820n = new C0820n(cE, hVarA);
            set_viewTreeOwners(c0820n);
            Function1 function1 = this.f12004R;
            if (function1 != null) {
                function1.invoke(c0820n);
            }
            this.f12004R = null;
        }
        this.f12023h0.f2559b.setValue(new I.a(isInTouchMode() ? 1 : 2));
        C0820n viewTreeOwners2 = getViewTreeOwners();
        kotlin.jvm.internal.h.d(viewTreeOwners2);
        viewTreeOwners2.f11977a.getLifecycle().a(this);
        C0820n viewTreeOwners3 = getViewTreeOwners();
        kotlin.jvm.internal.h.d(viewTreeOwners3);
        viewTreeOwners3.f11977a.getLifecycle().a(this.f12029m);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f12005S);
        getViewTreeObserver().addOnScrollChangedListener(this.f12006T);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f12007U);
        if (i3 >= 31) {
            I.f11844a.b(this, new ViewTranslationCallbackC0818m());
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        androidx.compose.ui.r rVar = (androidx.compose.ui.r) this.f12010a0.get();
        O o3 = (O) (rVar != null ? rVar.f12084b : null);
        if (o3 == null) {
            return this.V.f12280d;
        }
        androidx.compose.ui.r rVar2 = (androidx.compose.ui.r) o3.f11859d.get();
        C0819m0 c0819m0 = (C0819m0) (rVar2 != null ? rVar2.f12084b : null);
        return c0819m0 != null && (c0819m0.f11976e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f12016e = p095h3.d.i(getContext());
        int i3 = Build.VERSION.SDK_INT;
        if ((i3 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f12017e0) {
            this.f12017e0 = i3 >= 31 ? configuration.fontWeightAdjustment : 0;
            Context context = getContext();
            C0850a c0850a = new C0850a();
            context.getApplicationContext();
            setFontFamilyResolver(new androidx.compose.ui.text.font.l(c0850a, Z4.f.a(context)));
        }
        this.f12043t.invoke(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnection;
        int i3;
        androidx.compose.ui.r rVar = (androidx.compose.ui.r) this.f12010a0.get();
        O o3 = (O) (rVar != null ? rVar.f12084b : null);
        if (o3 == null) {
            androidx.compose.ui.text.input.A a2 = this.V;
            if (a2.f12280d) {
                androidx.compose.ui.text.input.l lVar = a2.f12284h;
                androidx.compose.ui.text.input.w wVar = a2.f12283g;
                int i10 = lVar.f12324e;
                boolean z10 = lVar.f12321a;
                if (i10 == 1) {
                    i3 = z10 ? 6 : 0;
                } else if (i10 == 0) {
                    i3 = 1;
                } else if (i10 == 2) {
                    i3 = 2;
                } else if (i10 == 6) {
                    i3 = 5;
                } else if (i10 == 5) {
                    i3 = 7;
                } else if (i10 == 3) {
                    i3 = 3;
                } else if (i10 == 4) {
                    i3 = 4;
                } else {
                    if (i10 != 7) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                }
                editorInfo.imeOptions = i3;
                int i11 = lVar.f12323d;
                if (i11 == 1) {
                    editorInfo.inputType = 1;
                } else if (i11 == 2) {
                    editorInfo.inputType = 1;
                    editorInfo.imeOptions = Integer.MIN_VALUE | i3;
                } else if (i11 == 3) {
                    editorInfo.inputType = 2;
                } else if (i11 == 4) {
                    editorInfo.inputType = 3;
                } else if (i11 == 5) {
                    editorInfo.inputType = 17;
                } else if (i11 == 6) {
                    editorInfo.inputType = 33;
                } else if (i11 == 7) {
                    editorInfo.inputType = 129;
                } else if (i11 == 8) {
                    editorInfo.inputType = 18;
                } else {
                    if (i11 != 9) {
                        throw new IllegalStateException("Invalid Keyboard Type");
                    }
                    editorInfo.inputType = 8194;
                }
                if (!z10) {
                    int i12 = editorInfo.inputType;
                    if ((i12 & 1) == 1) {
                        editorInfo.inputType = i12 | 131072;
                        if (i10 == 1) {
                            editorInfo.imeOptions |= Pow2.MAX_POW2;
                        }
                    }
                }
                int i13 = editorInfo.inputType;
                if ((i13 & 1) == 1) {
                    int i14 = lVar.f12322b;
                    if (i14 == 1) {
                        editorInfo.inputType = i13 | 4096;
                    } else if (i14 == 2) {
                        editorInfo.inputType = i13 | 8192;
                    } else if (i14 == 3) {
                        editorInfo.inputType = i13 | 16384;
                    }
                    if (lVar.c) {
                        editorInfo.inputType |= 32768;
                    }
                }
                long j = wVar.f12345b;
                int i15 = androidx.compose.ui.text.A.c;
                editorInfo.initialSelStart = (int) (j >> 32);
                editorInfo.initialSelEnd = (int) (j & 4294967295L);
                p190p0.b.c(editorInfo, wVar.f12344a.f12237a);
                editorInfo.imeOptions |= 33554432;
                if (p268w0.i.c()) {
                    p268w0.i.a().h(editorInfo);
                }
                androidx.compose.ui.text.input.s sVar = new androidx.compose.ui.text.input.s(a2.f12283g, new G1.d(a2, 24), a2.f12284h.c);
                a2.f12285i.add(new WeakReference(sVar));
                return sVar;
            }
        } else {
            androidx.compose.ui.r rVar2 = (androidx.compose.ui.r) o3.f11859d.get();
            C0819m0 c0819m0 = (C0819m0) (rVar2 != null ? rVar2.f12084b : null);
            if (c0819m0 != null) {
                synchronized (c0819m0.c) {
                    if (c0819m0.f11976e) {
                        return null;
                    }
                    androidx.compose.ui.text.input.n nVar = c0819m0.f11975d;
                    if (nVar != null && (inputConnection = nVar.f12328b) != null) {
                        nVar.a(inputConnection);
                        nVar.f12328b = null;
                    }
                    InputConnection inputConnectionA = ((C0527a) c0819m0.f11973a).a(editorInfo);
                    p051dc.a aVar = c0819m0.f11974b;
                    androidx.compose.ui.text.input.n oVar = Build.VERSION.SDK_INT >= 25 ? new androidx.compose.ui.text.input.o(inputConnectionA, aVar) : new androidx.compose.ui.text.input.n(inputConnectionA, aVar);
                    c0819m0.f11975d = oVar;
                    return oVar;
                }
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        E e10 = this.f12029m;
        e10.getClass();
        C.f11781a.b(e10, jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        E.a aVar;
        AbstractC0960s lifecycle;
        AbstractC0960s lifecycle2;
        super.onDetachedFromWindow();
        androidx.compose.runtime.snapshots.u uVar = getSnapshotObserver().f11725a;
        androidx.compose.runtime.snapshots.f fVar = uVar.f10970g;
        if (fVar != null) {
            fVar.a();
        }
        uVar.b();
        C0820n viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (lifecycle2 = viewTreeOwners.f11977a.getLifecycle()) != null) {
            lifecycle2.c(this);
        }
        C0820n viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (lifecycle = viewTreeOwners2.f11977a.getLifecycle()) != null) {
            lifecycle.c(this.f12029m);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && (aVar = this.f12045u) != null) {
            E.f.f1164a.b(aVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f12005S);
        getViewTreeObserver().removeOnScrollChangedListener(this.f12006T);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f12007U);
        if (i3 >= 31) {
            I.f11844a.a(this);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(final boolean z10, int i3, Rect rect) {
        super.onFocusChanged(z10, i3, rect);
        Log.d("Compose Focus", "Owner FocusChanged(" + z10 + ')');
        Z1.p pVar = ((androidx.compose.ui.focus.l) getFocusOwner()).c;
        ((androidx.compose.runtime.collection.d) pVar.f6473d).b(new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidComposeView$onFocusChanged$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m330invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m330invoke() {
                if (z10) {
                    this.clearFocus();
                } else {
                    this.requestFocus();
                }
            }
        });
        if (pVar.f6472b) {
            if (!z10) {
                AbstractC0716a.d(((androidx.compose.ui.focus.l) getFocusOwner()).f11078a, true, true);
                return;
            }
            androidx.compose.ui.focus.w wVar = ((androidx.compose.ui.focus.l) getFocusOwner()).f11078a;
            if (wVar.O0() == FocusStateImpl.Inactive) {
                wVar.R0(FocusStateImpl.Active);
                return;
            }
            return;
        }
        try {
            pVar.f6472b = true;
            if (z10) {
                androidx.compose.ui.focus.w wVar2 = ((androidx.compose.ui.focus.l) getFocusOwner()).f11078a;
                if (wVar2.O0() == FocusStateImpl.Inactive) {
                    wVar2.R0(FocusStateImpl.Active);
                }
            } else {
                AbstractC0716a.d(((androidx.compose.ui.focus.l) getFocusOwner()).f11078a, true, true);
            }
        } finally {
            Z1.p.c(pVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        this.f11991E.h(this.f12040r0);
        this.f11989C = null;
        F();
        if (this.f11987A != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i11 - i3, i12 - i10);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i10) {
        androidx.compose.ui.node.P p3 = this.f11991E;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                m(getRoot());
            }
            long jG = g(i3);
            long jG2 = g(i10);
            long jA = kotlin.reflect.full.a.a((int) (jG >>> 32), (int) (jG & 4294967295L), (int) (jG2 >>> 32), (int) (4294967295L & jG2));
            T.a aVar = this.f11989C;
            if (aVar == null) {
                this.f11989C = new T.a(jA);
                this.f11990D = false;
            } else if (!T.a.c(aVar.f4778a, jA)) {
                this.f11990D = true;
            }
            p3.r(jA);
            p3.j();
            setMeasuredDimension(getRoot().f11548A.f11634o.f11483a, getRoot().f11548A.f11634o.f11484b);
            if (this.f11987A != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f11548A.f11634o.f11483a, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(getRoot().f11548A.f11634o.f11484b, Pow2.MAX_POW2));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i3) {
        E.a aVar;
        if (Build.VERSION.SDK_INT < 26 || viewStructure == null || (aVar = this.f12045u) == null) {
            return;
        }
        E.g gVar = aVar.f1160b;
        int size = gVar.f1165a.size();
        E.d dVar = E.d.f1162a;
        int iA = dVar.a(viewStructure, size);
        for (Map.Entry entry : gVar.f1165a.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                throw new ClassCastException();
            }
            ViewStructure viewStructureB = dVar.b(viewStructure, iA);
            if (viewStructureB != null) {
                E.e eVar = E.e.f1163a;
                AutofillId autofillIdA = eVar.a(viewStructure);
                kotlin.jvm.internal.h.d(autofillIdA);
                eVar.g(viewStructureB, autofillIdA, iIntValue);
                dVar.d(viewStructureB, iIntValue, aVar.f1159a.getContext().getPackageName(), null, null);
                eVar.h(viewStructureB, 1);
                throw null;
            }
            iA++;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        if (this.c) {
            Function1 function1 = L.f11848a;
            LayoutDirection layoutDirection = (i3 == 0 || i3 != 1) ? LayoutDirection.Ltr : LayoutDirection.Rtl;
            setLayoutDirection(layoutDirection);
            ((androidx.compose.ui.focus.l) getFocusOwner()).f11081e = layoutDirection;
        }
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        E e10 = this.f12029m;
        e10.getClass();
        C.f11781a.c(e10, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        boolean zA;
        this.f12022h.f11902a.setValue(Boolean.valueOf(z10));
        this.f12044t0 = true;
        super.onWindowFocusChanged(z10);
        if (!z10 || getShowLayoutBounds() == (zA = C0817l0.a())) {
            return;
        }
        setShowLayoutBounds(zA);
        k(getRoot());
    }

    public final boolean p(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.k0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long q(long j) {
        y();
        long jB = androidx.compose.ui.graphics.I.b(j, this.f11996J);
        return p000a.a.b(F.c.d(this.f12000N) + F.c.d(jB), F.c.e(this.f12000N) + F.c.e(jB));
    }

    public final void r(boolean z10) {
        p051dc.a aVar;
        androidx.compose.ui.node.P p3 = this.f11991E;
        if (p3.f11653b.d() || ((androidx.compose.runtime.collection.d) p3.f11654d.f11735b).k()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z10) {
                try {
                    aVar = this.f12040r0;
                } finally {
                    Trace.endSection();
                }
            } else {
                aVar = null;
            }
            if (p3.h(aVar)) {
                requestLayout();
            }
            p3.b(false);
        }
    }

    public final void s(androidx.compose.ui.node.B b10, long j) {
        androidx.compose.ui.node.P p3 = this.f11991E;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            p3.i(b10, j);
            if (!p3.f11653b.d()) {
                p3.b(false);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void setConfigurationChangeObserver(Function1 function1) {
        this.f12043t = function1;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.f11998L = j;
    }

    public final void setOnViewTreeOwnersAvailable(Function1 function1) {
        C0820n viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            function1.invoke(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f12004R = function1;
    }

    public void setShowLayoutBounds(boolean z10) {
        this.f12049z = z10;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(androidx.compose.ui.node.d0 d0Var, boolean z10) {
        ArrayList arrayList = this.f12033o;
        if (!z10) {
            if (this.f12037q) {
                return;
            }
            arrayList.remove(d0Var);
            ArrayList arrayList2 = this.f12035p;
            if (arrayList2 != null) {
                arrayList2.remove(d0Var);
                return;
            }
            return;
        }
        if (!this.f12037q) {
            arrayList.add(d0Var);
            return;
        }
        ArrayList arrayList3 = this.f12035p;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.f12035p = arrayList3;
        }
        arrayList3.add(d0Var);
    }

    public final void u() {
        if (this.f12047v) {
            getSnapshotObserver().a();
            this.f12047v = false;
        }
        W w = this.f11987A;
        if (w != null) {
            f(w);
        }
        while (true) {
            androidx.compose.runtime.collection.d dVar = this.f12032n0;
            if (!dVar.k()) {
                return;
            }
            int i3 = dVar.c;
            for (int i10 = 0; i10 < i3; i10++) {
                p051dc.a aVar = (p051dc.a) dVar.f10719a[i10];
                dVar.o(i10, null);
                if (aVar != null) {
                    aVar.invoke();
                }
            }
            dVar.n(0, i3);
        }
    }

    public final void v(androidx.compose.ui.node.B b10) {
        E e10 = this.f12029m;
        e10.f11828v = true;
        if (e10.t() || e10.w != null) {
            e10.w(b10);
        }
    }

    public final void w(androidx.compose.ui.node.B b10, boolean z10, boolean z11, boolean z12) {
        androidx.compose.ui.node.P p3 = this.f11991E;
        if (z10) {
            if (p3.o(b10, z11) && z12) {
                A(b10);
                return;
            }
            return;
        }
        if (p3.q(b10, z11) && z12) {
            A(b10);
        }
    }

    public final void x() {
        E e10 = this.f12029m;
        e10.f11828v = true;
        if ((e10.t() || e10.w != null) && !e10.f11806J) {
            e10.f11806J = true;
            e10.f11817i.post(e10.f11807K);
        }
    }

    public final void y() {
        if (this.f11999M) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f11998L) {
            this.f11998L = jCurrentAnimationTimeMillis;
            X x = this.f12042s0;
            float[] fArr = this.f11996J;
            x.a(this, fArr);
            F.g(fArr, this.f11997K);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.f11994H;
            view.getLocationOnScreen(iArr);
            float f10 = iArr[0];
            float f11 = iArr[1];
            view.getLocationInWindow(iArr);
            this.f12000N = p000a.a.b(f10 - iArr[0], f11 - iArr[1]);
        }
    }

    public final void z(final androidx.compose.ui.viewinterop.c cVar) {
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.platform.AndroidComposeView$removeAndroidView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m331invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m331invoke() {
                this.this$0.getAndroidViewsHandler$ui_release().removeViewInLayout(cVar);
                HashMap<androidx.compose.ui.node.B, androidx.compose.ui.viewinterop.c> layoutNodeToHolder = this.this$0.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder();
                kotlin.jvm.internal.n.c(layoutNodeToHolder).remove(this.this$0.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(cVar));
                androidx.compose.ui.viewinterop.c cVar2 = cVar;
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                cVar2.setImportantForAccessibility(0);
            }
        };
        androidx.compose.runtime.collection.d dVar = this.f12032n0;
        if (dVar.g(aVar)) {
            return;
        }
        dVar.b(aVar);
    }

    public C0808h getAccessibilityManager() {
        return this.x;
    }

    public C0810i getClipboardManager() {
        return this.w;
    }

    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
