package p273wc;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeFlexibility;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static N a(Q q3, a typeAttr, z typeParameterUpperBoundEraser, AbstractC2037w abstractC2037w) {
        h.g(typeAttr, "typeAttr");
        h.g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        if (!typeAttr.f38255d) {
            typeAttr = typeAttr.b(JavaTypeFlexibility.INFLEXIBLE);
        }
        int i3 = d.f38264a[typeAttr.c.ordinal()];
        if (i3 == 1) {
            return new F(abstractC2037w, Variance.INVARIANT);
        }
        if (i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (!q3.F().getAllowsOutPosition()) {
            return new F(c.e(q3).m(), Variance.INVARIANT);
        }
        List parameters = abstractC2037w.s().getParameters();
        h.f(parameters, "getParameters(...)");
        return !parameters.isEmpty() ? new F(abstractC2037w, Variance.OUT_VARIANCE) : U.k(q3, typeAttr);
    }
}
