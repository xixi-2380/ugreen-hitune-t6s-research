package Oc;

import com.swmansion.rnscreens.Y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1960a;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import p201pc.G;
import p201pc.H;
import p201pc.I;
import p201pc.r;
import p201pc.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G f3925a;

    public e() {
        i iVar = i.f3935a;
        G gH1 = G.H1(i.c, Modality.OPEN, AbstractC1973n.f34075e, true, kotlin.reflect.jvm.internal.impl.name.h.g(ErrorEntity.ERROR_PROPERTY.getDebugText()), CallableMemberDescriptor$Kind.DECLARATION, M.f34062q1);
        g gVar = i.f3938e;
        EmptyList emptyList = EmptyList.INSTANCE;
        gH1.N1(gVar, emptyList, null, null, emptyList);
        this.f3925a = gH1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final r C0() {
        return this.f3925a.f37206z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List D0() {
        List listD0 = this.f3925a.D0();
        kotlin.jvm.internal.h.f(listD0, "getContextReceiverParameters(...)");
        return listD0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final boolean E0() {
        return this.f3925a.f37197o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final boolean H() {
        return this.f3925a.f37201s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final void J0(Collection collection) {
        this.f3925a.f37194l = collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List N() {
        this.f3925a.N();
        List list = Collections.EMPTY_LIST;
        kotlin.jvm.internal.h.f(list, "getValueParameters(...)");
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final u R() {
        return this.f3925a.f37203u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final boolean U() {
        return this.f3925a.f37191g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final u V() {
        return this.f3925a.f37204v;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final r W() {
        return this.f3925a.f37190A;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final J a() {
        J jA = this.f3925a.a();
        kotlin.jvm.internal.h.f(jA, "getOriginal(...)");
        return jA;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public final M b() {
        M mB = this.f3925a.b();
        kotlin.jvm.internal.h.f(mB, "getSource(...)");
        return mB;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.O
    public final J c(S substitutor) {
        kotlin.jvm.internal.h.g(substitutor, "substitutor");
        return this.f3925a.c(substitutor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        this.f3925a.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        InterfaceC1969j interfaceC1969jG = this.f3925a.g();
        kotlin.jvm.internal.h.f(interfaceC1969jG, "getContainingDeclaration(...)");
        return interfaceC1969jG;
    }

    @Override // p177nc.a
    public final p177nc.g getAnnotations() {
        p177nc.g annotations = this.f3925a.getAnnotations();
        kotlin.jvm.internal.h.f(annotations, "<get-annotations>(...)");
        return annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final H getGetter() {
        return this.f3925a.x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final CallableMemberDescriptor$Kind getKind() {
        CallableMemberDescriptor$Kind kind = this.f3925a.getKind();
        kotlin.jvm.internal.h.f(kind, "getKind(...)");
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final kotlin.reflect.jvm.internal.impl.name.h getName() {
        kotlin.reflect.jvm.internal.impl.name.h name = this.f3925a.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final AbstractC2037w getReturnType() {
        return this.f3925a.getReturnType();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final I getSetter() {
        return this.f3925a.f37205y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.T
    public final AbstractC2037w getType() {
        AbstractC2037w type = this.f3925a.getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final List getTypeParameters() {
        return this.f3925a.getTypeParameters();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m visibility = this.f3925a.getVisibility();
        kotlin.jvm.internal.h.f(visibility, "getVisibility(...)");
        return visibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Collection h() {
        Collection collectionH = this.f3925a.h();
        kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
        return collectionH;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c
    public final InterfaceC1962c h0(InterfaceC1964e interfaceC1964e, Modality modality, C1972m c1972m, CallableMemberDescriptor$Kind callableMemberDescriptor$Kind) {
        return this.f3925a.h0(interfaceC1964e, modality, c1972m, callableMemberDescriptor$Kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final boolean isConst() {
        return this.f3925a.isConst();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return this.f3925a.isExternal();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final Modality o() {
        Modality modalityO = this.f3925a.o();
        kotlin.jvm.internal.h.f(modalityO, "getModality(...)");
        return modalityO;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final boolean o0() {
        this.f3925a.getClass();
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        G g3 = this.f3925a;
        g3.getClass();
        return y6.s(g3, obj);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean r0() {
        return this.f3925a.f37199q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final kotlin.reflect.jvm.internal.impl.resolve.constants.g u0() {
        return this.f3925a.u0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.J
    public final ArrayList v() {
        return this.f3925a.v();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Object z0(InterfaceC1960a interfaceC1960a) {
        this.f3925a.getClass();
        return null;
    }
}
