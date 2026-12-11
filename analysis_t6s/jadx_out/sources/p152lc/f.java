package p152lc;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.A;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f35684b;

    public /* synthetic */ f(i iVar, int i3) {
        this.f35683a = i3;
        this.f35684b = iVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f35683a;
        i iVar = this.f35684b;
        switch (i3) {
            case 0:
                return Arrays.asList(iVar.k().s0(o.f35757l), iVar.k().s0(o.f35759n), iVar.k().s0(o.f35760o), iVar.k().s0(o.f35758m));
            default:
                EnumMap enumMap = new EnumMap(PrimitiveType.class);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (PrimitiveType primitiveType : PrimitiveType.values()) {
                    String strB = primitiveType.getTypeName().b();
                    if (strB == null) {
                        i.a(47);
                        throw null;
                    }
                    A aL = iVar.j(strB).l();
                    if (aL == null) {
                        i.a(48);
                        throw null;
                    }
                    String strB2 = primitiveType.getArrayTypeName().b();
                    if (strB2 == null) {
                        i.a(47);
                        throw null;
                    }
                    A aL2 = iVar.j(strB2).l();
                    if (aL2 == null) {
                        i.a(48);
                        throw null;
                    }
                    enumMap.put(primitiveType, aL2);
                    map.put(aL, aL2);
                    map2.put(aL2, aL);
                }
                return new h(enumMap, map, map2);
        }
    }
}
