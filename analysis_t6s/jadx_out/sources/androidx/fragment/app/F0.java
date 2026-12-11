package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.InterfaceC0956n;
import androidx.p011lifecycle.Lifecycle$Event;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F0 implements InterfaceC0956n, androidx.p012savedstate.h, androidx.p011lifecycle.o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f12904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.p011lifecycle.n0 f12905b;
    public final RunnableC0929n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.p011lifecycle.k0 f12906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.p011lifecycle.E f12907e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.p012savedstate.g f12908f = null;

    public F0(H h10, androidx.p011lifecycle.n0 n0Var, RunnableC0929n runnableC0929n) {
        this.f12904a = h10;
        this.f12905b = n0Var;
        this.c = runnableC0929n;
    }

    public final void a(Lifecycle$Event lifecycle$Event) {
        this.f12907e.f(lifecycle$Event);
    }

    public final void b() {
        if (this.f12907e == null) {
            this.f12907e = new androidx.p011lifecycle.E(this);
            androidx.p012savedstate.g gVar = new androidx.p012savedstate.g(this);
            this.f12908f = gVar;
            gVar.a();
            this.c.run();
        }
    }

    @Override // androidx.p011lifecycle.InterfaceC0956n
    public final C0.c getDefaultViewModelCreationExtras() {
        Application application;
        H h10 = this.f12904a;
        Context applicationContext = h10.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C0.f fVar = new C0.f(0);
        LinkedHashMap linkedHashMap = fVar.f522a;
        if (application != null) {
            linkedHashMap.put(androidx.p011lifecycle.j0.f13212d, application);
        }
        linkedHashMap.put(androidx.p011lifecycle.A.f13141a, h10);
        linkedHashMap.put(androidx.p011lifecycle.A.f13142b, this);
        if (h10.getArguments() != null) {
            linkedHashMap.put(androidx.p011lifecycle.A.c, h10.getArguments());
        }
        return fVar;
    }

    @Override // androidx.p011lifecycle.InterfaceC0956n
    public final androidx.p011lifecycle.k0 getDefaultViewModelProviderFactory() {
        Application application;
        H h10 = this.f12904a;
        androidx.p011lifecycle.k0 defaultViewModelProviderFactory = h10.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(h10.mDefaultFactory)) {
            this.f12906d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f12906d == null) {
            Context applicationContext = h10.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f12906d = new androidx.p011lifecycle.g0(application, h10, h10.getArguments());
        }
        return this.f12906d;
    }

    @Override // androidx.p011lifecycle.C
    public final AbstractC0960s getLifecycle() {
        b();
        return this.f12907e;
    }

    @Override // androidx.p012savedstate.h
    public final androidx.p012savedstate.f getSavedStateRegistry() {
        b();
        return this.f12908f.f13664b;
    }

    @Override // androidx.p011lifecycle.o0
    public final androidx.p011lifecycle.n0 getViewModelStore() {
        b();
        return this.f12905b;
    }
}
