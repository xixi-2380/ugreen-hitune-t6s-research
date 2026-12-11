package p273wc;

import G2.a;
import Gc.j;
import Lc.n;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p152lc.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends P {
    public static final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f38265d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f38266b = new z(new e());

    static {
        TypeUsage typeUsage = TypeUsage.COMMON;
        c = a.R(typeUsage, false, null, 5).b(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        f38265d = a.R(typeUsage, false, null, 5).b(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final N d(AbstractC2037w abstractC2037w) {
        return new F(h(abstractC2037w, new a(TypeUsage.COMMON, false, false, null, 62)));
    }

    public final Pair g(A a2, InterfaceC1964e interfaceC1964e, a aVar) {
        if (a2.s().getParameters().isEmpty()) {
            return new Pair(a2, Boolean.FALSE);
        }
        if (i.x(a2)) {
            N n6 = (N) a2.p().get(0);
            Variance varianceA = n6.a();
            AbstractC2037w abstractC2037wB = n6.b();
            h.f(abstractC2037wB, "getType(...)");
            return new Pair(AbstractC2018c.t(kotlin.reflect.full.a.H(new F(h(abstractC2037wB, aVar), varianceA)), a2.r(), a2.s(), a2.t()), Boolean.FALSE);
        }
        if (AbstractC2018c.j(a2)) {
            return new Pair(Oc.i.c(ErrorTypeKind.ERROR_RAW_TYPE, a2.s().toString()), Boolean.FALSE);
        }
        n nVarX0 = interfaceC1964e.x0(this);
        h.f(nVarX0, "getMemberScope(...)");
        H hR = a2.r();
        K kX = interfaceC1964e.x();
        h.f(kX, "getTypeConstructor(...)");
        List<Q> parameters = interfaceC1964e.x().getParameters();
        h.f(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(u.h0(parameters));
        for (Q q3 : parameters) {
            h.d(q3);
            z zVar = this.f38266b;
            arrayList.add(e.a(q3, aVar, zVar, zVar.a0(q3, aVar)));
        }
        return new Pair(AbstractC2018c.v(hR, kX, arrayList, a2.t(), nVarX0, new j(interfaceC1964e, this, a2, aVar)), Boolean.TRUE);
    }

    public final AbstractC2037w h(AbstractC2037w abstractC2037w, a aVar) {
        InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
        if (interfaceC1966gA instanceof Q) {
            aVar.getClass();
            return h(this.f38266b.a0((Q) interfaceC1966gA, a.a(aVar, null, true, null, null, 59)), aVar);
        }
        if (!(interfaceC1966gA instanceof InterfaceC1964e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC1966gA).toString());
        }
        InterfaceC1966g interfaceC1966gA2 = AbstractC2018c.D(abstractC2037w).s().a();
        if (interfaceC1966gA2 instanceof InterfaceC1964e) {
            Pair pairG = g(AbstractC2018c.l(abstractC2037w), (InterfaceC1964e) interfaceC1966gA, c);
            A a2 = (A) pairG.component1();
            boolean zBooleanValue = ((Boolean) pairG.component2()).booleanValue();
            Pair pairG2 = g(AbstractC2018c.D(abstractC2037w), (InterfaceC1964e) interfaceC1966gA2, f38265d);
            A a10 = (A) pairG2.component1();
            return (zBooleanValue || ((Boolean) pairG2.component2()).booleanValue()) ? new h(a2, a10) : AbstractC2018c.e(a2, a10);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC1966gA2 + "\" while for lower it's \"" + interfaceC1966gA + StringUtil.DOUBLE_QUOTE).toString());
    }
}
