package Lc;

import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.y;
import p201pc.AbstractC2169b;
import p201pc.AbstractC2180m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ y[] f3253d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2169b f3254b;
    public final kotlin.reflect.jvm.internal.impl.storage.i c;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f3253d = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(h.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};
    }

    public h(kotlin.reflect.jvm.internal.impl.storage.k storageManager, AbstractC2169b abstractC2169b) {
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        this.f3254b = abstractC2169b;
        this.c = new kotlin.reflect.jvm.internal.impl.storage.i(storageManager, new Hc.d(this, 1));
    }

    @Override // Lc.o, Lc.p
    public final Collection a(f kindFilter, Function1 function1) {
        kotlin.jvm.internal.h.g(kindFilter, "kindFilter");
        if (!kindFilter.a(f.f3244n.f3251b)) {
            return EmptyList.INSTANCE;
        }
        return (List) ve.a.G(this.c, f3253d[0]);
    }

    @Override // Lc.o, Lc.n
    public final Collection c(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        List list = (List) ve.a.G(this.c, f3253d[0]);
        if (list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        Vc.g gVar = new Vc.g();
        for (Object obj : list) {
            if ((obj instanceof J) && kotlin.jvm.internal.h.b(((J) obj).getName(), name)) {
                gVar.add(obj);
            }
        }
        return gVar;
    }

    @Override // Lc.o, Lc.n
    public final Collection e(kotlin.reflect.jvm.internal.impl.name.h name, tc.b location) {
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(location, "location");
        List list = (List) ve.a.G(this.c, f3253d[0]);
        if (list.isEmpty()) {
            return EmptyList.INSTANCE;
        }
        Vc.g gVar = new Vc.g();
        for (Object obj : list) {
            if ((obj instanceof L) && kotlin.jvm.internal.h.b(((AbstractC2180m) ((L) obj)).getName(), name)) {
                gVar.add(obj);
            }
        }
        return gVar;
    }

    public abstract List h();
}
