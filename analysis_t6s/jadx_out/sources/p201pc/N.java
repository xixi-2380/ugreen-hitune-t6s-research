package p201pc;

import Gc.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p177nc.f;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class N extends AbstractC2175h {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f37216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f37217m;

    /* JADX WARN: Illegal instructions before constructor call */
    public N(InterfaceC1969j interfaceC1969j, g gVar, boolean z10, Variance variance, h hVar, int i3, n nVar) {
        kotlin.reflect.jvm.internal.impl.descriptors.N n6 = kotlin.reflect.jvm.internal.impl.descriptors.N.c;
        if (interfaceC1969j == null) {
            T0(19);
            throw null;
        }
        if (gVar == null) {
            T0(20);
            throw null;
        }
        if (variance == null) {
            T0(21);
            throw null;
        }
        if (hVar == null) {
            T0(22);
            throw null;
        }
        if (nVar == null) {
            T0(25);
            throw null;
        }
        super(nVar, interfaceC1969j, gVar, hVar, variance, z10, i3, n6);
        this.f37216l = new ArrayList(1);
        this.f37217m = false;
    }

    public static N I1(InterfaceC1969j interfaceC1969j, g gVar, boolean z10, Variance variance, h hVar, int i3, n nVar) {
        if (interfaceC1969j == null) {
            T0(6);
            throw null;
        }
        if (gVar == null) {
            T0(7);
            throw null;
        }
        if (variance == null) {
            T0(8);
            throw null;
        }
        if (hVar == null) {
            T0(9);
            throw null;
        }
        if (nVar != null) {
            return new N(interfaceC1969j, gVar, z10, variance, hVar, i3, nVar);
        }
        T0(11);
        throw null;
    }

    public static N J1(AbstractC2169b abstractC2169b, Variance variance, h hVar, int i3, n nVar) {
        if (variance == null) {
            T0(2);
            throw null;
        }
        if (nVar == null) {
            T0(4);
            throw null;
        }
        N nI1 = I1(abstractC2169b, f.f36174a, false, variance, hVar, i3, nVar);
        A aN = c.e(abstractC2169b).n();
        if (nI1.f37217m) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + nI1.K1());
        }
        if (!AbstractC2018c.j(aN)) {
            nI1.f37216l.add(aN);
        }
        if (!nI1.f37217m) {
            nI1.f37217m = true;
            return nI1;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + nI1.K1());
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 5 || i3 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 5 || i3 == 28) ? 2 : 3];
        switch (i3) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i3 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i3 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i3) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 5 && i3 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p201pc.AbstractC2175h
    public final List H1() {
        if (!this.f37217m) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + K1());
        }
        ArrayList arrayList = this.f37216l;
        if (arrayList != null) {
            return arrayList;
        }
        T0(28);
        throw null;
    }

    public final String K1() {
        return getName() + " declared in " + e.g(g());
    }
}
