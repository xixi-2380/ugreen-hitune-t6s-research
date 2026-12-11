package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import Gc.p;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1960a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.load.java.v;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p152lc.i;
import p152lc.q;
import p201pc.G;
import p201pc.H;
import p201pc.I;
import p307zc.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class f extends G implements a {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f34166B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Pair f34167C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(InterfaceC1969j interfaceC1969j, p177nc.g gVar, Modality modality, C1972m c1972m, boolean z10, h hVar, M m2, J j, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, boolean z11, Pair pair) {
        super(interfaceC1969j, j, gVar, modality, c1972m, z10, hVar, callableMemberDescriptor$Kind, m2, false, false, false, false, false);
        if (interfaceC1969j == null) {
            T0(0);
            throw null;
        }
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
        if (hVar == null) {
            T0(4);
            throw null;
        }
        if (m2 == null) {
            T0(5);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(6);
            throw null;
        }
        this.f34166B = z11;
        this.f34167C = pair;
    }

    public static f O1(InterfaceC1969j interfaceC1969j, p266vc.c cVar, Modality modality, C1972m c1972m, boolean z10, h hVar, p224rc.f fVar, boolean z11) {
        if (interfaceC1969j == null) {
            T0(7);
            throw null;
        }
        if (modality == null) {
            T0(9);
            throw null;
        }
        if (hVar != null) {
            return new f(interfaceC1969j, cVar, modality, c1972m, z10, hVar, fVar, null, CallableMemberDescriptor$Kind.DECLARATION, z11, null);
        }
        T0(11);
        throw null;
    }

    public static /* synthetic */ void T0(int i3) {
        String str = i3 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i3 != 21 ? 3 : 2];
        switch (i3) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i3 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i3) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    public final a A0(AbstractC2037w abstractC2037w, ArrayList arrayList, AbstractC2037w abstractC2037w2, Pair pair) {
        AbstractC2037w abstractC2037w3;
        H h10;
        I i3;
        J jA = a() == this ? null : a();
        f fVar = new f(g(), getAnnotations(), o(), getVisibility(), this.f37191g, getName(), b(), jA, getKind(), this.f34166B, pair);
        H h11 = this.x;
        if (h11 != null) {
            H h12 = new H(fVar, h11.getAnnotations(), h11.o(), h11.getVisibility(), h11.f37184f, h11.f37185g, h11.j, getKind(), jA == null ? null : jA.getGetter(), h11.b());
            h12.f37189m = h11.f37189m;
            abstractC2037w3 = abstractC2037w2;
            h12.f37207n = abstractC2037w3;
            h10 = h12;
        } else {
            abstractC2037w3 = abstractC2037w2;
            h10 = null;
        }
        I i10 = this.f37205y;
        if (i10 != null) {
            I i11 = i10;
            i3 = new I(fVar, i10.getAnnotations(), i11.o(), i11.getVisibility(), i11.f37184f, i11.f37185g, i11.j, getKind(), jA == null ? null : jA.getSetter(), i10.b());
            i3.f37189m = i3.f37189m;
            U u3 = (U) i10.N().get(0);
            if (u3 == null) {
                I.T0(6);
                throw null;
            }
            i3.f37209n = u3;
        } else {
            i3 = null;
        }
        fVar.K1(h10, i3, this.f37206z, this.f37190A);
        p051dc.a aVar = this.f37193i;
        if (aVar != null) {
            fVar.L1(this.f37192h, aVar);
        }
        fVar.J0(h());
        fVar.N1(abstractC2037w3, getTypeParameters(), this.f37203u, abstractC2037w != null ? p.k(this, abstractC2037w, p177nc.f.f36174a) : null, EmptyList.INSTANCE);
        return fVar;
    }

    @Override // p201pc.G
    public final G I1(InterfaceC1969j interfaceC1969j, Modality modality, C1972m c1972m, J j, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, h hVar) {
        if (interfaceC1969j == null) {
            T0(13);
            throw null;
        }
        if (modality == null) {
            T0(14);
            throw null;
        }
        if (c1972m == null) {
            T0(15);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(16);
            throw null;
        }
        if (hVar == null) {
            T0(17);
            throw null;
        }
        return new f(interfaceC1969j, getAnnotations(), modality, c1972m, this.f37191g, hVar, M.f34062q1, j, callableMemberDescriptor$Kind, this.f34166B, this.f34167C);
    }

    @Override // p201pc.G, kotlin.reflect.jvm.internal.impl.descriptors.V
    public final boolean isConst() {
        AbstractC2037w type = getType();
        if (!this.f34166B) {
            return false;
        }
        kotlin.jvm.internal.h.g(type, "type");
        if (((!i.E(type) && !q.a(type)) || kotlin.reflect.jvm.internal.impl.types.U.e(type)) && !i.F(type)) {
            return false;
        }
        p177nc.h hVar = o.f39638a;
        kotlin.reflect.jvm.internal.impl.name.c ENHANCED_NULLABILITY_ANNOTATION = v.f34311p;
        kotlin.jvm.internal.h.f(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return !kotlin.reflect.jvm.internal.impl.types.checker.h.u(type, ENHANCED_NULLABILITY_ANNOTATION) || i.F(type);
    }

    @Override // p201pc.Q, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final boolean o0() {
        return false;
    }

    @Override // p201pc.G, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Object z0(InterfaceC1960a interfaceC1960a) {
        Pair pair = this.f34167C;
        if (pair == null || !((InterfaceC1960a) pair.getFirst()).equals(interfaceC1960a)) {
            return null;
        }
        return pair.getSecond();
    }

    @Override // p201pc.G
    public final void M1(AbstractC2037w abstractC2037w) {
    }
}
