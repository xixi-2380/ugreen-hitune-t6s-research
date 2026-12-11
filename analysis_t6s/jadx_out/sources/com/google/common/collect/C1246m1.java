package com.google.common.collect;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1246m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractMap f21921a;

    public C1246m1(int i3) {
        if (i3 > 0) {
            this.f21921a = new LinkedHashMap(AbstractC1187a2.l(i3));
        }
    }

    public final void a(C1246m1 c1246m1) {
        AbstractMap abstractMap = c1246m1.f21921a;
        if (abstractMap != null) {
            for (Map.Entry entry : abstractMap.entrySet()) {
                f(entry.getKey(), ((Z0) entry.getValue()).b());
            }
        }
    }

    public int b(Iterable iterable) {
        if (iterable instanceof Collection) {
            return Math.max(4, ((Collection) iterable).size());
        }
        return 4;
    }

    public Z0 c(int i3) {
        return ImmutableList.builderWithExpectedSize(i3);
    }

    public C1246m1 d(Object obj, Object obj2) {
        AbstractC1187a2.n(obj, obj2);
        AbstractMap abstractMapCreate = this.f21921a;
        if (abstractMapCreate == null) {
            abstractMapCreate = CompactHashMap.create();
            this.f21921a = abstractMapCreate;
        }
        Z0 z0C = (Z0) abstractMapCreate.get(obj);
        if (z0C == null) {
            z0C = c(4);
            AbstractMap abstractMapCreate2 = this.f21921a;
            if (abstractMapCreate2 == null) {
                abstractMapCreate2 = CompactHashMap.create();
                this.f21921a = abstractMapCreate2;
            }
            abstractMapCreate2.put(obj, z0C);
        }
        z0C.a(obj2);
        return this;
    }

    public void e(Map.Entry entry) {
        d(entry.getKey(), entry.getValue());
    }

    public C1246m1 f(Object obj, Iterable iterable) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + AbstractC1187a2.j0(iterable));
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            AbstractMap abstractMapCreate = this.f21921a;
            if (abstractMapCreate == null) {
                abstractMapCreate = CompactHashMap.create();
                this.f21921a = abstractMapCreate;
            }
            Z0 z0C = (Z0) abstractMapCreate.get(obj);
            if (z0C == null) {
                z0C = c(b(iterable));
                AbstractMap abstractMapCreate2 = this.f21921a;
                if (abstractMapCreate2 == null) {
                    abstractMapCreate2 = CompactHashMap.create();
                    this.f21921a = abstractMapCreate2;
                }
                abstractMapCreate2.put(obj, z0C);
            }
            while (it.hasNext()) {
                Object next = it.next();
                AbstractC1187a2.n(obj, next);
                z0C.a(next);
            }
        }
        return this;
    }
}
