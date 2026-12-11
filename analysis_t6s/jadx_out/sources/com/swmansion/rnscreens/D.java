package com.swmansion.rnscreens;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.C0903a;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends C1396o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f26063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f26064i;
    public List j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f26065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public I f26066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Sc.g f26068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f26069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26070q;

    public D(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f26063h = new ArrayList();
        this.f26064i = new HashSet();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.f26065l = new ArrayList();
        this.f26069p = new ArrayList();
    }

    @Override // com.swmansion.rnscreens.C1396o
    public final InterfaceC1405y a(C1395n screen) {
        kotlin.jvm.internal.h.g(screen, "screen");
        return C.f26062a[screen.getStackPresentation().ordinal()] == 1 ? new H(screen) : new H(screen);
    }

    @Override // com.swmansion.rnscreens.C1396o
    public final boolean c(InterfaceC1405y interfaceC1405y) {
        return kotlin.collections.s.x0(interfaceC1405y, this.f26194a) && !kotlin.collections.s.x0(interfaceC1405y, this.f26064i);
    }

    @Override // com.swmansion.rnscreens.C1396o
    public final void d() {
        Iterator it = this.f26063h.iterator();
        while (it.hasNext()) {
            ((H) ((I) it.next())).b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.h.g(canvas, "canvas");
        super.dispatchDraw(canvas);
        Sc.g gVar = this.f26068o;
        if (gVar != null) {
            gVar.a(this.f26065l);
        }
        ArrayList<B> arrayList = this.f26065l;
        this.f26065l = new ArrayList();
        for (B b10 : arrayList) {
            D d10 = b10.f26061d;
            Canvas canvas2 = b10.f26059a;
            kotlin.jvm.internal.h.d(canvas2);
            super.drawChild(canvas2, b10.f26060b, b10.c);
            b10.f26059a = null;
            b10.f26060b = null;
            b10.c = 0L;
            this.k.add(b10);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        kotlin.jvm.internal.h.g(canvas, "canvas");
        kotlin.jvm.internal.h.g(child, "child");
        ArrayList arrayList = this.f26065l;
        ArrayList arrayList2 = this.k;
        B b10 = arrayList2.isEmpty() ? new B(this) : (B) arrayList2.remove(kotlin.collections.t.a0(arrayList2));
        b10.f26059a = canvas;
        b10.f26060b = child;
        b10.c = j;
        arrayList.add(b10);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        Sc.g gVar;
        kotlin.jvm.internal.h.g(view, "view");
        super.endViewTransition(view);
        ArrayList arrayList = this.f26069p;
        arrayList.remove(view);
        if (arrayList.isEmpty() && (gVar = this.f26068o) != null) {
            gVar.f4715a = false;
        }
        if (this.f26067n) {
            this.f26067n = false;
            j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0301  */
    /* JADX WARN: Code duplicated, block: B:144:0x0305  */
    /* JADX WARN: Code duplicated, block: B:148:0x0326 A[LOOP:3: B:146:0x0320->B:148:0x0326, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x0385  */
    /* JADX WARN: Code duplicated, block: B:168:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:183:0x03aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0103  */
    /* JADX WARN: Code duplicated, block: B:81:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.Object] */
    @Override // com.swmansion.rnscreens.C1396o
    public final void f() {
        T t3;
        boolean z10;
        Screen$StackAnimation stackAnimation;
        boolean z11;
        I i3;
        int iR;
        I i10;
        T t8;
        I i11;
        kotlin.sequences.q qVarA0;
        Iterator it;
        InterfaceC1405y interfaceC1405y;
        C1395n topScreen;
        K headerConfig;
        C1384c toolbar;
        I i12;
        Iterator it2;
        ListIterator listIterator;
        ScreenFragment screenFragment;
        K headerConfig2;
        C1384c toolbar2;
        T t10;
        InterfaceC1405y interfaceC1405y2;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        this.f26068o = null;
        ArrayList arrayList = this.f26194a;
        final int i13 = 0;
        kotlin.sequences.h hVarT = kotlin.sequences.m.T(kotlin.collections.s.u0(kotlin.collections.s.t0(arrayList)), new Function1(this) { // from class: com.swmansion.rnscreens.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ D f26218b;

            {
                this.f26218b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i13) {
                    case 0:
                        InterfaceC1405y it3 = (InterfaceC1405y) obj;
                        kotlin.jvm.internal.h.g(it3, "it");
                        return Boolean.valueOf((kotlin.collections.s.x0(it3, this.f26218b.f26064i) || ((ScreenFragment) it3).n().getActivityState() == Screen$ActivityState.INACTIVE) ? false : true);
                    default:
                        I wrapper = (I) obj;
                        kotlin.jvm.internal.h.g(wrapper, "wrapper");
                        D d10 = this.f26218b;
                        return Boolean.valueOf(!d10.f26194a.contains(wrapper) || d10.f26064i.contains(wrapper));
                }
            }
        });
        ref$ObjectRef.element = kotlin.sequences.m.V(hVarT);
        InterfaceC1405y interfaceC1405y3 = (InterfaceC1405y) kotlin.sequences.m.V(new kotlin.sequences.c(hVarT, new F7.c(8), 1));
        if (interfaceC1405y3 == null || interfaceC1405y3 == ref$ObjectRef.element) {
            t3 = interfaceC1405y3;
            t3 = 0;
        }
        t3 = interfaceC1405y3;
        ref$ObjectRef2.element = t3;
        T t11 = ref$ObjectRef.element;
        ArrayList arrayList2 = this.f26063h;
        if (!kotlin.collections.s.x0(t11, arrayList2)) {
            z10 = false;
        } else if (kotlin.collections.s.x0(ref$ObjectRef.element, this.j)) {
            z10 = false;
        } else {
            z10 = true;
        }
        Object obj = ref$ObjectRef.element;
        Object obj2 = this.f26066m;
        boolean z12 = obj != obj2;
        if (obj == null || z10) {
            if (obj == null || obj2 == null || !z12) {
                stackAnimation = null;
                z11 = true;
            } else {
                stackAnimation = ((ScreenFragment) obj2).n().getStackAnimation();
                z11 = false;
            }
        } else if (obj2 != null) {
            z11 = (arrayList.contains(obj2)) || (((ScreenFragment) ((InterfaceC1405y) ref$ObjectRef.element)).n().getReplaceAnimation() == Screen$ReplaceAnimation.PUSH);
            if (z11) {
                interfaceC1405y2 = (InterfaceC1405y) ref$ObjectRef.element;
            } else {
                interfaceC1405y2 = this.f26066m;
                if (interfaceC1405y2 == null) {
                    stackAnimation = null;
                }
            }
            stackAnimation = ((ScreenFragment) interfaceC1405y2).n().getStackAnimation();
        } else {
            stackAnimation = Screen$StackAnimation.NONE;
            this.f26070q = true;
            z11 = true;
        }
        this.f26070q = z11;
        if (z11 && (t10 = ref$ObjectRef.element) != 0) {
            Screen$StackAnimation stackAnimation2 = stackAnimation == null ? ((ScreenFragment) ((InterfaceC1405y) t10)).n().getStackAnimation() : stackAnimation;
            if ((Build.VERSION.SDK_INT >= 33 || stackAnimation2 == Screen$StackAnimation.SLIDE_FROM_BOTTOM || stackAnimation2 == Screen$StackAnimation.FADE_FROM_BOTTOM || stackAnimation2 == Screen$StackAnimation.IOS_FROM_RIGHT || stackAnimation2 == Screen$StackAnimation.IOS_FROM_LEFT) && stackAnimation2 != Screen$StackAnimation.NONE && ref$ObjectRef2.element == 0) {
                this.f26068o = new T7.b();
            } else if (ref$ObjectRef.element != 0) {
                final int i14 = 0;
                iR = kotlin.sequences.m.R(new kotlin.sequences.c(kotlin.collections.s.u0(kotlin.collections.s.t0(arrayList2)), new Function1() { // from class: com.swmansion.rnscreens.A
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        switch (i14) {
                            case 0:
                                I it3 = (I) obj3;
                                kotlin.jvm.internal.h.g(it3, "it");
                                return Boolean.valueOf(it3 != ref$ObjectRef.element && ((H) it3).a());
                            case 1:
                                InterfaceC1405y it4 = (InterfaceC1405y) obj3;
                                kotlin.jvm.internal.h.g(it4, "it");
                                return Boolean.valueOf(it4 != ref$ObjectRef.element);
                            default:
                                InterfaceC1405y it5 = (InterfaceC1405y) obj3;
                                kotlin.jvm.internal.h.g(it5, "it");
                                return Boolean.valueOf(it5 != ref$ObjectRef.element);
                        }
                    }
                }));
                if (iR > 1) {
                    this.f26068o = new T7.a(Math.max((kotlin.collections.t.a0(arrayList2) - iR) + 1, 0));
                }
            }
        } else if (ref$ObjectRef.element != 0 && z10 && (i3 = this.f26066m) != null && ((H) i3).a() && !((InterfaceC1405y) ref$ObjectRef.element).a()) {
            final int i15 = 0;
            iR = kotlin.sequences.m.R(new kotlin.sequences.c(kotlin.collections.s.u0(kotlin.collections.s.t0(arrayList2)), new Function1() { // from class: com.swmansion.rnscreens.A
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    switch (i15) {
                        case 0:
                            I it3 = (I) obj3;
                            kotlin.jvm.internal.h.g(it3, "it");
                            return Boolean.valueOf(it3 != ref$ObjectRef.element && ((H) it3).a());
                        case 1:
                            InterfaceC1405y it4 = (InterfaceC1405y) obj3;
                            kotlin.jvm.internal.h.g(it4, "it");
                            return Boolean.valueOf(it4 != ref$ObjectRef.element);
                        default:
                            InterfaceC1405y it5 = (InterfaceC1405y) obj3;
                            kotlin.jvm.internal.h.g(it5, "it");
                            return Boolean.valueOf(it5 != ref$ObjectRef.element);
                    }
                }
            }));
            if (iR > 1) {
                this.f26068o = new T7.a(Math.max((kotlin.collections.t.a0(arrayList2) - iR) + 1, 0));
            }
        }
        C0903a c0903aB = b();
        if (stackAnimation != null) {
            if (z11) {
                switch (V7.c.f5353a[stackAnimation.ordinal()]) {
                    case 1:
                        c0903aB.f(R.anim.rns_default_enter_in, R.anim.rns_default_enter_out);
                        break;
                    case 2:
                        c0903aB.f(R.anim.rns_no_animation_20, R.anim.rns_no_animation_20);
                        break;
                    case 3:
                        c0903aB.f(R.anim.rns_fade_in, R.anim.rns_fade_out);
                        break;
                    case 4:
                        c0903aB.f(R.anim.rns_slide_in_from_right, R.anim.rns_slide_out_to_left);
                        break;
                    case 5:
                        c0903aB.f(R.anim.rns_slide_in_from_left, R.anim.rns_slide_out_to_right);
                        break;
                    case 6:
                        c0903aB.f(R.anim.rns_slide_in_from_bottom, R.anim.rns_no_animation_medium);
                        break;
                    case 7:
                        c0903aB.f(R.anim.rns_fade_from_bottom, R.anim.rns_no_animation_350);
                        break;
                    case 8:
                        c0903aB.f(R.anim.rns_ios_from_right_foreground_open, R.anim.rns_ios_from_right_background_open);
                        break;
                    case 9:
                        c0903aB.f(R.anim.rns_ios_from_left_foreground_open, R.anim.rns_ios_from_left_background_open);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            } else {
                switch (V7.c.f5353a[stackAnimation.ordinal()]) {
                    case 1:
                        c0903aB.f(R.anim.rns_default_exit_in, R.anim.rns_default_exit_out);
                        break;
                    case 2:
                        c0903aB.f(R.anim.rns_no_animation_20, R.anim.rns_no_animation_20);
                        break;
                    case 3:
                        c0903aB.f(R.anim.rns_fade_in, R.anim.rns_fade_out);
                        break;
                    case 4:
                        c0903aB.f(R.anim.rns_slide_in_from_left, R.anim.rns_slide_out_to_right);
                        break;
                    case 5:
                        c0903aB.f(R.anim.rns_slide_in_from_right, R.anim.rns_slide_out_to_left);
                        break;
                    case 6:
                        c0903aB.f(R.anim.rns_no_animation_medium, R.anim.rns_slide_out_to_bottom);
                        break;
                    case 7:
                        c0903aB.f(R.anim.rns_no_animation_250, R.anim.rns_fade_to_bottom);
                        break;
                    case 8:
                        c0903aB.f(R.anim.rns_ios_from_right_background_close, R.anim.rns_ios_from_right_foreground_close);
                        break;
                    case 9:
                        c0903aB.f(R.anim.rns_ios_from_left_background_close, R.anim.rns_ios_from_left_foreground_close);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        final int i16 = 1;
        kotlin.sequences.f fVar = new kotlin.sequences.f(kotlin.sequences.m.T(kotlin.collections.s.u0(arrayList2), new Function1(this) { // from class: com.swmansion.rnscreens.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ D f26218b;

            {
                this.f26218b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                switch (i16) {
                    case 0:
                        InterfaceC1405y it3 = (InterfaceC1405y) obj3;
                        kotlin.jvm.internal.h.g(it3, "it");
                        return Boolean.valueOf((kotlin.collections.s.x0(it3, this.f26218b.f26064i) || ((ScreenFragment) it3).n().getActivityState() == Screen$ActivityState.INACTIVE) ? false : true);
                    default:
                        I wrapper = (I) obj3;
                        kotlin.jvm.internal.h.g(wrapper, "wrapper");
                        D d10 = this.f26218b;
                        return Boolean.valueOf(!d10.f26194a.contains(wrapper) || d10.f26064i.contains(wrapper));
                }
            }
        }));
        while (fVar.hasNext()) {
            ScreenFragment screenFragment2 = (ScreenFragment) ((I) fVar.next());
            screenFragment2.getClass();
            c0903aB.o(screenFragment2);
        }
        final int i17 = 1;
        kotlin.sequences.f fVar2 = new kotlin.sequences.f(kotlin.sequences.m.T(new kotlin.sequences.c(kotlin.collections.s.u0(arrayList), new Function1() { // from class: com.swmansion.rnscreens.A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                switch (i17) {
                    case 0:
                        I it3 = (I) obj3;
                        kotlin.jvm.internal.h.g(it3, "it");
                        return Boolean.valueOf(it3 != ref$ObjectRef2.element && ((H) it3).a());
                    case 1:
                        InterfaceC1405y it4 = (InterfaceC1405y) obj3;
                        kotlin.jvm.internal.h.g(it4, "it");
                        return Boolean.valueOf(it4 != ref$ObjectRef2.element);
                    default:
                        InterfaceC1405y it5 = (InterfaceC1405y) obj3;
                        kotlin.jvm.internal.h.g(it5, "it");
                        return Boolean.valueOf(it5 != ref$ObjectRef2.element);
                }
            }
        }), new com.facebook.react.runtime.o(2, ref$ObjectRef, this)));
        while (fVar2.hasNext()) {
            ScreenFragment screenFragment3 = (ScreenFragment) ((InterfaceC1405y) fVar2.next());
            screenFragment3.getClass();
            c0903aB.o(screenFragment3);
        }
        T t12 = ref$ObjectRef2.element;
        if (t12 == 0 || ((ScreenFragment) ((InterfaceC1405y) t12)).isAdded()) {
            T t13 = ref$ObjectRef.element;
            if (t13 != 0 && !((ScreenFragment) ((InterfaceC1405y) t13)).isAdded()) {
                ((ScreenFragment) ((InterfaceC1405y) ref$ObjectRef.element)).n();
                int id2 = getId();
                ScreenFragment screenFragment4 = (ScreenFragment) ((InterfaceC1405y) ref$ObjectRef.element);
                screenFragment4.getClass();
                i10 = null;
                c0903aB.d(id2, screenFragment4, null, 1);
            }
            t8 = ref$ObjectRef.element;
            if (t8 instanceof I) {
                i11 = (I) t8;
            } else {
                i11 = i10;
            }
            this.f26066m = i11;
            arrayList2.clear();
            qVarA0 = kotlin.sequences.m.a0(kotlin.collections.s.u0(arrayList), new F7.c(9));
            it = qVarA0.f34998a.iterator();
            while (it.hasNext()) {
                arrayList2.add(qVarA0.f34999b.invoke(it.next()));
            }
            this.j = kotlin.sequences.m.d0(kotlin.sequences.m.T(kotlin.collections.s.u0(arrayList), new F7.c(10)));
            interfaceC1405y = (InterfaceC1405y) ref$ObjectRef2.element;
            if (arrayList.size() > 1 && interfaceC1405y != null && (i12 = this.f26066m) != null && ((H) i12).a()) {
                it2 = kotlin.collections.s.s0(kotlin.collections.s.W0(p000a.a.D0(0, arrayList.size() - 1), arrayList)).iterator();
                do {
                    listIterator = (ListIterator) ((androidx.compose.runtime.snapshots.B) it2).f10897b;
                    if (listIterator.hasPrevious()) {
                        screenFragment = (ScreenFragment) ((InterfaceC1405y) listIterator.previous());
                        C1395n c1395nN = screenFragment.n();
                        c1395nN.setImportantForAccessibility(4);
                        headerConfig2 = c1395nN.getHeaderConfig();
                        if (headerConfig2 != null && (toolbar2 = headerConfig2.getToolbar()) != null) {
                            toolbar2.setImportantForAccessibility(4);
                        }
                    }
                } while (!screenFragment.equals(interfaceC1405y));
            }
            topScreen = getTopScreen();
            if (topScreen != null) {
                topScreen.setImportantForAccessibility(0);
                headerConfig = topScreen.getHeaderConfig();
                if (headerConfig != null && (toolbar = headerConfig.getToolbar()) != null) {
                    toolbar.setImportantForAccessibility(0);
                }
            }
            c0903aB.k();
        }
        InterfaceC1405y interfaceC1405y4 = (InterfaceC1405y) ref$ObjectRef.element;
        final int i18 = 2;
        kotlin.sequences.f fVar3 = new kotlin.sequences.f(new kotlin.sequences.c(kotlin.collections.s.u0(arrayList), new Function1() { // from class: com.swmansion.rnscreens.A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                switch (i18) {
                    case 0:
                        I it3 = (I) obj3;
                        kotlin.jvm.internal.h.g(it3, "it");
                        return Boolean.valueOf(it3 != ref$ObjectRef2.element && ((H) it3).a());
                    case 1:
                        InterfaceC1405y it4 = (InterfaceC1405y) obj3;
                        kotlin.jvm.internal.h.g(it4, "it");
                        return Boolean.valueOf(it4 != ref$ObjectRef2.element);
                    default:
                        InterfaceC1405y it5 = (InterfaceC1405y) obj3;
                        kotlin.jvm.internal.h.g(it5, "it");
                        return Boolean.valueOf(it5 != ref$ObjectRef2.element);
                }
            }
        }, 1));
        while (fVar3.hasNext()) {
            InterfaceC1405y interfaceC1405y5 = (InterfaceC1405y) fVar3.next();
            int id3 = getId();
            ScreenFragment screenFragment5 = (ScreenFragment) interfaceC1405y5;
            screenFragment5.getClass();
            c0903aB.d(id3, screenFragment5, null, 1);
            com.facebook.react.packagerconnection.a aVar = new com.facebook.react.packagerconnection.a(interfaceC1405y4, 18);
            if (c0903aB.f13122i) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            c0903aB.j = false;
            if (c0903aB.f13130s == null) {
                c0903aB.f13130s = new ArrayList();
            }
            c0903aB.f13130s.add(aVar);
        }
        i10 = null;
        t8 = ref$ObjectRef.element;
        if (t8 instanceof I) {
            i11 = (I) t8;
        } else {
            i11 = i10;
        }
        this.f26066m = i11;
        arrayList2.clear();
        qVarA0 = kotlin.sequences.m.a0(kotlin.collections.s.u0(arrayList), new F7.c(9));
        it = qVarA0.f34998a.iterator();
        while (it.hasNext()) {
            arrayList2.add(qVarA0.f34999b.invoke(it.next()));
        }
        this.j = kotlin.sequences.m.d0(kotlin.sequences.m.T(kotlin.collections.s.u0(arrayList), new F7.c(10)));
        interfaceC1405y = (InterfaceC1405y) ref$ObjectRef2.element;
        if (arrayList.size() > 1) {
            it2 = kotlin.collections.s.s0(kotlin.collections.s.W0(p000a.a.D0(0, arrayList.size() - 1), arrayList)).iterator();
            do {
                listIterator = (ListIterator) ((androidx.compose.runtime.snapshots.B) it2).f10897b;
                if (listIterator.hasPrevious()) {
                    screenFragment = (ScreenFragment) ((InterfaceC1405y) listIterator.previous());
                    C1395n c1395nN2 = screenFragment.n();
                    c1395nN2.setImportantForAccessibility(4);
                    headerConfig2 = c1395nN2.getHeaderConfig();
                    if (headerConfig2 != null) {
                        toolbar2.setImportantForAccessibility(4);
                    }
                }
            } while (!screenFragment.equals(interfaceC1405y));
        }
        topScreen = getTopScreen();
        if (topScreen != null) {
            topScreen.setImportantForAccessibility(0);
            headerConfig = topScreen.getHeaderConfig();
            if (headerConfig != null) {
                toolbar.setImportantForAccessibility(0);
            }
        }
        c0903aB.k();
    }

    public final ArrayList<I> getFragments() {
        return this.f26063h;
    }

    public final boolean getGoingForward() {
        return this.f26070q;
    }

    public final C1395n getRootScreen() {
        Object next;
        Iterator it = this.f26194a.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (kotlin.collections.s.x0((InterfaceC1405y) next, this.f26064i));
        InterfaceC1405y interfaceC1405y = (InterfaceC1405y) next;
        if (interfaceC1405y != null) {
            return ((ScreenFragment) interfaceC1405y).n();
        }
        throw new IllegalStateException("[RNScreens] Stack has no root screen set");
    }

    public final List<String> getScreenIds() {
        ArrayList arrayList = this.f26194a;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ScreenFragment) ((InterfaceC1405y) it.next())).n().getScreenId());
        }
        return arrayList2;
    }

    @Override // com.swmansion.rnscreens.C1396o
    public C1395n getTopScreen() {
        InterfaceC1405y interfaceC1405y = this.f26066m;
        if (interfaceC1405y != null) {
            return ((ScreenFragment) interfaceC1405y).n();
        }
        return null;
    }

    @Override // com.swmansion.rnscreens.C1396o
    public final void h() {
        this.f26064i.clear();
        super.h();
    }

    @Override // com.swmansion.rnscreens.C1396o
    public final void i(int i3) {
        Object obj = this.f26194a.get(i3);
        kotlin.jvm.internal.h.f(obj, "get(...)");
        HashSet hashSet = this.f26064i;
        kotlin.jvm.internal.n.a(hashSet);
        hashSet.remove((InterfaceC1405y) obj);
        super.i(i3);
    }

    public final void j() {
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        kotlin.jvm.internal.h.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new com.github.douglasjunior.reactNativePdfRenderer.c(surfaceId, getId(), 13));
        }
    }

    public final void setGoingForward(boolean z10) {
        this.f26070q = z10;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        Sc.g gVar;
        kotlin.jvm.internal.h.g(view, "view");
        if (!(view instanceof T7.d)) {
            throw new IllegalStateException(androidx.compose.foundation.text.o.k(view.getClass(), "[RNScreens] Unexpected type of ScreenStack direct subview ").toString());
        }
        super.startViewTransition(view);
        boolean zIsRemoving = ((T7.d) view).getFragment$react_native_screens_release().isRemoving();
        ArrayList arrayList = this.f26069p;
        if (zIsRemoving) {
            arrayList.add(view);
        }
        if (!arrayList.isEmpty() && (gVar = this.f26068o) != null) {
            gVar.f4715a = true;
        }
        this.f26067n = true;
    }
}
