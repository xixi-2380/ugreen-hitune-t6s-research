package p201pc;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p177nc.g;

/* JADX INFO: renamed from: pc.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2170c extends AbstractC2175h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2170c(n nVar, InterfaceC1969j interfaceC1969j, g gVar, h hVar, Variance variance, boolean z10, int i3, N n6) {
        super(nVar, interfaceC1969j, gVar, hVar, variance, z10, i3, n6);
        if (nVar == null) {
            T0(0);
            throw null;
        }
        if (interfaceC1969j == null) {
            T0(1);
            throw null;
        }
        if (variance == null) {
            T0(4);
            throw null;
        }
        if (n6 != null) {
        } else {
            T0(6);
            throw null;
        }
    }

    public static /* synthetic */ void T0(int i3) {
        Object[] objArr = new Object[3];
        switch (i3) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p201pc.AbstractC2180m, Ac.c
    public final String toString() {
        String str = "";
        String str2 = this.f37236g ? "reified " : "";
        if (F() != Variance.INVARIANT) {
            str = F() + " ";
        }
        return str2 + str + getName();
    }
}
