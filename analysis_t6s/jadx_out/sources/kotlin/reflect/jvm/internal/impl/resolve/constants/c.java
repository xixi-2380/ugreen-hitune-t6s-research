package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34626b = 1;

    public /* synthetic */ c(Object obj) {
        super(obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public final AbstractC2037w a(InterfaceC1982x module) {
        switch (this.f34626b) {
            case 0:
                kotlin.jvm.internal.h.g(module, "module");
                p152lc.i iVarF = module.f();
                iVarF.getClass();
                return iVarF.r(PrimitiveType.BOOLEAN);
            case 1:
                kotlin.jvm.internal.h.g(module, "module");
                p152lc.i iVarF2 = module.f();
                iVarF2.getClass();
                return iVarF2.r(PrimitiveType.DOUBLE);
            default:
                kotlin.jvm.internal.h.g(module, "module");
                p152lc.i iVarF3 = module.f();
                iVarF3.getClass();
                return iVarF3.r(PrimitiveType.FLOAT);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public String toString() {
        switch (this.f34626b) {
            case 1:
                return ((Number) this.f34629a).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) this.f34629a).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }

    public c(double d10) {
        super(Double.valueOf(d10));
    }

    public c(float f10) {
        super(Float.valueOf(f10));
    }
}
