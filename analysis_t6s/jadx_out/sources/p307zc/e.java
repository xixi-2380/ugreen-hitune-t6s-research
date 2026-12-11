package p307zc;

import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2029n;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2032q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC2026k;
import kotlin.reflect.jvm.internal.impl.types.U;
import kotlin.reflect.jvm.internal.impl.types.W;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends AbstractC2029n implements InterfaceC2026k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A f39617b;

    public e(A delegate) {
        h.g(delegate, "delegate");
        this.f39617b = delegate;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A, kotlin.reflect.jvm.internal.impl.types.W
    public final W B(H newAttributes) {
        h.g(newAttributes, "newAttributes");
        return new e(this.f39617b.B(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        return z10 ? this.f39617b.y(true) : this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        h.g(newAttributes, "newAttributes");
        return new e(this.f39617b.B(newAttributes));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final A J() {
        return this.f39617b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n
    public final AbstractC2029n X(A a2) {
        return new e(a2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC2026k
    public final W j(AbstractC2037w replacement) {
        h.g(replacement, "replacement");
        W w = replacement.w();
        if (!U.f(w) && !U.e(w)) {
            return w;
        }
        if (w instanceof A) {
            A a2 = (A) w;
            A aY = a2.y(false);
            return !U.f(a2) ? aY : new e(aY);
        }
        if (!(w instanceof AbstractC2032q)) {
            throw new IllegalStateException(("Incorrect type: " + w).toString());
        }
        AbstractC2032q abstractC2032q = (AbstractC2032q) w;
        A a10 = abstractC2032q.f34890b;
        A aY2 = a10.y(false);
        if (U.f(a10)) {
            aY2 = new e(aY2);
        }
        A a11 = abstractC2032q.c;
        A aY3 = a11.y(false);
        if (U.f(a11)) {
            aY3 = new e(aY3);
        }
        return AbstractC2018c.F(AbstractC2018c.e(aY2, aY3), AbstractC2018c.f(w));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC2026k
    public final boolean k() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2029n, kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        return false;
    }
}
