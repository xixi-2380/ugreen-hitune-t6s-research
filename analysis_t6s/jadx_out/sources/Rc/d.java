package Rc;

import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.types.F;
import kotlin.reflect.jvm.internal.impl.types.K;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends L {
    @Override // kotlin.reflect.jvm.internal.impl.types.L
    public final N g(K key) {
        h.g(key, "key");
        Hc.b bVar = key instanceof Hc.b ? (Hc.b) key : null;
        if (bVar == null) {
            return null;
        }
        if (bVar.getProjection().c()) {
            return new F(bVar.getProjection().b(), Variance.OUT_VARIANCE);
        }
        return bVar.getProjection();
    }
}
