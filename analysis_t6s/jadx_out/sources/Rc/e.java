package Rc;

import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f4596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2037w f4597b;
    public final AbstractC2037w c;

    public e(Q q3, AbstractC2037w inProjection, AbstractC2037w outProjection) {
        h.g(inProjection, "inProjection");
        h.g(outProjection, "outProjection");
        this.f4596a = q3;
        this.f4597b = inProjection;
        this.c = outProjection;
    }
}
