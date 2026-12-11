package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public static final Set c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f34746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.j f34747b;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVarG = p152lc.n.c.g();
        kotlin.reflect.jvm.internal.impl.name.c cVarE = cVarG.e();
        kotlin.reflect.jvm.internal.impl.name.h hVarF = cVarG.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        c = ve.a.S(new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF));
    }

    public j(l lVar) {
        this.f34746a = lVar;
        this.f34747b = lVar.f34749a.d(new Gc.o(this, 13));
    }

    public final InterfaceC1964e a(kotlin.reflect.jvm.internal.impl.name.b classId, g gVar) {
        kotlin.jvm.internal.h.g(classId, "classId");
        return (InterfaceC1964e) this.f34747b.invoke(new i(classId, gVar));
    }
}
