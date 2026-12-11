package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import Gc.p;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1960a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.C2176i;
import p201pc.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends C2176i implements a {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Boolean f34160F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public Boolean f34161G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(InterfaceC1964e interfaceC1964e, b bVar, p177nc.g gVar, boolean z10, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, M m2) {
        super(interfaceC1964e, bVar, gVar, z10, callableMemberDescriptor$Kind, m2);
        if (interfaceC1964e == null) {
            T0(0);
            throw null;
        }
        if (gVar == null) {
            T0(1);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(2);
            throw null;
        }
        if (m2 == null) {
            T0(3);
            throw null;
        }
        this.f34160F = null;
        this.f34161G = null;
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 11 || i3 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 11 || i3 == 18) ? 2 : 3];
        switch (i3) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i3 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i3 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 11 && i3 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static b X1(InterfaceC1964e interfaceC1964e, p177nc.g gVar, boolean z10, p224rc.f fVar) {
        if (interfaceC1964e != null) {
            return new b(interfaceC1964e, null, gVar, z10, CallableMemberDescriptor$Kind.DECLARATION, fVar);
        }
        T0(4);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    public final a A0(AbstractC2037w abstractC2037w, ArrayList arrayList, AbstractC2037w abstractC2037w2, Pair pair) {
        b bVarY1 = Y1(g(), null, getKind(), getAnnotations(), b());
        bVarY1.L1(abstractC2037w == null ? null : p.k(bVarY1, abstractC2037w, p177nc.f.f36174a), this.k, EmptyList.INSTANCE, getTypeParameters(), R5.a.o(arrayList, N(), bVarY1), abstractC2037w2, o(), getVisibility());
        if (pair != null) {
            bVarY1.N1((InterfaceC1960a) pair.getFirst(), pair.getSecond());
        }
        return bVarY1;
    }

    @Override // p201pc.C2176i, p201pc.t
    public final /* bridge */ /* synthetic */ t I1(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC1969j interfaceC1969j, InterfaceC1977s interfaceC1977s, M m2, h hVar, p177nc.g gVar) {
        return Y1(interfaceC1969j, interfaceC1977s, callableMemberDescriptor$Kind, gVar, m2);
    }

    @Override // p201pc.t
    public final void O1(boolean z10) {
        this.f34160F = Boolean.valueOf(z10);
    }

    @Override // p201pc.t
    public final void P1(boolean z10) {
        this.f34161G = Boolean.valueOf(z10);
    }

    @Override // p201pc.C2176i
    /* JADX INFO: renamed from: R1 */
    public final /* bridge */ /* synthetic */ C2176i I1(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC1969j interfaceC1969j, InterfaceC1977s interfaceC1977s, M m2, h hVar, p177nc.g gVar) {
        return Y1(interfaceC1969j, interfaceC1977s, callableMemberDescriptor$Kind, gVar, m2);
    }

    public final b Y1(InterfaceC1969j interfaceC1969j, InterfaceC1977s interfaceC1977s, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, p177nc.g gVar, M m2) {
        if (interfaceC1969j == null) {
            T0(7);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(8);
            throw null;
        }
        if (gVar == null) {
            T0(9);
            throw null;
        }
        if (m2 == null) {
            T0(10);
            throw null;
        }
        if (callableMemberDescriptor$Kind != CallableMemberDescriptor$Kind.DECLARATION && callableMemberDescriptor$Kind != CallableMemberDescriptor$Kind.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1969j + "\nkind: " + callableMemberDescriptor$Kind);
        }
        b bVar = new b((InterfaceC1964e) interfaceC1969j, (b) interfaceC1977s, gVar, this.f37239E, callableMemberDescriptor$Kind, m2);
        Boolean bool = this.f34160F;
        bool.getClass();
        bVar.f34160F = bool;
        Boolean bool2 = this.f34161G;
        bool2.getClass();
        bVar.f34161G = bool2;
        return bVar;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final boolean o0() {
        return this.f34161G.booleanValue();
    }
}
