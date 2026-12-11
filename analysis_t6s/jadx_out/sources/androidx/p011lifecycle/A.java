package androidx.p011lifecycle;

import C0.c;
import G2.a;
import J5.b;
import android.os.Bundle;
import android.view.View;
import androidx.p012savedstate.f;
import com.facebook.imagepipeline.cache.g;
import com.facebook.imagepipeline.cache.m;
import com.google.common.reflect.x;
import com.ugreen.iot.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NotImplementedError;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.y0;
import p031c5.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f13141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f13142b;
    public static final e c = new e();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final D0.e f13143d = new D0.e();

    static {
        int i3 = 11;
        f13141a = new g(i3);
        f13142b = new m(i3);
    }

    public static final void a(i0 i0Var, f registry, AbstractC0960s lifecycle) {
        h.g(registry, "registry");
        h.g(lifecycle, "lifecycle");
        c0 c0Var = (c0) i0Var.d("androidx.lifecycle.savedstate.vm.tag");
        if (c0Var == null || c0Var.c) {
            return;
        }
        c0Var.m(lifecycle, registry);
        Lifecycle$State lifecycle$StateB = lifecycle.b();
        if (lifecycle$StateB == Lifecycle$State.INITIALIZED || lifecycle$StateB.isAtLeast(Lifecycle$State.STARTED)) {
            registry.d();
        } else {
            lifecycle.a(new b(lifecycle, registry));
        }
    }

    public static b0 b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new b0();
            }
            HashMap map = new HashMap();
            for (String key : bundle2.keySet()) {
                h.f(key, "key");
                map.put(key, bundle2.get(key));
            }
            return new b0(map);
        }
        ClassLoader classLoader = b0.class.getClassLoader();
        h.d(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = parcelableArrayList.get(i3);
            h.e(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i3));
        }
        return new b0(linkedHashMap);
    }

    public static final b0 c(c cVar) {
        h.g(cVar, "<this>");
        androidx.p012savedstate.h hVar = (androidx.p012savedstate.h) cVar.a(f13141a);
        if (hVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        o0 o0Var = (o0) cVar.a(f13142b);
        if (o0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) cVar.a(c);
        String str = (String) cVar.a(D0.e.f795a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        androidx.p012savedstate.e eVarB = hVar.getSavedStateRegistry().b();
        e0 e0Var = eVarB instanceof e0 ? (e0) eVarB : null;
        if (e0Var == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap = i(o0Var).f13203b;
        b0 b0Var = (b0) linkedHashMap.get(str);
        if (b0Var != null) {
            return b0Var;
        }
        Class[] clsArr = b0.f13186f;
        e0Var.a();
        Bundle bundle2 = e0Var.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = e0Var.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = e0Var.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            e0Var.c = null;
        }
        b0 b0VarB = b(bundle3, bundle);
        linkedHashMap.put(str, b0VarB);
        return b0VarB;
    }

    public static final void d(androidx.p012savedstate.h hVar) {
        Lifecycle$State lifecycle$StateB = hVar.getLifecycle().b();
        if (lifecycle$StateB != Lifecycle$State.INITIALIZED && lifecycle$StateB != Lifecycle$State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (hVar.getSavedStateRegistry().b() == null) {
            e0 e0Var = new e0(hVar.getSavedStateRegistry(), (o0) hVar);
            hVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", e0Var);
            hVar.getLifecycle().a(new androidx.p012savedstate.b(e0Var, 3));
        }
    }

    public static final C e(View view) {
        h.g(view, "<this>");
        return (C) kotlin.sequences.m.V(kotlin.sequences.m.b0(kotlin.sequences.m.Z(new Function1() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1
            @Override // kotlin.jvm.functions.Function1
            public final View invoke(View currentView) {
                h.g(currentView, "currentView");
                Object parent = currentView.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }, view), new Function1() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2
            @Override // kotlin.jvm.functions.Function1
            public final C invoke(android.view.View viewParent) {
                h.g(viewParent, "viewParent");
                Object tag = viewParent.getTag(R.id.view_tree_lifecycle_owner);
                if (tag instanceof C) {
                    return (C) tag;
                }
                return null;
            }
        }));
    }

    public static final o0 f(View view) {
        h.g(view, "<this>");
        return (o0) kotlin.sequences.m.V(kotlin.sequences.m.b0(kotlin.sequences.m.Z(new Function1() { // from class: androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$1
            @Override // kotlin.jvm.functions.Function1
            public final View invoke(View view2) {
                h.g(view2, "view");
                Object parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }, view), new Function1() { // from class: androidx.lifecycle.ViewTreeViewModelStoreOwner$findViewTreeViewModelStoreOwner$2
            @Override // kotlin.jvm.functions.Function1
            public final o0 invoke(View view2) {
                h.g(view2, "view");
                Object tag = view2.getTag(R.id.view_tree_view_model_store_owner);
                if (tag instanceof o0) {
                    return (o0) tag;
                }
                return null;
            }
        }));
    }

    public static final C0963v g(AbstractC0960s abstractC0960s) {
        h.g(abstractC0960s, "<this>");
        AtomicReference atomicReference = abstractC0960s.f13220a;
        while (true) {
            C0963v c0963v = (C0963v) atomicReference.get();
            if (c0963v != null) {
                return c0963v;
            }
            y0 y0VarE = D.e();
            Zc.e eVar = L.f35054a;
            C0963v c0963v2 = new C0963v(abstractC0960s, a.H(kotlinx.coroutines.internal.m.f35302a.f35075f, y0VarE));
            do {
                if (atomicReference.compareAndSet(null, c0963v2)) {
                    Zc.e eVar2 = L.f35054a;
                    D.A(c0963v2, kotlinx.coroutines.internal.m.f35302a.f35075f, null, new LifecycleCoroutineScopeImpl$register$1(c0963v2, null), 2);
                    return c0963v2;
                }
            } while (atomicReference.get() == null);
        }
    }

    public static final C0963v h(C c10) {
        h.g(c10, "<this>");
        return g(c10.getLifecycle());
    }

    public static final f0 i(o0 o0Var) {
        h.g(o0Var, "<this>");
        d0 d0Var = new d0(0);
        n0 store = o0Var.getViewModelStore();
        c defaultCreationExtras = o0Var instanceof InterfaceC0956n ? ((InterfaceC0956n) o0Var).getDefaultViewModelCreationExtras() : C0.a.f521b;
        h.g(store, "store");
        h.g(defaultCreationExtras, "defaultCreationExtras");
        return (f0) new x(store, d0Var, defaultCreationExtras).t(ve.a.F(f0.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final D0.a j(i0 i0Var) {
        D0.a aVar;
        kotlin.coroutines.h hVar;
        h.g(i0Var, "<this>");
        synchronized (f13143d) {
            aVar = (D0.a) i0Var.d("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (aVar == null) {
                try {
                    try {
                        Zc.e eVar = L.f35054a;
                        hVar = kotlinx.coroutines.internal.m.f35302a.f35075f;
                    } catch (NotImplementedError unused) {
                        hVar = EmptyCoroutineContext.INSTANCE;
                    }
                } catch (IllegalStateException unused2) {
                    hVar = EmptyCoroutineContext.INSTANCE;
                }
                D0.a aVar2 = new D0.a(hVar.plus(D.e()));
                i0Var.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", aVar2);
                aVar = aVar2;
            }
        }
        return aVar;
    }

    public static final Object k(AbstractC0960s abstractC0960s, Lifecycle$State lifecycle$State, Function2 function2, SuspendLambda suspendLambda) {
        Object objL;
        if (lifecycle$State != Lifecycle$State.INITIALIZED) {
            return (abstractC0960s.b() != Lifecycle$State.DESTROYED && (objL = D.l(new RepeatOnLifecycleKt$repeatOnLifecycle$3(abstractC0960s, lifecycle$State, function2, null), suspendLambda)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objL : kotlin.m.f33901a;
        }
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
    }

    public static final Object l(C c10, Lifecycle$State lifecycle$State, Function2 function2, SuspendLambda suspendLambda) {
        Object objK = k(c10.getLifecycle(), lifecycle$State, function2, suspendLambda);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : kotlin.m.f33901a;
    }

    public static final void m(View view, C c10) {
        h.g(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, c10);
    }

    public static final void n(View view, o0 o0Var) {
        h.g(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, o0Var);
    }

    public static final Object o(AbstractC0960s abstractC0960s, Lifecycle$State lifecycle$State, Function2 function2, SuspendLambda suspendLambda) {
        Zc.e eVar = L.f35054a;
        return D.N(kotlinx.coroutines.internal.m.f35302a.f35075f, new PausingDispatcherKt$whenStateAtLeast$2(abstractC0960s, lifecycle$State, function2, null), suspendLambda);
    }
}
