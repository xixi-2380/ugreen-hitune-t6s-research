package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class E implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f34057a;

    public E(ArrayList arrayList) {
        this.f34057a = arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final void a(kotlin.reflect.jvm.internal.impl.name.c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        for (Object obj : this.f34057a) {
            if (kotlin.jvm.internal.h.b(((p201pc.B) ((C) obj)).f37178f, fqName)) {
                arrayList.add(obj);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final boolean b(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        ArrayList arrayList = this.f34057a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.h.b(((p201pc.B) ((C) it.next())).f37178f, fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.F
    public final Collection i(kotlin.reflect.jvm.internal.impl.name.c fqName, Function1 function1) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        return kotlin.sequences.m.d0(kotlin.sequences.m.T(kotlin.sequences.m.a0(kotlin.collections.s.u0(this.f34057a), C1975p.c), new D(fqName, 0)));
    }
}
