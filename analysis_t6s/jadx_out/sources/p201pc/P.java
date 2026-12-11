package p201pc;

import com.swmansion.rnscreens.Y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.u;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.AbstractC1973n;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.S;
import p165mc.f;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class P extends Q implements U {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37219g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f37220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f37221i;
    public final boolean j;
    public final AbstractC2037w k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final U f37222l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(InterfaceC1961b containingDeclaration, U u3, int i3, g annotations, h name, AbstractC2037w outType, boolean z10, boolean z11, boolean z12, AbstractC2037w abstractC2037w, M source) {
        super(containingDeclaration, annotations, name, outType, source);
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.h.g(annotations, "annotations");
        kotlin.jvm.internal.h.g(name, "name");
        kotlin.jvm.internal.h.g(outType, "outType");
        kotlin.jvm.internal.h.g(source, "source");
        this.f37219g = i3;
        this.f37220h = z10;
        this.f37221i = z11;
        this.j = z12;
        this.k = abstractC2037w;
        this.f37222l = u3 == null ? this : u3;
    }

    public U B0(f fVar, h hVar, int i3) {
        g annotations = getAnnotations();
        kotlin.jvm.internal.h.f(annotations, "<get-annotations>(...)");
        AbstractC2037w type = getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        return new P(fVar, null, i3, annotations, hVar, type, G1(), this.f37221i, this.j, this.k, M.f34062q1);
    }

    public final boolean G1() {
        return this.f37220h && ((InterfaceC1962c) g()).getKind().isReal();
    }

    @Override // p201pc.AbstractC2181n, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: H1, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1961b g() {
        InterfaceC1969j interfaceC1969jG = super.g();
        kotlin.jvm.internal.h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC1961b) interfaceC1969jG;
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: I1, reason: merged with bridge method [inline-methods] */
    public final U a() {
        U u3 = this.f37222l;
        return u3 == this ? this : ((P) u3).a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final boolean U() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.O
    public final InterfaceC1970k c(S substitutor) {
        kotlin.jvm.internal.h.g(substitutor, "substitutor");
        if (substitutor.f34843a.e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1971l, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        C1972m LOCAL = AbstractC1973n.f34076f;
        kotlin.jvm.internal.h.f(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1961b
    public final Collection h() {
        Collection collectionH = g().h();
        kotlin.jvm.internal.h.f(collectionH, "getOverriddenDescriptors(...)");
        Collection collection = collectionH;
        ArrayList arrayList = new ArrayList(u.h0(collection));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((U) ((InterfaceC1961b) it.next()).N().get(this.f37219g));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return null;
            default:
                ((i) y6.f26121b).e0(this, true, (StringBuilder) obj, true);
                return m.f33901a;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.V
    public final /* bridge */ /* synthetic */ kotlin.reflect.jvm.internal.impl.resolve.constants.g u0() {
        return null;
    }
}
