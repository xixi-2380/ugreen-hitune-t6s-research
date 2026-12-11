package Oc;

import Lc.n;
import java.util.Arrays;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f3927b;
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ErrorTypeKind f3928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f3929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f3931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3932h;

    public g(K k, f fVar, ErrorTypeKind kind, List arguments, boolean z10, String... formatParams) {
        kotlin.jvm.internal.h.g(kind, "kind");
        kotlin.jvm.internal.h.g(arguments, "arguments");
        kotlin.jvm.internal.h.g(formatParams, "formatParams");
        this.f3927b = k;
        this.c = fVar;
        this.f3928d = kind;
        this.f3929e = arguments;
        this.f3930f = z10;
        this.f3931g = formatParams;
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f3932h = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.W
    public final W A(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A, kotlin.reflect.jvm.internal.impl.types.W
    public final W B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        String[] strArr = this.f3931g;
        return new g(this.f3927b, this.c, this.f3928d, this.f3929e, z10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final n M() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final List p() {
        return this.f3929e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final H r() {
        H.f34826b.getClass();
        return H.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final K s() {
        return this.f3927b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        return this.f3930f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final AbstractC2037w u(kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
