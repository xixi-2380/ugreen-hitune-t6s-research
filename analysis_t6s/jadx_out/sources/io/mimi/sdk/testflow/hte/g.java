package io.mimi.sdk.testflow.hte;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {
    /* JADX WARN: Type inference failed for: r2v1, types: [dc.a, kotlin.jvm.internal.Lambda] */
    public static c a(G2.a aVar) {
        j jVar = new j();
        if (aVar.equals(e.f32106m)) {
            return jVar;
        }
        if (aVar instanceof f) {
            f fVar = (f) aVar;
            return new a(jVar, fVar.f32107m, fVar.f32108n, fVar.f32109o);
        }
        if (!(aVar instanceof d)) {
            throw new NoWhenBranchMatchedException();
        }
        d dVar = (d) aVar;
        return new b(jVar, new i(new h(dVar.f32104o, dVar.f32102m), dVar.f32105p), dVar.f32103n);
    }
}
