package Vc;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.E;
import kotlin.collections.l;
import kotlin.collections.p;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends l {
    public static final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5393b;

    public h(int i3) {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Object obj2;
        if (size() == 0) {
            this.f5392a = obj;
        } else if (size() == 1) {
            if (kotlin.jvm.internal.h.b(this.f5392a, obj)) {
                return false;
            }
            this.f5392a = new Object[]{this.f5392a, obj};
        } else if (size() < 5) {
            Object obj3 = this.f5392a;
            kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj3;
            if (p.c0(obj, objArr)) {
                return false;
            }
            if (size() == 4) {
                Object[] elements = Arrays.copyOf(objArr, objArr.length);
                kotlin.jvm.internal.h.g(elements, "elements");
                LinkedHashSet linkedHashSet = new LinkedHashSet(E.M(elements.length));
                p.N0(elements, linkedHashSet);
                linkedHashSet.add(obj);
                obj2 = linkedHashSet;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                obj2 = objArrCopyOf;
            }
            this.f5392a = obj2;
        } else {
            Object obj4 = this.f5392a;
            kotlin.jvm.internal.h.e(obj4, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!n.d(obj4).add(obj)) {
                return false;
            }
        }
        this.f5393b = size() + 1;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f5392a = null;
        this.f5393b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return kotlin.jvm.internal.h.b(this.f5392a, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f5392a;
            kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return p.c0(obj, (Object[]) obj2);
        }
        Object obj3 = this.f5392a;
        kotlin.jvm.internal.h.e(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // kotlin.collections.l
    public final int getSize() {
        return this.f5393b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new Sc.p(this.f5392a, 1);
        }
        if (size() < 5) {
            Object obj = this.f5392a;
            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new A.h((Object[]) obj);
        }
        Object obj2 = this.f5392a;
        kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return n.d(obj2).iterator();
    }
}
