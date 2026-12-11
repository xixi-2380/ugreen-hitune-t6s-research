package kotlinx.coroutines.debug.internal;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Map.Entry, p065ec.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f35137b;

    public c(Object obj, Object obj2) {
        this.f35136a = obj;
        this.f35137b = obj2;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f35136a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f35137b;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("not implemented");
    }
}
