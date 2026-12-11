package p214qc;

import java.util.Map;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.X;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.descriptors.f0;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends g0 {
    public static final b c = new b("protected_and_package", true);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g0
    public final Integer a(g0 visibility) {
        h.g(visibility, "visibility");
        if (equals(visibility)) {
            return 0;
        }
        if (visibility == X.c) {
            return null;
        }
        Map map = f0.f34067a;
        return (visibility == a0.c || visibility == b0.c) ? 1 : -1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g0
    public final String b() {
        return "protected/*protected and package*/";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.g0
    public final g0 c() {
        return c0.c;
    }
}
