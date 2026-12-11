package Hc;

import Lc.n;
import Oc.i;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends A implements Pc.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N f2531b;
    public final c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H f2533e;

    public a(N typeProjection, c cVar, boolean z10, H attributes) {
        h.g(typeProjection, "typeProjection");
        h.g(attributes, "attributes");
        this.f2531b = typeProjection;
        this.c = cVar;
        this.f2532d = z10;
        this.f2533e = attributes;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W A(g kotlinTypeRefiner) {
        h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this.f2531b.d(kotlinTypeRefiner), this.c, this.f2532d, this.f2533e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        if (z10 == this.f2532d) {
            return this;
        }
        return new a(this.f2531b, this.c, z10, this.f2533e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        h.g(newAttributes, "newAttributes");
        return new a(this.f2531b, this.c, this.f2532d, newAttributes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final n M() {
        return i.a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final List p() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final H r() {
        return this.f2533e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final K s() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        return this.f2532d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Captured(");
        sb2.append(this.f2531b);
        sb2.append(')');
        sb2.append(this.f2532d ? "?" : "");
        return sb2.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: u */
    public final AbstractC2037w A(g kotlinTypeRefiner) {
        h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this.f2531b.d(kotlinTypeRefiner), this.c, this.f2532d, this.f2533e);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A, kotlin.reflect.jvm.internal.impl.types.W
    public final W y(boolean z10) {
        if (z10 == this.f2532d) {
            return this;
        }
        return new a(this.f2531b, this.c, z10, this.f2533e);
    }
}
