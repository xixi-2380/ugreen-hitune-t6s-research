package Vc;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f5395a = new i();

    public static /* synthetic */ void a(int i3) {
        Object[] objArr = new Object[3];
        switch (i3) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i3) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final void b(AbstractCollection abstractCollection, Object obj) {
        if (obj != null) {
            abstractCollection.add(obj);
        }
    }

    public static final List e(ArrayList arrayList) {
        kotlin.jvm.internal.h.g(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return EmptyList.INSTANCE;
        }
        if (size == 1) {
            return kotlin.reflect.full.a.H(s.C0(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static h f() {
        return new h(0);
    }

    public static Object g(List list, b bVar, k kVar) {
        p056e1.h hVar = new p056e1.h(12);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h(it.next(), bVar, hVar, kVar);
        }
        return kVar.k();
    }

    public static void h(Object obj, b bVar, p056e1.h hVar, k kVar) {
        if (obj == null) {
            a(22);
            throw null;
        }
        if (((HashSet) hVar.f30184b).add(obj) && kVar.d(obj)) {
            Iterator it = bVar.a(obj).iterator();
            while (it.hasNext()) {
                h(it.next(), bVar, hVar, kVar);
            }
            kVar.c(obj);
        }
    }

    public static Boolean i(List list, b bVar, Function1 function1) {
        if (function1 != null) {
            return (Boolean) g(list, bVar, new a(function1, new boolean[1]));
        }
        a(9);
        throw null;
    }

    public static final boolean j(Throwable th) {
        Class<?> superclass = th.getClass();
        while (!kotlin.jvm.internal.h.b(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static void l(Object obj) throws Throwable {
        if (obj instanceof j) {
            throw ((j) obj).f5394a;
        }
    }

    public abstract boolean d(Object obj);

    public abstract Object k();

    public void c(Object obj) {
    }
}
