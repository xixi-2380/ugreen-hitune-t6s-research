package p201pc;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.r;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;
import p177nc.f;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class J extends t implements L {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(InterfaceC1969j interfaceC1969j, L l3, g gVar, h hVar, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, M m2) {
        super(callableMemberDescriptor$Kind, interfaceC1969j, l3, m2, hVar, gVar);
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
        if (m2 != null) {
        } else {
            T0(4);
            throw null;
        }
    }

    public static J R1(AbstractC2169b abstractC2169b, h hVar, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, M m2) {
        if (abstractC2169b == null) {
            T0(5);
            throw null;
        }
        if (hVar == null) {
            T0(7);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(8);
            throw null;
        }
        if (m2 != null) {
            return new J(abstractC2169b, null, f.f36174a, hVar, callableMemberDescriptor$Kind, m2);
        }
        T0(9);
        throw null;
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 13 || i3 == 18 || i3 == 23 || i3 == 24 || i3 == 29 || i3 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 13 || i3 == 18 || i3 == 23 || i3 == 24 || i3 == 29 || i3 == 30) ? 2 : 3];
        switch (i3) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i3 == 13 || i3 == 18 || i3 == 23) {
            objArr[1] = "initialize";
        } else if (i3 == 24) {
            objArr[1] = "getOriginal";
        } else if (i3 == 29) {
            objArr[1] = "copy";
        } else if (i3 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i3) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 13 && i3 != 18 && i3 != 23 && i3 != 24 && i3 != 29 && i3 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p201pc.t
    public t I1(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC1969j interfaceC1969j, InterfaceC1977s interfaceC1977s, M m2, h hVar, g gVar) {
        if (interfaceC1969j == null) {
            T0(25);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(26);
            throw null;
        }
        if (gVar == null) {
            T0(27);
            throw null;
        }
        L l3 = (L) interfaceC1977s;
        if (hVar == null) {
            hVar = getName();
        }
        return new J(interfaceC1969j, l3, gVar, hVar, callableMemberDescriptor$Kind, m2);
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public r M0() {
        return M1(S.f34842b);
    }

    @Override // p201pc.t, p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: S1, reason: merged with bridge method [inline-methods] */
    public final L a() {
        L l3 = (L) super.a();
        if (l3 != null) {
            return l3;
        }
        T0(24);
        throw null;
    }

    @Override // p201pc.t
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] */
    public final J L1(u uVar, u uVar2, List list, List list2, List list3, AbstractC2037w abstractC2037w, Modality modality, C1972m c1972m) {
        if (list == null) {
            T0(14);
            throw null;
        }
        if (list2 == null) {
            T0(15);
            throw null;
        }
        if (list3 == null) {
            T0(16);
            throw null;
        }
        if (c1972m != null) {
            return U1(uVar, uVar2, list, list2, list3, abstractC2037w, modality, c1972m, null);
        }
        T0(17);
        throw null;
    }

    public J U1(u uVar, u uVar2, List list, List list2, List list3, AbstractC2037w abstractC2037w, Modality modality, C1972m c1972m, Map map) {
        if (list == null) {
            T0(19);
            throw null;
        }
        if (list2 == null) {
            T0(20);
            throw null;
        }
        if (list3 == null) {
            T0(21);
            throw null;
        }
        if (c1972m == null) {
            T0(22);
            throw null;
        }
        super.L1(uVar, uVar2, list, list2, list3, abstractC2037w, modality, c1972m);
        if (map != null && !map.isEmpty()) {
            this.f37280D = new LinkedHashMap(map);
        }
        return this;
    }
}
