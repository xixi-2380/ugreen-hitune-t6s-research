package androidx.p012savedstate;

import D0.c;
import android.os.Bundle;
import androidx.compose.foundation.text.o;
import androidx.fragment.app.M;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0955m;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.e0;
import androidx.p011lifecycle.i0;
import androidx.p011lifecycle.n0;
import androidx.p011lifecycle.o0;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC0966y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13656b;

    public /* synthetic */ b(Object obj, int i3) {
        this.f13655a = i3;
        this.f13656b = obj;
    }

    @Override // androidx.p011lifecycle.InterfaceC0966y
    public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
        switch (this.f13655a) {
            case 0:
                h hVar = (h) this.f13656b;
                if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                c.getLifecycle().c(this);
                Bundle bundleA = hVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
                if (bundleA == null) {
                    return;
                }
                ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, b.class.getClassLoader()).asSubclass(d.class);
                        h.f(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                        try {
                            Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object objNewInstance = declaredConstructor.newInstance(null);
                                h.f(objNewInstance, "{\n                constr…wInstance()\n            }");
                                if (!(hVar instanceof o0)) {
                                    throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                }
                                n0 viewModelStore = ((o0) hVar).getViewModelStore();
                                f savedStateRegistry = hVar.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.f13217a;
                                for (String key : new HashSet(linkedHashMap.keySet())) {
                                    h.g(key, "key");
                                    i0 i0Var = (i0) linkedHashMap.get(key);
                                    h.d(i0Var);
                                    A.a(i0Var, savedStateRegistry, hVar.getLifecycle());
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry.d();
                                }
                            } catch (Exception e10) {
                                throw new RuntimeException(c.k("Failed to instantiate ", str), e10);
                            }
                        } catch (NoSuchMethodException e11) {
                            throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
                        }
                    } catch (ClassNotFoundException e12) {
                        throw new RuntimeException(o.C("Class ", str, " wasn't found"), e12);
                    }
                }
                return;
            case 1:
                M m2 = (M) this.f13656b;
                androidx.activity.o.access$ensureViewModelStore(m2);
                m2.getLifecycle().c(this);
                return;
            case 2:
                new HashMap();
                InterfaceC0955m[] interfaceC0955mArr = (InterfaceC0955m[]) this.f13656b;
                if (interfaceC0955mArr.length > 0) {
                    InterfaceC0955m interfaceC0955m = interfaceC0955mArr[0];
                    throw null;
                }
                if (interfaceC0955mArr.length <= 0) {
                    return;
                }
                InterfaceC0955m interfaceC0955m2 = interfaceC0955mArr[0];
                throw null;
            default:
                if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + lifecycle$Event).toString());
                }
                c.getLifecycle().c(this);
                ((e0) this.f13656b).a();
                return;
        }
    }
}
