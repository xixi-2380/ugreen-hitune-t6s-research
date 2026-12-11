package p201pc;

import Gc.o;
import Hc.d;
import com.swmansion.rnscreens.Y;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.C1972m;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.P;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t;
import kotlin.reflect.jvm.internal.impl.storage.n;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.U;
import p177nc.g;

/* JADX INFO: renamed from: pc.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2173f extends AbstractC2181n implements P {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f37230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1972m f37231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f37232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2172e f37233i;

    static {
        l lVar = k.f33897a;
        lVar.h(new PropertyReference1Impl(lVar.b(AbstractC2173f.class), "constructors", "getConstructors()Ljava/util/Collection;"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2173f(n storageManager, InterfaceC1969j containingDeclaration, g gVar, h hVar, C1972m visibilityImpl) {
        super(containingDeclaration, gVar, hVar, M.f34062q1);
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        kotlin.jvm.internal.h.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.h.g(visibilityImpl, "visibilityImpl");
        this.f37230f = storageManager;
        this.f37231g = visibilityImpl;
        ((kotlin.reflect.jvm.internal.impl.storage.k) storageManager).b(new d(this, 22));
        this.f37233i = new C2172e(this);
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1966g a() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean c0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final boolean e() {
        return U.c(((t) this).I1(), new o(this, 19), null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final C1972m getVisibility() {
        return this.f37231g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1967h
    public final List n() {
        List list = this.f37232h;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.h.n("declaredTypeParametersImpl");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return null;
            default:
                StringBuilder sb2 = (StringBuilder) obj;
                i iVar = (i) y6.f26121b;
                iVar.getClass();
                iVar.x(sb2, this, null);
                C1972m c1972m = this.f37231g;
                kotlin.jvm.internal.h.f(c1972m, "getVisibility(...)");
                iVar.g0(c1972m, sb2);
                iVar.J(this, sb2);
                sb2.append(iVar.H("typealias"));
                sb2.append(" ");
                iVar.O(this, sb2, true);
                iVar.c0(sb2, n(), false);
                iVar.z(this, sb2);
                sb2.append(" = ");
                sb2.append(iVar.X(((t) this).I1()));
                return m.f33901a;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1979u
    public final boolean r0() {
        return false;
    }

    @Override // p201pc.AbstractC2180m, Ac.c
    public final String toString() {
        return "typealias " + getName().b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final K x() {
        return this.f37233i;
    }

    @Override // p201pc.AbstractC2181n, p201pc.AbstractC2180m, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j a() {
        return this;
    }

    @Override // p201pc.AbstractC2181n
    /* JADX INFO: renamed from: F1 */
    public final InterfaceC1970k a() {
        return this;
    }
}
