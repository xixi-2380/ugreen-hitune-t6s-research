package p129jc;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.collections.u;
import kotlin.collections.y;
import kotlin.jvm.internal.h;
import kotlin.reflect.full.a;
import kotlin.reflect.jvm.internal.A0;
import kotlin.reflect.jvm.internal.D;
import kotlin.reflect.jvm.internal.impl.descriptors.H;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.d;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class A implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f33575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f33576b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f33577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f33578e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    public A(InterfaceC1977s interfaceC1977s, D container, String constructorDesc, List list) {
        ?? H2;
        Method methodG;
        h.g(container, "container");
        h.g(constructorDesc, "constructorDesc");
        Method methodD = container.d("constructor-impl", constructorDesc);
        h.d(methodD);
        this.f33575a = methodD;
        Method methodD2 = container.d("box-impl", q.U0(constructorDesc, "V") + d.b(container.a()));
        h.d(methodD2);
        this.f33576b = methodD2;
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator it = list.iterator();
        while (true) {
            List listH = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC2037w type = ((H) it.next()).getType();
            h.f(type, "getType(...)");
            kotlin.reflect.jvm.internal.impl.types.A aB = AbstractC2018c.b(type);
            ArrayList arrayListH = com.bumptech.glide.d.H(aB);
            if (arrayListH == null) {
                Class clsZ = com.bumptech.glide.d.Z(aB);
                if (clsZ != null && (methodG = com.bumptech.glide.d.G(clsZ, interfaceC1977s)) != null) {
                    listH = a.H(methodG);
                }
            } else {
                listH = arrayListH;
            }
            arrayList.add(listH);
        }
        this.c = arrayList;
        ArrayList arrayList2 = new ArrayList(u.h0(list));
        int i3 = 0;
        for (Object obj : list) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                t.g0();
                throw null;
            }
            InterfaceC1966g interfaceC1966gA = ((H) obj).getType().s().a();
            h.e(interfaceC1966gA, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC1964e interfaceC1964e = (InterfaceC1964e) interfaceC1966gA;
            List list2 = (List) this.c.get(i3);
            if (list2 != null) {
                H2 = new ArrayList(u.h0(list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    H2.add(((Method) it2.next()).getReturnType());
                }
            } else {
                Class clsK = A0.k(interfaceC1964e);
                h.d(clsK);
                H2 = a.H(clsK);
            }
            arrayList2.add(H2);
            i3 = i10;
        }
        this.f33577d = arrayList2;
        this.f33578e = u.i0(arrayList2);
    }

    @Override // p129jc.f
    public final List a() {
        return this.f33578e;
    }

    @Override // p129jc.f
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    @Override // p129jc.f
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        ?? H2;
        h.g(args, "args");
        ArrayList other = this.c;
        h.g(other, "other");
        int length = args.length;
        ArrayList<Pair> arrayList = new ArrayList(Math.min(u.h0(other), length));
        int i3 = 0;
        for (Object obj : other) {
            if (i3 >= length) {
                break;
            }
            arrayList.add(new Pair(args[i3], obj));
            i3++;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            Object objComponent1 = pair.component1();
            List list = (List) pair.component2();
            if (list != null) {
                H2 = new ArrayList(u.h0(list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    H2.add(((Method) it.next()).invoke(objComponent1, null));
                }
            } else {
                H2 = a.H(objComponent1);
            }
            y.l0(H2, arrayList2);
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        this.f33575a.invoke(null, Arrays.copyOf(array, array.length));
        return this.f33576b.invoke(null, Arrays.copyOf(array, array.length));
    }

    @Override // p129jc.f
    public final Type getReturnType() {
        Class<?> returnType = this.f33576b.getReturnType();
        h.f(returnType, "getReturnType(...)");
        return returnType;
    }
}
