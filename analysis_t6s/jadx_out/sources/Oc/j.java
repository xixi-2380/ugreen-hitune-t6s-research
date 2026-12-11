package Oc;

import androidx.compose.foundation.text.o;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends f {
    @Override // Oc.f, Lc.p
    public final Collection a(Lc.f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        throw new IllegalStateException(this.f3926b);
    }

    @Override // Oc.f, Lc.n
    public final Set b() {
        throw new IllegalStateException();
    }

    @Override // Oc.f, Lc.n
    public final /* bridge */ /* synthetic */ Collection c(kotlin.reflect.jvm.internal.impl.name.h hVar, tc.b bVar) {
        c(hVar, bVar);
        throw null;
    }

    @Override // Oc.f, Lc.p
    public final InterfaceC1966g d(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        throw new IllegalStateException(this.f3926b + ", required name: " + name);
    }

    @Override // Oc.f, Lc.n
    public final /* bridge */ /* synthetic */ Collection e(kotlin.reflect.jvm.internal.impl.name.h hVar, tc.b bVar) {
        e(hVar, bVar);
        throw null;
    }

    @Override // Oc.f, Lc.n
    public final Set f() {
        throw new IllegalStateException();
    }

    @Override // Oc.f, Lc.n
    public final Set g() {
        throw new IllegalStateException();
    }

    @Override // Oc.f
    /* JADX INFO: renamed from: h */
    public final Set e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        throw new IllegalStateException(this.f3926b + ", required name: " + name);
    }

    @Override // Oc.f
    /* JADX INFO: renamed from: i */
    public final Set c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        throw new IllegalStateException(this.f3926b + ", required name: " + name);
    }

    @Override // Oc.f
    public final String toString() {
        return o.t(new StringBuilder("ThrowingScope{"), this.f3926b, '}');
    }
}
