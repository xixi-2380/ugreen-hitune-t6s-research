package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class B extends A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f34817b;
    public final List c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lc.n f34819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f34820f;

    public B(K constructor, List arguments, boolean z10, Lc.n memberScope, Function1 function1) {
        kotlin.jvm.internal.h.g(constructor, "constructor");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        kotlin.jvm.internal.h.g(memberScope, "memberScope");
        this.f34817b = constructor;
        this.c = arguments;
        this.f34818d = z10;
        this.f34819e = memberScope;
        this.f34820f = function1;
        if (!(memberScope instanceof Oc.f) || (memberScope instanceof Oc.j)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A a2 = (A) this.f34820f.invoke(kotlinTypeRefiner);
        return a2 == null ? this : a2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        if (z10 == this.f34818d) {
            return this;
        }
        return z10 ? new z(this, 1) : new z(this, 0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new C(this, newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final Lc.n M() {
        return this.f34819e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final List p() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final H r() {
        H.f34826b.getClass();
        return H.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final K s() {
        return this.f34817b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        return this.f34818d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: u */
    public final AbstractC2037w A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        A a2 = (A) this.f34820f.invoke(kotlinTypeRefiner);
        return a2 == null ? this : a2;
    }
}
