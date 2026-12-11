package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2032q extends W implements Pc.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f34890b;
    public final A c;

    public AbstractC2032q(A lowerBound, A upperBound) {
        kotlin.jvm.internal.h.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.h.g(upperBound, "upperBound");
        this.f34890b = lowerBound;
        this.c = upperBound;
    }

    public abstract A C();

    public abstract String G(kotlin.reflect.jvm.internal.impl.renderer.i iVar, kotlin.reflect.jvm.internal.impl.renderer.i iVar2);

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public Lc.n M() {
        return C().M();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final List p() {
        return C().p();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final H r() {
        return C().r();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final K s() {
        return C().s();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        return C().t();
    }

    public String toString() {
        return kotlin.reflect.jvm.internal.impl.renderer.i.f34574e.X(this);
    }
}
