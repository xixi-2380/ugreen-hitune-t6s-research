package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2037w implements p177nc.a, Pc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34899a;

    public abstract Lc.n M();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC2037w)) {
            return false;
        }
        AbstractC2037w abstractC2037w = (AbstractC2037w) obj;
        if (t() == abstractC2037w.t()) {
            return AbstractC2018c.y(kotlin.reflect.jvm.internal.impl.types.checker.o.f34870a, w(), abstractC2037w.w());
        }
        return false;
    }

    @Override // p177nc.a
    public final p177nc.g getAnnotations() {
        return AbstractC2024i.a(r());
    }

    public final int hashCode() {
        int iHashCode;
        int i3 = this.f34899a;
        if (i3 != 0) {
            return i3;
        }
        if (AbstractC2018c.j(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (t() ? 1 : 0) + ((p().hashCode() + (s().hashCode() * 31)) * 31);
        }
        this.f34899a = iHashCode;
        return iHashCode;
    }

    public abstract List p();

    public abstract H r();

    public abstract K s();

    public abstract boolean t();

    public abstract AbstractC2037w u(kotlin.reflect.jvm.internal.impl.types.checker.g gVar);

    public abstract W w();
}
