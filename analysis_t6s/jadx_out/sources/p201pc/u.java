package p201pc;

import Mc.c;
import Mc.d;
import Mc.e;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.swmansion.rnscreens.Y;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.H;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.name.j;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p177nc.f;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends AbstractC2180m implements H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37298d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1969j f37299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f37300f;

    public u(InterfaceC1964e interfaceC1964e) {
        super(f.f36174a, j.f34458d);
        this.f37299e = interfaceC1964e;
        this.f37300f = new c(interfaceC1964e);
    }

    public static /* synthetic */ void F1(int i3) {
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
            case 11:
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
            case 11:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "substitutor";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        switch (i3) {
            case 4:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 5:
                objArr[1] = "getTypeParameters";
                break;
            case 6:
                objArr[1] = "getType";
                break;
            case 7:
                objArr[1] = "getValueParameters";
                break;
            case 8:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 9:
                objArr[1] = "getVisibility";
                break;
            case 10:
                objArr[1] = "getOriginal";
                break;
            case 11:
                objArr[1] = "getSource";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
        }
        switch (i3) {
            case 3:
                objArr[2] = "substitute";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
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
            case 11:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 1 || i3 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 2) ? 2 : 3];
        if (i3 == 1 || i3 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i3 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i3 == 1) {
            objArr[1] = "getValue";
        } else if (i3 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i3 != 1 && i3 != 2) {
            if (i3 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static /* synthetic */ void U0(int i3) {
        String str = (i3 == 7 || i3 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 7 || i3 == 8) ? 2 : 3];
        switch (i3) {
            case 1:
            case 4:
                objArr[0] = TmpConstant.PROPERTY_VALUE;
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i3 == 7) {
            objArr[1] = "getValue";
        } else if (i3 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i3) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 7 && i3 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final d G1() {
        switch (this.f37298d) {
            case 0:
                c cVar = (c) this.f37300f;
                if (cVar != null) {
                    return cVar;
                }
                T0(1);
                throw null;
            default:
                Ac.c cVar2 = (Ac.c) this.f37300f;
                if (cVar2 != null) {
                    return cVar2;
                }
                U0(7);
                throw null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.O
    /* JADX INFO: renamed from: H1, reason: merged with bridge method [inline-methods] */
    public final u c(S s10) {
        if (s10 == null) {
            F1(3);
            throw null;
        }
        if (!s10.f34843a.e()) {
            AbstractC2037w abstractC2037wI = g() instanceof InterfaceC1964e ? s10.i(getType(), Variance.OUT_VARIANCE) : s10.i(getType(), Variance.INVARIANT);
            if (abstractC2037wI == null) {
                return null;
            }
            if (abstractC2037wI != getType()) {
                return new u(g(), new e(abstractC2037wI), getAnnotations());
            }
        }
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List N() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        F1(7);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final u R() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final u V() {
        return null;
    }

    @Override // p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1961b a() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public final M b() {
        return M.f34062q1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        switch (this.f37298d) {
            case 0:
                InterfaceC1964e interfaceC1964e = (InterfaceC1964e) this.f37299e;
                if (interfaceC1964e != null) {
                    return interfaceC1964e;
                }
                T0(2);
                throw null;
            default:
                InterfaceC1969j interfaceC1969j = this.f37299e;
                if (interfaceC1969j != null) {
                    return interfaceC1969j;
                }
                U0(8);
                throw null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final AbstractC2037w getReturnType() {
        return getType();
    }

    @Override // Ac.c, Mc.d
    public final AbstractC2037w getType() {
        AbstractC2037w type = G1().getType();
        if (type != null) {
            return type;
        }
        F1(6);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        F1(5);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m c1972m = AbstractC1973n.f34076f;
        if (c1972m != null) {
            return c1972m;
        }
        F1(9);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Collection h() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        F1(8);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final boolean o0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return null;
            default:
                ((StringBuilder) obj).append(getName());
                return m.f33901a;
        }
    }

    @Override // p201pc.AbstractC2180m, Ac.c
    public String toString() {
        switch (this.f37298d) {
            case 0:
                return "class " + ((InterfaceC1964e) this.f37299e).getName() + "::this";
            default:
                return super.toString();
        }
    }

    @Override // p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j a() {
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(InterfaceC1969j interfaceC1969j, Ac.c cVar, g gVar) {
        this(interfaceC1969j, cVar, gVar, j.f34458d);
        if (interfaceC1969j == null) {
            U0(0);
            throw null;
        }
        if (gVar != null) {
        } else {
            U0(2);
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(InterfaceC1969j interfaceC1969j, Ac.c cVar, g gVar, h hVar) {
        super(gVar, hVar);
        if (interfaceC1969j == null) {
            U0(3);
            throw null;
        }
        if (gVar == null) {
            U0(5);
            throw null;
        }
        if (hVar != null) {
            this.f37299e = interfaceC1969j;
            this.f37300f = cVar;
            return;
        }
        U0(6);
        throw null;
    }
}
