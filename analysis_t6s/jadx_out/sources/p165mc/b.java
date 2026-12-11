package p165mc;

import androidx.appcompat.widget.d1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.full.a;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2017b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.H;
import p152lc.o;
import p201pc.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AbstractC2017b {
    public final /* synthetic */ c c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(cVar.f35950e);
        this.c = cVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2017b, kotlin.reflect.jvm.internal.impl.types.K
    public final InterfaceC1966g a() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final Collection c() {
        List<kotlin.reflect.jvm.internal.impl.name.b> listB0;
        Iterable iterableH;
        c cVar = this.c;
        int i3 = cVar.f35953h;
        k kVar = cVar.f35952g;
        g gVar = g.c;
        if (h.b(kVar, gVar)) {
            listB0 = a.H(c.f35948l);
        } else if (h.b(kVar, h.c)) {
            listB0 = t.b0(c.f35949m, new kotlin.reflect.jvm.internal.impl.name.b(o.f35757l, gVar.a(i3)));
        } else {
            j jVar = j.c;
            if (h.b(kVar, jVar)) {
                listB0 = a.H(c.f35948l);
            } else {
                if (!h.b(kVar, i.c)) {
                    int i10 = Wc.a.f5581a;
                    throw new IllegalStateException("should not be called");
                }
                listB0 = t.b0(c.f35949m, new kotlin.reflect.jvm.internal.impl.name.b(o.f35753f, jVar.a(i3)));
            }
        }
        InterfaceC1982x interfaceC1982xG = ((B) cVar.f35951f).g();
        ArrayList arrayList = new ArrayList(u.h0(listB0));
        for (kotlin.reflect.jvm.internal.impl.name.b bVar : listB0) {
            InterfaceC1964e interfaceC1964eD = AbstractC1976q.d(interfaceC1982xG, bVar);
            if (interfaceC1964eD == null) {
                throw new IllegalStateException(("Built-in class " + bVar + " not found").toString());
            }
            List list = cVar.k;
            int size = interfaceC1964eD.x().getParameters().size();
            h.g(list, "<this>");
            if (size < 0) {
                throw new IllegalArgumentException(d1.m(size, "Requested element count ", " is less than zero.").toString());
            }
            if (size == 0) {
                iterableH = EmptyList.INSTANCE;
            } else {
                int size2 = list.size();
                if (size >= size2) {
                    iterableH = s.e1(list);
                } else if (size == 1) {
                    iterableH = a.H(s.K0(list));
                } else {
                    ArrayList arrayList2 = new ArrayList(size);
                    if (list instanceof RandomAccess) {
                        for (int i11 = size2 - size; i11 < size2; i11++) {
                            arrayList2.add(list.get(i11));
                        }
                    } else {
                        ListIterator listIterator = list.listIterator(size2 - size);
                        while (listIterator.hasNext()) {
                            arrayList2.add(listIterator.next());
                        }
                    }
                    iterableH = arrayList2;
                }
            }
            ArrayList arrayList3 = new ArrayList(u.h0(iterableH));
            Iterator it = iterableH.iterator();
            while (it.hasNext()) {
                arrayList3.add(new F(((Q) it.next()).l()));
            }
            H.f34826b.getClass();
            arrayList.add(AbstractC2018c.s(H.c, interfaceC1964eD, arrayList3));
        }
        return s.e1(arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final N e() {
        return N.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        return this.c.k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2017b
    /* JADX INFO: renamed from: k */
    public final InterfaceC1964e a() {
        return this.c;
    }

    public final String toString() {
        return this.c.toString();
    }
}
