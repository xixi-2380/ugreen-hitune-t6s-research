package C0;

import coil.request.n;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f524a;

    public e() {
        this.f524a = new LinkedHashMap();
    }

    public void a(InterfaceC1944d clazz, Function1 initializer) {
        h.g(clazz, "clazz");
        h.g(initializer, "initializer");
        LinkedHashMap linkedHashMap = this.f524a;
        if (!linkedHashMap.containsKey(clazz)) {
            linkedHashMap.put(clazz, new g(clazz, initializer));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + clazz.v() + '.').toString());
    }

    public d b() {
        Collection initializers = this.f524a.values();
        h.g(initializers, "initializers");
        g[] gVarArr = (g[]) initializers.toArray(new g[0]);
        return new d((g[]) Arrays.copyOf(gVarArr, gVarArr.length));
    }

    public e(n nVar) {
        this.f524a = E.U(nVar.f14427a);
    }
}
