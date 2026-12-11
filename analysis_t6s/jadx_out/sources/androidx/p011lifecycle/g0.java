package androidx.p011lifecycle;

import D0.e;
import J5.b;
import android.app.Application;
import android.os.Bundle;
import androidx.p012savedstate.f;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.h;
import p289y3.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f13204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f13205b;
    public final Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC0960s f13206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f13207e;

    public g0() {
        this.f13205b = new j0(null);
    }

    @Override // androidx.p011lifecycle.k0
    public final i0 b(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.p011lifecycle.k0
    public final i0 c(Class cls, C0.f fVar) {
        LinkedHashMap linkedHashMap = fVar.f522a;
        String str = (String) linkedHashMap.get(e.f795a);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(A.f13141a) == null || linkedHashMap.get(A.f13142b) == null) {
            if (this.f13206d != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(j0.f13212d);
        boolean zIsAssignableFrom = AbstractC0943a.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? h0.a(h0.f13210b, cls) : h0.a(h0.f13209a, cls);
        if (constructorA == null) {
            return this.f13205b.c(cls, fVar);
        }
        return (!zIsAssignableFrom || application == null) ? h0.b(cls, constructorA, A.c(fVar)) : h0.b(cls, constructorA, application, A.c(fVar));
    }

    public final i0 d(Class cls, String str) {
        AbstractC0960s abstractC0960s = this.f13206d;
        if (abstractC0960s == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AbstractC0943a.class.isAssignableFrom(cls);
        Application application = this.f13204a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? h0.a(h0.f13210b, cls) : h0.a(h0.f13209a, cls);
        if (constructorA == null) {
            if (application != null) {
                return this.f13205b.b(cls);
            }
            if (l0.f13215a == null) {
                l0.f13215a = new l0();
            }
            h.d(l0.f13215a);
            return a.v(cls);
        }
        f fVar = this.f13207e;
        h.d(fVar);
        Bundle bundleA = fVar.a(str);
        Class[] clsArr = b0.f13186f;
        b0 b0VarB = A.b(bundleA, this.c);
        c0 c0Var = new c0(str, b0VarB);
        c0Var.m(abstractC0960s, fVar);
        Lifecycle$State lifecycle$StateB = abstractC0960s.b();
        if (lifecycle$StateB == Lifecycle$State.INITIALIZED || lifecycle$StateB.isAtLeast(Lifecycle$State.STARTED)) {
            fVar.d();
        } else {
            abstractC0960s.a(new b(abstractC0960s, fVar));
        }
        i0 i0VarB = (!zIsAssignableFrom || application == null) ? h0.b(cls, constructorA, b0VarB) : h0.b(cls, constructorA, application, b0VarB);
        i0VarB.a("androidx.lifecycle.savedstate.vm.tag", c0Var);
        return i0VarB;
    }

    public g0(Application application, androidx.p012savedstate.h owner, Bundle bundle) {
        j0 j0Var;
        h.g(owner, "owner");
        this.f13207e = owner.getSavedStateRegistry();
        this.f13206d = owner.getLifecycle();
        this.c = bundle;
        this.f13204a = application;
        if (application != null) {
            if (j0.c == null) {
                j0.c = new j0(application);
            }
            j0Var = j0.c;
            h.d(j0Var);
        } else {
            j0Var = new j0(null);
        }
        this.f13205b = j0Var;
    }
}
