package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2018c;
import kotlin.reflect.jvm.internal.impl.types.J;
import kotlin.reflect.jvm.internal.impl.types.S;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AbstractC2018c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f34849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S f34850b;

    public a(b bVar, S s10) {
        this.f34849a = bVar;
        this.f34850b = s10;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC2018c
    public final Pc.c C(J state, Pc.b type) {
        kotlin.jvm.internal.h.g(state, "state");
        kotlin.jvm.internal.h.g(type, "type");
        b bVar = this.f34849a;
        A aZ = bVar.z(this.f34850b.g(bVar.n(type), Variance.INVARIANT));
        kotlin.jvm.internal.h.d(aZ);
        return aZ;
    }
}
