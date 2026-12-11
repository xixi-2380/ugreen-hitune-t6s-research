package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.Set;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1973n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1972m f34072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1972m f34073b;
    public static final C1972m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1972m f34074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1972m f34075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1972m f34076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1972m f34077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1972m f34078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1972m f34079i;
    public static final Set j;
    public static final Map k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C1972m f34080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final N f34081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final N f34082n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final N f34083o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Sc.o f34084p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap f34085q;

    static {
        a0 a0Var = a0.c;
        C1972m c1972m = new C1972m(a0Var, 0);
        f34072a = c1972m;
        b0 b0Var = b0.c;
        C1972m c1972m2 = new C1972m(b0Var, 1);
        f34073b = c1972m2;
        c0 c0Var = c0.c;
        C1972m c1972m3 = new C1972m(c0Var, 2);
        c = c1972m3;
        X x = X.c;
        C1972m c1972m4 = new C1972m(x, 3);
        f34074d = c1972m4;
        d0 d0Var = d0.c;
        C1972m c1972m5 = new C1972m(d0Var, 4);
        f34075e = c1972m5;
        Z z10 = Z.c;
        C1972m c1972m6 = new C1972m(z10, 5);
        f34076f = c1972m6;
        W w = W.c;
        C1972m c1972m7 = new C1972m(w, 6);
        f34077g = c1972m7;
        Y y6 = Y.c;
        C1972m c1972m8 = new C1972m(y6, 7);
        f34078h = c1972m8;
        e0 e0Var = e0.c;
        C1972m c1972m9 = new C1972m(e0Var, 8);
        f34079i = c1972m9;
        j = Collections.unmodifiableSet(kotlin.collections.p.U0(new C1972m[]{c1972m, c1972m2, c1972m4, c1972m6}));
        HashMap map = new HashMap(6);
        map.put(c1972m2, 0);
        map.put(c1972m, 0);
        map.put(c1972m4, 1);
        map.put(c1972m3, 1);
        map.put(c1972m5, 2);
        k = Collections.unmodifiableMap(map);
        f34080l = c1972m5;
        f34081m = new N(2);
        f34082n = new N(3);
        f34083o = new N(4);
        try {
            Iterator it = Arrays.asList(new Sc.o[0]).iterator();
            f34084p = it.hasNext() ? (Sc.o) it.next() : Sc.o.f4735a;
            HashMap map2 = new HashMap();
            f34085q = map2;
            map2.put(a0Var, c1972m);
            map2.put(b0Var, c1972m2);
            map2.put(c0Var, c1972m3);
            map2.put(x, c1972m4);
            map2.put(d0Var, c1972m5);
            map2.put(z10, c1972m6);
            map2.put(w, c1972m7);
            map2.put(y6, c1972m8);
            map2.put(e0Var, c1972m9);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public static /* synthetic */ void a(int i3) {
        String str = i3 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 16 ? 3 : 2];
        if (i3 != 1 && i3 != 3 && i3 != 5 && i3 != 7) {
            switch (i3) {
                case 9:
                    objArr[0] = "from";
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i3 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i3) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer b(C1972m c1972m, C1972m c1972m2) {
        if (c1972m == null) {
            a(12);
            throw null;
        }
        g0 g0Var = c1972m.f34070a;
        if (c1972m2 == null) {
            a(13);
            throw null;
        }
        g0 g0Var2 = c1972m2.f34070a;
        Integer numA = g0Var.a(g0Var2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = g0Var2.a(g0Var);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static InterfaceC1971l c(Mc.d dVar, InterfaceC1971l interfaceC1971l, InterfaceC1969j interfaceC1969j) {
        InterfaceC1971l interfaceC1971lC;
        if (interfaceC1971l == null) {
            a(8);
            throw null;
        }
        if (interfaceC1969j == null) {
            a(9);
            throw null;
        }
        for (InterfaceC1971l interfaceC1971l2 = (InterfaceC1971l) interfaceC1971l.a(); interfaceC1971l2 != null && interfaceC1971l2.getVisibility() != f34076f; interfaceC1971l2 = (InterfaceC1971l) Gc.e.i(interfaceC1971l2, InterfaceC1971l.class, true)) {
            if (!interfaceC1971l2.getVisibility().a(dVar, interfaceC1971l2, interfaceC1969j)) {
                return interfaceC1971l2;
            }
        }
        if (!(interfaceC1971l instanceof p201pc.L) || (interfaceC1971lC = c(dVar, ((p201pc.M) ((p201pc.L) interfaceC1971l)).f37215G, interfaceC1969j)) == null) {
            return null;
        }
        return interfaceC1971lC;
    }

    public static boolean d(InterfaceC1971l interfaceC1971l, InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j == null) {
            a(7);
            throw null;
        }
        N nF = Gc.e.f(interfaceC1969j);
        if (nF != N.f34063b) {
            return nF.equals(Gc.e.f(interfaceC1971l));
        }
        return false;
    }

    public static boolean e(C1972m c1972m) {
        if (c1972m != null) {
            return c1972m == f34072a || c1972m == f34073b;
        }
        a(14);
        throw null;
    }

    public static C1972m f(g0 g0Var) {
        if (g0Var == null) {
            a(15);
            throw null;
        }
        C1972m c1972m = (C1972m) f34085q.get(g0Var);
        if (c1972m != null) {
            return c1972m;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + g0Var);
    }
}
