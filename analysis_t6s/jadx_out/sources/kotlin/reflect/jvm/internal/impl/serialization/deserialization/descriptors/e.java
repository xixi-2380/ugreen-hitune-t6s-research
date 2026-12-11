package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import com.ugreen.iot.ui.dialog.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f34674b;

    public /* synthetic */ e(Object obj, int i3) {
        this.f34673a = i3;
        this.f34674b = obj;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34673a) {
            case 0:
                return (ArrayList) this.f34674b;
            case 1:
                i iVar = (i) this.f34674b;
                HashSet hashSet = new HashSet();
                j jVar = (j) iVar.f34683d;
                kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.h hVar = jVar.f34691n;
                w wVar = jVar.f34689l;
                ProtoBuf$Class protoBuf$Class = jVar.f34684e;
                Iterator it = hVar.r().iterator();
                while (it.hasNext()) {
                    for (InterfaceC1969j interfaceC1969j : p058e3.a.m(((AbstractC2037w) it.next()).M(), null, 3)) {
                        if ((interfaceC1969j instanceof L) || (interfaceC1969j instanceof J)) {
                            hashSet.add(((InterfaceC1962c) interfaceC1969j).getName());
                        }
                    }
                }
                List<ProtoBuf$Function> functionList = protoBuf$Class.getFunctionList();
                kotlin.jvm.internal.h.f(functionList, "getFunctionList(...)");
                Iterator<T> it2 = functionList.iterator();
                while (it2.hasNext()) {
                    hashSet.add(p095h3.d.y((Dc.f) wVar.f28655b, ((ProtoBuf$Function) it2.next()).getName()));
                }
                List<ProtoBuf$Property> propertyList = protoBuf$Class.getPropertyList();
                kotlin.jvm.internal.h.f(propertyList, "getPropertyList(...)");
                Iterator<T> it3 = propertyList.iterator();
                while (it3.hasNext()) {
                    hashSet.add(p095h3.d.y((Dc.f) wVar.f28655b, ((ProtoBuf$Property) it3.next()).getName()));
                }
                return kotlin.collections.J.V(hashSet, hashSet);
            case 2:
                return kotlin.collections.s.j1((Iterable) ((p051dc.a) this.f34674b).invoke());
            case 3:
                p pVar = (p) this.f34674b;
                Set setN = pVar.n();
                if (setN == null) {
                    return null;
                }
                return kotlin.collections.J.V(kotlin.collections.J.V(pVar.m(), pVar.c.c.keySet()), setN);
            default:
                u uVar = (u) this.f34674b;
                w wVar2 = uVar.f34736l;
                return kotlin.collections.s.e1(((kotlin.reflect.jvm.internal.impl.serialization.deserialization.l) wVar2.f28654a).f34752e.A(uVar.f34737m, (Dc.f) wVar2.f28655b));
        }
    }
}
