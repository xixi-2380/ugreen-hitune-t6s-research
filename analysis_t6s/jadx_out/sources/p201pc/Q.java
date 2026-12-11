package p201pc;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.V;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Q extends AbstractC2181n implements V {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC2037w f37223f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(InterfaceC1969j interfaceC1969j, g gVar, h hVar, AbstractC2037w abstractC2037w, M m2) {
        super(interfaceC1969j, gVar, hVar, m2);
        if (interfaceC1969j == null) {
            T0(0);
            throw null;
        }
        if (gVar == null) {
            T0(1);
            throw null;
        }
        if (hVar == null) {
            T0(2);
            throw null;
        }
        if (m2 == null) {
            T0(3);
            throw null;
        }
        this.f37223f = abstractC2037w;
    }

    public static /* synthetic */ void T0(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i3) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List N() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        T0(6);
        throw null;
    }

    public u R() {
        return null;
    }

    public u V() {
        return null;
    }

    public AbstractC2037w getReturnType() {
        AbstractC2037w type = getType();
        if (type != null) {
            return type;
        }
        T0(10);
        throw null;
    }

    @Override // Ac.c, Mc.d
    public final AbstractC2037w getType() {
        AbstractC2037w abstractC2037w = this.f37223f;
        if (abstractC2037w != null) {
            return abstractC2037w;
        }
        T0(4);
        throw null;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        T0(8);
        throw null;
    }

    public boolean o0() {
        return false;
    }
}
