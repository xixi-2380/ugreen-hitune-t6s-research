package p201pc;

import Gc.o;
import com.swmansion.rnscreens.Y;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.d;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.C1981w;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleException;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.storage.e;
import kotlin.reflect.jvm.internal.impl.storage.k;
import p082g1.c;
import p152lc.i;
import p177nc.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends AbstractC2180m implements InterfaceC1982x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f37314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f37315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f37316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E f37317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f37318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F f37319i;
    public final boolean j;
    public final e k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f37320l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(h moduleName, k kVar, i iVar, int i3) {
        super(f.f36174a, moduleName);
        Map mapJ = E.J();
        kotlin.jvm.internal.h.g(moduleName, "moduleName");
        this.f37314d = kVar;
        this.f37315e = iVar;
        if (!moduleName.f34453b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f37316f = mapJ;
        E.f37183a.getClass();
        E e10 = (E) O0(C.f37181b);
        this.f37317g = e10 == null ? D.f37182b : e10;
        this.j = true;
        this.k = kVar.c(new o(this, 20));
        this.f37320l = d.b(new kotlin.reflect.jvm.internal.impl.builtins.jvm.h(this, 2));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final List F0() {
        c cVar = this.f37318h;
        if (cVar != null) {
            return (List) cVar.c;
        }
        StringBuilder sb2 = new StringBuilder("Dependencies of module ");
        String str = getName().f34452a;
        kotlin.jvm.internal.h.f(str, "toString(...)");
        sb2.append(str);
        sb2.append(" were not set");
        throw new AssertionError(sb2.toString());
    }

    public final void F1() {
        if (this.j) {
            return;
        }
        if (O0(AbstractC1976q.f34092a) != null) {
            throw new ClassCastException();
        }
        throw new InvalidModuleException("Accessing invalid module descriptor " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final Object O0(C1981w capability) {
        kotlin.jvm.internal.h.g(capability, "capability");
        Object obj = this.f37316f.get(capability);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final boolean Q(InterfaceC1982x targetModule) {
        kotlin.jvm.internal.h.g(targetModule, "targetModule");
        if (equals(targetModule)) {
            return true;
        }
        c cVar = this.f37318h;
        kotlin.jvm.internal.h.d(cVar);
        return s.x0(targetModule, (Set) cVar.f30465b) || F0().contains(targetModule) || targetModule.F0().contains(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final i f() {
        return this.f37315e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final Collection i(kotlin.reflect.jvm.internal.impl.name.c fqName, Function1 function1) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        F1();
        F1();
        return ((C2179l) this.f37320l.getValue()).i(fqName, function1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return null;
            default:
                ((kotlin.reflect.jvm.internal.impl.renderer.i) y6.f26121b).O(this, (StringBuilder) obj, true);
                return m.f33901a;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x
    public final G s0(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        F1();
        return (G) this.k.invoke(fqName);
    }

    @Override // p201pc.AbstractC2180m, Ac.c
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC2180m.E1(this));
        if (!this.j) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        F f10 = this.f37319i;
        sb2.append(f10 != null ? f10.getClass().getSimpleName() : null);
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }
}
