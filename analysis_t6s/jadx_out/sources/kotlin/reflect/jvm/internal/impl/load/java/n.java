package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1972m f34280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1972m f34281b;
    public static final C1972m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f34282d;

    static {
        p214qc.a aVar = p214qc.a.c;
        C1972m c1972m = new C1972m(aVar, 9);
        f34280a = c1972m;
        p214qc.c cVar = p214qc.c.c;
        C1972m c1972m2 = new C1972m(cVar, 10);
        f34281b = c1972m2;
        p214qc.b bVar = p214qc.b.c;
        C1972m c1972m3 = new C1972m(bVar, 11);
        c = c1972m3;
        HashMap map = new HashMap();
        f34282d = map;
        map.put(aVar, c1972m);
        map.put(cVar, c1972m2);
        map.put(bVar, c1972m3);
    }

    public static /* synthetic */ void a(int i3) {
        String str = (i3 == 5 || i3 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 5 || i3 == 6) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i3 == 5 || i3 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i3 == 2 || i3 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i3 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i3 != 5 && i3 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 5 && i3 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(Mc.d dVar, InterfaceC1971l interfaceC1971l, InterfaceC1969j interfaceC1969j) {
        InterfaceC1971l interfaceC1971lT;
        if (interfaceC1969j == null) {
            a(1);
            throw null;
        }
        if (interfaceC1971l instanceof InterfaceC1962c) {
            interfaceC1971lT = Gc.e.t((InterfaceC1962c) interfaceC1971l);
        } else {
            int i3 = Gc.e.f2328a;
            interfaceC1971lT = interfaceC1971l;
        }
        if (c(interfaceC1971lT, interfaceC1969j)) {
            return true;
        }
        return AbstractC1973n.c.a(dVar, interfaceC1971l, interfaceC1969j);
    }

    public static boolean c(InterfaceC1971l interfaceC1971l, InterfaceC1969j interfaceC1969j) {
        if (interfaceC1971l == null) {
            a(2);
            throw null;
        }
        if (interfaceC1969j == null) {
            a(3);
            throw null;
        }
        kotlin.reflect.jvm.internal.impl.descriptors.C c10 = (kotlin.reflect.jvm.internal.impl.descriptors.C) Gc.e.i(interfaceC1971l, kotlin.reflect.jvm.internal.impl.descriptors.C.class, false);
        kotlin.reflect.jvm.internal.impl.descriptors.C c11 = (kotlin.reflect.jvm.internal.impl.descriptors.C) Gc.e.i(interfaceC1969j, kotlin.reflect.jvm.internal.impl.descriptors.C.class, false);
        return (c11 == null || c10 == null || !((p201pc.B) c10).f37178f.equals(((p201pc.B) c11).f37178f)) ? false : true;
    }
}
