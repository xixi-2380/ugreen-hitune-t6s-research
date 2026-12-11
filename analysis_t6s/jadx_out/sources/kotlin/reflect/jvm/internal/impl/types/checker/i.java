package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.H;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.W;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import p129jc.C1905b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends A implements Pc.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CaptureStatus f34855b;
    public final k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W f34856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H f34857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f34859g;

    public i(CaptureStatus captureStatus, k constructor, W w, H attributes, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(captureStatus, "captureStatus");
        kotlin.jvm.internal.h.g(constructor, "constructor");
        kotlin.jvm.internal.h.g(attributes, "attributes");
        this.f34855b = captureStatus;
        this.c = constructor;
        this.f34856d = w;
        this.f34857e = attributes;
        this.f34858f = z10;
        this.f34859g = z11;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: C */
    public final A y(boolean z10) {
        return new i(this.f34855b, this.c, this.f34856d, this.f34857e, z10, 32);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A
    /* JADX INFO: renamed from: G */
    public final A B(H newAttributes) {
        kotlin.jvm.internal.h.g(newAttributes, "newAttributes");
        return new i(this.f34855b, this.c, this.f34856d, newAttributes, this.f34858f, this.f34859g);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final i A(g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        k kVar = this.c;
        kVar.getClass();
        N nD = kVar.f34862a.d(kotlinTypeRefiner);
        C1905b c1905b = kVar.f34863b != null ? new C1905b(11, kVar, kotlinTypeRefiner) : null;
        k kVar2 = kVar.c;
        if (kVar2 == null) {
            kVar2 = kVar;
        }
        k kVar3 = new k(nD, c1905b, kVar2, kVar.f34864d);
        W w = this.f34856d;
        return new i(this.f34855b, kVar3, w != null ? w : null, this.f34857e, this.f34858f, 32);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final Lc.n M() {
        return Oc.i.a(ErrorScopeKind.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final List p() {
        return EmptyList.INSTANCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final H r() {
        return this.f34857e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final K s() {
        return this.c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2037w
    public final boolean t() {
        return this.f34858f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.A, kotlin.reflect.jvm.internal.impl.types.W
    public final W y(boolean z10) {
        return new i(this.f34855b, this.c, this.f34856d, this.f34857e, z10, 32);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(CaptureStatus captureStatus, k kVar, W w, H h10, boolean z10, int i3) {
        if ((i3 & 8) != 0) {
            H.f34826b.getClass();
            h10 = H.c;
        }
        this(captureStatus, kVar, w, h10, (i3 & 16) != 0 ? false : z10, false);
    }
}
