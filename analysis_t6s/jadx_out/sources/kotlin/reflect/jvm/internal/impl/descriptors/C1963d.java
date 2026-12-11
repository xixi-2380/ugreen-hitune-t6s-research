package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.descriptors.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1963d implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f34065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1967h f34066b;
    public final int c;

    public C1963d(Q q3, InterfaceC1967h interfaceC1967h, int i3) {
        this.f34065a = q3;
        this.f34066b = interfaceC1967h;
        this.c = i3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final boolean D() {
        return this.f34065a.D();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final Variance F() {
        Variance varianceF = this.f34065a.F();
        kotlin.jvm.internal.h.f(varianceF, "getVariance(...)");
        return varianceF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final kotlin.reflect.jvm.internal.impl.storage.n S() {
        kotlin.reflect.jvm.internal.impl.storage.n nVarS = this.f34065a.S();
        kotlin.jvm.internal.h.f(nVarS, "getStorageManager(...)");
        return nVarS;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final boolean Y() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1966g a() {
        return this.f34065a.a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public final M b() {
        M mB = this.f34065a.b();
        kotlin.jvm.internal.h.f(mB, "getSource(...)");
        return mB;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        return this.f34066b;
    }

    @Override // p177nc.a
    public final p177nc.g getAnnotations() {
        return this.f34065a.getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final int getIndex() {
        return this.f34065a.getIndex() + this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final kotlin.reflect.jvm.internal.impl.name.h getName() {
        kotlin.reflect.jvm.internal.impl.name.h name = this.f34065a.getName();
        kotlin.jvm.internal.h.f(name, "getName(...)");
        return name;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q
    public final List getUpperBounds() {
        List upperBounds = this.f34065a.getUpperBounds();
        kotlin.jvm.internal.h.f(upperBounds, "getUpperBounds(...)");
        return upperBounds;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final kotlin.reflect.jvm.internal.impl.types.A l() {
        kotlin.reflect.jvm.internal.impl.types.A aL = this.f34065a.l();
        kotlin.jvm.internal.h.f(aL, "getDefaultType(...)");
        return aL;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(com.swmansion.rnscreens.Y y6, Object obj) {
        return this.f34065a.q0(y6, obj);
    }

    public final String toString() {
        return this.f34065a + "[inner-copy]";
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g
    public final kotlin.reflect.jvm.internal.impl.types.K x() {
        kotlin.reflect.jvm.internal.impl.types.K kX = this.f34065a.x();
        kotlin.jvm.internal.h.f(kX, "getTypeConstructor(...)");
        return kX;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j a() {
        return this.f34065a.a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Q, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Q a() {
        return this.f34065a.a();
    }
}
