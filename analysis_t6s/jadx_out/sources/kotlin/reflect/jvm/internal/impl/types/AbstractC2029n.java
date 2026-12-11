package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2029n extends A {
    public abstract A J();

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final Lc.n M() {
        return J().M();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public A u(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A type = J();
        kotlin.jvm.internal.h.g(type, "type");
        return X(type);
    }

    public abstract AbstractC2029n X(A a2);

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final List p() {
        return J().p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public H r() {
        return J().r();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final K s() {
        return J().s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public boolean t() {
        return J().t();
    }
}
