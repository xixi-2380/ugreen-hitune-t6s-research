package Sc;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import p201pc.P;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f4729b = new l(0);
    public static final l c = new l(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4730a;

    public /* synthetic */ l(int i3) {
        this.f4730a = i3;
    }

    @Override // Sc.e
    public final boolean a(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        A aS;
        switch (this.f4730a) {
            case 0:
                InterfaceC1971l interfaceC1971l = (U) eVar.N().get(1);
                p152lc.l lVar = p152lc.m.f35695d;
                kotlin.jvm.internal.h.d(interfaceC1971l);
                InterfaceC1982x interfaceC1982xJ = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(interfaceC1971l);
                lVar.getClass();
                InterfaceC1964e interfaceC1964eD = AbstractC1976q.d(interfaceC1982xJ, p152lc.n.f35716R);
                if (interfaceC1964eD == null) {
                    aS = null;
                } else {
                    H.f34826b.getClass();
                    H h10 = H.c;
                    List parameters = interfaceC1964eD.x().getParameters();
                    kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
                    Object objT0 = kotlin.collections.s.T0(parameters);
                    kotlin.jvm.internal.h.f(objT0, "single(...)");
                    aS = AbstractC2018c.s(h10, interfaceC1964eD, kotlin.reflect.full.a.H(new F((Q) objT0)));
                }
                if (aS == null) {
                    return false;
                }
                AbstractC2037w type = ((p201pc.Q) interfaceC1971l).getType();
                kotlin.jvm.internal.h.f(type, "getType(...)");
                return kotlin.reflect.jvm.internal.impl.types.checker.d.f34851a.b(aS, kotlin.reflect.jvm.internal.impl.types.U.g(type, false));
            default:
                List<U> listN = eVar.N();
                kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                if (!listN.isEmpty()) {
                    for (U u3 : listN) {
                        kotlin.jvm.internal.h.d(u3);
                        if (kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.a(u3) || ((P) u3).k != null) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // Sc.e
    public final String b(kotlin.reflect.jvm.internal.impl.load.java.descriptors.e eVar) {
        switch (this.f4730a) {
            case 0:
                break;
        }
        return p078fc.b.H(this, eVar);
    }

    @Override // Sc.e
    public final String getDescription() {
        switch (this.f4730a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }
}
