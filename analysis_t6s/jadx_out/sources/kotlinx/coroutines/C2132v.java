package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: kotlinx.coroutines.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2132v implements kotlin.coroutines.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f35414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.coroutines.g f35415b;

    public C2132v(kotlin.coroutines.g baseKey, Function1 safeCast) {
        kotlin.jvm.internal.h.g(baseKey, "baseKey");
        kotlin.jvm.internal.h.g(safeCast, "safeCast");
        this.f35414a = safeCast;
        this.f35415b = baseKey instanceof C2132v ? ((C2132v) baseKey).f35415b : baseKey;
    }
}
