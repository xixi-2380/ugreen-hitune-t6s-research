package p201pc;

import com.swmansion.rnscreens.Y;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.name.j;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class I extends F implements kotlin.reflect.jvm.internal.impl.descriptors.I {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public U f37209n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I f37210o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(J j, g gVar, Modality modality, C1972m c1972m, boolean z10, boolean z11, boolean z12, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, I i3, M m2) {
        super(modality, c1972m, j, gVar, h.g("<set-" + j.getName() + ">"), z10, z11, z12, callableMemberDescriptor$Kind, m2);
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
        this.f37210o = i3 != null ? i3 : this;
    }

    public static P I1(I i3, AbstractC2037w abstractC2037w, g gVar) {
        if (abstractC2037w == null) {
            T0(8);
            throw null;
        }
        if (gVar != null) {
            return new P(i3, null, 0, gVar, j.f34461g, abstractC2037w, false, false, false, null, M.f34062q1);
        }
        T0(9);
        throw null;
    }

    public static /* synthetic */ void T0(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 10:
            case 11:
            case 12:
            case 13:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i3) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i3) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: J1, reason: merged with bridge method [inline-methods] */
    public final I a() {
        I i3 = this.f37210o;
        if (i3 != null) {
            return i3;
        }
        T0(13);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List N() {
        U u3 = this.f37209n;
        if (u3 == null) {
            throw new IllegalStateException();
        }
        List listSingletonList = Collections.singletonList(u3);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        T0(11);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final AbstractC2037w getReturnType() {
        return c.e(this).v();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Collection h() {
        return H1(false);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return y6.o(this, obj);
            default:
                y6.r(this, (StringBuilder) obj, "setter");
                return m.f33901a;
        }
    }
}
