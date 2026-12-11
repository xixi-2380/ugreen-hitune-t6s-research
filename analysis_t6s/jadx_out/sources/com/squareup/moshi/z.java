package com.squareup.moshi;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f26036d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal f26038b = new ThreadLocal();
    public final LinkedHashMap c = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList(5);
        f26036d = arrayList;
        arrayList.add(C.f25966a);
        arrayList.add(g.c);
        arrayList.add(C1379a.f25975e);
        arrayList.add(C1379a.f25974d);
        arrayList.add(f.f25986d);
    }

    public z(p016b2.b bVar) {
        ArrayList arrayList = bVar.f13791a;
        int size = arrayList.size();
        ArrayList arrayList2 = f26036d;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        this.f26037a = Collections.unmodifiableList(arrayList3);
    }

    public final k a(Class cls) {
        return b(cls, B7.e.f345a, null);
    }

    public final k b(Type type, Set set, String str) {
        k kVar;
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeA = B7.e.a(type);
        if (typeA instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) typeA;
            if (wildcardType.getLowerBounds().length == 0) {
                Type[] upperBounds = wildcardType.getUpperBounds();
                if (upperBounds.length != 1) {
                    throw new IllegalArgumentException();
                }
                typeA = upperBounds[0];
            }
        }
        Object objAsList = set.isEmpty() ? typeA : Arrays.asList(typeA, set);
        synchronized (this.c) {
            try {
                k kVar2 = (k) this.c.get(objAsList);
                if (kVar2 != null) {
                    return kVar2;
                }
                y yVar = (y) this.f26038b.get();
                if (yVar == null) {
                    yVar = new y(this);
                    this.f26038b.set(yVar);
                }
                ArrayDeque arrayDeque = yVar.f26034b;
                ArrayList arrayList = yVar.f26033a;
                int size = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        x xVar = new x(typeA, str, objAsList);
                        arrayList.add(xVar);
                        arrayDeque.add(xVar);
                        kVar = null;
                        break;
                    }
                    x xVar2 = (x) arrayList.get(i3);
                    if (xVar2.c.equals(objAsList)) {
                        arrayDeque.add(xVar2);
                        k kVar3 = xVar2.f26032d;
                        kVar = xVar2;
                        if (kVar3 == null) {
                            break;
                        }
                        kVar = kVar3;
                        break;
                    }
                    i3++;
                }
                try {
                    if (kVar != null) {
                        yVar.b(false);
                        return kVar;
                    }
                    try {
                        int size2 = this.f26037a.size();
                        for (int i10 = 0; i10 < size2; i10++) {
                            k kVarA = ((j) this.f26037a.get(i10)).a(typeA, set, this);
                            if (kVarA != null) {
                                ((x) yVar.f26034b.getLast()).f26032d = kVarA;
                                yVar.b(true);
                                return kVarA;
                            }
                        }
                        throw new IllegalArgumentException("No JsonAdapter for " + B7.e.i(typeA, set));
                    } catch (IllegalArgumentException e10) {
                        throw yVar.a(e10);
                    }
                } catch (Throwable th) {
                    yVar.b(false);
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
