package p201pc;

import com.swmansion.rnscreens.Y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.I;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1960a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.storage.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.S;
import p051dc.a;
import p177nc.f;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class G extends Q implements J {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public r f37190A;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f37192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f37193i;
    public final Modality j;
    public C1972m k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Collection f37194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final J f37195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CallableMemberDescriptor$Kind f37196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f37197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f37198p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f37199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f37200r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f37201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f37202t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public u f37203u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public u f37204v;
    public ArrayList w;
    public H x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public I f37205y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public r f37206z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(InterfaceC1969j interfaceC1969j, J j, g gVar, Modality modality, C1972m c1972m, boolean z10, kotlin.reflect.jvm.internal.impl.name.h hVar, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, M m2, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        super(interfaceC1969j, gVar, hVar, null, m2);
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
        if (callableMemberDescriptor$Kind == null) {
            T0(5);
            throw null;
        }
        if (m2 == null) {
            T0(6);
            throw null;
        }
        this.f37191g = z10;
        this.f37194l = null;
        this.f37202t = Collections.EMPTY_LIST;
        this.j = modality;
        this.k = c1972m;
        this.f37195m = j == null ? this : j;
        this.f37196n = callableMemberDescriptor$Kind;
        this.f37197o = z11;
        this.f37198p = z12;
        this.f37199q = z13;
        this.f37200r = z14;
        this.f37201s = z15;
    }

    public static G H1(InterfaceC1969j interfaceC1969j, Modality modality, C1972m c1972m, boolean z10, kotlin.reflect.jvm.internal.impl.name.h hVar, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, M m2) {
        if (interfaceC1969j == null) {
            T0(7);
            throw null;
        }
        if (modality == null) {
            T0(9);
            throw null;
        }
        if (c1972m == null) {
            T0(10);
            throw null;
        }
        if (hVar == null) {
            T0(11);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(12);
            throw null;
        }
        if (m2 != null) {
            return new G(interfaceC1969j, null, f.f36174a, modality, c1972m, z10, hVar, callableMemberDescriptor$Kind, m2, false, false, false, false, false);
        }
        T0(13);
        throw null;
    }

    public static InterfaceC1977s J1(S s10, I i3) {
        if (i3 == null) {
            T0(31);
            throw null;
        }
        InterfaceC1977s interfaceC1977s = ((F) i3).f37189m;
        if (interfaceC1977s != null) {
            return interfaceC1977s.c(s10);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    public static /* synthetic */ void T0(int i3) {
        String str;
        int i10;
        if (i3 != 28 && i3 != 38 && i3 != 39 && i3 != 41 && i3 != 42) {
            switch (i3) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 28 && i3 != 38 && i3 != 39 && i3 != 41 && i3 != 42) {
            switch (i3) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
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
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case 29:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case 31:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i3 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i3 == 38) {
            objArr[1] = "getOriginal";
        } else if (i3 == 39) {
            objArr[1] = "getKind";
        } else if (i3 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i3 != 42) {
            switch (i3) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i3) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case 29:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case 31:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 28 && i3 != 38 && i3 != 39 && i3 != 41 && i3 != 42) {
            switch (i3) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final r C0() {
        return this.f37206z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List D0() {
        List list = this.f37202t;
        if (list != null) {
            return list;
        }
        T0(22);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final boolean E0() {
        return this.f37197o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    /* JADX INFO: renamed from: G1, reason: merged with bridge method [inline-methods] */
    public final G h0(InterfaceC1969j interfaceC1969j, Modality modality, C1972m c1972m, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        com.google.android.exoplayer2.M m2 = new com.google.android.exoplayer2.M(this);
        if (interfaceC1969j == null) {
            com.google.android.exoplayer2.M.a(0);
            throw null;
        }
        m2.f20665b = interfaceC1969j;
        m2.f20667e = null;
        m2.c = modality;
        if (c1972m == null) {
            com.google.android.exoplayer2.M.a(8);
            throw null;
        }
        m2.f20666d = c1972m;
        if (callableMemberDescriptor$Kind == null) {
            com.google.android.exoplayer2.M.a(10);
            throw null;
        }
        m2.f20668f = callableMemberDescriptor$Kind;
        m2.f20664a = false;
        G gC = m2.c();
        if (gC != null) {
            return gC;
        }
        T0(42);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final boolean H() {
        return this.f37201s;
    }

    public G I1(InterfaceC1969j interfaceC1969j, Modality modality, C1972m c1972m, J j, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, kotlin.reflect.jvm.internal.impl.name.h hVar) {
        if (interfaceC1969j == null) {
            T0(32);
            throw null;
        }
        if (modality == null) {
            T0(33);
            throw null;
        }
        if (c1972m == null) {
            T0(34);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            T0(35);
            throw null;
        }
        if (hVar == null) {
            T0(36);
            throw null;
        }
        return new G(interfaceC1969j, j, getAnnotations(), modality, c1972m, this.f37191g, hVar, callableMemberDescriptor$Kind, M.f34062q1, this.f37197o, isConst(), this.f37199q, isExternal(), this.f37201s);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final void J0(Collection collection) {
        if (collection != null) {
            this.f37194l = collection;
        } else {
            T0(40);
            throw null;
        }
    }

    public final void K1(H h10, I i3, r rVar, r rVar2) {
        this.x = h10;
        this.f37205y = i3;
        this.f37206z = rVar;
        this.f37190A = rVar2;
    }

    public final void L1(h hVar, a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "compileTimeInitializerFactory", "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl", "setCompileTimeInitializer"));
        }
        this.f37193i = aVar;
        if (hVar == null) {
            hVar = (h) aVar.invoke();
        }
        this.f37192h = hVar;
    }

    public final void N1(AbstractC2037w abstractC2037w, List list, u uVar, u uVar2, List list2) {
        if (abstractC2037w == null) {
            T0(17);
            throw null;
        }
        if (list == null) {
            T0(18);
            throw null;
        }
        if (list2 == null) {
            T0(19);
            throw null;
        }
        this.f37223f = abstractC2037w;
        this.w = new ArrayList(list);
        this.f37204v = uVar2;
        this.f37203u = uVar;
        this.f37202t = list2;
    }

    @Override // p201pc.Q, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final u R() {
        return this.f37203u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final boolean U() {
        return this.f37191g;
    }

    @Override // p201pc.Q, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final u V() {
        return this.f37204v;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final r W() {
        return this.f37190A;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final H getGetter() {
        return this.x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final CallableMemberDescriptor$Kind getKind() {
        CallableMemberDescriptor$Kind callableMemberDescriptor$Kind = this.f37196n;
        if (callableMemberDescriptor$Kind != null) {
            return callableMemberDescriptor$Kind;
        }
        T0(39);
        throw null;
    }

    @Override // p201pc.Q, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final AbstractC2037w getReturnType() {
        AbstractC2037w type = getType();
        if (type != null) {
            return type;
        }
        T0(23);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final I getSetter() {
        return this.f37205y;
    }

    @Override // p201pc.Q, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List getTypeParameters() {
        ArrayList arrayList = this.w;
        if (arrayList != null) {
            return arrayList;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m c1972m = this.k;
        if (c1972m != null) {
            return c1972m;
        }
        T0(25);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Collection h() {
        Collection collection = this.f37194l;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection != null) {
            return collection;
        }
        T0(41);
        throw null;
    }

    public boolean isConst() {
        return this.f37198p;
    }

    public boolean isExternal() {
        return this.f37200r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final Modality o() {
        Modality modality = this.j;
        if (modality != null) {
            return modality;
        }
        T0(24);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        return y6.s(this, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean r0() {
        return this.f37199q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final kotlin.reflect.jvm.internal.impl.resolve.constants.g u0() {
        h hVar = this.f37192h;
        if (hVar != null) {
            return (kotlin.reflect.jvm.internal.impl.resolve.constants.g) hVar.invoke();
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final ArrayList v() {
        ArrayList arrayList = new ArrayList(2);
        H h10 = this.x;
        if (h10 != null) {
            arrayList.add(h10);
        }
        I i3 = this.f37205y;
        if (i3 != null) {
            arrayList.add(i3);
        }
        return arrayList;
    }

    public Object z0(InterfaceC1960a interfaceC1960a) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.O
    public final J c(S s10) {
        if (s10 == null) {
            T0(27);
            throw null;
        }
        if (s10.f34843a.e()) {
            return this;
        }
        com.google.android.exoplayer2.M m2 = new com.google.android.exoplayer2.M(this);
        P pF = s10.f();
        if (pF == null) {
            com.google.android.exoplayer2.M.a(15);
            throw null;
        }
        m2.f20669g = pF;
        m2.f20667e = a();
        return m2.c();
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final J a() {
        J j = this.f37195m;
        J jA = j == this ? this : j.a();
        if (jA != null) {
            return jA;
        }
        T0(38);
        throw null;
    }

    public void M1(AbstractC2037w abstractC2037w) {
    }
}
