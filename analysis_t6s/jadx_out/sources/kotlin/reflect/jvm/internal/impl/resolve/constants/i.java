package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.b f34630b;
    public final kotlin.reflect.jvm.internal.impl.name.h c;

    public i(kotlin.reflect.jvm.internal.impl.name.b bVar, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        super(new Pair(bVar, hVar));
        this.f34630b = bVar;
        this.c = hVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final AbstractC2037w a(InterfaceC1982x module) {
        kotlin.reflect.jvm.internal.impl.types.A aL;
        kotlin.jvm.internal.h.g(module, "module");
        kotlin.reflect.jvm.internal.impl.name.b bVar = this.f34630b;
        InterfaceC1964e interfaceC1964eD = AbstractC1976q.d(module, bVar);
        if (interfaceC1964eD != null) {
            int i3 = Gc.e.f2328a;
            if (!Gc.e.n(interfaceC1964eD, ClassKind.ENUM_CLASS)) {
                interfaceC1964eD = null;
            }
            if (interfaceC1964eD != null && (aL = interfaceC1964eD.l()) != null) {
                return aL;
            }
        }
        return Oc.i.c(ErrorTypeKind.ERROR_ENUM_TYPE, bVar.toString(), this.c.f34452a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f34630b.f());
        sb2.append('.');
        sb2.append(this.c);
        return sb2.toString();
    }
}
