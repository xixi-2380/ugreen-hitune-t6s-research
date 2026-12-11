package Hc;

import java.util.Collection;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import p152lc.i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f2534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f2535b;

    public c(N projection) {
        h.g(projection, "projection");
        this.f2534a = projection;
        projection.a();
        Variance variance = Variance.INVARIANT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final /* bridge */ /* synthetic */ InterfaceC1966g a() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final i f() {
        i iVarF = this.f2534a.b().s().f();
        h.f(iVarF, "getBuiltIns(...)");
        return iVarF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        return EmptyList.INSTANCE;
    }

    @Override // Hc.b
    public final N getProjection() {
        return this.f2534a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final Collection r() {
        N n6 = this.f2534a;
        AbstractC2037w abstractC2037wB = n6.a() == Variance.OUT_VARIANCE ? n6.b() : f().n();
        h.d(abstractC2037wB);
        return kotlin.reflect.full.a.H(abstractC2037wB);
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.f2534a + ')';
    }
}
