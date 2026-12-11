package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2020e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements m {
    public final e c = e.f34852a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Gc.n f34869d = new Gc.n(Gc.n.f2341d);

    public final boolean a(AbstractC2037w a2, AbstractC2037w b10) {
        kotlin.jvm.internal.h.g(a2, "a");
        kotlin.jvm.internal.h.g(b10, "b");
        return C2020e.g(h.l(false, this.c, 6), a2.w(), b10.w());
    }

    public final boolean b(AbstractC2037w subtype, AbstractC2037w supertype) {
        kotlin.jvm.internal.h.g(subtype, "subtype");
        kotlin.jvm.internal.h.g(supertype, "supertype");
        return C2020e.m(C2020e.f34876a, h.l(true, this.c, 6), subtype.w(), supertype.w());
    }
}
