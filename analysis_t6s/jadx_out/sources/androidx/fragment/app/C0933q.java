package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC0872f0;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.fragment.app.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0933q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f13074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13075b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13078f;

    public C0933q(ViewGroup container) {
        kotlin.jvm.internal.h.g(container, "container");
        this.f13074a = container;
        this.f13075b = new ArrayList();
        this.c = new ArrayList();
    }

    public static void f(androidx.collection.f fVar, View view) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        String strF = androidx.core.view.W.f(view);
        if (strF != null) {
            fVar.put(strF, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    f(fVar, childAt);
                }
            }
        }
    }

    public static final C0933q j(ViewGroup container, AbstractC0924k0 fragmentManager) {
        kotlin.jvm.internal.h.g(container, "container");
        kotlin.jvm.internal.h.g(fragmentManager, "fragmentManager");
        kotlin.jvm.internal.h.f(fragmentManager.L(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0933q) {
            return (C0933q) tag;
        }
        C0933q c0933q = new C0933q(container);
        container.setTag(R.id.special_effects_controller_view_tag, c0933q);
        return c0933q;
    }

    public static boolean k(ArrayList arrayList) {
        boolean z10;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z10 = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                J0 j2 = (J0) it.next();
                if (!j2.k.isEmpty()) {
                    ArrayList arrayList2 = j2.k;
                    if (arrayList2 != null && arrayList2.isEmpty()) {
                        break;
                    }
                    Iterator it2 = arrayList2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            break;
                        }
                    } while (((I0) it2.next()).a());
                }
                z10 = false;
            }
        }
        if (z10) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                kotlin.collections.y.l0(((J0) it3.next()).k, arrayList3);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(J0 operation) {
        kotlin.jvm.internal.h.g(operation, "operation");
        if (operation.f12931i) {
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = operation.f12924a;
            View viewRequireView = operation.c.requireView();
            kotlin.jvm.internal.h.f(viewRequireView, "operation.fragment.requireView()");
            specialEffectsController$Operation$State.applyState(viewRequireView, this.f13074a);
            operation.f12931i = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x041e A[LOOP:7: B:136:0x0418->B:138:0x041e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x043b  */
    /* JADX WARN: Code duplicated, block: B:155:0x048c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0490  */
    /* JADX WARN: Code duplicated, block: B:161:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:205:0x0455 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x045b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0486 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x046f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0469 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x04d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x04bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x04b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x04ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x04d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x04d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x04a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x04a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    public final void b(ArrayList arrayList, boolean z10) {
        Object next;
        Object objPrevious;
        ArrayList<C0913f> arrayList2;
        int i3;
        boolean z11;
        Pair pair;
        ArrayList<C0913f> arrayList3;
        ArrayList arrayList4;
        Iterator it;
        boolean zIsEmpty;
        boolean z12;
        J0 j2;
        H h10;
        J0 j3;
        N nB;
        H h11;
        int i10 = 2;
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            J0 j9 = (J0) next;
            K0 k0 = SpecialEffectsController$Operation$State.Companion;
            View view = j9.c.mView;
            kotlin.jvm.internal.h.f(view, "operation.fragment.mView");
            k0.getClass();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA = K0.a(view);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State && j9.f12924a != specialEffectsController$Operation$State) {
                break;
            }
        }
        J0 j10 = (J0) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            J0 j11 = (J0) objPrevious;
            K0 k2 = SpecialEffectsController$Operation$State.Companion;
            View view2 = j11.c.mView;
            kotlin.jvm.internal.h.f(view2, "operation.fragment.mView");
            k2.getClass();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA2 = K0.a(view2);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$StateA2 != specialEffectsController$Operation$State2 && j11.f12924a == specialEffectsController$Operation$State2) {
                break;
            }
        }
        J0 j12 = (J0) objPrevious;
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "Executing operations from " + j10 + " to " + j12);
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        H h12 = ((J0) kotlin.collections.s.K0(arrayList)).c;
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            E e10 = ((J0) it3.next()).c.mAnimationInfo;
            E e11 = h12.mAnimationInfo;
            e10.f12889b = e11.f12889b;
            e10.c = e11.c;
            e10.f12890d = e11.f12890d;
            e10.f12891e = e11.f12891e;
        }
        Iterator it4 = arrayList.iterator();
        while (true) {
            boolean z13 = false;
            int i11 = 1;
            if (!it4.hasNext()) {
                break;
            }
            J0 j13 = (J0) it4.next();
            arrayList5.add(new C0913f(j13, z10));
            if (z10) {
                if (j13 == j10) {
                    z13 = true;
                }
            } else if (j13 == j12) {
                z13 = true;
            }
            arrayList6.add(new C0932p(j13, z10, z13));
            j13.f12926d.add(new H0(this, j13, i11));
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : arrayList6) {
            if (!((C0932p) obj).a()) {
                arrayList7.add(obj);
            }
        }
        ArrayList<C0932p> arrayList8 = new ArrayList();
        for (Object obj2 : arrayList7) {
            if (((C0932p) obj2).b() != null) {
                arrayList8.add(obj2);
            }
        }
        E0 e12 = null;
        for (C0932p c0932p : arrayList8) {
            E0 e0B = c0932p.b();
            if (e12 != null && e0B != e12) {
                StringBuilder sb2 = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb2.append(c0932p.f13001a.c);
                sb2.append(" returned Transition ");
                throw new IllegalArgumentException(androidx.compose.foundation.text.o.s(sb2, c0932p.f13072b, " which uses a different Transition type than other Fragments.").toString());
            }
            e12 = e0B;
        }
        if (e12 != null) {
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            androidx.collection.f fVar = new androidx.collection.f(0);
            ArrayList<String> arrayList11 = new ArrayList<>();
            ArrayList<String> arrayList12 = new ArrayList<>();
            androidx.collection.f fVar2 = new androidx.collection.f(0);
            ArrayList<String> arrayList13 = arrayList11;
            androidx.collection.f fVar3 = new androidx.collection.f(0);
            Iterator it5 = arrayList8.iterator();
            loop10: while (true) {
                Object obj3 = null;
                while (true) {
                    if (!it5.hasNext()) {
                        arrayList2 = arrayList5;
                        ArrayList arrayList14 = arrayList9;
                        E0 e13 = e12;
                        ArrayList arrayList15 = arrayList10;
                        i3 = i10;
                        if (obj3 == null) {
                            if (!arrayList8.isEmpty()) {
                                Iterator it6 = arrayList8.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        if (((C0932p) it6.next()).f13072b == null) {
                                        }
                                    }
                                }
                            }
                            z11 = true;
                        }
                        ArrayList<String> arrayList16 = arrayList12;
                        z11 = true;
                        C0931o c0931o = new C0931o(arrayList8, j10, j12, e13, obj3, arrayList14, arrayList15, fVar, arrayList13, arrayList16, fVar2, fVar3, z10);
                        Iterator it7 = arrayList8.iterator();
                        while (it7.hasNext()) {
                            ((C0932p) it7.next()).f13001a.j.add(c0931o);
                        }
                        break loop10;
                    }
                    int i12 = i10;
                    Object obj4 = ((C0932p) it5.next()).f13073d;
                    if (obj4 != null && j10 != null) {
                        H h13 = j10.c;
                        if (j12 != null) {
                            H h14 = j12.c;
                            Object objY = e12.y(e12.h(obj4));
                            ArrayList<String> sharedElementSourceNames = h14.getSharedElementSourceNames();
                            arrayList5 = arrayList5;
                            kotlin.jvm.internal.h.f(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                            ArrayList<String> sharedElementSourceNames2 = h13.getSharedElementSourceNames();
                            arrayList9 = arrayList9;
                            kotlin.jvm.internal.h.f(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                            ArrayList<String> sharedElementTargetNames = h13.getSharedElementTargetNames();
                            e12 = e12;
                            kotlin.jvm.internal.h.f(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                            int size = sharedElementTargetNames.size();
                            arrayList10 = arrayList10;
                            int i13 = 0;
                            while (i13 < size) {
                                int i14 = size;
                                int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i13));
                                if (iIndexOf != -1) {
                                    sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i13));
                                }
                                i13++;
                                size = i14;
                            }
                            ArrayList<String> sharedElementTargetNames2 = h14.getSharedElementTargetNames();
                            kotlin.jvm.internal.h.f(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                            if (z10) {
                                h13.getEnterTransitionCallback();
                                h14.getExitTransitionCallback();
                                pair = new Pair(null, null);
                            } else {
                                h13.getExitTransitionCallback();
                                h14.getEnterTransitionCallback();
                                pair = new Pair(null, null);
                            }
                            if (pair.component1() != null) {
                                throw new ClassCastException();
                            }
                            if (pair.component2() != null) {
                                throw new ClassCastException();
                            }
                            int i15 = 0;
                            for (int size2 = sharedElementSourceNames.size(); i15 < size2; size2 = size2) {
                                String str = sharedElementSourceNames.get(i15);
                                kotlin.jvm.internal.h.f(str, "exitingNames[i]");
                                String str2 = sharedElementTargetNames2.get(i15);
                                kotlin.jvm.internal.h.f(str2, "enteringNames[i]");
                                fVar.put(str, str2);
                                i15++;
                            }
                            if (AbstractC0924k0.N(i12)) {
                                Log.v("FragmentManager", ">>> entering view names <<<");
                                Iterator<String> it8 = sharedElementTargetNames2.iterator();
                                while (it8.hasNext()) {
                                    Log.v("FragmentManager", "Name: " + it8.next());
                                }
                                Log.v("FragmentManager", ">>> exiting view names <<<");
                                Iterator<String> it9 = sharedElementSourceNames.iterator();
                                while (it9.hasNext()) {
                                    Log.v("FragmentManager", "Name: " + it9.next());
                                }
                            }
                            View view3 = h13.mView;
                            kotlin.jvm.internal.h.f(view3, "firstOut.fragment.mView");
                            f(fVar2, view3);
                            fVar2.m(sharedElementSourceNames);
                            fVar.m(fVar2.keySet());
                            View view4 = h14.mView;
                            kotlin.jvm.internal.h.f(view4, "lastIn.fragment.mView");
                            f(fVar3, view4);
                            fVar3.m(sharedElementTargetNames2);
                            fVar3.m(fVar.values());
                            C0 c10 = x0.f13132a;
                            for (int i16 = fVar.c - 1; -1 < i16; i16--) {
                                if (!fVar3.containsKey((String) fVar.j(i16))) {
                                    fVar.h(i16);
                                }
                            }
                            final Set setKeySet = fVar.keySet();
                            kotlin.collections.y.n0((AbstractSet) fVar2.entrySet(), new Function1() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Boolean invoke(Map.Entry<String, View> entry) {
                                    kotlin.jvm.internal.h.g(entry, "entry");
                                    Collection<String> collection = setKeySet;
                                    View value = entry.getValue();
                                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                                    return Boolean.valueOf(kotlin.collections.s.x0(androidx.core.view.W.f(value), collection));
                                }
                            }, false);
                            final Collection collectionValues = fVar.values();
                            kotlin.collections.y.n0((AbstractSet) fVar3.entrySet(), new Function1() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Boolean invoke(Map.Entry<String, View> entry) {
                                    kotlin.jvm.internal.h.g(entry, "entry");
                                    Collection<String> collection = collectionValues;
                                    View value = entry.getValue();
                                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                                    return Boolean.valueOf(kotlin.collections.s.x0(androidx.core.view.W.f(value), collection));
                                }
                            }, false);
                            if (fVar.isEmpty()) {
                                Log.i("FragmentManager", "Ignoring shared elements transition " + objY + " between " + j10 + " and " + j12 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                                arrayList9.clear();
                                arrayList10.clear();
                                arrayList13 = sharedElementTargetNames2;
                                arrayList12 = sharedElementSourceNames;
                                i10 = i12;
                                arrayList5 = arrayList5;
                                arrayList9 = arrayList9;
                                e12 = e12;
                                arrayList10 = arrayList10;
                            } else {
                                arrayList13 = sharedElementTargetNames2;
                                arrayList12 = sharedElementSourceNames;
                                obj3 = objY;
                            }
                        }
                        i10 = i12;
                        arrayList5 = arrayList5;
                        arrayList9 = arrayList9;
                        e12 = e12;
                        arrayList10 = arrayList10;
                    }
                    i10 = i12;
                    arrayList5 = arrayList5;
                    arrayList9 = arrayList9;
                    e12 = e12;
                    arrayList10 = arrayList10;
                }
            }
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            it = arrayList2.iterator();
            while (it.hasNext()) {
                kotlin.collections.y.l0(((C0913f) it.next()).f13001a.k, arrayList4);
            }
            zIsEmpty = arrayList4.isEmpty();
            z12 = false;
            for (C0913f c0913f : arrayList2) {
                Context context = this.f13074a.getContext();
                j3 = c0913f.f13001a;
                kotlin.jvm.internal.h.f(context, "context");
                nB = c0913f.b(context);
                if (nB != null) {
                    if (((AnimatorSet) nB.f12938b) == null) {
                        arrayList3.add(c0913f);
                    } else {
                        h11 = j3.c;
                        if (!j3.k.isEmpty()) {
                            if (j3.f12924a == SpecialEffectsController$Operation$State.GONE) {
                                j3.f12931i = false;
                            }
                            j3.j.add(new C0917h(c0913f));
                            z12 = z11;
                        } else if (AbstractC0924k0.N(i3)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + h11 + " as this Fragment was involved in a Transition.");
                        }
                    }
                }
            }
            for (C0913f c0913f2 : arrayList3) {
                j2 = c0913f2.f13001a;
                h10 = j2.c;
                if (zIsEmpty) {
                    if (z12) {
                        j2.j.add(new C0911e(c0913f2));
                    } else if (AbstractC0924k0.N(i3)) {
                        Log.v(r2, "Ignoring Animation set on " + h10 + " as Animations cannot run alongside Animators.");
                    }
                } else if (AbstractC0924k0.N(i3)) {
                    Log.v(r2, "Ignoring Animation set on " + h10 + " as Animations cannot run alongside Transitions.");
                }
            }
        }
        arrayList2 = arrayList5;
        z11 = true;
        i3 = 2;
        arrayList3 = new ArrayList();
        arrayList4 = new ArrayList();
        it = arrayList2.iterator();
        while (it.hasNext()) {
            kotlin.collections.y.l0(((C0913f) it.next()).f13001a.k, arrayList4);
        }
        zIsEmpty = arrayList4.isEmpty();
        z12 = false;
        while (r3.hasNext()) {
            Context context2 = this.f13074a.getContext();
            j3 = c0913f.f13001a;
            kotlin.jvm.internal.h.f(context2, "context");
            nB = c0913f.b(context2);
            if (nB != null) {
                if (((AnimatorSet) nB.f12938b) == null) {
                    arrayList3.add(c0913f);
                } else {
                    h11 = j3.c;
                    if (!j3.k.isEmpty()) {
                        if (j3.f12924a == SpecialEffectsController$Operation$State.GONE) {
                            j3.f12931i = false;
                        }
                        j3.j.add(new C0917h(c0913f));
                        z12 = z11;
                    } else if (AbstractC0924k0.N(i3)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + h11 + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        while (r1.hasNext()) {
            j2 = c0913f2.f13001a;
            h10 = j2.c;
            if (zIsEmpty) {
                if (AbstractC0924k0.N(i3)) {
                    Log.v(r2, "Ignoring Animation set on " + h10 + " as Animations cannot run alongside Transitions.");
                }
            } else if (z12) {
                j2.j.add(new C0911e(c0913f2));
            } else if (AbstractC0924k0.N(i3)) {
                Log.v(r2, "Ignoring Animation set on " + h10 + " as Animations cannot run alongside Animators.");
            }
        }
    }

    public final void c(List operations) {
        kotlin.jvm.internal.h.g(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            kotlin.collections.y.l0(((J0) it.next()).k, arrayList);
        }
        List listE1 = kotlin.collections.s.e1(kotlin.collections.s.j1(arrayList));
        int size = listE1.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((I0) listE1.get(i3)).c(this.f13074a);
        }
        int size2 = operations.size();
        for (int i10 = 0; i10 < size2; i10++) {
            a((J0) operations.get(i10));
        }
        List listE2 = kotlin.collections.s.e1(operations);
        int size3 = listE2.size();
        for (int i11 = 0; i11 < size3; i11++) {
            J0 j2 = (J0) listE2.get(i11);
            if (j2.k.isEmpty()) {
                j2.b();
            }
        }
    }

    public final void d(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, t0 t0Var) {
        synchronized (this.f13075b) {
            try {
                H h10 = t0Var.c;
                kotlin.jvm.internal.h.f(h10, "fragmentStateManager.fragment");
                J0 j0G = g(h10);
                if (j0G == null) {
                    H h11 = t0Var.c;
                    j0G = (h11.mTransitioning || h11.mRemoving) ? h(h11) : null;
                }
                if (j0G != null) {
                    j0G.d(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact);
                    return;
                }
                J0 j2 = new J0(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact, t0Var);
                this.f13075b.add(j2);
                j2.f12926d.add(new H0(this, j2, 0));
                j2.f12926d.add(new H0(this, j2, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        boolean z10;
        if (this.f13078f) {
            return;
        }
        if (!this.f13074a.isAttachedToWindow()) {
            i();
            this.f13077e = false;
            return;
        }
        synchronized (this.f13075b) {
            try {
                ArrayList<J0> arrayListG1 = kotlin.collections.s.g1(this.c);
                this.c.clear();
                Iterator it = arrayListG1.iterator();
                while (true) {
                    z10 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    J0 j2 = (J0) it.next();
                    if (this.f13075b.isEmpty() || !j2.c.mTransitioning) {
                        z10 = false;
                    }
                    j2.f12929g = z10;
                }
                for (J0 j3 : arrayListG1) {
                    if (this.f13076d) {
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + j3);
                        }
                        j3.b();
                    } else {
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + j3);
                        }
                        j3.a(this.f13074a);
                    }
                    this.f13076d = false;
                    if (!j3.f12928f) {
                        this.c.add(j3);
                    }
                }
                if (!this.f13075b.isEmpty()) {
                    n();
                    ArrayList arrayListG2 = kotlin.collections.s.g1(this.f13075b);
                    if (arrayListG2.isEmpty()) {
                        return;
                    }
                    this.f13075b.clear();
                    this.c.addAll(arrayListG2);
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(arrayListG2, this.f13077e);
                    boolean zK = k(arrayListG2);
                    Iterator it2 = arrayListG2.iterator();
                    boolean z11 = true;
                    while (it2.hasNext()) {
                        if (!((J0) it2.next()).c.mTransitioning) {
                            z11 = false;
                        }
                    }
                    if (!z11 || zK) {
                        z10 = false;
                    }
                    this.f13076d = z10;
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + zK + " \ntransition = " + z11);
                    }
                    if (!z11) {
                        m(arrayListG2);
                        c(arrayListG2);
                    } else if (zK) {
                        m(arrayListG2);
                        int size = arrayListG2.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            a((J0) arrayListG2.get(i3));
                        }
                    }
                    this.f13077e = false;
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final J0 g(H h10) {
        Object next;
        Iterator it = this.f13075b.iterator();
        while (it.hasNext()) {
            next = it.next();
            J0 j2 = (J0) next;
            if (kotlin.jvm.internal.h.b(j2.c, h10) && !j2.f12927e) {
                return (J0) next;
            }
        }
        next = null;
        return (J0) next;
    }

    public final J0 h(H h10) {
        Object next;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            next = it.next();
            J0 j2 = (J0) next;
            if (kotlin.jvm.internal.h.b(j2.c, h10) && !j2.f12927e) {
                return (J0) next;
            }
        }
        next = null;
        return (J0) next;
    }

    public final void i() {
        if (AbstractC0924k0.N(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.f13074a.isAttachedToWindow();
        synchronized (this.f13075b) {
            try {
                n();
                m(this.f13075b);
                ArrayList<J0> arrayListG1 = kotlin.collections.s.g1(this.c);
                Iterator it = arrayListG1.iterator();
                while (it.hasNext()) {
                    ((J0) it.next()).f12929g = false;
                }
                for (J0 j2 : arrayListG1) {
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f13074a + " is not attached to window. ") + "Cancelling running operation " + j2);
                    }
                    j2.a(this.f13074a);
                }
                ArrayList<J0> arrayListG2 = kotlin.collections.s.g1(this.f13075b);
                Iterator it2 = arrayListG2.iterator();
                while (it2.hasNext()) {
                    ((J0) it2.next()).f12929g = false;
                }
                for (J0 j3 : arrayListG2) {
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: " + (zIsAttachedToWindow ? "" : "Container " + this.f13074a + " is not attached to window. ") + "Cancelling pending operation " + j3);
                    }
                    j3.a(this.f13074a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        Object objPrevious;
        synchronized (this.f13075b) {
            try {
                n();
                ArrayList arrayList = this.f13075b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    J0 j2 = (J0) objPrevious;
                    K0 k0 = SpecialEffectsController$Operation$State.Companion;
                    View view = j2.c.mView;
                    kotlin.jvm.internal.h.f(view, "operation.fragment.mView");
                    k0.getClass();
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA = K0.a(view);
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State = j2.f12924a;
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
                    if (specialEffectsController$Operation$State == specialEffectsController$Operation$State2 && specialEffectsController$Operation$StateA != specialEffectsController$Operation$State2) {
                        break;
                    }
                }
                J0 j3 = (J0) objPrevious;
                H h10 = j3 != null ? j3.c : null;
                this.f13078f = h10 != null ? h10.isPostponed() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(List list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            J0 j2 = (J0) list.get(i3);
            t0 t0Var = j2.f12932l;
            if (!j2.f12930h) {
                j2.f12930h = true;
                SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = j2.f12925b;
                if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                    H h10 = t0Var.c;
                    kotlin.jvm.internal.h.f(h10, "fragmentStateManager.fragment");
                    View viewFindFocus = h10.mView.findFocus();
                    if (viewFindFocus != null) {
                        h10.setFocusedView(viewFindFocus);
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + h10);
                        }
                    }
                    View viewRequireView = j2.c.requireView();
                    kotlin.jvm.internal.h.f(viewRequireView, "this.fragment.requireView()");
                    if (viewRequireView.getParent() == null) {
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "Adding fragment " + h10 + " view " + viewRequireView + " to container in onStart");
                        }
                        t0Var.b();
                        viewRequireView.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                    }
                    if (viewRequireView.getAlpha() == CropImageView.DEFAULT_ASPECT_RATIO && viewRequireView.getVisibility() == 0) {
                        if (AbstractC0924k0.N(2)) {
                            Log.v("FragmentManager", "Making view " + viewRequireView + " INVISIBLE in onStart");
                        }
                        viewRequireView.setVisibility(4);
                    }
                    viewRequireView.setAlpha(h10.getPostOnViewCreatedAlpha());
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "Setting view alpha to " + h10.getPostOnViewCreatedAlpha() + " in onStart");
                    }
                } else if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
                    H h11 = t0Var.c;
                    kotlin.jvm.internal.h.f(h11, "fragmentStateManager.fragment");
                    View viewRequireView2 = h11.requireView();
                    kotlin.jvm.internal.h.f(viewRequireView2, "fragment.requireView()");
                    if (AbstractC0924k0.N(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView2.findFocus() + " on view " + viewRequireView2 + " for Fragment " + h11);
                    }
                    viewRequireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kotlin.collections.y.l0(((J0) it.next()).k, arrayList);
        }
        List listE1 = kotlin.collections.s.e1(kotlin.collections.s.j1(arrayList));
        int size2 = listE1.size();
        for (int i10 = 0; i10 < size2; i10++) {
            I0 i11 = (I0) listE1.get(i10);
            i11.getClass();
            ViewGroup container = this.f13074a;
            kotlin.jvm.internal.h.g(container, "container");
            if (!i11.f12920a) {
                i11.e(container);
            }
            i11.f12920a = true;
        }
    }

    public final void n() {
        for (J0 j2 : this.f13075b) {
            if (j2.f12925b == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                View viewRequireView = j2.c.requireView();
                kotlin.jvm.internal.h.f(viewRequireView, "fragment.requireView()");
                K0 k0 = SpecialEffectsController$Operation$State.Companion;
                int visibility = viewRequireView.getVisibility();
                k0.getClass();
                j2.d(K0.b(visibility), SpecialEffectsController$Operation$LifecycleImpact.NONE);
            }
        }
    }
}
