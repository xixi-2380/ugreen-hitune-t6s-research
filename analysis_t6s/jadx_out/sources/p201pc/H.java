package p201pc;

import com.swmansion.rnscreens.Y;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.I;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class H extends F implements I {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AbstractC2037w f37207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final H f37208o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(J j, g gVar, Modality modality, C1972m c1972m, boolean z10, boolean z11, boolean z12, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, H h10, M m2) {
        super(modality, c1972m, j, gVar, h.g("<get-" + j.getName() + ">"), z10, z11, z12, callableMemberDescriptor$Kind, m2);
        if (gVar == null) {
            T0(1);
            throw null;
        }
        if (modality == null) {
            T0(2);
            throw null;
        }
        if (c1972m == null) {
            T0(3);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(4);
            throw null;
        }
        if (m2 == null) {
            T0(5);
            throw null;
        }
        this.f37208o = h10 != null ? h10 : this;
    }

    public static /* synthetic */ void T0(int i3) {
        String str = (i3 == 6 || i3 == 7 || i3 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 6 || i3 == 7 || i3 == 8) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i3 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i3 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i3 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i3 != 6 && i3 != 7 && i3 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 6 && i3 != 7 && i3 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: I1, reason: merged with bridge method [inline-methods] */
    public final H a() {
        H h10 = this.f37208o;
        if (h10 != null) {
            return h10;
        }
        T0(8);
        throw null;
    }

    public final void J1(AbstractC2037w abstractC2037w) {
        if (abstractC2037w == null) {
            abstractC2037w = G1().getType();
        }
        this.f37207n = abstractC2037w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List N() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        T0(7);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final AbstractC2037w getReturnType() {
        return this.f37207n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Collection h() {
        return H1(true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return y6.o(this, obj);
            default:
                y6.r(this, (StringBuilder) obj, "getter");
                return m.f33901a;
        }
    }
}
