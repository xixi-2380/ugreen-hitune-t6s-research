package p201pc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.I;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1960a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.S;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class F extends AbstractC2181n implements I {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Modality f37186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J f37187i;
    public final boolean j;
    public final CallableMemberDescriptor$Kind k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C1972m f37188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public InterfaceC1977s f37189m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(Modality modality, C1972m c1972m, J j, g gVar, h hVar, boolean z10, boolean z11, boolean z12, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, M m2) {
        super(j.g(), gVar, hVar, m2);
        if (modality == null) {
            T0(0);
            throw null;
        }
        if (c1972m == null) {
            T0(1);
            throw null;
        }
        if (gVar == null) {
            T0(3);
            throw null;
        }
        if (m2 == null) {
            T0(5);
            throw null;
        }
        this.f37189m = null;
        this.f37186h = modality;
        this.f37188l = c1972m;
        this.f37187i = j;
        this.f37184f = z10;
        this.f37185g = z11;
        this.j = z12;
        this.k = callableMemberDescriptor$Kind;
    }

    public static /* synthetic */ void T0(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i10 = 2;
                break;
            case 7:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i3) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i3) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List D0() {
        List listD0 = G1().D0();
        if (listD0 != null) {
            return listD0;
        }
        T0(14);
        throw null;
    }

    public final J G1() {
        J j = this.f37187i;
        if (j != null) {
            return j;
        }
        T0(13);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean H0() {
        return false;
    }

    public final ArrayList H1(boolean z10) {
        ArrayList arrayList = new ArrayList(0);
        for (J j : G1().h()) {
            InterfaceC1971l getter = z10 ? j.getGetter() : j.getSetter();
            if (getter != null) {
                arrayList.add(getter);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean I() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final void J0(Collection collection) {
        if (collection != null) {
            return;
        }
        T0(16);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean K0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final u R() {
        return G1().R();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final u V() {
        return G1().V();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s, kotlin.reflect.jvm.internal.impl.descriptors.O
    public final InterfaceC1977s c(S s10) {
        if (s10 != null) {
            return this;
        }
        T0(7);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final CallableMemberDescriptor$Kind getKind() {
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = this.k;
        if (callableMemberDescriptor$Kind != null) {
            return callableMemberDescriptor$Kind;
        }
        T0(6);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        T0(9);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m c1972m = this.f37188l;
        if (c1972m != null) {
            return c1972m;
        }
        T0(11);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final InterfaceC1962c h0(InterfaceC1964e interfaceC1964e, Modality modality, C1972m c1972m, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return this.f37185g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean isInfix() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean isInline() {
        return this.j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean isOperator() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final boolean isSuspend() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final Modality o() {
        Modality modality = this.f37186h;
        if (modality != null) {
            return modality;
        }
        T0(10);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final boolean o0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean r0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s
    public final InterfaceC1977s y0() {
        return this.f37189m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Object z0(InterfaceC1960a interfaceC1960a) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.O
    public final /* bridge */ /* synthetic */ InterfaceC1970k c(S s10) {
        c(s10);
        return this;
    }
}
