package p201pc;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.r;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.e;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.P;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P f37258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1969j f37259b;
    public Modality c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1972m f37260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public InterfaceC1977s f37261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CallableMemberDescriptor$Kind f37262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f37263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f37264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f37265i;
    public u j;
    public AbstractC2037w k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f37266l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f37267m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f37268n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f37269o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f37270p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f37271q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List f37272r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public g f37273s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f37274t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final LinkedHashMap f37275u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Boolean f37276v;
    public boolean w;
    public final /* synthetic */ t x;

    public s(t tVar, P p3, InterfaceC1969j interfaceC1969j, Modality modality, C1972m c1972m, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind, List list, List list2, u uVar, AbstractC2037w abstractC2037w) {
        if (p3 == null) {
            a(0);
            throw null;
        }
        if (interfaceC1969j == null) {
            a(1);
            throw null;
        }
        if (modality == null) {
            a(2);
            throw null;
        }
        if (c1972m == null) {
            a(3);
            throw null;
        }
        if (callableMemberDescriptor$Kind == null) {
            a(4);
            throw null;
        }
        if (list == null) {
            a(5);
            throw null;
        }
        if (list2 == null) {
            a(6);
            throw null;
        }
        if (abstractC2037w == null) {
            a(7);
            throw null;
        }
        this.x = tVar;
        this.f37261e = null;
        this.j = tVar.k;
        this.f37267m = true;
        this.f37268n = false;
        this.f37269o = false;
        this.f37270p = false;
        this.f37271q = tVar.f37293t;
        this.f37272r = null;
        this.f37273s = null;
        this.f37274t = tVar.f37294u;
        this.f37275u = new LinkedHashMap();
        this.f37276v = null;
        this.w = false;
        this.f37258a = p3;
        this.f37259b = interfaceC1969j;
        this.c = modality;
        this.f37260d = c1972m;
        this.f37262f = callableMemberDescriptor$Kind;
        this.f37263g = list;
        this.f37264h = list2;
        this.f37265i = uVar;
        this.k = abstractC2037w;
        this.f37266l = null;
    }

    public static /* synthetic */ void a(int i3) {
        String str;
        int i10;
        switch (i3) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                i10 = 2;
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i3) {
            case 1:
                objArr[0] = "newOwner";
                break;
            case 2:
                objArr[0] = "newModality";
                break;
            case 3:
                objArr[0] = "newVisibility";
                break;
            case 4:
            case 14:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "newValueParameterDescriptors";
                break;
            case 6:
                objArr[0] = "newContextReceiverParameters";
                break;
            case 7:
                objArr[0] = "newReturnType";
                break;
            case 8:
                objArr[0] = "owner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 10:
                objArr[0] = "modality";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 17:
                objArr[0] = "name";
                break;
            case 19:
            case 21:
                objArr[0] = "parameters";
                break;
            case 23:
                objArr[0] = "type";
                break;
            case 25:
                objArr[0] = "contextReceiverParameters";
                break;
            case 35:
                objArr[0] = "additionalAnnotations";
                break;
            case 37:
            default:
                objArr[0] = "substitution";
                break;
            case 39:
                objArr[0] = "userDataKey";
                break;
        }
        switch (i3) {
            case 9:
                objArr[1] = "setOwner";
                break;
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            case 11:
                objArr[1] = "setModality";
                break;
            case 13:
                objArr[1] = "setVisibility";
                break;
            case 15:
                objArr[1] = "setKind";
                break;
            case 16:
                objArr[1] = "setCopyOverrides";
                break;
            case 18:
                objArr[1] = "setName";
                break;
            case 20:
                objArr[1] = "setValueParameters";
                break;
            case 22:
                objArr[1] = "setTypeParameters";
                break;
            case 24:
                objArr[1] = "setReturnType";
                break;
            case 26:
                objArr[1] = "setContextReceiverParameters";
                break;
            case 27:
                objArr[1] = "setExtensionReceiverParameter";
                break;
            case 28:
                objArr[1] = "setDispatchReceiverParameter";
                break;
            case 29:
                objArr[1] = "setOriginal";
                break;
            case 30:
                objArr[1] = "setSignatureChange";
                break;
            case 31:
                objArr[1] = "setPreserveSourceElement";
                break;
            case 32:
                objArr[1] = "setDropOriginalInContainingParts";
                break;
            case 33:
                objArr[1] = "setHiddenToOvercomeSignatureClash";
                break;
            case 34:
                objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            case 36:
                objArr[1] = "setAdditionalAnnotations";
                break;
            case 38:
                objArr[1] = "setSubstitution";
                break;
            case 40:
                objArr[1] = "putUserData";
                break;
            case 41:
                objArr[1] = "getSubstitution";
                break;
            case 42:
                objArr[1] = "setJustForTypeSubstitution";
                break;
        }
        switch (i3) {
            case 8:
                objArr[2] = "setOwner";
                break;
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                break;
            case 10:
                objArr[2] = "setModality";
                break;
            case 12:
                objArr[2] = "setVisibility";
                break;
            case 14:
                objArr[2] = "setKind";
                break;
            case 17:
                objArr[2] = "setName";
                break;
            case 19:
                objArr[2] = "setValueParameters";
                break;
            case 21:
                objArr[2] = "setTypeParameters";
                break;
            case 23:
                objArr[2] = "setReturnType";
                break;
            case 25:
                objArr[2] = "setContextReceiverParameters";
                break;
            case 35:
                objArr[2] = "setAdditionalAnnotations";
                break;
            case 37:
                objArr[2] = "setSubstitution";
                break;
            case 39:
                objArr[2] = "putUserData";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 9:
            case 11:
            case 13:
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 36:
            case 38:
            case 40:
            case 41:
            case 42:
                throw new IllegalStateException(str2);
            case 10:
            case 12:
            case 14:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 35:
            case 37:
            case 39:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r D(InterfaceC1969j interfaceC1969j) {
        if (interfaceC1969j != null) {
            this.f37259b = interfaceC1969j;
            return this;
        }
        a(8);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r E(u uVar) {
        this.j = uVar;
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r G(CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        if (callableMemberDescriptor$Kind != null) {
            this.f37262f = callableMemberDescriptor$Kind;
            return this;
        }
        a(14);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r H() {
        this.f37268n = true;
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final InterfaceC1977s build() {
        return this.x.J1(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r c(EmptyList emptyList) {
        if (emptyList != null) {
            this.f37272r = emptyList;
            return this;
        }
        a(21);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r f(List list) {
        if (list != null) {
            this.f37263g = list;
            return this;
        }
        a(19);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r i(g gVar) {
        if (gVar != null) {
            this.f37273s = gVar;
            return this;
        }
        a(35);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r m() {
        this.f37274t = true;
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r o() {
        this.f37267m = false;
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r q(C1972m c1972m) {
        if (c1972m != null) {
            this.f37260d = c1972m;
            return this;
        }
        a(12);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r r() {
        this.f37271q = true;
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r s(h hVar) {
        if (hVar != null) {
            this.f37266l = hVar;
            return this;
        }
        a(17);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r u(Modality modality) {
        if (modality != null) {
            this.c = modality;
            return this;
        }
        a(10);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r v() {
        this.f37269o = true;
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r y(AbstractC2037w abstractC2037w) {
        if (abstractC2037w != null) {
            this.k = abstractC2037w;
            return this;
        }
        a(23);
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.r
    public final r z() {
        this.f37275u.put(e.f34163H, Boolean.TRUE);
        return this;
    }
}
