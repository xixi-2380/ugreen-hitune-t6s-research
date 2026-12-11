package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import p129jc.C1905b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends AbstractC2037w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.n f34902b;
    public final p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.i f34903d;

    public y(kotlin.reflect.jvm.internal.impl.storage.n storageManager, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(storageManager, "storageManager");
        this.f34902b = storageManager;
        this.c = aVar;
        this.f34903d = new kotlin.reflect.jvm.internal.impl.storage.i((kotlin.reflect.jvm.internal.impl.storage.k) storageManager, aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final Lc.n M() {
        return y().M();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final List p() {
        return y().p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final H r() {
        return y().r();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final K s() {
        return y().s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        return y().t();
    }

    public final String toString() {
        return this.f34903d.b() ? y().toString() : "<Not computed yet>";
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: u */
    public final AbstractC2037w A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new y(this.f34902b, new C1905b(10, kotlinTypeRefiner, this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final W w() {
        AbstractC2037w abstractC2037wY = y();
        while (abstractC2037wY instanceof y) {
            abstractC2037wY = ((y) abstractC2037wY).y();
        }
        kotlin.jvm.internal.h.e(abstractC2037wY, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (W) abstractC2037wY;
    }

    public final AbstractC2037w y() {
        return (AbstractC2037w) this.f34903d.invoke();
    }
}
