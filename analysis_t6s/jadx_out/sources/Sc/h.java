package Sc;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.W;
import p201pc.AbstractC2180m;
import p201pc.P;
import p201pc.Q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Function1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f4716b = new h(0);
    public static final h c = new h(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f4717d = new h(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f4718e = new h(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f4719f = new h(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f4720g = new h(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f4721h = new h(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f4722i = new h(7);
    public static final h j = new h(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4723a;

    public /* synthetic */ h(int i3) {
        this.f4723a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        A aL;
        W wT;
        AbstractC2037w returnType;
        kotlin.reflect.jvm.internal.impl.name.b bVarF;
        AbstractC2037w returnType2;
        boolean zB;
        boolean z10 = true;
        switch (this.f4723a) {
            case 0:
                kotlin.jvm.internal.h.g((InterfaceC1977s) obj, "<this>");
                return null;
            case 1:
                kotlin.jvm.internal.h.g((InterfaceC1977s) obj, "<this>");
                return null;
            case 2:
                kotlin.jvm.internal.h.g((InterfaceC1977s) obj, "<this>");
                return null;
            case 3:
                InterfaceC1977s Checks = (InterfaceC1977s) obj;
                List list = r.f4740b;
                kotlin.jvm.internal.h.g(Checks, "$this$Checks");
                List listN = Checks.N();
                kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                U u3 = (U) kotlin.collections.s.M0(listN);
                if (u3 == null || kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.a(u3) || ((P) u3).k != null) {
                    return "last parameter should not have a default value or be a vararg";
                }
                return null;
            case 4:
                InterfaceC1977s Checks2 = (InterfaceC1977s) obj;
                List list2 = r.f4740b;
                kotlin.jvm.internal.h.g(Checks2, "$this$Checks");
                InterfaceC1969j interfaceC1969jG = Checks2.g();
                kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
                if (interfaceC1969jG instanceof InterfaceC1964e) {
                    kotlin.reflect.jvm.internal.impl.name.h hVar = p152lc.i.f35689e;
                    if (p152lc.i.b((InterfaceC1964e) interfaceC1969jG, p152lc.n.f35724a)) {
                        return null;
                    }
                }
                Collection collectionH = Checks2.h();
                kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
                Collection collection = collectionH;
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        InterfaceC1969j interfaceC1969jG2 = ((InterfaceC1977s) it.next()).g();
                        kotlin.jvm.internal.h.f(interfaceC1969jG2, "getContainingDeclaration(...)");
                        if (interfaceC1969jG2 instanceof InterfaceC1964e) {
                            kotlin.reflect.jvm.internal.impl.name.h hVar2 = p152lc.i.f35689e;
                            if (p152lc.i.b((InterfaceC1964e) interfaceC1969jG2, p152lc.n.f35724a)) {
                                return null;
                            }
                        }
                    }
                }
                InterfaceC1969j interfaceC1969jG3 = Checks2.g();
                InterfaceC1964e interfaceC1964e = interfaceC1969jG3 instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969jG3 : null;
                if (interfaceC1964e != null) {
                    if (!Gc.g.f(interfaceC1964e)) {
                        interfaceC1964e = null;
                    }
                    if (interfaceC1964e != null && (aL = interfaceC1964e.l()) != null && (wT = kotlin.reflect.full.a.T(aL)) != null && (returnType = Checks2.getReturnType()) != null && kotlin.jvm.internal.h.b(((AbstractC2180m) Checks2).getName(), s.f4745d)) {
                        kotlin.reflect.jvm.internal.impl.name.h hVar3 = p152lc.i.f35689e;
                        if ((p152lc.i.A(returnType, p152lc.n.f35734h) || p152lc.i.D(returnType)) && Checks2.N().size() == 1) {
                            AbstractC2037w type = ((Q) ((U) Checks2.N().get(0))).getType();
                            kotlin.jvm.internal.h.f(type, "getType(...)");
                            if (kotlin.jvm.internal.h.b(kotlin.reflect.full.a.T(type), wT) && Checks2.D0().isEmpty() && Checks2.V() == null) {
                                return null;
                            }
                        }
                    }
                }
                StringBuilder sb2 = new StringBuilder("must override ''equals()'' in Any");
                InterfaceC1969j interfaceC1969jG4 = Checks2.g();
                kotlin.jvm.internal.h.f(interfaceC1969jG4, "getContainingDeclaration(...)");
                if (Gc.g.f(interfaceC1969jG4)) {
                    kotlin.reflect.jvm.internal.impl.renderer.i iVar = kotlin.reflect.jvm.internal.impl.renderer.i.f34573d;
                    InterfaceC1969j interfaceC1969jG5 = Checks2.g();
                    kotlin.jvm.internal.h.e(interfaceC1969jG5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    A aL2 = ((InterfaceC1964e) interfaceC1969jG5).l();
                    kotlin.jvm.internal.h.f(aL2, "getDefaultType(...)");
                    sb2.append(" or define ''equals(other: " + iVar.X(kotlin.reflect.full.a.T(aL2)) + "): Boolean''");
                }
                String string = sb2.toString();
                kotlin.jvm.internal.h.f(string, "toString(...)");
                return string;
            case 5:
                InterfaceC1977s Checks3 = (InterfaceC1977s) obj;
                List list3 = r.f4740b;
                kotlin.jvm.internal.h.g(Checks3, "$this$Checks");
                p201pc.u uVarR = Checks3.R();
                if (uVarR == null) {
                    uVarR = Checks3.V();
                }
                if (uVarR == null) {
                    z10 = false;
                } else {
                    AbstractC2037w returnType3 = Checks3.getReturnType();
                    if (!(returnType3 != null ? kotlin.reflect.jvm.internal.impl.types.checker.d.f34851a.b(returnType3, uVarR.getType()) : false)) {
                        Mc.d dVarG1 = uVarR.G1();
                        kotlin.jvm.internal.h.f(dVarG1, "getValue(...)");
                        if (dVarG1 instanceof Mc.c) {
                            InterfaceC1964e interfaceC1964e2 = ((Mc.c) dVarG1).f3482a;
                            if (interfaceC1964e2.r0() && (bVarF = kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.f(interfaceC1964e2)) != null) {
                                InterfaceC1966g interfaceC1966gE = AbstractC1976q.e(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.j(interfaceC1964e2), bVarF);
                                kotlin.reflect.jvm.internal.impl.descriptors.P p3 = interfaceC1966gE instanceof kotlin.reflect.jvm.internal.impl.descriptors.P ? (kotlin.reflect.jvm.internal.impl.descriptors.P) interfaceC1966gE : null;
                                if (p3 == null || (returnType2 = Checks3.getReturnType()) == null) {
                                    zB = false;
                                } else {
                                    zB = kotlin.reflect.jvm.internal.impl.types.checker.d.f34851a.b(returnType2, ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t) p3).H1());
                                }
                            } else {
                                zB = false;
                            }
                        } else {
                            zB = false;
                        }
                        if (!zB) {
                            z10 = false;
                        }
                    }
                }
                if (z10) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            case 6:
                p152lc.i iVar2 = (p152lc.i) obj;
                t tVar = t.c;
                kotlin.jvm.internal.h.g(iVar2, "<this>");
                return iVar2.r(PrimitiveType.BOOLEAN);
            case 7:
                p152lc.i iVar3 = (p152lc.i) obj;
                u uVar = u.c;
                kotlin.jvm.internal.h.g(iVar3, "<this>");
                return iVar3.r(PrimitiveType.INT);
            default:
                p152lc.i iVar4 = (p152lc.i) obj;
                v vVar = v.c;
                kotlin.jvm.internal.h.g(iVar4, "<this>");
                return iVar4.v();
        }
    }
}
