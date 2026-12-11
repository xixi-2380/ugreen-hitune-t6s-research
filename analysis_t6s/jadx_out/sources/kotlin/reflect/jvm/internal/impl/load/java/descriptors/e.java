package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import Gc.p;
import Sc.i;
import Sc.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1960a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.text.Regex;
import p201pc.J;
import p201pc.s;
import p201pc.t;
import p201pc.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends J implements a {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Ic.a f34162G = new Ic.a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final Ic.a f34163H = new Ic.a();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public JavaMethodDescriptor$ParameterNamesStatus f34164E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final boolean f34165F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC1969j interfaceC1969j, L l3, p177nc.g gVar, h hVar, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, M m2, boolean z10) {
        super(interfaceC1969j, l3, gVar, hVar, callableMemberDescriptor$Kind, m2);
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
        if (callableMemberDescriptor$Kind == null) {
            T0(3);
            throw null;
        }
        this.f34164E = null;
        this.f34165F = z10;
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 13 || i3 == 18 || i3 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 13 || i3 == 18 || i3 == 21) ? 2 : 3];
        switch (i3) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i3 == 13) {
            objArr[1] = "initialize";
        } else if (i3 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i3 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i3) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 13 && i3 != 18 && i3 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static e V1(InterfaceC1969j interfaceC1969j, p266vc.c cVar, h hVar, p224rc.f fVar, boolean z10) {
        if (interfaceC1969j == null) {
            T0(5);
            throw null;
        }
        if (hVar != null) {
            return new e(interfaceC1969j, null, cVar, hVar, CallableMemberDescriptor$Kind.DECLARATION, fVar, z10);
        }
        T0(7);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    public final a A0(AbstractC2037w abstractC2037w, ArrayList arrayList, AbstractC2037w abstractC2037w2, Pair pair) {
        ArrayList arrayListO = R5.a.o(arrayList, N(), this);
        u uVarK = abstractC2037w == null ? null : p.k(this, abstractC2037w, p177nc.f.f36174a);
        s sVarM1 = M1(S.f34842b);
        sVarM1.f37263g = arrayListO;
        sVarM1.k = abstractC2037w2;
        sVarM1.f37265i = uVarK;
        sVarM1.f37270p = true;
        sVarM1.f37269o = true;
        e eVar = (e) sVarM1.x.J1(sVarM1);
        if (pair != null) {
            eVar.N1((InterfaceC1960a) pair.getFirst(), pair.getSecond());
        }
        if (eVar != null) {
            return eVar;
        }
        T0(21);
        throw null;
    }

    @Override // p201pc.J, p201pc.t
    public final t I1(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC1969j interfaceC1969j, InterfaceC1977s interfaceC1977s, M m2, h hVar, p177nc.g gVar) {
        if (interfaceC1969j == null) {
            T0(14);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(15);
            throw null;
        }
        if (gVar == null) {
            T0(16);
            throw null;
        }
        L l3 = (L) interfaceC1977s;
        if (hVar == null) {
            hVar = getName();
        }
        e eVar = new e(interfaceC1969j, l3, gVar, hVar, callableMemberDescriptor$Kind, m2, this.f34165F);
        JavaMethodDescriptor$ParameterNamesStatus javaMethodDescriptor$ParameterNamesStatus = this.f34164E;
        eVar.W1(javaMethodDescriptor$ParameterNamesStatus.isStable, javaMethodDescriptor$ParameterNamesStatus.isSynthesized);
        return eVar;
    }

    @Override // p201pc.J
    public final J U1(u uVar, u uVar2, List list, List list2, List list3, AbstractC2037w abstractC2037w, Modality modality, C1972m c1972m, Map map) {
        Sc.f fVar;
        if (list == null) {
            T0(9);
            throw null;
        }
        if (list2 == null) {
            T0(10);
            throw null;
        }
        if (list3 == null) {
            T0(11);
            throw null;
        }
        if (c1972m == null) {
            T0(12);
            throw null;
        }
        super.U1(uVar, uVar2, list, list2, list3, abstractC2037w, modality, c1972m, map);
        for (i iVar : r.f4740b) {
            Regex regex = iVar.f4725b;
            h hVar = iVar.f4724a;
            if (hVar == null || kotlin.jvm.internal.h.b(getName(), hVar)) {
                if (regex != null) {
                    String strB = getName().b();
                    kotlin.jvm.internal.h.f(strB, "asString(...)");
                    if (!regex.matches(strB)) {
                        continue;
                    }
                }
                Collection collection = iVar.c;
                if (collection == null || collection.contains(getName())) {
                    for (Sc.e eVar : iVar.f4727e) {
                        if (eVar.b(this) != null) {
                            fVar = new Sc.f(false);
                            this.f37287n = fVar.f4715a;
                            return this;
                        }
                    }
                    fVar = ((String) iVar.f4726d.invoke(this)) != null ? new Sc.f(false) : Sc.f.c;
                    this.f37287n = fVar.f4715a;
                    return this;
                }
            }
        }
        fVar = Sc.f.f4714b;
        this.f37287n = fVar.f4715a;
        return this;
    }

    public final void W1(boolean z10, boolean z11) {
        this.f34164E = JavaMethodDescriptor$ParameterNamesStatus.get(z10, z11);
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final boolean o0() {
        return this.f34164E.isSynthesized;
    }
}
