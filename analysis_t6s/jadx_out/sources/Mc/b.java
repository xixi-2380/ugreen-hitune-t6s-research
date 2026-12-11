package Mc;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.AbstractC2181n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends Ac.c {
    public final AbstractC2181n c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(InterfaceC1961b interfaceC1961b, AbstractC2037w abstractC2037w) {
        super(abstractC2037w);
        if (abstractC2037w == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "receiverType", "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver", "<init>"));
        }
        this.c = (AbstractC2181n) interfaceC1961b;
    }

    @Override // Ac.c
    public final String toString() {
        return getType() + ": Ext {" + this.c + "}";
    }
}
