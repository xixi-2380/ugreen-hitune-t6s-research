package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.C0299b;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.AbstractC0876h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0931o extends I0 {
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J0 f13059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J0 f13060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final E0 f13061f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f13062g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f13063h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f13064i;
    public final androidx.collection.f j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f13065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.collection.f f13066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.collection.f f13067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f13068o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Qd.m f13069p = new Qd.m();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f13070q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f13071r;

    public C0931o(ArrayList arrayList, J0 j2, J0 j3, E0 e10, Object obj, ArrayList arrayList2, ArrayList arrayList3, androidx.collection.f fVar, ArrayList arrayList4, ArrayList arrayList5, androidx.collection.f fVar2, androidx.collection.f fVar3, boolean z10) {
        this.c = arrayList;
        this.f13059d = j2;
        this.f13060e = j3;
        this.f13061f = e10;
        this.f13062g = obj;
        this.f13063h = arrayList2;
        this.f13064i = arrayList3;
        this.j = fVar;
        this.k = arrayList4;
        this.f13065l = arrayList5;
        this.f13066m = fVar2;
        this.f13067n = fVar3;
        this.f13068o = z10;
    }

    public static void f(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i3 = AbstractC0876h0.f12752a;
        if (viewGroup.isTransitionGroup()) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt.getVisibility() == 0) {
                f(childAt, arrayList);
            }
        }
    }

    @Override // androidx.fragment.app.I0
    public final boolean a() {
        Object obj;
        E0 e10 = this.f13061f;
        if (!e10.l()) {
            return false;
        }
        ArrayList<C0932p> arrayList = this.c;
        if (!arrayList.isEmpty()) {
            for (C0932p c0932p : arrayList) {
                if (Build.VERSION.SDK_INT < 34 || (obj = c0932p.f13072b) == null || !e10.m(obj)) {
                    return false;
                }
            }
        }
        Object obj2 = this.f13062g;
        return obj2 == null || e10.m(obj2);
    }

    @Override // androidx.fragment.app.I0
    public final void b(ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        this.f13069p.b();
    }

    @Override // androidx.fragment.app.I0
    public final void c(final ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        boolean zIsLaidOut = container.isLaidOut();
        ArrayList<C0932p> arrayList = this.c;
        if (!zIsLaidOut || this.f13071r) {
            for (C0932p c0932p : arrayList) {
                J0 j2 = c0932p.f13001a;
                if (AbstractC0924k0.N(2)) {
                    if (this.f13071r) {
                        Log.v("FragmentManager", "SpecialEffectsController: TransitionSeekController was not created. Completing operation " + j2);
                    } else {
                        Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Completing operation " + j2);
                    }
                }
                c0932p.f13001a.c(this);
            }
            this.f13071r = false;
            return;
        }
        Object obj = this.f13070q;
        E0 e10 = this.f13061f;
        J0 j3 = this.f13060e;
        J0 j9 = this.f13059d;
        if (obj != null) {
            e10.c(obj);
            if (AbstractC0924k0.N(2)) {
                Log.v("FragmentManager", "Ending execution of operations from " + j9 + " to " + j3);
                return;
            }
            return;
        }
        Pair pairG = g(container, j3, j9);
        ArrayList arrayList2 = (ArrayList) pairG.component1();
        final Object objComponent2 = pairG.component2();
        ArrayList<J0> arrayList3 = new ArrayList(kotlin.collections.u.h0(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C0932p) it.next()).f13001a);
        }
        for (J0 j10 : arrayList3) {
            e10.u(j10.c, objComponent2, this.f13069p, new RunnableC0925l(j10, this, 1));
        }
        i(arrayList2, container, new p051dc.a() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onCommit$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m376invoke();
                return kotlin.m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m376invoke() {
                this.this$0.f13061f.e(container, objComponent2);
            }
        });
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Completed executing operations from " + j9 + " to " + j3);
        }
    }

    @Override // androidx.fragment.app.I0
    public final void d(C0299b c0299b, ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        Object obj = this.f13070q;
        if (obj != null) {
            this.f13061f.r(obj, c0299b.c);
        }
    }

    @Override // androidx.fragment.app.I0
    public final void e(final ViewGroup container) {
        Object obj;
        kotlin.jvm.internal.h.g(container, "container");
        boolean zIsLaidOut = container.isLaidOut();
        ArrayList arrayList = this.c;
        if (!zIsLaidOut) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                J0 j2 = ((C0932p) it.next()).f13001a;
                if (AbstractC0924k0.N(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Container " + container + " has not been laid out. Skipping onStart for operation " + j2);
                }
            }
            return;
        }
        boolean zH = h();
        J0 j3 = this.f13060e;
        J0 j9 = this.f13059d;
        if (zH && (obj = this.f13062g) != null && !a()) {
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + j9 + " and " + j3 + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        if (a() && h()) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Pair pairG = g(container, j3, j9);
            ArrayList arrayList2 = (ArrayList) pairG.component1();
            final Object objComponent2 = pairG.component2();
            ArrayList<J0> arrayList3 = new ArrayList(kotlin.collections.u.h0(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((C0932p) it2.next()).f13001a);
            }
            for (J0 j10 : arrayList3) {
                RunnableC0929n runnableC0929n = new RunnableC0929n(ref$ObjectRef, 2);
                H h10 = j10.c;
                this.f13061f.v(objComponent2, this.f13069p, runnableC0929n, new RunnableC0925l(j10, this, 0));
            }
            i(arrayList2, container, new p051dc.a() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4

                /* JADX INFO: renamed from: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/m;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                public static final class AnonymousClass1 extends Lambda implements p051dc.a {
                    final /* synthetic */ ViewGroup $container;
                    final /* synthetic */ Object $mergedTransition;
                    final /* synthetic */ C0931o this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(C0931o c0931o, Object obj, ViewGroup viewGroup) {
                        super(0);
                        this.this$0 = c0931o;
                        this.$mergedTransition = obj;
                        this.$container = viewGroup;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invoke$lambda$2(C0931o this$0, ViewGroup container) {
                        kotlin.jvm.internal.h.g(this$0, "this$0");
                        kotlin.jvm.internal.h.g(container, "$container");
                        Iterator it = this$0.c.iterator();
                        while (it.hasNext()) {
                            J0 j2 = ((C0932p) it.next()).f13001a;
                            View view = j2.c.getView();
                            if (view != null) {
                                j2.f12924a.applyState(view, container);
                            }
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final void invoke$lambda$4(C0931o this$0) {
                        kotlin.jvm.internal.h.g(this$0, "this$0");
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "Transition for all operations has completed");
                        }
                        Iterator it = this$0.c.iterator();
                        while (it.hasNext()) {
                            ((C0932p) it.next()).f13001a.c(this$0);
                        }
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m378invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m378invoke() {
                        ArrayList arrayList = this.this$0.c;
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (!((C0932p) it.next()).f13001a.f12929g) {
                                    if (AbstractC0924k0.N(2)) {
                                        Log.v("FragmentManager", "Completing animating immediately");
                                    }
                                    Qd.m mVar = new Qd.m();
                                    C0931o c0931o = this.this$0;
                                    c0931o.f13061f.u(((C0932p) c0931o.c.get(0)).f13001a.c, this.$mergedTransition, mVar, new RunnableC0929n(this.this$0, 0));
                                    mVar.b();
                                    return;
                                }
                            }
                        }
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "Animating to start");
                        }
                        C0931o c0931o2 = this.this$0;
                        E0 e10 = c0931o2.f13061f;
                        Object obj = c0931o2.f13070q;
                        kotlin.jvm.internal.h.d(obj);
                        e10.d(obj, new RunnableC0927m(this.this$0, this.$container));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m377invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX WARN: Type inference failed for: r4v1, types: [T, androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$1] */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m377invoke() {
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "Attempting to create TransitionSeekController");
                    }
                    C0931o c0931o = this.this$0;
                    c0931o.f13070q = c0931o.f13061f.i(container, objComponent2);
                    C0931o c0931o2 = this.this$0;
                    if (c0931o2.f13070q == null) {
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "TransitionSeekController was not created.");
                        }
                        this.this$0.f13071r = true;
                        return;
                    }
                    ref$ObjectRef.element = new AnonymousClass1(c0931o2, objComponent2, container);
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "Started executing operations from " + this.this$0.f13059d + " to " + this.this$0.f13060e);
                    }
                }
            });
        }
    }

    public final Pair g(ViewGroup viewGroup, J0 j2, J0 j3) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        E0 e10;
        Object obj2;
        ArrayList arrayList3;
        View view = new View(viewGroup.getContext());
        Rect rect = new Rect();
        ArrayList arrayList4 = this.c;
        Iterator it = arrayList4.iterator();
        View view2 = null;
        boolean z10 = false;
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = this.f13064i;
            arrayList2 = this.f13063h;
            obj = this.f13062g;
            e10 = this.f13061f;
            if (!zHasNext) {
                break;
            }
            if (((C0932p) it.next()).f13073d != null && j3 != null && j2 != null && !this.j.isEmpty() && obj != null) {
                H inFragment = j2.c;
                H outFragment = j3.c;
                C0 c10 = x0.f13132a;
                kotlin.jvm.internal.h.g(inFragment, "inFragment");
                kotlin.jvm.internal.h.g(outFragment, "outFragment");
                if (this.f13068o) {
                    outFragment.getEnterTransitionCallback();
                } else {
                    inFragment.getEnterTransitionCallback();
                }
                androidx.core.view.D.a(viewGroup, new D4.t(4, j2, j3, this));
                androidx.collection.f fVar = this.f13066m;
                arrayList2.addAll(fVar.values());
                ArrayList arrayList5 = this.f13065l;
                if (!arrayList5.isEmpty()) {
                    Object obj3 = arrayList5.get(0);
                    kotlin.jvm.internal.h.f(obj3, "exitingNames[0]");
                    View view3 = (View) fVar.get((String) obj3);
                    e10.s(view3, obj);
                    view2 = view3;
                }
                androidx.collection.f fVar2 = this.f13067n;
                arrayList.addAll(fVar2.values());
                ArrayList arrayList6 = this.k;
                if (!arrayList6.isEmpty()) {
                    Object obj4 = arrayList6.get(0);
                    kotlin.jvm.internal.h.f(obj4, "enteringNames[0]");
                    View view4 = (View) fVar2.get((String) obj4);
                    if (view4 != null) {
                        androidx.core.view.D.a(viewGroup, new RunnableC0927m(e10, view4, rect));
                        z10 = true;
                    }
                }
                e10.w(obj, view, arrayList2);
                Object obj5 = this.f13062g;
                e10.q(obj5, null, null, obj5, arrayList);
            }
            arrayList4 = arrayList4;
        }
        ArrayList arrayList7 = arrayList4;
        ArrayList arrayList8 = arrayList;
        ArrayList arrayList9 = new ArrayList();
        Iterator it2 = arrayList7.iterator();
        Object objO = null;
        Object objO2 = null;
        while (it2.hasNext()) {
            arrayList8 = arrayList8;
            C0932p c0932p = (C0932p) it2.next();
            it2 = it2;
            J0 j9 = c0932p.f13001a;
            z10 = z10;
            Object objH = e10.h(c0932p.f13072b);
            if (objH != null) {
                ArrayList arrayList10 = arrayList2;
                ArrayList arrayList11 = new ArrayList();
                Object obj6 = obj;
                H h10 = j9.c;
                Object obj7 = objO2;
                View view5 = h10.mView;
                Object obj8 = objO;
                kotlin.jvm.internal.h.f(view5, "operation.fragment.mView");
                f(view5, arrayList11);
                if (obj6 != null && (j9 == j3 || j9 == j2)) {
                    if (j9 == j3) {
                        arrayList11.removeAll(kotlin.collections.s.j1(arrayList10));
                    } else {
                        arrayList11.removeAll(kotlin.collections.s.j1(arrayList8));
                    }
                }
                if (arrayList11.isEmpty()) {
                    e10.a(view, objH);
                    obj2 = objH;
                    arrayList3 = arrayList11;
                } else {
                    e10.b(objH, arrayList11);
                    e10.q(objH, objH, arrayList11, null, null);
                    obj2 = objH;
                    arrayList3 = arrayList11;
                    if (j9.f12924a == SpecialEffectsController$Operation$State.GONE) {
                        j9.f12931i = false;
                        ArrayList arrayList12 = new ArrayList(arrayList3);
                        arrayList12.remove(h10.mView);
                        e10.p(obj2, h10.mView, arrayList12);
                        androidx.core.view.D.a(viewGroup, new RunnableC0929n(arrayList3, 3));
                    }
                }
                if (j9.f12924a == SpecialEffectsController$Operation$State.VISIBLE) {
                    arrayList9.addAll(arrayList3);
                    if (z10) {
                        e10.t(obj2, rect);
                    }
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "Entering Transition: " + obj2);
                        Log.v("FragmentManager", ">>>>> EnteringViews <<<<<");
                        for (Object transitioningViews : arrayList3) {
                            kotlin.jvm.internal.h.f(transitioningViews, "transitioningViews");
                            Log.v("FragmentManager", "View: " + ((View) transitioningViews));
                        }
                    }
                } else {
                    e10.s(view2, obj2);
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "Exiting Transition: " + obj2);
                        Log.v("FragmentManager", ">>>>> ExitingViews <<<<<");
                        for (Object transitioningViews2 : arrayList3) {
                            kotlin.jvm.internal.h.f(transitioningViews2, "transitioningViews");
                            Log.v("FragmentManager", "View: " + ((View) transitioningViews2));
                        }
                    }
                }
                if (c0932p.c) {
                    objO = e10.o(obj8, obj2);
                    arrayList2 = arrayList10;
                    obj = obj6;
                    objO2 = obj7;
                } else {
                    objO2 = e10.o(obj7, obj2);
                    objO = obj8;
                    arrayList2 = arrayList10;
                    obj = obj6;
                }
            }
        }
        Object objN = e10.n(objO, objO2, obj);
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Final merged transition: " + objN + " for container " + viewGroup);
        }
        return new Pair(arrayList9, objN);
    }

    public final boolean h() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((C0932p) it.next()).f13001a.c.mTransitioning) {
                return false;
            }
        }
        return true;
    }

    public final void i(ArrayList arrayList, ViewGroup viewGroup, p051dc.a aVar) {
        x0.a(4, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f13064i;
        int size = arrayList3.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) arrayList3.get(i3);
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            arrayList2.add(androidx.core.view.W.f(view));
            androidx.core.view.W.n(view, null);
        }
        boolean zN = AbstractC0924k0.N(2);
        ArrayList arrayList4 = this.f13063h;
        if (zN) {
            Log.v("FragmentManager", ">>>>> Beginning transition <<<<<");
            Log.v("FragmentManager", ">>>>> SharedElementFirstOutViews <<<<<");
            for (Object sharedElementFirstOutViews : arrayList4) {
                kotlin.jvm.internal.h.f(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                View view2 = (View) sharedElementFirstOutViews;
                StringBuilder sb2 = new StringBuilder("View: ");
                sb2.append(view2);
                sb2.append(" Name: ");
                WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                sb2.append(androidx.core.view.W.f(view2));
                Log.v("FragmentManager", sb2.toString());
            }
            Log.v("FragmentManager", ">>>>> SharedElementLastInViews <<<<<");
            for (Object sharedElementLastInViews : arrayList3) {
                kotlin.jvm.internal.h.f(sharedElementLastInViews, "sharedElementLastInViews");
                View view3 = (View) sharedElementLastInViews;
                StringBuilder sb3 = new StringBuilder("View: ");
                sb3.append(view3);
                sb3.append(" Name: ");
                WeakHashMap weakHashMap3 = AbstractC0872f0.f12745a;
                sb3.append(androidx.core.view.W.f(view3));
                Log.v("FragmentManager", sb3.toString());
            }
        }
        aVar.invoke();
        int size2 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i10 = 0; i10 < size2; i10++) {
            View view4 = (View) arrayList4.get(i10);
            WeakHashMap weakHashMap4 = AbstractC0872f0.f12745a;
            String strF = androidx.core.view.W.f(view4);
            arrayList5.add(strF);
            if (strF != null) {
                androidx.core.view.W.n(view4, null);
                String str = (String) this.j.get(strF);
                for (int i11 = 0; i11 < size2; i11++) {
                    if (str.equals(arrayList2.get(i11))) {
                        androidx.core.view.W.n((View) arrayList3.get(i11), strF);
                        break;
                    }
                }
            }
        }
        androidx.core.view.D.a(viewGroup, new D0(size2, arrayList3, arrayList2, arrayList4, arrayList5));
        x0.a(0, arrayList);
        this.f13061f.x(this.f13062g, arrayList4, arrayList3);
    }
}
