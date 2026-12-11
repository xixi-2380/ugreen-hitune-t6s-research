package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class A extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34624b = 0;

    public A(byte b10) {
        super(Byte.valueOf(b10));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final AbstractC2037w a(InterfaceC1982x module) {
        kotlin.reflect.jvm.internal.impl.types.A aL;
        kotlin.reflect.jvm.internal.impl.types.A aL2;
        kotlin.reflect.jvm.internal.impl.types.A aL3;
        kotlin.reflect.jvm.internal.impl.types.A aL4;
        switch (this.f34624b) {
            case 0:
                kotlin.jvm.internal.h.g(module, "module");
                InterfaceC1964e interfaceC1964eD = AbstractC1976q.d(module, p152lc.n.f35717S);
                return (interfaceC1964eD == null || (aL = interfaceC1964eD.l()) == null) ? Oc.i.c(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UByte") : aL;
            case 1:
                kotlin.jvm.internal.h.g(module, "module");
                InterfaceC1964e interfaceC1964eD2 = AbstractC1976q.d(module, p152lc.n.f35719U);
                return (interfaceC1964eD2 == null || (aL2 = interfaceC1964eD2.l()) == null) ? Oc.i.c(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UInt") : aL2;
            case 2:
                kotlin.jvm.internal.h.g(module, "module");
                InterfaceC1964e interfaceC1964eD3 = AbstractC1976q.d(module, p152lc.n.V);
                return (interfaceC1964eD3 == null || (aL3 = interfaceC1964eD3.l()) == null) ? Oc.i.c(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "ULong") : aL3;
            default:
                kotlin.jvm.internal.h.g(module, "module");
                InterfaceC1964e interfaceC1964eD4 = AbstractC1976q.d(module, p152lc.n.f35718T);
                return (interfaceC1964eD4 == null || (aL4 = interfaceC1964eD4.l()) == null) ? Oc.i.c(ErrorTypeKind.NOT_FOUND_UNSIGNED_TYPE, "UShort") : aL4;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final String toString() {
        switch (this.f34624b) {
            case 0:
                return ((Number) this.f34629a).intValue() + ".toUByte()";
            case 1:
                return ((Number) this.f34629a).intValue() + ".toUInt()";
            case 2:
                return ((Number) this.f34629a).longValue() + ".toULong()";
            default:
                return ((Number) this.f34629a).intValue() + ".toUShort()";
        }
    }

    public A(short s10) {
        super(Short.valueOf(s10));
    }

    public A(int i3) {
        super(Integer.valueOf(i3));
    }

    public A(long j) {
        super(Long.valueOf(j));
    }
}
