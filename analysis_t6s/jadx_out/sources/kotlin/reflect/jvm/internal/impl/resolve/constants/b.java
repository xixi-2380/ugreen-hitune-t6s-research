package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class b extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f34625b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Function1 function1, List value) {
        super(value);
        kotlin.jvm.internal.h.g(value, "value");
        this.f34625b = function1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final AbstractC2037w a(InterfaceC1982x module) {
        InterfaceC1966g interfaceC1966gA;
        kotlin.jvm.internal.h.g(module, "module");
        AbstractC2037w abstractC2037w = (AbstractC2037w) this.f34625b.invoke(module);
        if (!p152lc.i.x(abstractC2037w) && (((interfaceC1966gA = abstractC2037w.s().a()) == null || p152lc.i.q(interfaceC1966gA) == null) && !p152lc.i.A(abstractC2037w, p152lc.n.f35720W.i()) && !p152lc.i.A(abstractC2037w, p152lc.n.f35721X.i()) && !p152lc.i.A(abstractC2037w, p152lc.n.f35722Y.i()))) {
            p152lc.i.A(abstractC2037w, p152lc.n.f35723Z.i());
        }
        return abstractC2037w;
    }
}
