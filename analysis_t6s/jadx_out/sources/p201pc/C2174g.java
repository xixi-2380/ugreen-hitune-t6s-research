package p201pc;

import Gc.a;
import Oc.i;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.N;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2022g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: renamed from: pc.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2174g extends AbstractC2022g {
    public final N c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC2175h f37234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2174g(AbstractC2175h abstractC2175h, n nVar, N n6) {
        super(nVar);
        if (nVar == null) {
            j(0);
            throw null;
        }
        this.f37234d = abstractC2175h;
        this.c = n6;
    }

    public static /* synthetic */ void j(int i3) {
        String str = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5 || i3 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5 || i3 == 8) ? 2 : 3];
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case 6:
                objArr[0] = "type";
                break;
            case 7:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i3 == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i3 == 2) {
            objArr[1] = "getParameters";
        } else if (i3 == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i3 == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i3 == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i3 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case 7:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4 && i3 != 5 && i3 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final InterfaceC1966g a() {
        AbstractC2175h abstractC2175h = this.f37234d;
        if (abstractC2175h != null) {
            return abstractC2175h;
        }
        j(3);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final Collection c() {
        List listH1 = this.f37234d.H1();
        if (listH1 != null) {
            return listH1;
        }
        j(1);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final AbstractC2037w d() {
        return i.c(ErrorTypeKind.CYCLIC_UPPER_BOUNDS, new String[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final N e() {
        N n6 = this.c;
        if (n6 != null) {
            return n6;
        }
        j(5);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final p152lc.i f() {
        p152lc.i iVarE = c.e(this.f37234d);
        if (iVarE != null) {
            return iVarE;
        }
        j(4);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        j(2);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final boolean h(InterfaceC1966g interfaceC1966g) {
        if (!(interfaceC1966g instanceof Q)) {
            return false;
        }
        return Gc.c.f2327a.d(this.f37234d, (Q) interfaceC1966g, true, a.f2324a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2022g
    public final List i(List list) {
        if (list == null) {
            j(7);
            throw null;
        }
        List listG1 = this.f37234d.G1(list);
        if (listG1 != null) {
            return listG1;
        }
        j(8);
        throw null;
    }

    public final String toString() {
        return this.f37234d.getName().f34452a;
    }
}
