package kotlin.reflect.jvm.internal.impl.renderer;

import androidx.compose.foundation.text.o;
import com.swmansion.rnscreens.Y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1976q;
import kotlin.reflect.jvm.internal.impl.descriptors.B;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1964e;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.V;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C2009a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.t;
import kotlin.reflect.jvm.internal.impl.resolve.constants.u;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.C2016a;
import kotlin.reflect.jvm.internal.impl.types.C2028m;
import kotlin.reflect.jvm.internal.impl.types.C2036v;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.y;
import kotlin.text.q;
import kotlin.text.x;
import p201pc.AbstractC2180m;
import p201pc.C2176i;
import p201pc.H;
import p201pc.I;
import p201pc.r;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements k {
    public static final i c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f34573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f34574e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f34575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lazy f34576b = kotlin.d.b(new Hc.d(this, 15));

    static {
        p058e3.a.I(c.f34553b);
        p058e3.a.I(c.f34554d);
        p058e3.a.I(c.f34555e);
        p058e3.a.I(c.f34556f);
        p058e3.a.I(c.f34557g);
        p058e3.a.I(c.f34558h);
        c = p058e3.a.I(c.f34559i);
        p058e3.a.I(c.j);
        f34573d = p058e3.a.I(c.k);
        f34574e = p058e3.a.I(c.f34560l);
        p058e3.a.I(c.c);
    }

    public i(l lVar) {
        this.f34575a = lVar;
    }

    public static void W(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    public static boolean i0(AbstractC2037w abstractC2037w) {
        if (!com.bumptech.glide.c.x(abstractC2037w)) {
            return false;
        }
        List listP = abstractC2037w.p();
        if (listP != null && listP.isEmpty()) {
            return true;
        }
        Iterator it = listP.iterator();
        while (it.hasNext()) {
            if (((N) it.next()).c()) {
                return false;
            }
        }
        return true;
    }

    public static final void n(i iVar, J j, StringBuilder sb2) {
        boolean zQ = iVar.q();
        l lVar = iVar.f34575a;
        if (!zQ) {
            N7.a aVar = lVar.f34606g;
            y[] yVarArr = l.f34577Y;
            if (!((Boolean) aVar.getValue(lVar, yVarArr[5])).booleanValue()) {
                List listD0 = j.D0();
                kotlin.jvm.internal.h.f(listD0, "getContextReceiverParameters(...)");
                iVar.B(listD0, sb2);
                if (iVar.p().contains(DescriptorRendererModifier.ANNOTATIONS)) {
                    iVar.x(sb2, j, null);
                    r rVarC0 = j.C0();
                    if (rVarC0 != null) {
                        iVar.x(sb2, rVarC0, AnnotationUseSiteTarget.FIELD);
                    }
                    r rVarW = j.W();
                    if (rVarW != null) {
                        iVar.x(sb2, rVarW, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
                    }
                    if (((PropertyAccessorRenderingPolicy) lVar.f34585H.getValue(lVar, yVarArr[32])) == PropertyAccessorRenderingPolicy.NONE) {
                        H getter = j.getGetter();
                        if (getter != null) {
                            iVar.x(sb2, getter, AnnotationUseSiteTarget.PROPERTY_GETTER);
                        }
                        I setter = j.getSetter();
                        if (setter != null) {
                            iVar.x(sb2, setter, AnnotationUseSiteTarget.PROPERTY_SETTER);
                            List listN = setter.N();
                            kotlin.jvm.internal.h.f(listN, "getValueParameters(...)");
                            U u3 = (U) s.T0(listN);
                            kotlin.jvm.internal.h.d(u3);
                            iVar.x(sb2, u3, AnnotationUseSiteTarget.SETTER_PARAMETER);
                        }
                    }
                }
                C1972m visibility = j.getVisibility();
                kotlin.jvm.internal.h.f(visibility, "getVisibility(...)");
                iVar.g0(visibility, sb2);
                iVar.M(sb2, iVar.p().contains(DescriptorRendererModifier.CONST) && j.isConst(), "const");
                iVar.J(j, sb2);
                iVar.L(sb2, j);
                iVar.R(sb2, j);
                iVar.M(sb2, iVar.p().contains(DescriptorRendererModifier.LATEINIT) && j.E0(), "lateinit");
                iVar.I(sb2, j);
            }
            iVar.d0(j, sb2, false);
            List typeParameters = j.getTypeParameters();
            kotlin.jvm.internal.h.f(typeParameters, "getTypeParameters(...)");
            iVar.c0(sb2, typeParameters, true);
            iVar.U(sb2, j);
        }
        iVar.O(j, sb2, true);
        sb2.append(": ");
        AbstractC2037w type = j.getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        sb2.append(iVar.X(type));
        iVar.V(sb2, j);
        iVar.G(j, sb2);
        List typeParameters2 = j.getTypeParameters();
        kotlin.jvm.internal.h.f(typeParameters2, "getTypeParameters(...)");
        iVar.h0(typeParameters2, sb2);
    }

    public static Modality u(InterfaceC1979u interfaceC1979u) {
        if (interfaceC1979u instanceof InterfaceC1964e) {
            return ((InterfaceC1964e) interfaceC1979u).getKind() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        InterfaceC1969j interfaceC1969jG = interfaceC1979u.g();
        InterfaceC1964e interfaceC1964e = interfaceC1969jG instanceof InterfaceC1964e ? (InterfaceC1964e) interfaceC1969jG : null;
        if (interfaceC1964e == null) {
            return Modality.FINAL;
        }
        if (!(interfaceC1979u instanceof InterfaceC1962c)) {
            return Modality.FINAL;
        }
        InterfaceC1962c interfaceC1962c = (InterfaceC1962c) interfaceC1979u;
        Collection collectionH = interfaceC1962c.h();
        kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
        if (!collectionH.isEmpty() && interfaceC1964e.o() != Modality.FINAL) {
            return Modality.OPEN;
        }
        if (interfaceC1964e.getKind() != ClassKind.INTERFACE || kotlin.jvm.internal.h.b(interfaceC1962c.getVisibility(), AbstractC1973n.f34072a)) {
            return Modality.FINAL;
        }
        Modality modalityO = interfaceC1962c.o();
        Modality modality = Modality.ABSTRACT;
        return modalityO == modality ? modality : Modality.OPEN;
    }

    public final String A(kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar) {
        l lVar = this.f34575a;
        Function1 function1 = (Function1) lVar.f34619v.getValue(lVar, l.f34577Y[20]);
        if (function1 != null) {
            return (String) function1.invoke(gVar);
        }
        if (gVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.b) {
            Iterable iterable = (Iterable) ((kotlin.reflect.jvm.internal.impl.resolve.constants.b) gVar).f34629a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strA = A((kotlin.reflect.jvm.internal.impl.resolve.constants.g) it.next());
                if (strA != null) {
                    arrayList.add(strA);
                }
            }
            return s.I0(arrayList, ", ", "{", "}", null, 56);
        }
        if (gVar instanceof C2009a) {
            return q.T0(w((p177nc.b) ((C2009a) gVar).f34629a, null), "@");
        }
        if (!(gVar instanceof u)) {
            return gVar.toString();
        }
        t tVar = (t) ((u) gVar).f34629a;
        if (tVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.r) {
            return ((kotlin.reflect.jvm.internal.impl.resolve.constants.r) tVar).f34636a + "::class";
        }
        if (!(tVar instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.s)) {
            throw new NoWhenBranchMatchedException();
        }
        kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar = ((kotlin.reflect.jvm.internal.impl.resolve.constants.s) tVar).f34637a;
        String strB = fVar.f34627a.a().b();
        int i3 = fVar.f34628b;
        for (int i10 = 0; i10 < i3; i10++) {
            strB = D0.c.h('>', "kotlin.Array<", strB);
        }
        return o.m(strB, "::class");
    }

    public final void B(List list, StringBuilder sb2) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int i10 = i3 + 1;
            p201pc.u uVar = (p201pc.u) it.next();
            x(sb2, uVar, AnnotationUseSiteTarget.RECEIVER);
            sb2.append(F(uVar.getType()));
            if (i3 == kotlin.collections.t.a0(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i3 = i10;
        }
    }

    public final void C(StringBuilder sb2, A a2) {
        x(sb2, a2, null);
        if (AbstractC2018c.j(a2)) {
            boolean z10 = a2 instanceof Oc.g;
            l lVar = this.f34575a;
            if (z10 && ((Oc.g) a2).f3928d.isUnresolved() && ((Boolean) lVar.V.getValue(lVar, l.f34577Y[47])).booleanValue()) {
                Oc.i iVar = Oc.i.f3935a;
                if (z10) {
                    ((Oc.g) a2).f3928d.isUnresolved();
                }
                K kS = a2.s();
                kotlin.jvm.internal.h.e(kS, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                sb2.append(D(((Oc.h) kS).f3934b[0]));
            } else {
                if (!z10 || ((Boolean) lVar.f34600X.getValue(lVar, l.f34577Y[49])).booleanValue()) {
                    sb2.append(a2.s().toString());
                } else {
                    sb2.append(((Oc.g) a2).f3932h);
                }
                sb2.append(Y(a2.p()));
            }
        } else {
            K kS2 = a2.s();
            InterfaceC1966g interfaceC1966gA = a2.s().a();
            p082g1.c cVarA = AbstractC1976q.a(a2, interfaceC1966gA instanceof InterfaceC1967h ? (InterfaceC1967h) interfaceC1966gA : null, 0);
            if (cVarA == null) {
                sb2.append(Z(kS2));
                sb2.append(Y(a2.p()));
            } else {
                T(sb2, cVarA);
            }
        }
        if (a2.t()) {
            sb2.append("?");
        }
        if (a2 instanceof C2028m) {
            sb2.append(" & Any");
        }
    }

    public final String D(String str) {
        int i3 = h.f34571a[r().ordinal()];
        if (i3 == 1) {
            return str;
        }
        if (i3 == 2) {
            return o.C("<font color=red><b>", str, "</b></font>");
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String E(String lowerRendered, String upperRendered, p152lc.i iVar) {
        kotlin.jvm.internal.h.g(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.h.g(upperRendered, "upperRendered");
        if (p078fc.b.a0(lowerRendered, upperRendered)) {
            return x.v0(upperRendered, "(", false) ? o.C("(", lowerRendered, ")!") : lowerRendered.concat("!");
        }
        l lVar = this.f34575a;
        N7.a aVar = lVar.f34602b;
        y[] yVarArr = l.f34577Y;
        b bVar = (b) aVar.getValue(lVar, yVarArr[0]);
        InterfaceC1964e interfaceC1964eI = iVar.i(p152lc.n.f35701C);
        if (interfaceC1964eI == null) {
            p152lc.i.a(35);
            throw null;
        }
        String strH1 = q.h1(bVar.a(interfaceC1964eI, this), "Collection");
        String strV = p078fc.b.V(lowerRendered, strH1.concat("Mutable"), upperRendered, strH1, strH1.concat("(Mutable)"));
        if (strV != null) {
            return strV;
        }
        String strV2 = p078fc.b.V(lowerRendered, strH1.concat("MutableMap.MutableEntry"), upperRendered, strH1.concat("Map.Entry"), strH1.concat("(Mutable)Map.(Mutable)Entry"));
        if (strV2 != null) {
            return strV2;
        }
        String strH2 = q.h1(((b) lVar.f34602b.getValue(lVar, yVarArr[0])).a(iVar.j("Array"), this), "Array");
        StringBuilder sbW = o.w(strH2);
        sbW.append(o("Array<"));
        String string = sbW.toString();
        StringBuilder sbW2 = o.w(strH2);
        sbW2.append(o("Array<out "));
        String string2 = sbW2.toString();
        StringBuilder sbW3 = o.w(strH2);
        sbW3.append(o("Array<(out) "));
        String strV3 = p078fc.b.V(lowerRendered, string, upperRendered, string2, sbW3.toString());
        if (strV3 != null) {
            return strV3;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    public final String F(AbstractC2037w abstractC2037w) {
        String strX = X(abstractC2037w);
        return ((!i0(abstractC2037w) || kotlin.reflect.jvm.internal.impl.types.U.e(abstractC2037w)) && !(abstractC2037w instanceof C2028m)) ? strX : D0.c.h(')', "(", strX);
    }

    public final void G(V v3, StringBuilder sb2) {
        kotlin.reflect.jvm.internal.impl.resolve.constants.g gVarU0;
        String strA;
        l lVar = this.f34575a;
        if (!((Boolean) lVar.f34618u.getValue(lVar, l.f34577Y[19])).booleanValue() || (gVarU0 = v3.u0()) == null || (strA = A(gVarU0)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(o(strA));
    }

    public final String H(String str) {
        int i3 = h.f34571a[r().ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            l lVar = this.f34575a;
            if (!((Boolean) lVar.f34599W.getValue(lVar, l.f34577Y[48])).booleanValue()) {
                return o.C("<b>", str, "</b>");
            }
        }
        return str;
    }

    public final void I(StringBuilder sb2, InterfaceC1962c interfaceC1962c) {
        if (p().contains(DescriptorRendererModifier.MEMBER_KIND) && t() && interfaceC1962c.getKind() != CallableMemberDescriptor$Kind.DECLARATION) {
            sb2.append("/*");
            sb2.append(com.bumptech.glide.d.a0(interfaceC1962c.getKind().name()));
            sb2.append("*/ ");
        }
    }

    public final void J(InterfaceC1979u interfaceC1979u, StringBuilder sb2) {
        M(sb2, interfaceC1979u.isExternal(), "external");
        boolean z10 = false;
        M(sb2, p().contains(DescriptorRendererModifier.EXPECT) && interfaceC1979u.r0(), "expect");
        if (p().contains(DescriptorRendererModifier.ACTUAL) && interfaceC1979u.c0()) {
            z10 = true;
        }
        M(sb2, z10, "actual");
    }

    public final void K(Modality modality, StringBuilder sb2, Modality modality2) {
        l lVar = this.f34575a;
        if (((Boolean) lVar.f34613p.getValue(lVar, l.f34577Y[14])).booleanValue() || modality != modality2) {
            M(sb2, p().contains(DescriptorRendererModifier.MODALITY), com.bumptech.glide.d.a0(modality.name()));
        }
    }

    public final void L(StringBuilder sb2, InterfaceC1962c interfaceC1962c) {
        if (Gc.e.s(interfaceC1962c) && interfaceC1962c.o() == Modality.FINAL) {
            return;
        }
        l lVar = this.f34575a;
        if (((OverrideRenderingPolicy) lVar.f34579B.getValue(lVar, l.f34577Y[26])) == OverrideRenderingPolicy.RENDER_OVERRIDE && interfaceC1962c.o() == Modality.OPEN && !interfaceC1962c.h().isEmpty()) {
            return;
        }
        Modality modalityO = interfaceC1962c.o();
        kotlin.jvm.internal.h.f(modalityO, "getModality(...)");
        K(modalityO, sb2, u(interfaceC1962c));
    }

    public final void M(StringBuilder sb2, boolean z10, String str) {
        if (z10) {
            sb2.append(H(str));
            sb2.append(" ");
        }
    }

    public final String N(kotlin.reflect.jvm.internal.impl.name.h hVar, boolean z10) {
        String strO = o(p078fc.b.T(hVar));
        l lVar = this.f34575a;
        return (((Boolean) lVar.f34599W.getValue(lVar, l.f34577Y[48])).booleanValue() && r() == RenderingFormat.HTML && z10) ? o.C("<b>", strO, "</b>") : strO;
    }

    public final void O(InterfaceC1969j interfaceC1969j, StringBuilder sb2, boolean z10) {
        kotlin.reflect.jvm.internal.impl.name.h name = interfaceC1969j.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        sb2.append(N(name, z10));
    }

    public final void P(StringBuilder sb2, AbstractC2037w abstractC2037w) throws IOException {
        W w = abstractC2037w.w();
        C2016a c2016a = w instanceof C2016a ? (C2016a) w : null;
        if (c2016a == null) {
            Q(sb2, abstractC2037w);
            return;
        }
        A a2 = c2016a.c;
        A a10 = c2016a.f34848b;
        l lVar = this.f34575a;
        N7.a aVar = lVar.f34595R;
        y[] yVarArr = l.f34577Y;
        if (((Boolean) aVar.getValue(lVar, yVarArr[42])).booleanValue()) {
            Q(sb2, a10);
            if (((Boolean) lVar.f34596S.getValue(lVar, yVarArr[43])).booleanValue()) {
                RenderingFormat renderingFormatR = r();
                RenderingFormat renderingFormat = RenderingFormat.HTML;
                if (renderingFormatR == renderingFormat) {
                    sb2.append("<font color=\"808080\"><i>");
                }
                sb2.append(" /* ");
                sb2.append("from: ");
                Q(sb2, a2);
                sb2.append(" */");
                if (r() == renderingFormat) {
                    sb2.append("</i></font>");
                    return;
                }
                return;
            }
            return;
        }
        Q(sb2, a2);
        if (((Boolean) lVar.f34594Q.getValue(lVar, yVarArr[41])).booleanValue()) {
            RenderingFormat renderingFormatR2 = r();
            RenderingFormat renderingFormat2 = RenderingFormat.HTML;
            if (renderingFormatR2 == renderingFormat2) {
                sb2.append("<font color=\"808080\"><i>");
            }
            sb2.append(" /* ");
            sb2.append("= ");
            Q(sb2, a10);
            sb2.append(" */");
            if (r() == renderingFormat2) {
                sb2.append("</i></font>");
            }
        }
    }

    public final void Q(StringBuilder sb2, AbstractC2037w abstractC2037w) throws IOException {
        kotlin.reflect.jvm.internal.impl.name.h hVarO;
        String strO;
        boolean z10 = abstractC2037w instanceof kotlin.reflect.jvm.internal.impl.types.y;
        l lVar = this.f34575a;
        if (z10 && lVar.n() && !((kotlin.reflect.jvm.internal.impl.types.y) abstractC2037w).f34903d.b()) {
            sb2.append("<Not computed yet>");
            return;
        }
        W w = abstractC2037w.w();
        if (w instanceof AbstractC2032q) {
            sb2.append(((AbstractC2032q) w).G(this, this));
            return;
        }
        if (!(w instanceof A)) {
            throw new NoWhenBranchMatchedException();
        }
        A a2 = (A) w;
        if (a2.equals(kotlin.reflect.jvm.internal.impl.types.U.f34846b) || a2.s() == kotlin.reflect.jvm.internal.impl.types.U.f34845a.f3927b) {
            sb2.append("???");
            return;
        }
        K kS = a2.s();
        if ((kS instanceof Oc.h) && ((Oc.h) kS).f3933a == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE) {
            if (!((Boolean) lVar.f34617t.getValue(lVar, l.f34577Y[18])).booleanValue()) {
                sb2.append("???");
                return;
            }
            K kS2 = a2.s();
            kotlin.jvm.internal.h.e(kS2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(D(((Oc.h) kS2).f3934b[0]));
            return;
        }
        if (AbstractC2018c.j(a2)) {
            C(sb2, a2);
            return;
        }
        if (!i0(a2)) {
            C(sb2, a2);
            return;
        }
        int length = sb2.length();
        ((i) this.f34576b.getValue()).x(sb2, a2, null);
        boolean z11 = sb2.length() != length;
        AbstractC2037w abstractC2037wV = com.bumptech.glide.c.v(a2);
        List listR = com.bumptech.glide.c.r(a2);
        boolean zB = com.bumptech.glide.c.B(a2);
        boolean zT = a2.t();
        boolean z12 = zT || (z11 && abstractC2037wV != null);
        if (z12) {
            if (zB) {
                sb2.insert(length, '(');
            } else {
                if (z11) {
                    F0.a.L(q.O0(sb2));
                    if (sb2.charAt(q.H0(sb2) - 1) != ')') {
                        sb2.insert(q.H0(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        if (!listR.isEmpty()) {
            sb2.append("context(");
            Iterator it = listR.subList(0, kotlin.collections.t.a0(listR)).iterator();
            while (it.hasNext()) {
                P(sb2, (AbstractC2037w) it.next());
                sb2.append(", ");
            }
            P(sb2, (AbstractC2037w) s.K0(listR));
            sb2.append(") ");
        }
        M(sb2, zB, "suspend");
        if (abstractC2037wV != null) {
            boolean z13 = (i0(abstractC2037wV) && !abstractC2037wV.t()) || com.bumptech.glide.c.B(abstractC2037wV) || !abstractC2037wV.getAnnotations().isEmpty() || (abstractC2037wV instanceof C2028m);
            if (z13) {
                sb2.append("(");
            }
            P(sb2, abstractC2037wV);
            if (z13) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!com.bumptech.glide.c.x(a2) || a2.getAnnotations().c(p152lc.n.f35740p) == null || a2.p().size() > 1) {
            int i3 = 0;
            for (N typeProjection : com.bumptech.glide.c.w(a2)) {
                int i10 = i3 + 1;
                if (i3 > 0) {
                    sb2.append(", ");
                }
                if (((Boolean) lVar.f34598U.getValue(lVar, l.f34577Y[45])).booleanValue()) {
                    AbstractC2037w abstractC2037wB = typeProjection.b();
                    kotlin.jvm.internal.h.f(abstractC2037wB, "getType(...)");
                    hVarO = com.bumptech.glide.c.o(abstractC2037wB);
                } else {
                    hVarO = null;
                }
                if (hVarO != null) {
                    sb2.append(N(hVarO, false));
                    sb2.append(": ");
                }
                kotlin.jvm.internal.h.g(typeProjection, "typeProjection");
                StringBuilder sb3 = new StringBuilder();
                s.H0(kotlin.reflect.full.a.H(typeProjection), sb3, ", ", null, null, new f(this, 0), 60);
                String string = sb3.toString();
                kotlin.jvm.internal.h.f(string, "toString(...)");
                sb2.append(string);
                i3 = i10;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        int i11 = h.f34571a[r().ordinal()];
        if (i11 == 1) {
            strO = o("->");
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            strO = "&rarr;";
        }
        sb2.append(strO);
        sb2.append(" ");
        com.bumptech.glide.c.x(a2);
        AbstractC2037w abstractC2037wB2 = ((N) s.K0(a2.p())).b();
        kotlin.jvm.internal.h.f(abstractC2037wB2, "getType(...)");
        P(sb2, abstractC2037wB2);
        if (z12) {
            sb2.append(")");
        }
        if (zT) {
            sb2.append("?");
        }
    }

    public final void R(StringBuilder sb2, InterfaceC1962c interfaceC1962c) {
        if (p().contains(DescriptorRendererModifier.OVERRIDE) && !interfaceC1962c.h().isEmpty()) {
            l lVar = this.f34575a;
            if (((OverrideRenderingPolicy) lVar.f34579B.getValue(lVar, l.f34577Y[26])) != OverrideRenderingPolicy.RENDER_OPEN) {
                M(sb2, true, "override");
                if (t()) {
                    sb2.append("/*");
                    sb2.append(interfaceC1962c.h().size());
                    sb2.append("*/ ");
                }
            }
        }
    }

    public final void S(kotlin.reflect.jvm.internal.impl.name.c cVar, String str, StringBuilder sb2) {
        sb2.append(H(str));
        kotlin.reflect.jvm.internal.impl.name.e eVarI = cVar.i();
        kotlin.jvm.internal.h.f(eVarI, "toUnsafe(...)");
        String strO = o(p078fc.b.U(eVarI.e()));
        if (strO.length() > 0) {
            sb2.append(" ");
            sb2.append(strO);
        }
    }

    public final void T(StringBuilder sb2, p082g1.c cVar) {
        p082g1.c cVar2 = (p082g1.c) cVar.c;
        InterfaceC1967h interfaceC1967h = (InterfaceC1967h) cVar.f30464a;
        if (cVar2 != null) {
            T(sb2, cVar2);
            sb2.append('.');
            kotlin.reflect.jvm.internal.impl.name.h name = interfaceC1967h.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            sb2.append(N(name, false));
        } else {
            K kX = interfaceC1967h.x();
            kotlin.jvm.internal.h.f(kX, "getTypeConstructor(...)");
            sb2.append(Z(kX));
        }
        sb2.append(Y((List) cVar.f30465b));
    }

    public final void U(StringBuilder sb2, InterfaceC1962c interfaceC1962c) {
        p201pc.u uVarV = interfaceC1962c.V();
        if (uVarV != null) {
            x(sb2, uVarV, AnnotationUseSiteTarget.RECEIVER);
            sb2.append(F(uVarV.getType()));
            sb2.append(".");
        }
    }

    public final void V(StringBuilder sb2, InterfaceC1962c interfaceC1962c) {
        p201pc.u uVarV;
        l lVar = this.f34575a;
        if (((Boolean) lVar.f34583F.getValue(lVar, l.f34577Y[30])).booleanValue() && (uVarV = interfaceC1962c.V()) != null) {
            sb2.append(" on ");
            sb2.append(X(uVarV.getType()));
        }
    }

    public final String X(AbstractC2037w type) {
        kotlin.jvm.internal.h.g(type, "type");
        StringBuilder sb2 = new StringBuilder();
        l lVar = this.f34575a;
        P(sb2, (AbstractC2037w) ((Function1) lVar.f34620y.getValue(lVar, l.f34577Y[23])).invoke(type));
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public final String Y(List typeArguments) throws IOException {
        kotlin.jvm.internal.h.g(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(o("<"));
        s.H0(typeArguments, sb2, ", ", null, null, new f(this, 0), 60);
        sb2.append(o(">"));
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public final String Z(K typeConstructor) {
        kotlin.jvm.internal.h.g(typeConstructor, "typeConstructor");
        InterfaceC1966g klass = typeConstructor.a();
        if ((klass instanceof Q) || (klass instanceof InterfaceC1964e) || (klass instanceof P)) {
            kotlin.jvm.internal.h.g(klass, "klass");
            if (Oc.i.f(klass)) {
                return klass.x().toString();
            }
            l lVar = this.f34575a;
            return ((b) lVar.f34602b.getValue(lVar, l.f34577Y[0])).a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof C2036v ? ((C2036v) typeConstructor).d(c.f34561m) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void a() {
        this.f34575a.a();
    }

    public final void a0(Q q3, StringBuilder sb2, boolean z10) {
        if (z10) {
            sb2.append(o("<"));
        }
        if (t()) {
            sb2.append("/*");
            sb2.append(q3.getIndex());
            sb2.append("*/ ");
        }
        M(sb2, q3.D(), "reified");
        String label = q3.F().getLabel();
        boolean z11 = true;
        M(sb2, label.length() > 0, label);
        x(sb2, q3, null);
        O(q3, sb2, z10);
        int size = q3.getUpperBounds().size();
        if ((size > 1 && !z10) || size == 1) {
            AbstractC2037w abstractC2037w = (AbstractC2037w) q3.getUpperBounds().iterator().next();
            if (abstractC2037w == null) {
                p152lc.i.a(142);
                throw null;
            }
            if (!p152lc.i.w(abstractC2037w) || !abstractC2037w.t()) {
                sb2.append(" : ");
                sb2.append(X(abstractC2037w));
            }
        } else if (z10) {
            for (AbstractC2037w abstractC2037w2 : q3.getUpperBounds()) {
                if (abstractC2037w2 == null) {
                    p152lc.i.a(142);
                    throw null;
                }
                if (!p152lc.i.w(abstractC2037w2) || !abstractC2037w2.t()) {
                    if (z11) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    sb2.append(X(abstractC2037w2));
                    z11 = false;
                }
            }
        }
        if (z10) {
            sb2.append(o(">"));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void b() {
        this.f34575a.b();
    }

    public final void b0(List list, StringBuilder sb2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a0((Q) it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void c(ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        kotlin.jvm.internal.h.g(parameterNameRenderingPolicy, "<set-?>");
        this.f34575a.c(parameterNameRenderingPolicy);
    }

    public final void c0(StringBuilder sb2, List list, boolean z10) {
        l lVar = this.f34575a;
        if (((Boolean) lVar.w.getValue(lVar, l.f34577Y[21])).booleanValue() || list.isEmpty()) {
            return;
        }
        sb2.append(o("<"));
        b0(list, sb2);
        sb2.append(o(">"));
        if (z10) {
            sb2.append(" ");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void d() {
        this.f34575a.d();
    }

    public final void d0(V v3, StringBuilder sb2, boolean z10) {
        if (z10 || !(v3 instanceof U)) {
            sb2.append(H(v3.U() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void e(RenderingFormat renderingFormat) {
        kotlin.jvm.internal.h.g(renderingFormat, "<set-?>");
        this.f34575a.e(renderingFormat);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e0(U u3, boolean z10, StringBuilder sb2, boolean z11) {
        boolean z12;
        if (z11) {
            sb2.append(H("value-parameter"));
            sb2.append(" ");
        }
        if (t()) {
            sb2.append("/*");
            sb2.append(((p201pc.P) u3).f37219g);
            sb2.append("*/ ");
        }
        x(sb2, u3, null);
        p201pc.P p3 = (p201pc.P) u3;
        M(sb2, p3.f37221i, "crossinline");
        M(sb2, p3.j, "noinline");
        l lVar = this.f34575a;
        N7.a aVar = lVar.f34615r;
        y[] yVarArr = l.f34577Y;
        boolean z13 = false;
        if (((Boolean) aVar.getValue(lVar, yVarArr[16])).booleanValue()) {
            InterfaceC1961b interfaceC1961bH1 = p3.g();
            C2176i c2176i = interfaceC1961bH1 instanceof C2176i ? (C2176i) interfaceC1961bH1 : null;
            if (c2176i == null || !c2176i.f37239E) {
                z12 = false;
            } else {
                z12 = true;
            }
        } else {
            z12 = false;
        }
        if (z12) {
            M(sb2, ((Boolean) lVar.f34616s.getValue(lVar, yVarArr[17])).booleanValue(), "actual");
        }
        AbstractC2037w type = ((p201pc.Q) u3).getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        AbstractC2037w abstractC2037w = p3.k;
        AbstractC2037w abstractC2037w2 = abstractC2037w == null ? type : abstractC2037w;
        M(sb2, abstractC2037w != null, "vararg");
        if (z12 || (z11 && !q())) {
            d0(u3, sb2, z12);
        }
        if (z10) {
            O(u3, sb2, z11);
            sb2.append(": ");
        }
        sb2.append(X(abstractC2037w2));
        G(u3, sb2);
        if (t() && abstractC2037w != null) {
            sb2.append(" /*");
            sb2.append(X(type));
            sb2.append("*/");
        }
        if (((Function1) lVar.f34621z.getValue(lVar, yVarArr[24])) != null) {
            if (lVar.n() ? p3.G1() : kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.a(u3)) {
                z13 = true;
            }
        }
        if (z13) {
            StringBuilder sb3 = new StringBuilder(" = ");
            Function1 function1 = (Function1) lVar.f34621z.getValue(lVar, yVarArr[24]);
            kotlin.jvm.internal.h.d(function1);
            sb3.append((String) function1.invoke(u3));
            sb2.append(sb3.toString());
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void f() {
        this.f34575a.f();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    public final void f0(StringBuilder builder, List list, boolean z10) {
        boolean z11;
        l lVar = this.f34575a;
        int i3 = h.f34572b[((ParameterNameRenderingPolicy) lVar.f34582E.getValue(lVar, l.f34577Y[29])).ordinal()];
        if (i3 == 1) {
            z11 = true;
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!z10) {
                z11 = true;
            }
            z11 = false;
        }
        int size = list.size();
        s().getClass();
        kotlin.jvm.internal.h.g(builder, "builder");
        builder.append("(");
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            U parameter = (U) it.next();
            s().getClass();
            kotlin.jvm.internal.h.g(parameter, "parameter");
            e0(parameter, z11, builder, false);
            s().getClass();
            if (i10 != size - 1) {
                builder.append(", ");
            }
            i10 = i11;
        }
        s().getClass();
        builder.append(")");
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final Set g() {
        return this.f34575a.g();
    }

    public final boolean g0(C1972m c1972m, StringBuilder sb2) {
        if (!p().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        l lVar = this.f34575a;
        N7.a aVar = lVar.f34611n;
        y[] yVarArr = l.f34577Y;
        if (((Boolean) aVar.getValue(lVar, yVarArr[12])).booleanValue()) {
            c1972m = AbstractC1973n.f(c1972m.f34070a.c());
        }
        if (!((Boolean) lVar.f34612o.getValue(lVar, yVarArr[13])).booleanValue() && kotlin.jvm.internal.h.b(c1972m, AbstractC1973n.f34080l)) {
            return false;
        }
        sb2.append(H(c1972m.f34070a.b()));
        sb2.append(" ");
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void h() {
        this.f34575a.h();
    }

    public final void h0(List list, StringBuilder sb2) {
        l lVar = this.f34575a;
        if (((Boolean) lVar.w.getValue(lVar, l.f34577Y[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Q q3 = (Q) it.next();
            List upperBounds = q3.getUpperBounds();
            kotlin.jvm.internal.h.f(upperBounds, "getUpperBounds(...)");
            for (AbstractC2037w abstractC2037w : s.z0(1, upperBounds)) {
                StringBuilder sb3 = new StringBuilder();
                kotlin.reflect.jvm.internal.impl.name.h name = q3.getName();
                kotlin.jvm.internal.h.f(name, "getName(...)");
                sb3.append(N(name, false));
                sb3.append(" : ");
                kotlin.jvm.internal.h.d(abstractC2037w);
                sb3.append(X(abstractC2037w));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(H("where"));
        sb2.append(" ");
        s.H0(arrayList, sb2, ", ", null, null, null, 124);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void i() {
        this.f34575a.i();
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void j(Set set) {
        kotlin.jvm.internal.h.g(set, "<set-?>");
        this.f34575a.j(set);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void k(LinkedHashSet linkedHashSet) {
        this.f34575a.k(linkedHashSet);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void l(b bVar) {
        this.f34575a.l(bVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.k
    public final void m() {
        this.f34575a.m();
    }

    public final String o(String str) {
        return r().escape(str);
    }

    public final Set p() {
        l lVar = this.f34575a;
        return (Set) lVar.f34604e.getValue(lVar, l.f34577Y[3]);
    }

    public final boolean q() {
        l lVar = this.f34575a;
        return ((Boolean) lVar.f34605f.getValue(lVar, l.f34577Y[4])).booleanValue();
    }

    public final RenderingFormat r() {
        l lVar = this.f34575a;
        return (RenderingFormat) lVar.f34581D.getValue(lVar, l.f34577Y[28]);
    }

    public final e s() {
        l lVar = this.f34575a;
        return (e) lVar.f34580C.getValue(lVar, l.f34577Y[27]);
    }

    public final boolean t() {
        l lVar = this.f34575a;
        return ((Boolean) lVar.j.getValue(lVar, l.f34577Y[8])).booleanValue();
    }

    public final String v(InterfaceC1969j declarationDescriptor) {
        InterfaceC1969j interfaceC1969jG;
        String str;
        kotlin.jvm.internal.h.g(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.q0(new Y(this, 20), sb2);
        l lVar = this.f34575a;
        N7.a aVar = lVar.c;
        y[] yVarArr = l.f34577Y;
        if (((Boolean) aVar.getValue(lVar, yVarArr[1])).booleanValue() && !(declarationDescriptor instanceof C) && !(declarationDescriptor instanceof G) && (interfaceC1969jG = declarationDescriptor.g()) != null && !(interfaceC1969jG instanceof InterfaceC1982x)) {
            sb2.append(" ");
            int i3 = h.f34571a[r().ordinal()];
            if (i3 == 1) {
                str = "defined in";
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "<i>defined in</i>";
            }
            sb2.append(str);
            sb2.append(" ");
            kotlin.reflect.jvm.internal.impl.name.e eVarG = Gc.e.g(interfaceC1969jG);
            kotlin.jvm.internal.h.f(eVarG, "getFqName(...)");
            sb2.append(eVarG.f34448a.isEmpty() ? "root package" : o(p078fc.b.U(eVarG.e())));
            if (((Boolean) lVar.f34603d.getValue(lVar, yVarArr[2])).booleanValue() && (interfaceC1969jG instanceof C) && (declarationDescriptor instanceof InterfaceC1970k)) {
                ((InterfaceC1970k) declarationDescriptor).b().getClass();
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15, types: [kotlin.reflect.jvm.internal.impl.descriptors.U] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final String w(p177nc.b annotation, AnnotationUseSiteTarget annotationUseSiteTarget) throws IOException {
        C2176i c2176iK;
        List listN;
        l lVar = this.f34575a;
        N7.a aVar = lVar.f34591N;
        kotlin.jvm.internal.h.g(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (annotationUseSiteTarget != null) {
            sb2.append(annotationUseSiteTarget.getRenderName() + ':');
        }
        AbstractC2037w type = annotation.getType();
        sb2.append(X(type));
        y[] yVarArr = l.f34577Y;
        if (((AnnotationArgumentsRenderingPolicy) aVar.getValue(lVar, yVarArr[38])).getIncludeAnnotationArguments()) {
            Map mapA = annotation.a();
            ?? arrayList = 0;
            arrayList = 0;
            arrayList = 0;
            InterfaceC1964e interfaceC1964eD = ((Boolean) lVar.f34586I.getValue(lVar, yVarArr[33])).booleanValue() ? kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.d(annotation) : null;
            if (interfaceC1964eD != null && (c2176iK = interfaceC1964eD.K()) != null && (listN = c2176iK.N()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listN) {
                    if (((p201pc.P) ((U) obj)).G1()) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = new ArrayList(kotlin.collections.u.h0(arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC2180m) ((U) it.next())).getName());
                }
            }
            if (arrayList == 0) {
                arrayList = EmptyList.INSTANCE;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (!mapA.containsKey((kotlin.reflect.jvm.internal.impl.name.h) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(kotlin.collections.u.h0(arrayList3));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((kotlin.reflect.jvm.internal.impl.name.h) it2.next()).b() + " = ...");
            }
            Set<Map.Entry> setEntrySet = mapA.entrySet();
            ArrayList arrayList5 = new ArrayList(kotlin.collections.u.h0(setEntrySet));
            for (Map.Entry entry : setEntrySet) {
                kotlin.reflect.jvm.internal.impl.name.h hVar = (kotlin.reflect.jvm.internal.impl.name.h) entry.getKey();
                kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar = (kotlin.reflect.jvm.internal.impl.resolve.constants.g) entry.getValue();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hVar.b());
                sb3.append(" = ");
                sb3.append(!arrayList.contains(hVar) ? A(gVar) : "...");
                arrayList5.add(sb3.toString());
            }
            List listX0 = s.X0(s.P0(arrayList5, arrayList4));
            if (((AnnotationArgumentsRenderingPolicy) aVar.getValue(lVar, l.f34577Y[38])).getIncludeEmptyAnnotationArguments() || !listX0.isEmpty()) {
                s.H0(listX0, sb2, ", ", "(", ")", null, 112);
            }
        }
        if (t() && (AbstractC2018c.j(type) || (type.s().a() instanceof B))) {
            sb2.append(" /* annotation class not found */");
        }
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }

    public final void x(StringBuilder sb2, p177nc.a aVar, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (p().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            boolean z10 = aVar instanceof AbstractC2037w;
            l lVar = this.f34575a;
            Set setG = z10 ? lVar.g() : (Set) lVar.f34588K.getValue(lVar, l.f34577Y[35]);
            Function1 function1 = (Function1) lVar.f34590M.getValue(lVar, l.f34577Y[37]);
            for (p177nc.b bVar : aVar.getAnnotations()) {
                if (!s.x0(bVar.c(), setG) && !kotlin.jvm.internal.h.b(bVar.c(), p152lc.n.f35742r) && (function1 == null || ((Boolean) function1.invoke(bVar)).booleanValue())) {
                    sb2.append(w(bVar, annotationUseSiteTarget));
                    if (((Boolean) lVar.f34587J.getValue(lVar, l.f34577Y[34])).booleanValue()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    public final void z(InterfaceC1967h interfaceC1967h, StringBuilder sb2) {
        List listN = interfaceC1967h.n();
        kotlin.jvm.internal.h.f(listN, "getDeclaredTypeParameters(...)");
        List parameters = interfaceC1967h.x().getParameters();
        kotlin.jvm.internal.h.f(parameters, "getParameters(...)");
        if (t() && interfaceC1967h.e() && parameters.size() > listN.size()) {
            sb2.append(" /*captured type parameters: ");
            b0(parameters.subList(listN.size(), parameters.size()), sb2);
            sb2.append("*/");
        }
    }
}
