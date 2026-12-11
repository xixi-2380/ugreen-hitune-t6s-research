package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.u;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import p201pc.C2179l;
import p201pc.w;
import p201pc.z;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f34021b;

    public /* synthetic */ h(z zVar, int i3) {
        this.f34020a = i3;
        this.f34021b = zVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34020a) {
            case 0:
                return new i(this.f34021b);
            case 1:
                return ((w) this.f34021b.s0(p152lc.o.f35756i)).f37308h;
            default:
                z zVar = this.f34021b;
                p082g1.c cVar = zVar.f37318h;
                if (cVar == null) {
                    StringBuilder sb2 = new StringBuilder("Dependencies of module ");
                    String str = zVar.getName().f34452a;
                    kotlin.jvm.internal.h.f(str, "toString(...)");
                    sb2.append(str);
                    sb2.append(" were not set before querying module content");
                    throw new AssertionError(sb2.toString());
                }
                List list = (List) cVar.f30464a;
                zVar.F1();
                list.contains(zVar);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((z) it.next()).getClass();
                }
                ArrayList arrayList = new ArrayList(u.h0(list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    F f10 = ((z) it2.next()).f37319i;
                    kotlin.jvm.internal.h.d(f10);
                    arrayList.add(f10);
                }
                return new C2179l(arrayList, "CompositeProvider@ModuleDescriptor for " + zVar.getName());
        }
    }
}
