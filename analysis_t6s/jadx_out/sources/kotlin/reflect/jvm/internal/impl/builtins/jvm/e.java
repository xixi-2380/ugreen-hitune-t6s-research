package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Vc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f34010a = new e();

    public static InterfaceC1964e b(InterfaceC1964e interfaceC1964e) {
        kotlin.reflect.jvm.internal.impl.name.e eVarG = Gc.e.g(interfaceC1964e);
        String str = d.f33999a;
        kotlin.reflect.jvm.internal.impl.name.c cVar = (kotlin.reflect.jvm.internal.impl.name.c) d.k.get(eVarG);
        if (cVar != null) {
            InterfaceC1964e interfaceC1964eI = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.e(interfaceC1964e).i(cVar);
            kotlin.jvm.internal.h.f(interfaceC1964eI, "getBuiltInClassByFqName(...)");
            return interfaceC1964eI;
        }
        throw new IllegalArgumentException("Given class " + interfaceC1964e + " is not a read-only collection");
    }

    public static InterfaceC1964e c(kotlin.reflect.jvm.internal.impl.name.c cVar, p152lc.i builtIns) {
        kotlin.jvm.internal.h.g(builtIns, "builtIns");
        String str = d.f33999a;
        kotlin.reflect.jvm.internal.impl.name.b bVar = (kotlin.reflect.jvm.internal.impl.name.b) d.f34005h.get(cVar.i());
        if (bVar != null) {
            return builtIns.i(bVar.a());
        }
        return null;
    }

    @Override // Vc.b
    public Iterable a(Object obj) {
        y[] yVarArr = p.f34032h;
        return ((InterfaceC1962c) obj).a().h();
    }
}
