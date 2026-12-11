package com.google.common.reflect;

import com.google.common.collect.AbstractC1253n3;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f22060a = new o(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f22061b = new o(1);

    /* JADX WARN: Multi-variable type inference failed */
    public final int a(Object obj, HashMap map) {
        Integer num = (Integer) map.get(obj);
        if (num != null) {
            return num.intValue();
        }
        boolean zIsInterface = d(obj).isInterface();
        Iterator it = c(obj).iterator();
        int iMax = zIsInterface;
        while (it.hasNext()) {
            iMax = Math.max(iMax, a(it.next(), map));
        }
        Object objE = e(obj);
        int iMax2 = iMax;
        if (objE != null) {
            iMax2 = Math.max(iMax, a(objE, map));
        }
        int i3 = iMax2 + 1;
        map.put(obj, Integer.valueOf(i3));
        return i3;
    }

    public ImmutableList b(ImmutableCollection immutableCollection) {
        HashMap map = new HashMap();
        Iterator<E> it = immutableCollection.iterator();
        while (it.hasNext()) {
            a(it.next(), map);
        }
        return new q(AbstractC1253n3.natural().reverse(), map).immutableSortedCopy(map.keySet());
    }

    public abstract Iterable c(Object obj);

    public abstract Class d(Object obj);

    public abstract Object e(Object obj);
}
