package kotlin.jvm.internal;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p051dc.p;
import p051dc.q;
import p051dc.r;
import p051dc.s;
import p051dc.t;
import p051dc.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n {
    public static Collection a(HashSet hashSet) {
        if (!(hashSet instanceof p065ec.a) || (hashSet instanceof p065ec.b)) {
            return hashSet;
        }
        h(hashSet, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static List b(Object obj) {
        if ((obj instanceof p065ec.a) && !(obj instanceof p065ec.c)) {
            h(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            h.l(e10, n.class.getName());
            throw e10;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof p065ec.a) && !(obj instanceof p065ec.e)) {
            h(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            h.l(e10, n.class.getName());
            throw e10;
        }
    }

    public static Set d(Object obj) {
        if ((obj instanceof p065ec.a) && !(obj instanceof p065ec.f)) {
            h(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            h.l(e10, n.class.getName());
            throw e10;
        }
    }

    public static void e(int i3, Object obj) {
        if (obj == null || f(i3, obj)) {
            return;
        }
        h(obj, "kotlin.jvm.functions.Function" + i3);
        throw null;
    }

    public static boolean f(int i3, Object obj) {
        int arity;
        if (obj instanceof kotlin.a) {
            if (obj instanceof f) {
                arity = ((f) obj).getArity();
            } else if (obj instanceof p051dc.a) {
                arity = 0;
            } else if (obj instanceof Function1) {
                arity = 1;
            } else if (obj instanceof Function2) {
                arity = 2;
            } else if (obj instanceof p051dc.o) {
                arity = 3;
            } else if (obj instanceof p) {
                arity = 4;
            } else if (obj instanceof q) {
                arity = 5;
            } else if (obj instanceof r) {
                arity = 6;
            } else if (obj instanceof s) {
                arity = 7;
            } else if (obj instanceof t) {
                arity = 8;
            } else if (obj instanceof u) {
                arity = 9;
            } else if (obj instanceof p051dc.b) {
                arity = 10;
            } else if (obj instanceof p051dc.c) {
                arity = 11;
            } else if (obj instanceof p051dc.d) {
                arity = 12;
            } else if (obj instanceof p051dc.e) {
                arity = 13;
            } else if (obj instanceof p051dc.f) {
                arity = 14;
            } else if (obj instanceof p051dc.g) {
                arity = 15;
            } else if (obj instanceof p051dc.h) {
                arity = 16;
            } else if (obj instanceof p051dc.i) {
                arity = 17;
            } else if (obj instanceof p051dc.j) {
                arity = 18;
            } else if (obj instanceof p051dc.k) {
                arity = 19;
            } else if (obj instanceof p051dc.l) {
                arity = 20;
            } else if (obj instanceof p051dc.m) {
                arity = 21;
            } else {
                arity = obj instanceof p051dc.n ? 22 : -1;
            }
            if (arity == i3) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof p065ec.a) || (obj instanceof p065ec.e);
        }
        return false;
    }

    public static void h(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(androidx.compose.foundation.text.o.o(obj == null ? TmpConstant.GROUP_ROLE_UNKNOWN : obj.getClass().getName(), " cannot be cast to ", str));
        h.l(classCastException, n.class.getName());
        throw classCastException;
    }
}
