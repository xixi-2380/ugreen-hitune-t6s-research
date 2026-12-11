package p165mc;

import Sc.s;
import com.bumptech.glide.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;
import p177nc.g;
import p201pc.AbstractC2180m;
import p201pc.J;
import p201pc.P;
import p201pc.Q;
import p201pc.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f extends J {
    public f(InterfaceC1969j interfaceC1969j, f fVar, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, boolean z10) {
        super(interfaceC1969j, fVar, p177nc.f.f36174a, s.f4748g, callableMemberDescriptor$Kind, M.f34062q1);
        this.f37287n = true;
        this.f37295v = z10;
        this.w = false;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean I() {
        return false;
    }

    @Override // p201pc.J, p201pc.t
    public final t I1(CallableMemberDescriptor$Kind kind, InterfaceC1969j newOwner, InterfaceC1977s interfaceC1977s, M m2, h hVar, g annotations) {
        kotlin.jvm.internal.h.g(newOwner, "newOwner");
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        return new f(newOwner, (f) interfaceC1977s, kind, this.f37295v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p201pc.t
    public final t J1(p201pc.s sVar) {
        h hVar;
        f fVar = (f) super.J1(sVar);
        if (fVar == null) {
            return null;
        }
        List listN = fVar.N();
        kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
        if (listN.isEmpty()) {
            return fVar;
        }
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            AbstractC2037w type = ((Q) ((U) it.next())).getType();
            kotlin.jvm.internal.h.f(type, "getType(...)");
            if (c.o(type) != null) {
                List listN2 = fVar.N();
                kotlin.jvm.internal.h.f(listN2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(u.h0(listN2));
                Iterator it2 = listN2.iterator();
                while (it2.hasNext()) {
                    AbstractC2037w type2 = ((Q) ((U) it2.next())).getType();
                    kotlin.jvm.internal.h.f(type2, "getType(...)");
                    arrayList.add(c.o(type2));
                }
                int size = fVar.N().size() - arrayList.size();
                boolean z10 = true;
                if (size == 0) {
                    List listN3 = fVar.N();
                    kotlin.jvm.internal.h.f(listN3, "getValueParameters(...)");
                    ArrayList<Pair> arrayListL1 = kotlin.collections.s.l1(arrayList, listN3);
                    if (arrayListL1.isEmpty()) {
                        return fVar;
                    }
                    for (Pair pair : arrayListL1) {
                        if (!kotlin.jvm.internal.h.b((h) pair.component1(), ((AbstractC2180m) ((U) pair.component2())).getName())) {
                        }
                    }
                    return fVar;
                }
                List<U> listN4 = fVar.N();
                kotlin.jvm.internal.h.f(listN4, "getValueParameters(...)");
                ArrayList arrayList2 = new ArrayList(u.h0(listN4));
                for (U u3 : listN4) {
                    h name = ((AbstractC2180m) u3).getName();
                    kotlin.jvm.internal.h.f(name, "getName(...)");
                    int i3 = ((P) u3).f37219g;
                    int i10 = i3 - size;
                    if (i10 >= 0 && (hVar = (h) arrayList.get(i10)) != null) {
                        name = hVar;
                    }
                    arrayList2.add(u3.B0(fVar, name, i3));
                }
                p201pc.s sVarM1 = fVar.M1(S.f34842b);
                if (arrayList.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((h) it3.next()) == null) {
                        }
                    }
                    z10 = false;
                }
                sVarM1.f37276v = Boolean.valueOf(z10);
                sVarM1.f37263g = arrayList2;
                sVarM1.f37261e = fVar.a();
                t tVarJ1 = super.J1(sVarM1);
                kotlin.jvm.internal.h.d(tVarJ1);
                return tVarJ1;
            }
        }
        return fVar;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return false;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean isInline() {
        return false;
    }
}
