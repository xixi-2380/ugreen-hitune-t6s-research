package p201pc;

import com.swmansion.rnscreens.Y;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.name.j;
import kotlin.reflect.jvm.internal.impl.types.S;
import p177nc.g;

/* JADX INFO: renamed from: pc.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class C2176i extends t implements InterfaceC1968i {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f37239E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2176i(InterfaceC1964e interfaceC1964e, InterfaceC1968i interfaceC1968i, g gVar, boolean z10, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, M m2) {
        super(callableMemberDescriptor$Kind, interfaceC1964e, interfaceC1968i, m2, j.f34459e, gVar);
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
        this.f37239E = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    public static /* synthetic */ void T0(int i3) {
        String str;
        int i10;
        if (i3 != 21 && i3 != 27) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 21 && i3 != 27) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i10 = 2;
                    break;
                default:
                    i10 = 3;
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 9:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 11:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i3 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i3 != 27) {
            switch (i3) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i3) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSynthesized";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 21 && i3 != 27) {
            switch (i3) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final void J0(Collection collection) {
        if (collection != null) {
            return;
        }
        T0(22);
        throw null;
    }

    @Override // p201pc.t
    /* JADX INFO: renamed from: R1, reason: merged with bridge method [inline-methods] */
    public C2176i I1(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, InterfaceC1969j interfaceC1969j, InterfaceC1977s interfaceC1977s, M m2, h hVar, g gVar) {
        if (interfaceC1969j == null) {
            T0(23);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(24);
            throw null;
        }
        if (gVar == null) {
            T0(25);
            throw null;
        }
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind2 = CallableMemberDescriptor$Kind.DECLARATION;
        if (callableMemberDescriptor$Kind == callableMemberDescriptor$Kind2 || callableMemberDescriptor$Kind == CallableMemberDescriptor$Kind.SYNTHESIZED) {
            return new C2176i((InterfaceC1964e) interfaceC1969j, this, gVar, this.f37239E, callableMemberDescriptor$Kind2, m2);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1969j + "\nkind: " + callableMemberDescriptor$Kind);
    }

    @Override // p201pc.AbstractC2181n, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: S1, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1964e g() {
        InterfaceC1964e interfaceC1964e = (InterfaceC1964e) super.g();
        if (interfaceC1964e != null) {
            return interfaceC1964e;
        }
        T0(17);
        throw null;
    }

    @Override // p201pc.t, p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C2176i a() {
        C2176i c2176i = (C2176i) super.a();
        if (c2176i != null) {
            return c2176i;
        }
        T0(19);
        throw null;
    }

    public final void U1(List list, C1972m c1972m) {
        if (list == null) {
            T0(13);
            throw null;
        }
        if (c1972m != null) {
            V1(list, c1972m, g().n());
        } else {
            T0(14);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public final void V1(List list, C1972m c1972m, List list2) {
        u uVarS0;
        List listD0;
        if (list == null) {
            T0(10);
            throw null;
        }
        if (c1972m == null) {
            T0(11);
            throw null;
        }
        if (list2 == null) {
            T0(12);
            throw null;
        }
        InterfaceC1964e interfaceC1964eG = g();
        if (interfaceC1964eG.e()) {
            InterfaceC1969j interfaceC1969jG = interfaceC1964eG.g();
            if (interfaceC1969jG instanceof InterfaceC1964e) {
                uVarS0 = ((InterfaceC1964e) interfaceC1969jG).S0();
            } else {
                uVarS0 = null;
            }
        } else {
            uVarS0 = null;
        }
        InterfaceC1964e interfaceC1964eG2 = g();
        if (interfaceC1964eG2.d0().isEmpty()) {
            listD0 = Collections.EMPTY_LIST;
            if (listD0 == null) {
                T0(16);
                throw null;
            }
        } else {
            listD0 = interfaceC1964eG2.d0();
            if (listD0 == null) {
                T0(15);
                throw null;
            }
        }
        L1(null, uVarS0, listD0, list2, list, null, Modality.FINAL, c1972m);
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s, kotlin.reflect.jvm.internal.impl.descriptors.O
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public final C2176i c(S s10) {
        if (s10 != null) {
            return (C2176i) super.c(s10);
        }
        T0(20);
        throw null;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Collection h() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        T0(21);
        throw null;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final InterfaceC1962c h0(InterfaceC1964e interfaceC1964e, Modality modality, C1972m c1972m, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        return (C2176i) G1(interfaceC1964e, modality, c1972m, callableMemberDescriptor$Kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i
    public final boolean j0() {
        return this.f37239E;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1968i
    public final InterfaceC1964e k0() {
        InterfaceC1964e interfaceC1964eG = g();
        if (interfaceC1964eG != null) {
            return interfaceC1964eG;
        }
        T0(18);
        throw null;
    }

    @Override // p201pc.t, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        return y6.n(this, obj);
    }
}
