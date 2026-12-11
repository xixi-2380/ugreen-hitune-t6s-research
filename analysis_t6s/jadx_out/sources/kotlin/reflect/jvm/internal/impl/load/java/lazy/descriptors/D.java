package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class D extends Vc.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1964e f34190b;
    public final /* synthetic */ Set c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f34191d;

    public D(InterfaceC1964e interfaceC1964e, Set set, Function1 function1) {
        this.f34190b = interfaceC1964e;
        this.c = set;
        this.f34191d = function1;
    }

    @Override // Vc.k
    public final boolean d(Object obj) {
        InterfaceC1964e current = (InterfaceC1964e) obj;
        kotlin.jvm.internal.h.g(current, "current");
        if (current == this.f34190b) {
            return true;
        }
        Lc.n nVarT0 = current.t0();
        kotlin.jvm.internal.h.f(nVarT0, "getStaticScope(...)");
        if (!(nVarT0 instanceof F)) {
            return true;
        }
        this.c.addAll((Collection) this.f34191d.invoke(nVarT0));
        return false;
    }

    @Override // Vc.k
    public final /* bridge */ /* synthetic */ Object k() {
        return kotlin.m.f33901a;
    }
}
