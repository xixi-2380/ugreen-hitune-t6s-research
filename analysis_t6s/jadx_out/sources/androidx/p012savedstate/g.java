package androidx.p012savedstate;

import android.os.Bundle;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import androidx.p011lifecycle.Lifecycle$State;
import java.util.Map;
import kotlin.jvm.internal.h;
import p189p.d;
import p189p.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f13663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f13664b = new f();
    public boolean c;

    public g(h hVar) {
        this.f13663a = hVar;
    }

    public final void a() {
        h hVar = this.f13663a;
        AbstractC0960s lifecycle = hVar.getLifecycle();
        if (lifecycle.b() != Lifecycle$State.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new b(hVar, 0));
        final f fVar = this.f13664b;
        fVar.getClass();
        if (fVar.f13659b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new InterfaceC0966y() { // from class: androidx.savedstate.c
            @Override // androidx.p011lifecycle.InterfaceC0966y
            public final void onStateChanged(C c, Lifecycle$Event lifecycle$Event) {
                f this$0 = fVar;
                h.g(this$0, "this$0");
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    this$0.f13662f = true;
                } else if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                    this$0.f13662f = false;
                }
            }
        });
        fVar.f13659b = true;
        this.c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.c) {
            a();
        }
        AbstractC0960s lifecycle = this.f13663a.getLifecycle();
        if (lifecycle.b().isAtLeast(Lifecycle$State.STARTED)) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
        }
        f fVar = this.f13664b;
        if (!fVar.f13659b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (fVar.f13660d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        fVar.c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        fVar.f13660d = true;
    }

    public final void c(Bundle bundle) {
        f fVar = this.f13664b;
        fVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = fVar.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        f fVar2 = fVar.f13658a;
        fVar2.getClass();
        d dVar = new d(fVar2);
        fVar2.c.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((e) entry.getValue()).saveState());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
