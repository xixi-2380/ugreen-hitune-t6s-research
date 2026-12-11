package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import Vc.k;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Collection;
import kotlin.collections.p;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.I;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.e;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.sequences.j;
import kotlin.sequences.m;
import p152lc.i;
import p201pc.B;
import p201pc.F;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f34642a = 0;

    static {
        h.e(TmpConstant.PROPERTY_VALUE);
    }

    public static final boolean a(U u3) {
        Boolean boolI = k.i(kotlin.reflect.full.a.H(u3), a.f34638b, DescriptorUtilsKt$declaresOrInheritsDefaultValue$2.INSTANCE);
        kotlin.jvm.internal.h.f(boolI, "ifAny(...)");
        return boolI.booleanValue();
    }

    public static InterfaceC1962c b(InterfaceC1962c interfaceC1962c, Function1 function1) {
        kotlin.jvm.internal.h.g(interfaceC1962c, "<this>");
        return (InterfaceC1962c) k.g(kotlin.reflect.full.a.H(interfaceC1962c), new a(1), new Vc.a(function1, new Ref$ObjectRef()));
    }

    public static final kotlin.reflect.jvm.internal.impl.name.c c(InterfaceC1970k interfaceC1970k) {
        kotlin.jvm.internal.h.g(interfaceC1970k, "<this>");
        e eVarH = h(interfaceC1970k);
        if (!eVarH.d()) {
            eVarH = null;
        }
        if (eVarH != null) {
            return eVarH.g();
        }
        return null;
    }

    public static final InterfaceC1964e d(p177nc.b bVar) {
        kotlin.jvm.internal.h.g(bVar, "<this>");
        InterfaceC1966g interfaceC1966gA = bVar.getType().s().a();
        if (interfaceC1966gA instanceof InterfaceC1964e) {
            return (InterfaceC1964e) interfaceC1966gA;
        }
        return null;
    }

    public static final i e(InterfaceC1969j interfaceC1969j) {
        kotlin.jvm.internal.h.g(interfaceC1969j, "<this>");
        return j(interfaceC1969j).f();
    }

    public static final kotlin.reflect.jvm.internal.impl.name.b f(InterfaceC1966g interfaceC1966g) {
        InterfaceC1969j interfaceC1969jG;
        kotlin.reflect.jvm.internal.impl.name.b bVarF;
        if (interfaceC1966g == null || (interfaceC1969jG = interfaceC1966g.g()) == null) {
            return null;
        }
        if (interfaceC1969jG instanceof C) {
            kotlin.reflect.jvm.internal.impl.name.c cVar = ((B) ((C) interfaceC1969jG)).f37178f;
            h name = interfaceC1966g.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            return new kotlin.reflect.jvm.internal.impl.name.b(cVar, name);
        }
        if (!(interfaceC1969jG instanceof InterfaceC1967h) || (bVarF = f((InterfaceC1966g) interfaceC1969jG)) == null) {
            return null;
        }
        h name2 = interfaceC1966g.getName();
        kotlin.jvm.internal.h.f(name2, "getName(...)");
        return bVarF.d(name2);
    }

    public static final kotlin.reflect.jvm.internal.impl.name.c g(InterfaceC1969j interfaceC1969j) {
        kotlin.jvm.internal.h.g(interfaceC1969j, "<this>");
        kotlin.reflect.jvm.internal.impl.name.c cVarH = Gc.e.h(interfaceC1969j);
        return cVarH != null ? cVarH : Gc.e.g(interfaceC1969j.g()).b(interfaceC1969j.getName()).g();
    }

    public static final e h(InterfaceC1969j interfaceC1969j) {
        kotlin.jvm.internal.h.g(interfaceC1969j, "<this>");
        e eVarG = Gc.e.g(interfaceC1969j);
        kotlin.jvm.internal.h.f(eVarG, "getFqName(...)");
        return eVarG;
    }

    public static final void i(InterfaceC1982x interfaceC1982x) {
        kotlin.jvm.internal.h.g(interfaceC1982x, "<this>");
        if (interfaceC1982x.O0(kotlin.reflect.jvm.internal.impl.types.checker.h.f34854a) != null) {
            throw new ClassCastException();
        }
    }

    public static final InterfaceC1982x j(InterfaceC1969j interfaceC1969j) {
        kotlin.jvm.internal.h.g(interfaceC1969j, "<this>");
        InterfaceC1982x interfaceC1982xD = Gc.e.d(interfaceC1969j);
        kotlin.jvm.internal.h.f(interfaceC1982xD, "getContainingModule(...)");
        return interfaceC1982xD;
    }

    public static final InterfaceC1962c k(InterfaceC1962c interfaceC1962c) {
        kotlin.jvm.internal.h.g(interfaceC1962c, "<this>");
        if (!(interfaceC1962c instanceof I)) {
            return interfaceC1962c;
        }
        J jG1 = ((F) ((I) interfaceC1962c)).G1();
        kotlin.jvm.internal.h.f(jG1, "getCorrespondingProperty(...)");
        return jG1;
    }

    public static final kotlin.sequences.i l(InterfaceC1962c interfaceC1962c) {
        kotlin.jvm.internal.h.g(interfaceC1962c, "<this>");
        j jVarB0 = p.b0(new InterfaceC1962c[]{interfaceC1962c});
        Collection collectionH = interfaceC1962c.h();
        kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
        return m.X(p.b0(new j[]{jVarB0, m.W(s.u0(collectionH), new b(1))}));
    }
}
