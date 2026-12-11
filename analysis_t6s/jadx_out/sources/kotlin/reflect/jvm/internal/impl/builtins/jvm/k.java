package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.y;
import p129jc.C1905b;
import p201pc.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends p152lc.i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ y[] f34024h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f34025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34026g;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f34024h = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(k.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(kotlin.reflect.jvm.internal.impl.storage.k kVar, JvmBuiltIns$Kind kind) {
        super(kVar);
        kotlin.jvm.internal.h.g(kind, "kind");
        this.f34026g = new kotlin.reflect.jvm.internal.impl.storage.i(kVar, new C1905b(4, this, kVar));
        int i3 = j.f34023a[kind.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                c(false);
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                c(true);
            }
        }
    }

    public final p I() {
        return (p) ve.a.G(this.f34026g, f34024h[0]);
    }

    @Override // p152lc.i
    public final p187oc.b d() {
        return I();
    }

    @Override // p152lc.i
    public final Iterable l() {
        Iterable iterableL = super.l();
        z zVarK = k();
        kotlin.jvm.internal.h.f(zVarK, "getBuiltInsModule(...)");
        return kotlin.collections.s.Q0(new g(this.f35692d, zVarK), iterableL);
    }

    @Override // p152lc.i
    public final p187oc.d o() {
        return I();
    }
}
