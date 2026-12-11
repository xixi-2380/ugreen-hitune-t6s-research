package kotlin.sequences;

import androidx.appcompat.widget.d1;
import androidx.core.view.C0878i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.t;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m extends p289y3.a {
    public static j Q(Iterator it) {
        kotlin.jvm.internal.h.g(it, "<this>");
        return new a(new C0878i0(it, 5));
    }

    public static int R(j jVar) {
        Iterator it = jVar.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            it.next();
            i3++;
            if (i3 < 0) {
                t.f0();
                throw null;
            }
        }
        return i3;
    }

    public static j S(j jVar, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.m(i3, "Requested element count ", " is less than zero.").toString());
        }
        if (i3 == 0) {
            return jVar;
        }
        return jVar instanceof e ? ((e) jVar).a(i3) : new d(jVar, i3);
    }

    public static h T(j jVar, Function1 predicate) {
        kotlin.jvm.internal.h.g(predicate, "predicate");
        return new h(jVar, true, predicate);
    }

    public static h U(j jVar, Function1 predicate) {
        kotlin.jvm.internal.h.g(predicate, "predicate");
        return new h(jVar, false, predicate);
    }

    public static Object V(j jVar) {
        Iterator it = jVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static i W(j jVar, Function1 function1) {
        return new i(jVar, function1, SequencesKt___SequencesKt$flatMap$2.INSTANCE);
    }

    public static final i X(j jVar) {
        com.ugreen.rnmodule.ear.controller.e eVar = new com.ugreen.rnmodule.ear.controller.e(9);
        if (!(jVar instanceof q)) {
            return new i(jVar, new com.ugreen.rnmodule.ear.controller.e(10), eVar);
        }
        q qVar = (q) jVar;
        return new i(qVar.f34998a, qVar.f34999b, eVar);
    }

    public static j Y(p051dc.a nextFunction) {
        kotlin.jvm.internal.h.g(nextFunction, "nextFunction");
        return new a(new kotlin.io.i(nextFunction, new com.facebook.react.defaults.b(nextFunction, 1)));
    }

    public static j Z(Function1 nextFunction, Object obj) {
        kotlin.jvm.internal.h.g(nextFunction, "nextFunction");
        return obj == null ? g.f34985a : new kotlin.io.i(new S8.a(obj, 22), nextFunction);
    }

    public static q a0(j jVar, Function1 transform) {
        kotlin.jvm.internal.h.g(jVar, "<this>");
        kotlin.jvm.internal.h.g(transform, "transform");
        return new q(jVar, transform);
    }

    public static h b0(j jVar, Function1 transform) {
        kotlin.jvm.internal.h.g(transform, "transform");
        return U(new q(jVar, transform), new com.ugreen.rnmodule.ear.controller.e(11));
    }

    public static j c0(j jVar) {
        return jVar instanceof e ? ((e) jVar).take() : new o(jVar);
    }

    public static List d0(j jVar) {
        kotlin.jvm.internal.h.g(jVar, "<this>");
        Iterator it = jVar.iterator();
        if (!it.hasNext()) {
            return EmptyList.INSTANCE;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kotlin.reflect.full.a.H(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
