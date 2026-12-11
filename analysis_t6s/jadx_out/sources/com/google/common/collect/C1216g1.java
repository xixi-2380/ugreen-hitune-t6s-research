package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.common.collect.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class C1216g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f21855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21856b = 0;
    public C1211f1 c;

    public C1216g1(int i3) {
        this.f21855a = new Object[i3 * 2];
    }

    public ImmutableMap a() {
        return d();
    }

    public final ImmutableMap b(boolean z10) {
        C1211f1 c1211f1;
        C1211f1 c1211f2;
        if (z10 && (c1211f2 = this.c) != null) {
            throw c1211f2.a();
        }
        RegularImmutableMap regularImmutableMapCreate = RegularImmutableMap.create(this.f21856b, this.f21855a, this);
        if (!z10 || (c1211f1 = this.c) == null) {
            return regularImmutableMapCreate;
        }
        throw c1211f1.a();
    }

    public ImmutableMap c() {
        return b(false);
    }

    public ImmutableMap d() {
        return b(true);
    }

    public C1216g1 e(C1216g1 c1216g1) {
        c1216g1.getClass();
        f(this.f21856b + c1216g1.f21856b);
        System.arraycopy(c1216g1.f21855a, 0, this.f21855a, this.f21856b * 2, c1216g1.f21856b * 2);
        this.f21856b += c1216g1.f21856b;
        return this;
    }

    public final void f(int i3) {
        int i10 = i3 * 2;
        Object[] objArr = this.f21855a;
        if (i10 > objArr.length) {
            this.f21855a = Arrays.copyOf(objArr, Z0.c(objArr.length, i10));
        }
    }

    public C1216g1 g(Object obj, Object obj2) {
        f(this.f21856b + 1);
        AbstractC1187a2.n(obj, obj2);
        Object[] objArr = this.f21855a;
        int i3 = this.f21856b;
        objArr[i3 * 2] = obj;
        objArr[(i3 * 2) + 1] = obj2;
        this.f21856b = i3 + 1;
        return this;
    }

    public C1216g1 h(Iterable iterable) {
        if (iterable instanceof Collection) {
            f(((Collection) iterable).size() + this.f21856b);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            g(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public void i(Map map) {
        h(map.entrySet());
    }
}
