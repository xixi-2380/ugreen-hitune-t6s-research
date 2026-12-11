package p177nc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.types.C2035u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f36181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2035u f36182b;

    public k(g gVar, C2035u c2035u) {
        this.f36181a = gVar;
        this.f36182b = c2035u;
    }

    @Override // p177nc.g
    public final b c(c fqName) {
        h.g(fqName, "fqName");
        if (((Boolean) this.f36182b.invoke(fqName)).booleanValue()) {
            return this.f36181a.c(fqName);
        }
        return null;
    }

    @Override // p177nc.g
    public final boolean isEmpty() {
        g gVar = this.f36181a;
        if ((gVar instanceof Collection) && ((Collection) gVar).isEmpty()) {
            return false;
        }
        Iterator it = gVar.iterator();
        while (it.hasNext()) {
            c cVarC = ((b) it.next()).c();
            if (cVarC != null && ((Boolean) this.f36182b.invoke(cVarC)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f36181a) {
            c cVarC = ((b) obj).c();
            if (cVarC != null && ((Boolean) this.f36182b.invoke(cVarC)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    @Override // p177nc.g
    public final boolean m(c fqName) {
        h.g(fqName, "fqName");
        if (((Boolean) this.f36182b.invoke(fqName)).booleanValue()) {
            return this.f36181a.m(fqName);
        }
        return false;
    }
}
