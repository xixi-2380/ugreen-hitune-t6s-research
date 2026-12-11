package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import com.swmansion.rnscreens.Y;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1992e implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1993f f34208b;

    public /* synthetic */ C1992e(C1993f c1993f, int i3) {
        this.f34207a = i3;
        this.f34208b = c1993f;
    }

    @Override // p051dc.a
    public final Object invoke() throws IllegalAccessException, InvocationTargetException {
        switch (this.f34207a) {
            case 0:
                return kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d.a(ve.a.C(ve.a.A(this.f34208b.f34211b.f34104a))).a();
            case 1:
                C1993f c1993f = this.f34208b;
                kotlin.reflect.jvm.internal.impl.name.c cVarC = c1993f.c();
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e eVar = c1993f.f34211b;
                U2.a aVar = c1993f.f34210a;
                if (cVarC == null) {
                    return Oc.i.c(ErrorTypeKind.NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, eVar.toString());
                }
                p266vc.a aVar2 = (p266vc.a) aVar.f5075b;
                InterfaceC1982x interfaceC1982x = aVar2.f37979o;
                InterfaceC1964e interfaceC1964eC = kotlin.reflect.jvm.internal.impl.builtins.jvm.e.c(cVarC, interfaceC1982x.f());
                if (interfaceC1964eC == null) {
                    kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar = new kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j(ve.a.C(ve.a.A(eVar.f34104a)));
                    Y y6 = aVar2.k;
                    y6.getClass();
                    p056e1.h hVar = (p056e1.h) y6.f26121b;
                    if (hVar == null) {
                        kotlin.jvm.internal.h.n("resolver");
                        throw null;
                    }
                    interfaceC1964eC = hVar.w(jVar);
                    if (interfaceC1964eC == null) {
                        kotlin.reflect.jvm.internal.impl.name.c cVarE = cVarC.e();
                        kotlin.reflect.jvm.internal.impl.name.h hVarF = cVarC.f();
                        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
                        interfaceC1964eC = AbstractC1976q.f(interfaceC1982x, new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF), aVar2.f37970d.c().f34757l);
                    }
                }
                return interfaceC1964eC.l();
            default:
                C1993f c1993f2 = this.f34208b;
                ArrayList<yc.a> arrayListB = c1993f2.f34211b.b();
                ArrayList arrayList = new ArrayList();
                for (yc.a aVar3 : arrayListB) {
                    kotlin.reflect.jvm.internal.impl.name.h hVar2 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f) aVar3).f34105a;
                    if (hVar2 == null) {
                        hVar2 = kotlin.reflect.jvm.internal.impl.load.java.v.f34300b;
                    }
                    kotlin.reflect.jvm.internal.impl.resolve.constants.g gVarD = c1993f2.d(aVar3);
                    Pair pair = gVarD != null ? new Pair(hVar2, gVarD) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                return kotlin.collections.E.S(arrayList);
        }
    }
}
