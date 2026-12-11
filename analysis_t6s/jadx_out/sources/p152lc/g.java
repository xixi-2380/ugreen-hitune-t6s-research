package p152lc;

import Lc.j;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p201pc.w;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f35686b;

    public /* synthetic */ g(i iVar, int i3) {
        this.f35685a = i3;
        this.f35686b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f35685a) {
            case 0:
                h hVar = (h) obj;
                z zVarK = this.f35686b.k();
                c cVar = o.f35757l;
                j jVar = ((w) zVarK.s0(cVar)).f37308h;
                if (jVar == null) {
                    i.a(11);
                    throw null;
                }
                InterfaceC1966g interfaceC1966gD = jVar.d(hVar, NoLookupLocation.FROM_BUILTINS);
                if (interfaceC1966gD == null) {
                    throw new AssertionError("Built-in class " + cVar.c(hVar) + " is not found");
                }
                if (interfaceC1966gD instanceof InterfaceC1964e) {
                    return (InterfaceC1964e) interfaceC1966gD;
                }
                throw new AssertionError("Must be a class descriptor " + hVar + ", but was " + interfaceC1966gD);
            default:
                InterfaceC1982x module = (InterfaceC1982x) obj;
                kotlin.jvm.internal.h.g(module, "module");
                return module.f().h(Variance.INVARIANT, this.f35686b.t());
        }
    }
}
