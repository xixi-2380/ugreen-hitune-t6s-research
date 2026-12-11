package p201pc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: renamed from: pc.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2179l implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f37246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37247b;

    public C2179l(List providers, String debugName) {
        h.g(providers, "providers");
        h.g(debugName, "debugName");
        this.f37246a = providers;
        this.f37247b = debugName;
        providers.size();
        s.j1(providers).size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final void a(c fqName, ArrayList arrayList) {
        h.g(fqName, "fqName");
        Iterator it = this.f37246a.iterator();
        while (it.hasNext()) {
            AbstractC1976q.b((F) it.next(), fqName, arrayList);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final boolean b(c fqName) {
        h.g(fqName, "fqName");
        List list = this.f37246a;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!AbstractC1976q.h((F) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final Collection i(c fqName, Function1 function1) {
        h.g(fqName, "fqName");
        HashSet hashSet = new HashSet();
        Iterator it = this.f37246a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((F) it.next()).i(fqName, function1));
        }
        return hashSet;
    }

    public final String toString() {
        return this.f37247b;
    }
}
